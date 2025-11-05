package imcs.kubementor.module.post;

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
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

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

public class PostEditActivity extends AppCompatActivity {

    EditText Judul, Kategori, Tanggal, Isi;
    String tanggal, cover, post_status, kategori, post_id, old_picture;
    RadioGroup rgStatus;
    Button btnSave;


    final int camera_req = 1;
    final int permision_req = 2;


    final int gallery_req = 400;
    final int REQ_CATEGORY = 900;

    ImageView Priview;
    LinearLayout Cover, LabelCover;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.post_edit_activity);



        if(Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            String[] permissions = {Manifest.permission.WRITE_EXTERNAL_STORAGE,Manifest.permission.READ_EXTERNAL_STORAGE, Manifest.permission.CAMERA};

            requestPermissions(permissions, permision_req);
        }

        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setTitle("Edit Artikel");

        Judul = findViewById(R.id.judul);
        Kategori = findViewById(R.id.kategori);
        Tanggal = findViewById(R.id.tanggal);
        Isi = findViewById(R.id.isi_artikel);
        btnSave = findViewById(R.id.btnSave);
        rgStatus = findViewById(R.id.post_status);
        Priview = findViewById(R.id.preview);
        Cover = findViewById(R.id.cover);
        LabelCover = findViewById(R.id.label_cover);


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
                DatePickerDialog datePickerDialog = new DatePickerDialog(PostEditActivity.this, date,
                        calendar.get(Calendar.YEAR), calendar.get(Calendar.MONTH), calendar.get(Calendar.DAY_OF_MONTH));

                datePickerDialog.show();
            }
        });

        btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(valid())
                {
                    save();
                }
            }
        });


        Cover.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                selectImage();
            }
        });

        Kategori.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(PostEditActivity.this, PostCategoryActivity.class);
                startActivityForResult(intent,REQ_CATEGORY);
            }
        });

        initData();

    }

    private void initData() {
        post_id = getIntent().getStringExtra("post_id");
        post_status = getIntent().getStringExtra("post_status");
        kategori = "";
        tanggal = "";
        Judul.setText(getIntent().getStringExtra("title"));
        Kategori.setText(getIntent().getStringExtra("kategori"));
        Tanggal.setText(getIntent().getStringExtra("tanggal"));
        Isi.setText(getIntent().getStringExtra("content"));

        String post_picture = getIntent().getStringExtra("picture");
        if(!post_picture.equals(""))
        {
            Glide.with(this).load(post_picture).centerCrop().into(Priview);
            Priview.setVisibility(View.VISIBLE);
            LabelCover.setVisibility(View.GONE);
        }
        old_picture = getIntent().getStringExtra("old_picture");

        RadioButton rbPublish = findViewById(R.id.publish);
        RadioButton rbDraft= findViewById(R.id.draft);

        if(post_status.equals("Publish")){
            rbPublish.setChecked(true);
        }
        else{
            rbDraft.setChecked(true);
        }

    }


    private boolean valid() {
        if(Judul.getText().toString().equals("")
                || Kategori.getText().toString().equals("")
                || Isi.getText().toString().equals("")
                || Tanggal.getText().toString().equals(""))
        {
            AlertDialog alertDialog = new AlertDialog.Builder(PostEditActivity.this)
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
        int checked = rgStatus.getCheckedRadioButtonId();
        RadioButton radioButton = findViewById(checked);
        post_status = radioButton.getText().toString();

        final ProgressDialog progressDialog = new ProgressDialog();
        progressDialog.show(getSupportFragmentManager(),"");

        final Map<String,String> params = new HashMap<String, String>();
        params.put("title",Judul.getText().toString());
        params.put("content",Isi.getText().toString());
        params.put("post_date",tanggal);
        params.put("picture",cover);
        params.put("post_status",post_status);
        params.put("category_id",kategori);
        params.put("post_id",post_id);
        params.put("old_picture",old_picture);




        WebServiceCallback webServiceCallback = new WebServiceCallback() {
            @Override
            public void success(String response) {
                progressDialog.dismiss();
                Log.d("_debug","response: "+response);
                try {
                    JSONObject jsonObject = new JSONObject(response);


                    Boolean error = jsonObject.getBoolean("error");
                    String message = jsonObject.getString("message");
                    Toast.makeText(PostEditActivity.this, message, Toast.LENGTH_SHORT).show();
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


        WebService webService = new WebService(this, webServiceCallback, AppConfig.URL_POST_EDIT, Request.Method.POST,params);
        webService.sendRequest();
    }
    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return super.onSupportNavigateUp();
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

        if(resultCode == RESULT_OK)
        {
            if(requestCode == camera_req)
            {
                Bundle extra = data.getExtras();
                Bitmap image = (Bitmap)extra.get("data");
                cover = convertBitmapToString(image);
                Glide.with(this).load(image).centerCrop().into(Priview);
                Priview.setVisibility(View.VISIBLE);
                LabelCover.setVisibility(View.GONE);
            }

            if(requestCode == gallery_req)
            {
                Uri selectedImage = data.getData();
                try{
                    ParcelFileDescriptor parcelFileDescriptor = getContentResolver().openFileDescriptor(selectedImage,"r");
                    FileDescriptor fileDescriptor = parcelFileDescriptor.getFileDescriptor();
                    Bitmap image = BitmapFactory.decodeFileDescriptor(fileDescriptor);
                    image = getResizedBitmap(image,400);


                        Glide.with(this).load(image).centerCrop().into(Priview);
                        Priview.setVisibility(View.VISIBLE);
                        LabelCover.setVisibility(View.GONE);
                        cover = convertBitmapToString(image);


                }
                catch (IOException e)
                {

                }
            }

            if(requestCode == REQ_CATEGORY)
            {
                kategori = data.getStringExtra("category_id");
                Kategori.setText(data.getStringExtra("category_name"));
            }
        }


    }

}
