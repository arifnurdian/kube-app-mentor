package imcs.kubementor.module.transaction;

import android.Manifest;
import android.app.DatePickerDialog;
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
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.DialogFragment;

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
import imcs.kubementor.app.model.Transaksi;
import imcs.kubementor.helper.ProgressDialog;
import imcs.kubementor.service.WebService;
import imcs.kubementor.service.WebServiceCallback;

import static android.app.Activity.RESULT_OK;

public class TransactionEdit extends DialogFragment {
    String id_transaksi, jenis_transaksi, tanggal, id_akun, lampiran;
    EditText Tanggal, Akun, Nama, Nominal, Keterangan;


    final int REQ_AKUN = 100;
    final int permision_req = 200;
    final int camera_req = 300;
    final int gallery_req = 400;

    ImageView IconUpload, Preview;

    LinearLayout Upload;

    TransactionEditCallback callback;



    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);

        callback = (TransactionEditCallback)context;

        jenis_transaksi = getArguments().getString("jenis_transaksi");
        id_transaksi= getArguments().getString("id_transaksi");


    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        lampiran = "";
        id_akun = "";
        tanggal = "";

        if(Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            String[] permissions = {Manifest.permission.WRITE_EXTERNAL_STORAGE,Manifest.permission.READ_EXTERNAL_STORAGE, Manifest.permission.CAMERA};

            requestPermissions(permissions, permision_req);
        }
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.transaction_edit,container,false);
        getDialog().getWindow().requestFeature(Window.FEATURE_NO_TITLE);

        TextView title = view.findViewById(R.id.title);
        title.setText("Edit "+jenis_transaksi);

        Tanggal = view.findViewById(R.id.tanggal_transaksi);
        Nama = view.findViewById(R.id.nama_transaksi);
        Nominal = view.findViewById(R.id.nominal);
        Keterangan = view.findViewById(R.id.keterangan);

        Nama.setText(jenis_transaksi.toUpperCase());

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


            }
        };

        Tanggal.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                DatePickerDialog datePickerDialog = new DatePickerDialog(getContext(), date,
                        calendar.get(Calendar.YEAR), calendar.get(Calendar.MONTH), calendar.get(Calendar.DAY_OF_MONTH));

                datePickerDialog.show();
            }
        });

        Akun  = view.findViewById(R.id.nama_akun);
        Akun.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getContext(),AkunActivity.class);
                intent.putExtra("jenis",jenis_transaksi);
                //intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                startActivityForResult(intent,REQ_AKUN);

            }
        });

        Upload = view.findViewById(R.id.upload);
        Upload.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                selectImage();
            }
        });

        Preview = view.findViewById(R.id.preview);
        IconUpload = view.findViewById(R.id.icon_upload);

        Button btnSave = view.findViewById(R.id.btnSave);
        btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(valid())
                {
                    save();
                }
            }
        });


        Akun.setText(getArguments().getString("akun"));
        Tanggal.setText(getArguments().getString("tanggal"));
        String total = getArguments().getString("total");
        Nominal.setText(total.replace(",",""));
        Keterangan.setText(getArguments().getString("keterangan"));


        return view;
    }

    private boolean valid() {
        if(Nama.getText().toString().equals("") || Nominal.getText().toString().equals("") || Tanggal.getText().toString().equals("") || Akun.getText().toString().equals(""))
        {
            AlertDialog alertDialog = new AlertDialog.Builder(getContext())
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
        progressDialog.show(getChildFragmentManager(),"");

        final Map<String,String> params = new HashMap<String, String>();
        params.put("nominal",Nominal.getText().toString());
        params.put("keterangan",Keterangan.getText().toString());
        params.put("tgl_jurnal",tanggal);
        params.put("id_akun",id_akun);
        params.put("lampiran",lampiran);
        params.put("id_jurnal",id_transaksi);




        WebServiceCallback webServiceCallback = new WebServiceCallback() {
            @Override
            public void success(String response) {
                progressDialog.dismiss();
                //Log.d("_debug","response: "+response);
                try {
                    JSONObject jsonObject = new JSONObject(response);


                    Boolean error = jsonObject.getBoolean("error");
                    String message = jsonObject.getString("message");
                    Toast.makeText(getContext(), message, Toast.LENGTH_SHORT).show();
                    if(!error){
                        JSONObject row = jsonObject.getJSONObject("data");
                        Transaksi trx= new Transaksi(
                                row.getString("id_jurnal"),
                                row.getString("jenis"),
                                row.getString("keterangan"),
                                row.getString("nominal_trx"),
                                row.getString("tanggal_trx"),
                                row.getString("link_lampiran"),
                                row.getString("nama_akun")
                        );
                        callback.onEditTrx(trx);
                        dismiss();
                    }

                }
                catch (JSONException e)
                {
                    Toast.makeText(getContext(), e.getMessage(), Toast.LENGTH_SHORT).show();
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


        WebService webService = new WebService(getContext(), webServiceCallback, AppConfig.URL_TRANSAKSI_EDIT, Request.Method.POST,params);
        webService.sendRequest();
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        Log.d("_debug","rs:"+resultCode);
        if(resultCode==RESULT_OK)
        {
            if(requestCode==REQ_AKUN) {
                id_akun = data.getStringExtra("id_akun");
                String nama_akun = data.getStringExtra("nama_akun");
                Akun.setText(nama_akun);
                //Log.d("_debug", "id_akun : " + id_akun);
                //Log.d("_debug", "nama_akun : " + nama_akun);
            }

            if(requestCode == camera_req)
            {
                Bundle extra = data.getExtras();
                Bitmap image = (Bitmap)extra.get("data");
                lampiran = convertBitmapToString(image);
                Glide.with(this).load(image).centerCrop().into(Preview);
                Preview.setVisibility(View.VISIBLE);
                IconUpload.setVisibility(View.GONE);

            }

            if(requestCode == gallery_req)
            {
                Uri selectedImage = data.getData();
                try{
                    ParcelFileDescriptor parcelFileDescriptor = getActivity().getContentResolver().openFileDescriptor(selectedImage,"r");
                    FileDescriptor fileDescriptor = parcelFileDescriptor.getFileDescriptor();
                    Bitmap image = BitmapFactory.decodeFileDescriptor(fileDescriptor);
                    image = getResizedBitmap(image,400);

                    Glide.with(this).load(image).centerCrop().into(Preview);
                    Preview.setVisibility(View.VISIBLE);
                    IconUpload.setVisibility(View.GONE);
                    lampiran = convertBitmapToString(image);

                }
                catch (IOException e)
                {

                }
            }
        }
    }

    private void selectImage() {
        final CharSequence[] options = { "Ambil Foto", "Pilih dari gallery","Batal" };
        AlertDialog.Builder Popup = new AlertDialog.Builder(getContext());
        Popup.setTitle("Lampirkan Foto");


        Popup.setItems(options, new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialogInterface, int i) {


                if(options[i].equals("Ambil Foto"))
                {
                    Intent intent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
                    if(intent.resolveActivity(getActivity().getPackageManager())!=null) {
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


    public interface TransactionEditCallback {
        public void onEditTrx(Transaksi transaksi);
    }
}
