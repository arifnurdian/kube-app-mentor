package imcs.kubementor.module.laporan;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.Manifest;
import android.app.DatePickerDialog;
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
import android.widget.DatePicker;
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
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Map;

import imcs.kubementor.R;
import imcs.kubementor.app.config.AppConfig;
import imcs.kubementor.helper.ProgressDialog;
import imcs.kubementor.service.WebService;
import imcs.kubementor.service.WebServiceCallback;

public class LaporanBaruActivity extends AppCompatActivity {

    EditText Nama, Deskripsi, Tanggal;
    Button btnSave;

    String tanggal;

    public int permision_req = 9;

    public int camera_req1 = 101, camera_req2 = 102, camera_req3 = 103;
    public int gallery_req1 = 201, gallery_req2 = 202, gallery_req3 = 203;

    String lampiran1, lampiran2, lampiran3;
    ImageView FotoLampiran1, FotoLampiran2, FotoLampiran3;

    LinearLayout Lampiran1, LabelLampiran1, Lampiran2, LabelLampiran2, Lampiran3, LabelLampiran3;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.laporan_baru);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        if(Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            String[] permissions = {Manifest.permission.WRITE_EXTERNAL_STORAGE,Manifest.permission.READ_EXTERNAL_STORAGE, Manifest.permission.CAMERA};

            requestPermissions(permissions, permision_req);
        }

        lampiran1 = "";
        lampiran2 = "";
        lampiran3 = "";

        Nama = findViewById(R.id.nama_laporan);
        Deskripsi = findViewById(R.id.deskripsi);
        Tanggal= findViewById(R.id.tgl_laporan);
        btnSave = findViewById(R.id.btnSave);
        FotoLampiran1 = findViewById(R.id.foto_lampiran1);
        LabelLampiran1 = findViewById(R.id.label_lampiran1);
        Lampiran1 = findViewById(R.id.lampiran1);

        Lampiran1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                selectImage(1);
            }
        });

        FotoLampiran2 = findViewById(R.id.foto_lampiran2);
        LabelLampiran2 = findViewById(R.id.label_lampiran2);
        Lampiran2 = findViewById(R.id.lampiran2);

        Lampiran2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                selectImage(2);
            }
        });

        FotoLampiran3 = findViewById(R.id.foto_lampiran3);
        LabelLampiran3 = findViewById(R.id.label_lampiran3);
        Lampiran3 = findViewById(R.id.lampiran3);

        Lampiran3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                selectImage(3);
            }
        });

        final Calendar calendar = Calendar.getInstance();

        final DatePickerDialog.OnDateSetListener date = new DatePickerDialog.OnDateSetListener() {
            @Override
            public void onDateSet(DatePicker datePicker, int year, int month, int day) {
                calendar.set(Calendar.YEAR,year);
                calendar.set(Calendar.MONTH,month);
                calendar.set(Calendar.DAY_OF_MONTH,day);

                SimpleDateFormat sf = new SimpleDateFormat("dd MMMM yyyy");
                Tanggal.setText(sf.format(calendar.getTime()));

                SimpleDateFormat sf2 = new SimpleDateFormat("yyyy-MM-dd");
                tanggal = sf2.format(calendar.getTime());

                //Toast.makeText(TambahLkhActivity.this, tanggal, Toast.LENGTH_SHORT).show();
            }
        };

        Tanggal.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                DatePickerDialog datePickerDialog = new DatePickerDialog(LaporanBaruActivity.this, date,
                        calendar.get(Calendar.YEAR), calendar.get(Calendar.MONTH), calendar.get(Calendar.DAY_OF_MONTH));

                datePickerDialog.show();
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
        if(Nama.getText().toString().equals("") || Deskripsi.getText().toString().equals("") || Tanggal.getText().toString().equals(""))
        {
            AlertDialog alertDialog = new AlertDialog.Builder(LaporanBaruActivity.this)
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
        params.put("judul_laporan",Nama.getText().toString());
        params.put("isi_laporan",Deskripsi.getText().toString());
        params.put("tgl_laporan",tanggal);
        params.put("lampiran1",lampiran1);
        params.put("lampiran2",lampiran2);
        params.put("lampiran3",lampiran3);

        Log.d("_debug",lampiran1);
        Log.d("_debug",lampiran2);
        Log.d("_debug",lampiran3);


        WebServiceCallback webServiceCallback = new WebServiceCallback() {
            @Override
            public void success(String response) {
                progressDialog.dismiss();
                //Log.d("_debug","response: "+response);
                try {
                    JSONObject jsonObject = new JSONObject(response);


                    Boolean error = jsonObject.getBoolean("error");
                    String message = jsonObject.getString("message");
                    Toast.makeText(LaporanBaruActivity.this, message, Toast.LENGTH_SHORT).show();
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


        WebService webService = new WebService(this, webServiceCallback, AppConfig.URL_LAPORAN_ADD, Request.Method.POST,params);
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
            if(requestCode == camera_req1 || requestCode == camera_req2 || requestCode == camera_req3 )
            {
                Bundle extra = data.getExtras();
                Bitmap image = (Bitmap)extra.get("data");
                if(requestCode == camera_req1){
                    lampiran1 = convertBitmapToString(image);
                    //FotoLampiran1.setImageBitmap(image);
                    Glide.with(this).load(image).centerCrop().into(FotoLampiran1);
                    FotoLampiran1.setVisibility(View.VISIBLE);
                    LabelLampiran1.setVisibility(View.GONE);
                }
                if(requestCode == camera_req2){
                    lampiran2 = convertBitmapToString(image);
                    Glide.with(this).load(image).centerCrop().into(FotoLampiran2);
                    FotoLampiran2.setVisibility(View.VISIBLE);
                    LabelLampiran2.setVisibility(View.GONE);
                }
                if(requestCode == camera_req3){
                    lampiran3 = convertBitmapToString(image);
                    Glide.with(this).load(image).centerCrop().into(FotoLampiran3);
                    FotoLampiran3.setVisibility(View.VISIBLE);
                    LabelLampiran3.setVisibility(View.GONE);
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
                        Glide.with(this).load(image).centerCrop().into(FotoLampiran1);
                        FotoLampiran1.setVisibility(View.VISIBLE);
                        LabelLampiran1.setVisibility(View.GONE);
                        lampiran1 = convertBitmapToString(image);
                    }

                    if(requestCode == gallery_req2) {
                        Glide.with(this).load(image).centerCrop().into(FotoLampiran2);
                        FotoLampiran2.setVisibility(View.VISIBLE);
                        LabelLampiran2.setVisibility(View.GONE);
                        lampiran2 = convertBitmapToString(image);
                    }

                    if(requestCode == gallery_req3) {
                        Glide.with(this).load(image).centerCrop().into(FotoLampiran3);
                        FotoLampiran3.setVisibility(View.VISIBLE);
                        LabelLampiran3.setVisibility(View.GONE);
                        lampiran3 = convertBitmapToString(image);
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
