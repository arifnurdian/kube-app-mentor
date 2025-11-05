package imcs.kubementor.module.konsultasi;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.Manifest;
import android.content.Context;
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
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.error.VolleyError;
import com.bumptech.glide.Glide;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileDescriptor;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import imcs.kubementor.R;
import imcs.kubementor.app.config.AppConfig;
import imcs.kubementor.app.model.Chat;
import imcs.kubementor.helper.ProgressDialog;
import imcs.kubementor.module.konsultasi.adapter.ChatAdapter;
import imcs.kubementor.service.WebService;
import imcs.kubementor.service.WebServiceCallback;

public class KonsultasiDetailActivity extends AppCompatActivity {

    List<Chat> list;
    ChatAdapter adapter;
    RecyclerView rvKonsultasi;
    LinearLayout NoData, Data;
    EditText textPesan;
    ImageView btnSend, btnLampiran;
    Button btnKonsultasi;
    final int camera_req = 1;
    final int permision_req = 2;
    String id_konsultasi, penerima ;


    final int gallery_req = 400;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.konsultasi_detail_activity);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        id_konsultasi = getIntent().getStringExtra("id_konsultasi");
        penerima = getIntent().getStringExtra("penerima");

        if(Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            String[] permissions = {Manifest.permission.WRITE_EXTERNAL_STORAGE,Manifest.permission.READ_EXTERNAL_STORAGE, Manifest.permission.CAMERA};

            requestPermissions(permissions, permision_req);
        }

        rvKonsultasi = findViewById(R.id.rvKonsultasi);
        rvKonsultasi.setHasFixedSize(true);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getApplicationContext());
        linearLayoutManager.setStackFromEnd(true);
        //rvKonsultasi.setLayoutManager(new GridLayoutManager(this,1));
        rvKonsultasi.setLayoutManager(linearLayoutManager);

        NoData = findViewById(R.id.no_data);
        Data = findViewById(R.id.data);

        loadData();

        textPesan = findViewById(R.id.txt_pesan);
        btnSend = findViewById(R.id.btnSend);
        btnLampiran = findViewById(R.id.btnLampiran);


        btnSend.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                sendMessage("");
            }
        });

        btnLampiran.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                selectImage();
            }
        });

        btnKonsultasi = findViewById(R.id.btnKonsultasi);
        btnKonsultasi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Data.setVisibility(View.VISIBLE);
                NoData.setVisibility(View.GONE);
                textPesan.requestFocus();
                InputMethodManager inputMethodManager = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
                inputMethodManager.showSoftInput(textPesan, InputMethodManager.SHOW_IMPLICIT);
            }
        });


    }



    private void loadData() {

        final ProgressDialog progressDialog = new ProgressDialog();
        progressDialog.show(getSupportFragmentManager(),"");

        final Map<String,String> params = new HashMap<String, String>();
        params.put("id_konsultasi",id_konsultasi);


        WebServiceCallback webServiceCallback = new WebServiceCallback() {
            @Override
            public void success(String response) {
                progressDialog.dismiss();
                //Log.d("_debug","response: "+response);
                try {
                    JSONObject jsonObject = new JSONObject(response);

                    Boolean error = jsonObject.getBoolean("error");
                    if(!error){
                        JSONArray dt_konsultasi= jsonObject.getJSONArray("data");
                        displayMessage(dt_konsultasi);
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

        WebService webService = new WebService(this, webServiceCallback, AppConfig.URL_KONSULTASI_DETAIL, Request.Method.POST,params);
        webService.sendRequest();

    }

    private void displayMessage(JSONArray data) {
        try {
            list = new ArrayList<>();
            for (int i = 0; i < data.length(); i++) {
                JSONObject row = data.getJSONObject(i);
                Chat chat1 = new Chat(
                        row.getString("pengirim"),
                        row.getString("foto_pengirim"),
                        row.getString("penerima"),
                        row.getString("pesan"),
                        row.getString("jenis_pesan"),
                        row.getString("tanggal_pesan"),
                        row.getString("jam_pesan")
                );
                if (row.getString("jenis_pesan").equals("image")) {
                    chat1.setMessage(row.getString("pesan_gambar"));
                }
                list.add(chat1);
            }

            adapter = new ChatAdapter(getApplicationContext(), list);
            rvKonsultasi.setAdapter(adapter);

            if (adapter.getItemCount() > 0) {
                NoData.setVisibility(View.GONE);
                Data.setVisibility(View.VISIBLE);
            } else {
                NoData.setVisibility(View.VISIBLE);
                Data.setVisibility(View.GONE);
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


    private void sendMessage(String foto) {

        final ProgressDialog progressDialog = new ProgressDialog();
        //progressDialog.show(getSupportFragmentManager(),"");

        final Map<String,String> params = new HashMap<String, String>();

        params.put("penerima",penerima);
        params.put("id_konsultasi",id_konsultasi);


        if(!foto.equals("")){
            params.put("pesan",foto);
            params.put("jenis_pesan","image");
        }
        else {
            String msg = textPesan.getText().toString();
            textPesan.setText("");
            params.put("pesan",msg);
            params.put("jenis_pesan","text");
        }


        WebServiceCallback webServiceCallback = new WebServiceCallback() {
            @Override
            public void success(String response) {
                //progressDialog.dismiss();
                Log.d("_debug","response: "+response);
                try {
                    JSONObject jsonObject = new JSONObject(response);

                    Boolean error = jsonObject.getBoolean("error");
                    if(!error){
                        JSONArray dt_konsultasi= jsonObject.getJSONArray("data");
                        displayMessage(dt_konsultasi);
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
                //progressDialog.dismiss();
                Log.d("_debug","Error:"+error.toString());

            }

            @Override
            public void tryAgain() {
                //progressDialog.dismiss();

            }

            @Override
            public void onCancel() {
                //progressDialog.dismiss();
            }
        };

        WebService webService = new WebService(this, webServiceCallback, AppConfig.URL_KONSULTASI_KIRIM, Request.Method.POST,params);
        webService.sendRequest();

    }

    private String convertBitmapToString(Bitmap image) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        image.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
        byte[] b = byteArrayOutputStream.toByteArray();
        String foto = Base64.encodeToString(b,Base64.DEFAULT);
        return  foto;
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

    private void selectImage() {
        final CharSequence[] options = { "Ambil Foto", "Pilih dari gallery","Batal" };
        AlertDialog.Builder Popup = new AlertDialog.Builder(this);
        Popup.setTitle("Lampirkan Foto");


        Popup.setItems(options, new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialogInterface, int i) {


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
        if (resultCode==RESULT_OK) {


            if(requestCode == camera_req)
            {
                Bundle extra = data.getExtras();
                Bitmap image = (Bitmap)extra.get("data");
                String foto = convertBitmapToString(image);
                Log.d("_debug",foto);
                sendMessage(foto);

            }

            if(requestCode == gallery_req)
            {
                Uri selectedImage = data.getData();
                try{
                    ParcelFileDescriptor parcelFileDescriptor = getContentResolver().openFileDescriptor(selectedImage,"r");
                    FileDescriptor fileDescriptor = parcelFileDescriptor.getFileDescriptor();
                    Bitmap image = BitmapFactory.decodeFileDescriptor(fileDescriptor);
                    image = getResizedBitmap(image,400);
                    String foto = convertBitmapToString(image);
                    sendMessage(foto);

                }
                catch (IOException e)
                {

                }
            }
        }



    }
}
