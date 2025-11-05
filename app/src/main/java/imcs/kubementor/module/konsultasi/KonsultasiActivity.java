package imcs.kubementor.module.konsultasi;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SearchView;

import android.app.SearchManager;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ListView;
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
import imcs.kubementor.app.model.Konsultasi;
import imcs.kubementor.app.model.Notification;
import imcs.kubementor.helper.ProgressDialog;
import imcs.kubementor.module.konsultasi.adapter.KonsultasiAdapter;
import imcs.kubementor.module.post.PostActivity;
import imcs.kubementor.service.WebService;
import imcs.kubementor.service.WebServiceCallback;

public class KonsultasiActivity extends AppCompatActivity implements KonsultasiAdapter.KonsultasiAdapterCallback {

    ListView lvKonsultasi;
    KonsultasiAdapter adapter;
    List<Konsultasi> list;
    SearchView searchView;

    LinearLayout NoData;

    final int REQ_SORT = 100;
    String sort;

    TextView Pesan;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.konsultasi_activity);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        lvKonsultasi = findViewById(R.id.lvKonsultasi);
        NoData = findViewById(R.id.no_data);




        sort = "DESC";
        Pesan = findViewById(R.id.pesan);

        //loadData();

    }

    @Override
    protected void onResume() {
        super.onResume();
        loadData();
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return super.onSupportNavigateUp();
    }

    private void loadData() {

        list = new ArrayList<>();


        final ProgressDialog progressDialog = new ProgressDialog();
        progressDialog.show(getSupportFragmentManager(),"");

        final Map<String,String> params = new HashMap<String, String>();
        params.put("sort",sort);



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
                            Konsultasi konsultasi = new Konsultasi(
                                    row.getString("id_konsultasi"),
                                    row.getString("foto"),
                                    row.getString("nama_kelompok"),
                                    row.getString("tanggal"),
                                    row.getString("user_id_ketua"),
                                    row.getInt("unread")

                            );
                            list.add(konsultasi);
                        }


                        adapter = new KonsultasiAdapter(KonsultasiActivity.this, list);
                        lvKonsultasi.setAdapter(adapter);

                        if (adapter.getCount() > 0) {
                            NoData.setVisibility(View.GONE);
                        } else {
                            Pesan.setText("Belum ada konsultasi");
                            NoData.setVisibility(View.VISIBLE);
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

        WebService webService = new WebService(this, webServiceCallback, AppConfig.URL_KONSULTASI_LIST, Request.Method.POST,params);
        webService.sendRequest();


    }

    @Override
    public void onItemClick(Konsultasi konsultasi) {
        Intent intent = new Intent(KonsultasiActivity.this, KonsultasiDetailActivity.class);
        intent.putExtra("id_konsultasi",konsultasi.getId());
        intent.putExtra("penerima",konsultasi.getPenerima());
        startActivity(intent);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.post_menu,menu);
        try {
            SearchManager searchManager = (SearchManager) getSystemService(Context.SEARCH_SERVICE);
            searchView = (SearchView) menu.findItem(R.id.action_search).getActionView();
            searchView.setSearchableInfo(searchManager.getSearchableInfo(getComponentName()));
            searchView.setMaxWidth(Integer.MAX_VALUE);
            searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
                @Override
                public boolean onQueryTextSubmit(String query) {
                    adapter.search(query);
                    if (adapter.getCount() > 0) {
                        NoData.setVisibility(View.GONE);
                    } else {
                        Pesan.setText("Konsultasi tidak ditemukan");
                        NoData.setVisibility(View.VISIBLE);
                    }
                    return true;
                }

                @Override
                public boolean onQueryTextChange(String query) {
                    adapter.search(query);
                    if (adapter.getCount() > 0) {
                        NoData.setVisibility(View.GONE);
                    } else {
                        Pesan.setText("Konsultasi tidak ditemukan");
                        NoData.setVisibility(View.VISIBLE);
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
        if(id==R.id.action_sort)
        {
            Intent sort = new Intent(KonsultasiActivity.this, SortActivity.class);
            startActivityForResult(sort,REQ_SORT);
        }

        return super.onOptionsItemSelected(item);
    }


    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if(requestCode==REQ_SORT && resultCode==RESULT_OK)
        {
            sort = data.getStringExtra("sort");
            loadData();
        }
    }
}
