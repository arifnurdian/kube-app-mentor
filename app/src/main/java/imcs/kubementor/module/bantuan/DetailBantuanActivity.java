package imcs.kubementor.module.bantuan;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.error.VolleyError;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import imcs.kubementor.R;
import imcs.kubementor.app.config.AppConfig;
import imcs.kubementor.app.model.BantuanDetail;
import imcs.kubementor.helper.ProgressDialog;
import imcs.kubementor.service.WebService;
import imcs.kubementor.service.WebServiceCallback;

public class DetailBantuanActivity extends AppCompatActivity {

    TextView Tanggal, Nama, Total;

    LinearLayout RowData;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.bantuan_detail_activity);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        Tanggal = findViewById(R.id.tanggal_bantuan);
        Nama = findViewById(R.id.nama_bantuan);
        Total = findViewById(R.id.total_bantuan);

        Tanggal.setText(getIntent().getStringExtra("tanggal"));
        Nama.setText(getIntent().getStringExtra("nama"));
        Total.setText(getIntent().getStringExtra("total"));

        RowData = findViewById(R.id.row_data);
        loadData();

        TextView GrandTotal = findViewById(R.id.total);
        GrandTotal.setText(getIntent().getStringExtra("total"));
    }

    private void initDetail(List<BantuanDetail> list) {
        RowData.removeAllViews();
        //List<BantuanDetail> list = new ArrayList<>();
        //list.add(new BantuanDetail("1","Pupuk","Kg","2","45.000","90.000"));
        //list.add(new BantuanDetail("2","Benih","Kg","10","19.000","100.000"));
        //list.add(new BantuanDetail("3","Kandang","Unit","1","11.000.000","11.000.000"));

        for(BantuanDetail row: list)
        {
            View view = LayoutInflater.from(this).inflate(R.layout.bantuan_row_detail,null,false);
            TextView Jenis = view.findViewById(R.id.jenis_barang);
            TextView Satuan = view.findViewById(R.id.satuan);
            TextView Volume = view.findViewById(R.id.volume);
            TextView Harga = view.findViewById(R.id.harga_satuan);
            TextView SubTotal = view.findViewById(R.id.sub_total);

            Jenis.setText(row.getJenis());
            Satuan.setText(row.getSatuan());
            Volume.setText(row.getVolume());
            Harga.setText(row.getHarga());
            SubTotal.setText(row.getSubtotal());

            RowData.addView(view);

        }
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return super.onSupportNavigateUp();
    }

    private void loadData() {


        final ProgressDialog progressDialog = new ProgressDialog();
        progressDialog.show(getSupportFragmentManager(),"");

        final Map<String,String> params = new HashMap<String, String>();
        params.put("id_bantuan",getIntent().getStringExtra("id_bantuan"));


        WebServiceCallback webServiceCallback = new WebServiceCallback() {
            @Override
            public void success(String response) {
                progressDialog.dismiss();
                //Log.d("_debug","response: "+response);
                try {
                    JSONObject jsonObject = new JSONObject(response);

                    Boolean error = jsonObject.getBoolean("error");
                    if(!error){
                        JSONArray data= jsonObject.getJSONArray("riwayat");
                        List<BantuanDetail> list = new ArrayList<>();
                        for (int i = 0; i < data.length(); i++) {
                            JSONObject row = data.getJSONObject(i);
                            list.add(new BantuanDetail(row.getString("id"),row.getString("jenis_barang"),row.getString("satuan"),row.getString("volume"),row.getString("harga"),row.getString("sub_total")));
                        }

                        initDetail(list);

                    }
                    else
                    {
                        String message = jsonObject.getString("message");
                        Toast.makeText(getApplicationContext(), message, Toast.LENGTH_SHORT).show();
                    }



                }
                catch (JSONException e)
                {
                    Toast.makeText(getApplicationContext(), e.getMessage(), Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void error(VolleyError error) {
                progressDialog.dismiss();
                Log.d("_debug","Error:"+error.toString());

            }

            @Override
            public void tryAgain() {
                progressDialog.dismiss();

            }

            @Override
            public void onCancel() {
                progressDialog.dismiss();
            }
        };

        WebService webService = new WebService(this, webServiceCallback, AppConfig.URL_BANTUAN_DETAIL, Request.Method.POST,params);
        webService.sendRequest();

    }
}
