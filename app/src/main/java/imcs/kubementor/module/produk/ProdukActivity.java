package imcs.kubementor.module.produk;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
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
import java.util.Map;

import imcs.kubementor.R;
import imcs.kubementor.app.config.AppConfig;
import imcs.kubementor.app.model.Produk;
import imcs.kubementor.helper.ProgressDialog;
import imcs.kubementor.module.produk.adapter.ItemAdapter;
import imcs.kubementor.service.WebService;
import imcs.kubementor.service.WebServiceCallback;

public class ProdukActivity extends AppCompatActivity implements ItemAdapter.ItemAdapterCallback {

    RecyclerView rvProduk;
    ItemAdapter itemAdapter;
    LinearLayout NoData, Data;

    Button btnAdd1, btnAdd2;
    TextView Total;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.produk_activity);

        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        rvProduk = findViewById(R.id.rvProduk);
        NoData = findViewById(R.id.no_data);
        Data = findViewById(R.id.data);
        Data.setVisibility(View.GONE);

        btnAdd1 = findViewById(R.id.btnTambahProduk1);
        btnAdd2 = findViewById(R.id.btnTambahProduk2);

        Total = findViewById(R.id.total_produk);

        btnAdd1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(ProdukActivity.this,TambahProdukActivity.class);
                startActivity(intent);
            }
        });
        btnAdd2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(ProdukActivity.this,TambahProdukActivity.class);
                startActivity(intent);
            }
        });



    }

    @Override
    protected void onResume() {
        super.onResume();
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
                Log.d("_debug","response: "+response);
                try {
                    JSONObject jsonObject = new JSONObject(response);

                    Boolean error = jsonObject.getBoolean("error");
                    if(!error){

                        int total = jsonObject.getInt("total");
                        Total.setText(String.valueOf(total));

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

        WebService webService = new WebService(this, webServiceCallback, AppConfig.URL_PRODUK_LIST, Request.Method.POST,params);
        webService.sendRequest();

    }

    private void initData(JSONArray data) {

        try {
            ArrayList<Produk> list = new ArrayList<>();

            for (int i = 0; i < data.length(); i++) {
                JSONObject row = data.getJSONObject(i);

                ArrayList<String> foto_produk = new ArrayList<>();
                ArrayList<String> file_foto= new ArrayList<>();
                JSONArray dt_foto = row.getJSONArray("foto_produk");

                for(int y = 0; y < dt_foto.length(); y++)
                {
                    JSONObject lamp = dt_foto.getJSONObject(y);
                    foto_produk.add(lamp.getString("foto_produk"));
                    file_foto.add(lamp.getString("file"));
                }


                Produk produk= new Produk(
                        row.getString("id_produk"),
                        row.getString("nama_produk"),
                        row.getString("link_foto"),
                        row.getString("nama_kategori_produk"),
                        row.getString("harga_produk"),
                        row.getString("deskripsi"),
                        row.getString("stock"),
                        row.getString("link_whatsapp"),
                        row.getString("link_bukalapak"),
                        row.getString("link_shopee"),
                        row.getString("link_tokopedia"),
                        foto_produk
                );
                produk.setUrl(row.getString("url"));
                produk.setFile_foto(file_foto);
                list.add(produk);
            }



            itemAdapter = new ItemAdapter(this,list);

            if(itemAdapter.getItemCount()>0){
                NoData.setVisibility(View.GONE);
                Data.setVisibility(View.VISIBLE);
            }
            else{
                NoData.setVisibility(View.VISIBLE);
                Data.setVisibility(View.GONE);
            }


            rvProduk.setLayoutManager(new GridLayoutManager(this,2));
            rvProduk.setAdapter(itemAdapter);
        }
        catch (JSONException e)
        {
            Log.d("_debug",e.getMessage());
        }






    }



    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return super.onSupportNavigateUp();
    }

    @Override
    public void onProdukItemClick(Produk produk) {
        Intent intent = new Intent(ProdukActivity.this,ProdukDetailActivity.class);
        intent.putExtra("id_produk",produk.getId_produk());
        intent.putExtra("nama_produk",produk.getNama_produk());
        intent.putExtra("deskripsi",produk.getDeskripsi());
        intent.putExtra("harga",produk.getHarga());
        intent.putExtra("stock",produk.getStock());
        intent.putExtra("kategori",produk.getKategori());
        intent.putExtra("whatsapp",produk.getWhatsapp());
        intent.putExtra("shopee",produk.getShopee());
        intent.putExtra("bukalapak",produk.getBukalapak());
        intent.putExtra("tokopedia",produk.getTokopedia());
        intent.putExtra("url",produk.getUrl());
        intent.putStringArrayListExtra("foto_produk",produk.getFoto_produk());
        intent.putStringArrayListExtra("file_foto",produk.getFile_foto());
        startActivity(intent);
    }
}
