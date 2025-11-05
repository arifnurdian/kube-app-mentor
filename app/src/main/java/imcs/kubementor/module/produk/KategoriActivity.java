package imcs.kubementor.module.produk;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.widget.EditText;
import android.widget.ListView;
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
import imcs.kubementor.app.model.ProdukKategori;
import imcs.kubementor.helper.ProgressDialog;
import imcs.kubementor.module.produk.adapter.KategoriProdukAdapter;
import imcs.kubementor.service.WebService;
import imcs.kubementor.service.WebServiceCallback;

public class KategoriActivity extends AppCompatActivity  implements KategoriProdukAdapter.KategoriProdukAdapterCallback {


    KategoriProdukAdapter adapter;
    List<ProdukKategori> list;
    ListView listView;
    EditText tSearch;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.produk_kategori_activity);
        listView = findViewById(R.id.lvKategori);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setTitle("Pilih Kategori");

        tSearch = findViewById(R.id.search);

        tSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                adapter.search(charSequence.toString());
            }

            @Override
            public void afterTextChanged(Editable editable) {

            }
        });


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

        WebService webService = new WebService(this, webServiceCallback, AppConfig.URL_PRODUK_KATEGORI, Request.Method.POST,params);
        webService.sendRequest();

    }

    private void initData(JSONArray data) {

        try {
            ArrayList<ProdukKategori> list = new ArrayList<>();
            for (int i = 0; i < data.length(); i++) {
                JSONObject row = data.getJSONObject(i);

                ProdukKategori kategori= new ProdukKategori(
                        row.getString("id_kategori_produk"),
                        row.getString("nama_kategori_produk")
                );
                list.add(kategori);
            }


            adapter = new KategoriProdukAdapter(this,list);
            listView.setAdapter(adapter);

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
    public void onSelectedKategori(ProdukKategori kategori) {
        Intent data = new Intent();
        data.putExtra("id_kategori",kategori.getId());
        data.putExtra("nama_kategori",kategori.getKategori());
        setResult(RESULT_OK,data);
        finish();
    }
}
