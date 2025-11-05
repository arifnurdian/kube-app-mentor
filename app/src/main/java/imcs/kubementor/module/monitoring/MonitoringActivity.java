package imcs.kubementor.module.monitoring;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SearchView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.app.SearchManager;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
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
import imcs.kubementor.app.model.Kelompok;
import imcs.kubementor.helper.ProgressDialog;
import imcs.kubementor.module.kelompok.DetailKelompokActivity;
import imcs.kubementor.module.monitoring.adapter.MonitoringAdapter;
import imcs.kubementor.service.WebService;
import imcs.kubementor.service.WebServiceCallback;

public class MonitoringActivity extends AppCompatActivity implements MonitoringAdapter.MonitoringAdapterCallback {

    final int REQ_FILTER = 1002;

    SearchView searchView;


    MonitoringAdapter adapter;
    List<Kelompok> list;

    String kategori;



    RecyclerView rvKelompok;





    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.monitoring_activity);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setTitle("Monitoring");
        kategori = "";


        rvKelompok = findViewById(R.id.rvKelompok);
        rvKelompok.setLayoutManager(new GridLayoutManager(this,1));


        loadData();

    }

    private void loadData() {

        list = new ArrayList<>();


        final ProgressDialog progressDialog = new ProgressDialog();
        progressDialog.show(getSupportFragmentManager(),"");

        final Map<String,String> params = new HashMap<String, String>();
        params.put("id_jenis_usaha",kategori);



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
                            JSONObject row_kelompok= data.getJSONObject(i);
                            Kelompok kelompok = new Kelompok(
                                    row_kelompok.getString("id_kelompok"),
                                    row_kelompok.getString("nama_kelompok"),
                                    row_kelompok.getString("nama_kecamatan"),
                                    row_kelompok.getString("jumlah_anggota"),
                                    row_kelompok.getString("nf_saldo"),
                                    row_kelompok.getString("p_saldo"),
                                    row_kelompok.getString("nama_jenis_usaha"),
                                    row_kelompok.getString("foto_kelompok")
                            );
                            kelompok.setLatitude(row_kelompok.getString("latitude"));
                            kelompok.setLongitude(row_kelompok.getString("longitude"));
                            list.add(kelompok);
                        }


                        adapter = new MonitoringAdapter(MonitoringActivity.this, list);
                        rvKelompok.setAdapter(adapter);

                        if(adapter.getItemCount()>0)
                        {
                            findViewById(R.id.no_data).setVisibility(View.GONE);
                        }
                        else{
                            findViewById(R.id.no_data).setVisibility(View.VISIBLE);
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

        WebService webService = new WebService(this, webServiceCallback, AppConfig.URL_KELOMPOK_LIST, Request.Method.POST,params);
        webService.sendRequest();


    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return super.onSupportNavigateUp();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.monitoring_menu,menu);
        try {
            SearchManager searchManager = (SearchManager) getSystemService(Context.SEARCH_SERVICE);
            searchView = (SearchView) menu.findItem(R.id.action_search).getActionView();
            searchView.setSearchableInfo(searchManager.getSearchableInfo(getComponentName()));
            searchView.setMaxWidth(Integer.MAX_VALUE);
            searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
                @Override
                public boolean onQueryTextSubmit(String query) {
                    adapter.search(query);
                    if(adapter.getItemCount()>0)
                    {
                        findViewById(R.id.no_data).setVisibility(View.GONE);
                    }
                    else{
                        findViewById(R.id.no_data).setVisibility(View.VISIBLE);
                    }
                    return true;
                }

                @Override
                public boolean onQueryTextChange(String query) {
                    adapter.search(query);
                    if(adapter.getItemCount()>0)
                    {
                        findViewById(R.id.no_data).setVisibility(View.GONE);
                    }
                    else{
                        findViewById(R.id.no_data).setVisibility(View.VISIBLE);
                    }
                    return true;
                }
            });
        }
        catch (Exception e)
        {
            Toast.makeText(this, e.getMessage(), Toast.LENGTH_SHORT).show();
        }

        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        if(id==R.id.action_filter)
        {
            Intent filter = new Intent(this, KategoriActivity.class);
            startActivityForResult(filter, REQ_FILTER);
        }

        return super.onOptionsItemSelected(item);
    }


    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if(requestCode== REQ_FILTER && resultCode==RESULT_OK)
        {
            kategori = data.getStringExtra("kategori");
            loadData();
        }
    }

    @Override
    public void onKelompokClick(Kelompok kelompok) {
        Intent detail = new Intent(this, DetailKelompokActivity.class);
        detail.putExtra("latitude",kelompok.getLatitude());
        detail.putExtra("longitude",kelompok.getLongitude());
        detail.putExtra("id_kelompok",kelompok.getId());
        startActivity(detail);
    }
}
