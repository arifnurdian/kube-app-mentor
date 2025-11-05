package imcs.kubementor.module.produk;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.error.VolleyError;
import com.smarteist.autoimageslider.IndicatorAnimations;
import com.smarteist.autoimageslider.SliderAnimations;
import com.smarteist.autoimageslider.SliderView;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import imcs.kubementor.R;
import imcs.kubementor.app.config.AppConfig;
import imcs.kubementor.app.model.ProductPicture;
import imcs.kubementor.helper.ProgressDialog;
import imcs.kubementor.module.produk.adapter.ProductPictureAdapter;
import imcs.kubementor.service.WebService;
import imcs.kubementor.service.WebServiceCallback;

public class ProdukDetailActivity extends AppCompatActivity {

    ProductPictureAdapter pictureAdapter;
    SliderView sliderView;

    TextView NamaProduk, Kategori, Deskripsi, Harga, Stock, Whatsapp, Tokopedia, Bukalapak, Shopee;


    final int REQ_EDIT = 102;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.produk_detail_activity);

        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        sliderView = (SliderView)findViewById(R.id.imageSlider);
        NamaProduk = findViewById(R.id.nama_produk);
        Kategori = findViewById(R.id.kategori_produk);
        Deskripsi = findViewById(R.id.deskripsi);
        Harga = findViewById(R.id.harga_produk);
        Stock = findViewById(R.id.stock);
        Whatsapp = findViewById(R.id.link_whatsapp);
        Tokopedia = findViewById(R.id.link_tokopedia);
        Bukalapak = findViewById(R.id.link_bukalapak);
        Shopee = findViewById(R.id.link_shopee);



        loadData();

        Whatsapp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String wa = getIntent().getStringExtra("whatsapp");
                String link = "https://wa.me/"+wa;
                openLink(link);
            }
        });

        Tokopedia.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String link = getIntent().getStringExtra("tokopedia");
                if(!link.equals("")){
                    openLink(link);
                }
            }
        });

        Bukalapak.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String link = getIntent().getStringExtra("bukalapak");
                if(!link.equals("")){
                    openLink(link);
                }
            }
        });

        Shopee.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String link = getIntent().getStringExtra("shopee");
                if(!link.equals("")){
                    openLink(link);
                }
            }
        });




    }
    private void delete() {

        final ProgressDialog progressDialog = new ProgressDialog();
        progressDialog.show(getSupportFragmentManager(),"");

        final Map<String,String> params = new HashMap<String, String>();
        params.put("id_produk",getIntent().getStringExtra("id_produk"));




        WebServiceCallback webServiceCallback = new WebServiceCallback() {
            @Override
            public void success(String response) {
                progressDialog.dismiss();
                //Log.d("_debug","response: "+response);
                try {
                    JSONObject jsonObject = new JSONObject(response);


                    Boolean error = jsonObject.getBoolean("error");
                    String message = jsonObject.getString("message");
                    Toast.makeText(ProdukDetailActivity.this, message, Toast.LENGTH_SHORT).show();
                    if(!error){
                        setResult(RESULT_OK);
                        finish();
                    }

                }
                catch (JSONException e)
                {
                    Toast.makeText(ProdukDetailActivity.this, e.getMessage(), Toast.LENGTH_SHORT).show();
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


        WebService webService = new WebService(this, webServiceCallback, AppConfig.URL_PRODUK_DELETE, Request.Method.POST,params);
        webService.sendRequest();
    }

    private void openLink(String link) {
        Intent browser = new Intent(Intent.ACTION_VIEW);
        browser.setData(Uri.parse(link));
        startActivity(browser);
    }

    private void loadData() {

        NamaProduk.setText(getIntent().getStringExtra("nama_produk"));
        Kategori.setText(getIntent().getStringExtra("kategori"));
        Deskripsi.setText(getIntent().getStringExtra("deskripsi"));
        Harga.setText(getIntent().getStringExtra("harga"));
        Stock.setText(getIntent().getStringExtra("stock"));
        Whatsapp.setText(getIntent().getStringExtra("whatsapp"));
        Tokopedia.setText(getIntent().getStringExtra("tokopedia"));
        Bukalapak.setText(getIntent().getStringExtra("bukalapak"));
        Shopee.setText(getIntent().getStringExtra("shopee"));

        loadPicture();
    }

    private  void loadPicture()
    {
        ArrayList<String> foto_produk = getIntent().getStringArrayListExtra("foto_produk");

        List<ProductPicture> list = new ArrayList<>();

        for(int i=0; i < foto_produk.size(); i ++)
        {
            ProductPicture picture = new ProductPicture(foto_produk.get(i));
            list.add(picture);
        }




        pictureAdapter = new ProductPictureAdapter(this,list);
        sliderView.setSliderAdapter(pictureAdapter);

        sliderView.setIndicatorAnimation(IndicatorAnimations.SLIDE); //set indicator animation by using SliderLayout.IndicatorAnimations. :WORM or THIN_WORM or COLOR or DROP or FILL or NONE or SCALE or SCALE_DOWN or SLIDE and SWAP!!
        sliderView.setSliderTransformAnimation(SliderAnimations.SIMPLETRANSFORMATION);
        sliderView.setAutoCycleDirection(SliderView.AUTO_CYCLE_DIRECTION_BACK_AND_FORTH);
        sliderView.setAutoCycle(true);

        sliderView.startAutoCycle();
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return super.onSupportNavigateUp();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.produk_detail_menu,menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        if(id==R.id.action_menu_share)
        {
            String url = getIntent().getStringExtra("url");
            String msg = getIntent().getStringExtra("nama_produk") + " \n \n"+ url;
            Intent intent = new Intent();
            intent.setAction(Intent.ACTION_SEND);
            intent.putExtra(Intent.EXTRA_TEXT,msg);
            intent.setType("text/plain");

            Intent share = Intent.createChooser(intent,null);
            startActivity(share);

        }
        return super.onOptionsItemSelected(item);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if(resultCode==RESULT_OK && requestCode == REQ_EDIT)
        {
            finish();
        }
    }
}
