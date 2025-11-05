package imcs.kubementor.module.transaction;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.widget.EditText;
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
import imcs.kubementor.app.model.Akun;
import imcs.kubementor.helper.ProgressDialog;
import imcs.kubementor.module.transaction.adapter.AkunAdapter;
import imcs.kubementor.service.WebService;
import imcs.kubementor.service.WebServiceCallback;

public class AkunActivity extends AppCompatActivity implements AkunAdapter.AkunAdapterCallback {

    RecyclerView rvAkun;
    AkunAdapter akunAdapter;

    EditText Search;

    String jenis;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.transaction_akun_activity);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setTitle("Pilih Akun");

        jenis = getIntent().getStringExtra("jenis");

        rvAkun = findViewById(R.id.rvAkun);
        Search = findViewById(R.id.search);

        Search.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                akunAdapter.search(charSequence.toString());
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
        params.put("jenis",jenis);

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

        WebService webService = new WebService(this, webServiceCallback, AppConfig.URL_TRANSAKSI_AKUN, Request.Method.POST,params);
        webService.sendRequest();

    }

    private void initData(JSONArray data) {

        try {
            ArrayList<Akun> list = new ArrayList<>();
            for (int i = 0; i < data.length(); i++) {
                JSONObject row = data.getJSONObject(i);

                Akun akun= new Akun(
                        row.getString("id_akun"),
                        row.getString("nama_akun"),
                        row.getString("deskripsi"),
                        row.getString("jenis")
                );
                list.add(akun);
            }


            akunAdapter= new AkunAdapter(this,list);
            RecyclerView.LayoutManager layoutManager = new GridLayoutManager(this,1);
            rvAkun.setLayoutManager(layoutManager);
            rvAkun.setAdapter(akunAdapter);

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
    public void onAkunItemClick(Akun akun) {
        Intent data = new Intent();
        data.putExtra("id_akun",akun.getId_akun());
        data.putExtra("nama_akun",akun.getNama_akun());
        setResult(RESULT_OK,data);
        finish();
    }
}
