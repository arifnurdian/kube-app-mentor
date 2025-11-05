package imcs.kubementor.module.laporan;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.error.VolleyError;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import imcs.kubementor.R;
import imcs.kubementor.app.config.AppConfig;
import imcs.kubementor.app.model.Laporan;
import imcs.kubementor.helper.ProgressDialog;
import imcs.kubementor.module.laporan.adapter.LaporanAdapter;
import imcs.kubementor.service.WebService;
import imcs.kubementor.service.WebServiceCallback;

public class LaporanActivity extends AppCompatActivity implements LaporanAdapter.LaporanAdapterCallback {

    RecyclerView rvLaporan;
    LaporanAdapter laporanAdapter;

    LinearLayout Nodata;


    final  int REQ_ADD = 1;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.laporan_activity);

        Nodata = findViewById(R.id.no_data);
        Nodata.setVisibility(View.GONE);




        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        rvLaporan = findViewById(R.id.rvLaporan);

        loadData();
    }

    private void loadData() {

        final ProgressDialog progressDialog = new ProgressDialog();
        progressDialog.show(getSupportFragmentManager(),"");

        final Map<String,String> params = new HashMap<String, String>();


        WebServiceCallback webServiceCallback = new WebServiceCallback() {
            @Override
            public void success(String response) {
                progressDialog.dismiss();
                //Log.d("_debug","response: "+response);
                try {
                    JSONObject jsonObject = new JSONObject(response);

                    Boolean error = jsonObject.getBoolean("error");
                    if(!error){
                        JSONArray data= jsonObject.getJSONArray("data");
                        initData(data);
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

        WebService webService = new WebService(this, webServiceCallback, AppConfig.URL_LAPORAN_LIST, Request.Method.POST,params);
        webService.sendRequest();

    }

    private void initData(JSONArray data) {

        try {
            ArrayList<Laporan> list = new ArrayList<>();
            for (int i = 0; i < data.length(); i++) {
                JSONObject row = data.getJSONObject(i);

                ArrayList<String> lampiran = new ArrayList<>();
                JSONArray dt_lampiran = row.getJSONArray("lampiran");

                for(int y = 0; y < dt_lampiran.length(); y++)
                {
                    JSONObject lamp = dt_lampiran.getJSONObject(y);
                    lampiran.add(lamp.getString("link_file"));
                }


                Laporan laporan = new Laporan(
                        row.getString("id_laporan"),
                        row.getString("tanggal_laporan"),
                        row.getString("judul_laporan"),
                        row.getString("status_verifikasi"),
                        row.getString("isi_laporan"),
                        lampiran
                );
                laporan.setKelompok(row.getString("nama_kelompok"));
                list.add(laporan);
            }



            laporanAdapter = new LaporanAdapter(this,list);
            RecyclerView.LayoutManager layoutManager = new GridLayoutManager(this,1);
            rvLaporan.setLayoutManager(layoutManager);
            rvLaporan.setAdapter(laporanAdapter);

            if(laporanAdapter.getItemCount()==0){
                Nodata.setVisibility(View.VISIBLE);

            }
            else
            {
                Nodata.setVisibility(View.GONE);

            }
        }
        catch (JSONException e)
        {

        }






    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return super.onSupportNavigateUp();
    }

    @Override
    public void onLaporanItemClick(Laporan laporan) {
        Intent detail = new Intent(LaporanActivity.this, LaporanDetailActivity.class);
        detail.putExtra("judul",laporan.getJudul());
        detail.putExtra("tanggal",laporan.getTanggal());
        detail.putExtra("status",laporan.getStatus());
        detail.putExtra("isi",laporan.getIsi());
        detail.putStringArrayListExtra("lampiran",laporan.getLampiran());

        startActivity(detail);

    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if(resultCode==RESULT_OK && requestCode==REQ_ADD)
        {
            loadData();
        }
    }



}
