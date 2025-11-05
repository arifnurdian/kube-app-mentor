package imcs.kubementor.module.monitoring;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.ListView;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.error.VolleyError;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import imcs.kubementor.R;
import imcs.kubementor.app.config.AppConfig;
import imcs.kubementor.app.model.KelompokKategori;
import imcs.kubementor.app.model.ProdukKategori;
import imcs.kubementor.helper.ProgressDialog;
import imcs.kubementor.module.monitoring.adapter.KategoriAdapter;
import imcs.kubementor.module.produk.adapter.KategoriProdukAdapter;
import imcs.kubementor.service.WebService;
import imcs.kubementor.service.WebServiceCallback;

public class KategoriActivity extends AppCompatActivity implements KategoriAdapter.KategoriAdapterCallback {

    ListView lvKategori;

    KategoriAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.monitoring_kategori_activity);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setTitle("Pilih Kategori");
        lvKategori = findViewById(R.id.lvKategori);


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

        WebService webService = new WebService(this, webServiceCallback, AppConfig.URL_KELOMPOK_KATEGORI, Request.Method.POST,params);
        webService.sendRequest();

    }

    private void initData(JSONArray data) {

        try {
            ArrayList<KelompokKategori> list = new ArrayList<>();
            for (int i = 0; i < data.length(); i++) {
                JSONObject row = data.getJSONObject(i);

                KelompokKategori kategori= new KelompokKategori(
                        row.getString("id_jenis_usaha"),
                        row.getString("nama_jenis")
                );
                list.add(kategori);
            }


            adapter = new KategoriAdapter(this,list);
            lvKategori.setAdapter(adapter);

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
    public void onSelectKategori(KelompokKategori kategori) {
        Intent data = new Intent();
        data.putExtra("kategori",kategori.getId());
        setResult(RESULT_OK,data);
        finish();
    }
}
