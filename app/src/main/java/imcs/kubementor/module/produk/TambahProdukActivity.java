package imcs.kubementor.module.produk;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.Manifest;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.provider.MediaStore;
import android.util.Base64;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.error.VolleyError;
import com.bumptech.glide.Glide;

import org.json.JSONException;
import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileDescriptor;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import imcs.kubementor.R;
import imcs.kubementor.app.config.AppConfig;
import imcs.kubementor.helper.ProgressDialog;
import imcs.kubementor.service.WebService;
import imcs.kubementor.service.WebServiceCallback;

public class TambahProdukActivity extends AppCompatActivity {

    EditText Kategori, NamaProduk, Deskripsi, Harga, Stock, NoWA, Tokopedia, Shopee, Bukalapak;
    Button btnSave;
    LinearLayout Foto1, LabelFoto1, Foto2, LabelFoto2,Foto3, LabelFoto3;
    ImageView FotoProduk1, FotoProduk2, FotoProduk3;

    final  int REQ_KATEGORI = 100;
    public int permision_req = 9;

    public int camera_req1 = 101, camera_req2 = 102, camera_req3 = 103;
    public int gallery_req1 = 201, gallery_req2 = 202, gallery_req3 = 203;

    String kategori_produk;

    String foto1, foto2, foto3;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.produk_tambah_activity);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        if(Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            String[] permissions = {Manifest.permission.WRITE_EXTERNAL_STORAGE,Manifest.permission.READ_EXTERNAL_STORAGE, Manifest.permission.CAMERA};

            requestPermissions(permissions, permision_req);
        }

        foto1 = "";
        foto2 = "";
        foto3 = "";

        NamaProduk = findViewById(R.id.nama_produk);
        Deskripsi = findViewById(R.id.deskripsi);
        Harga = findViewById(R.id.harga_produk);
        Stock = findViewById(R.id.stock);
        NoWA = findViewById(R.id.no_whatsapp);
        Tokopedia = findViewById(R.id.link_tokopedia);
        Shopee = findViewById(R.id.link_shopee);
        Bukalapak = findViewById(R.id.link_bukalapak);
        btnSave = findViewById(R.id.btnSave);
        Foto1 = findViewById(R.id.foto1);
        Foto2 = findViewById(R.id.foto2);
        Foto3 = findViewById(R.id.foto3);
        LabelFoto1 = findViewById(R.id.label_foto1);
        LabelFoto2 = findViewById(R.id.label_foto2);
        LabelFoto3 = findViewById(R.id.label_foto3);
        FotoProduk1 = findViewById(R.id.foto_produk1);
        FotoProduk2 = findViewById(R.id.foto_produk2);
        FotoProduk3 = findViewById(R.id.foto_produk3);

        Kategori = findViewById(R.id.kategori_produk);
        Kategori.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(TambahProdukActivity.this,KategoriActivity.class);
                startActivityForResult(intent,REQ_KATEGORI);
            }
        });


        Foto1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                selectImage(1);
            }
        });
        Foto2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                selectImage(2);
            }
        });
        Foto3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                selectImage(3);
            }
        });

        btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(valid()){
                    save();
                }
            }
        });
    }

    private boolean valid() {
        if(NamaProduk.getText().toString().equals("")
                || Deskripsi.getText().toString().equals("")
                || Harga.getText().toString().equals("")
                || Stock.getText().toString().equals("")
                || kategori_produk.equals(""))
        {
            AlertDialog alertDialog = new AlertDialog.Builder(TambahProdukActivity.this)
                    .setTitle("Opps")
                    .setMessage("Data belum lengkap.")
                    .setPositiveButton("OK", new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialog, int which) {
                            dialog.dismiss();
                        }
                    })
                    .create();
            alertDialog.show();
            return false;
        }
        else{
            return true;
        }
    }

    private void save() {

        final ProgressDialog progressDialog = new ProgressDialog();
        progressDialog.show(getSupportFragmentManager(),"");

        final Map<String,String> params = new HashMap<String, String>();
        params.put("nama_produk",NamaProduk.getText().toString());
        params.put("deskripsi",Deskripsi.getText().toString());
        params.put("harga",Harga.getText().toString());
        params.put("stock",Stock.getText().toString());
        params.put("whatsapp",NoWA.getText().toString());
        params.put("tokopedia",Tokopedia.getText().toString());
        params.put("bukalapak",Bukalapak.getText().toString());
        params.put("shopee",Shopee.getText().toString());
        params.put("id_kategori_produk",kategori_produk);
        params.put("foto1",foto1);
        params.put("foto2",foto2);
        params.put("foto3",foto3);

        Log.d("_debug",foto1);
        Log.d("_debug",foto2);
        Log.d("_debug",foto3);


        WebServiceCallback webServiceCallback = new WebServiceCallback() {
            @Override
            public void success(String response) {
                progressDialog.dismiss();
                //Log.d("_debug","response: "+response);
                try {
                    JSONObject jsonObject = new JSONObject(response);


                    Boolean error = jsonObject.getBoolean("error");
                    String message = jsonObject.getString("message");
                    Toast.makeText(TambahProdukActivity.this, message, Toast.LENGTH_SHORT).show();
                    if(!error){
                        setResult(RESULT_OK);
                        finish();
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


        WebService webService = new WebService(this, webServiceCallback, AppConfig.URL_PRODUK_ADD, Request.Method.POST,params);
        webService.sendRequest();
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return super.onSupportNavigateUp();
    }


    private void selectImage(final int req) {
        final CharSequence[] options = { "Ambil Foto", "Pilih dari gallery","Batal" };
        AlertDialog.Builder Popup = new AlertDialog.Builder(this);
        Popup.setTitle("Lampirkan Foto");



        Popup.setItems(options, new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialogInterface, int i) {


                int camera_req = 0, gallery_req=0;
                if(req==1){
                    camera_req = camera_req1;
                    gallery_req = gallery_req1;
                }
                else if(req==2){
                    camera_req = camera_req2;
                    gallery_req = gallery_req2;
                }
                else if(req==3){
                    camera_req = camera_req3;
                    gallery_req = gallery_req3;
                }

                if(options[i].equals("Ambil Foto"))
                {
                    Intent intent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
                    if(intent.resolveActivity(getPackageManager())!=null) {
                        try {
                            File f = new File(Environment.DIRECTORY_PICTURES, "temp.jpg");
                            intent.putExtra(MediaStore.EXTRA_OUTPUT, f);
                            startActivityForResult(intent, camera_req);
                        }
                        catch(Exception e)
                        {
                            Log.d("_debug","#########"+e.getMessage());
                        }
                    }
                }
                else if (options[i].equals("Pilih dari gallery")){
                    Intent intent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
                    startActivityForResult(intent, gallery_req);
                }
                else{
                    dialogInterface.dismiss();
                }
            }
        });

        Popup.show();
    }


    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if(resultCode == RESULT_OK)
        {
            if(requestCode==REQ_KATEGORI)
            {
                kategori_produk = data.getStringExtra("id_kategori");
                Kategori.setText(data.getStringExtra("nama_kategori"));
            }
            if(requestCode == camera_req1 || requestCode == camera_req2 || requestCode == camera_req3 )
            {
                Bundle extra = data.getExtras();
                Bitmap image = (Bitmap)extra.get("data");
                if(requestCode == camera_req1){
                    foto1 = convertBitmapToString(image);
                    Glide.with(this).load(image).centerCrop().into(FotoProduk1);
                    FotoProduk1.setVisibility(View.VISIBLE);
                    LabelFoto1.setVisibility(View.GONE);
                }
                if(requestCode == camera_req2){
                    foto2 = convertBitmapToString(image);
                    Glide.with(this).load(image).centerCrop().into(FotoProduk2);
                    FotoProduk2.setVisibility(View.VISIBLE);
                    LabelFoto2.setVisibility(View.GONE);
                }
                if(requestCode == camera_req3){
                    foto3 = convertBitmapToString(image);
                    Glide.with(this).load(image).centerCrop().into(FotoProduk3);
                    FotoProduk3.setVisibility(View.VISIBLE);
                    LabelFoto3.setVisibility(View.GONE);
                }
            }

            if(requestCode == gallery_req1 || requestCode == gallery_req2 || requestCode == gallery_req3)
            {
                Uri selectedImage = data.getData();
                try{
                    ParcelFileDescriptor parcelFileDescriptor = getContentResolver().openFileDescriptor(selectedImage,"r");
                    FileDescriptor fileDescriptor = parcelFileDescriptor.getFileDescriptor();
                    Bitmap image = BitmapFactory.decodeFileDescriptor(fileDescriptor);
                    image = getResizedBitmap(image,400);

                    if(requestCode == gallery_req1) {
                        //FotoLampiran1.setImageBitmap(image);
                        Glide.with(this).load(image).centerCrop().into(FotoProduk1);
                        FotoProduk1.setVisibility(View.VISIBLE);
                        LabelFoto1.setVisibility(View.GONE);
                        foto1 = convertBitmapToString(image);
                    }

                    if(requestCode == gallery_req2) {
                        Glide.with(this).load(image).centerCrop().into(FotoProduk2);
                        FotoProduk2.setVisibility(View.VISIBLE);
                        LabelFoto2.setVisibility(View.GONE);
                        foto2 = convertBitmapToString(image);
                    }

                    if(requestCode == gallery_req3) {
                        Glide.with(this).load(image).centerCrop().into(FotoProduk3);
                        FotoProduk3.setVisibility(View.VISIBLE);
                        LabelFoto3.setVisibility(View.GONE);
                        foto3 = convertBitmapToString(image);
                    }

                }
                catch (IOException e)
                {

                }
            }
        }


    }

    private String convertBitmapToString(Bitmap image) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        image.compress(Bitmap.CompressFormat.PNG, 60, byteArrayOutputStream);
        byte[] b = byteArrayOutputStream.toByteArray();
        String foto = Base64.encodeToString(b,Base64.DEFAULT);
        return foto;
    }




    public Bitmap getResizedBitmap(Bitmap image, int maxSize) {
        int width = image.getWidth();
        int height = image.getHeight();

        float bitmapRatio = (float)width / (float) height;
        if (bitmapRatio > 1) {
            width = maxSize;
            height = (int) (width / bitmapRatio);
        } else {
            height = maxSize;
            width = (int) (height * bitmapRatio);
        }
        return Bitmap.createScaledBitmap(image, width, height, true);
    }
}
