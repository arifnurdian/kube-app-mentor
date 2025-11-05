package imcs.kubementor.module.bantuan;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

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
import imcs.kubementor.app.model.Bantuan;
import imcs.kubementor.helper.ProgressDialog;
import imcs.kubementor.module.bantuan.adapter.BantuanAdapter;
import imcs.kubementor.service.WebService;
import imcs.kubementor.service.WebServiceCallback;

public class BantuanActivity extends AppCompatActivity implements BantuanAdapter.BantuanAdapterCallback {

    List<Bantuan> list;
    BantuanAdapter adapter;
    RecyclerView rvBantuan;
    LinearLayout NoData, Data;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.bantuan_activity);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        rvBantuan = findViewById(R.id.rvBantuan);

        NoData = findViewById(R.id.no_data);
        Data = findViewById(R.id.data);

        loadData();
    }

    private void loadData() {
        list = new ArrayList<>();

        final ProgressDialog progressDialog = new ProgressDialog();
        progressDialog.show(getSupportFragmentManager(),"");

        final Map<String,String> params = new HashMap<String, String>();

        params.put("id_kelompok", getIntent().getStringExtra("id_kelompok"));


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
                        for (int i = 0; i < data.length(); i++) {
                            JSONObject row = data.getJSONObject(i);
                            list.add(new Bantuan(row.getString("id_bantuan"),row.getString("tanggal_bantuan"),row.getString("nama_bantuan"),"Rp. "+row.getString("total_bantuan")));
                        }

                        adapter = new BantuanAdapter(BantuanActivity.this,list);
                        rvBantuan.setLayoutManager(new GridLayoutManager(BantuanActivity.this,1));
                        rvBantuan.setAdapter(adapter);

                        if (adapter.getItemCount() > 0) {
                            NoData.setVisibility(View.GONE);
                            Data.setVisibility(View.VISIBLE);
                        } else {
                            NoData.setVisibility(View.VISIBLE);
                            Data.setVisibility(View.GONE);
                        }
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

        WebService webService = new WebService(this, webServiceCallback, AppConfig.URL_BANTUAN_LIST, Request.Method.POST,params);
        webService.sendRequest();

    }




    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return super.onSupportNavigateUp();
    }

    @Override
    public void onBantuanItemClick(Bantuan bantuan) {
        Intent detail = new Intent(BantuanActivity.this, DetailBantuanActivity.class);
        detail.putExtra("id_bantuan",bantuan.getId());
        detail.putExtra("tanggal",bantuan.getTanggal());
        detail.putExtra("nama",bantuan.getNama());
        detail.putExtra("total",bantuan.getTotal());
        startActivity(detail);
    }
}
