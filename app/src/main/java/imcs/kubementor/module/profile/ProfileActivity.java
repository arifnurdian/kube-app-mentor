package imcs.kubementor.module.profile;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.android.volley.Request;
import com.android.volley.error.VolleyError;
import com.bumptech.glide.Glide;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import de.hdodenhof.circleimageview.CircleImageView;
import imcs.kubementor.R;
import imcs.kubementor.app.config.AppConfig;
import imcs.kubementor.app.model.Agenda;
import imcs.kubementor.app.model.Kelompok;
import imcs.kubementor.app.model.Pengumuman;
import imcs.kubementor.app.model.Post;
import imcs.kubementor.app.model.Produk;
import imcs.kubementor.helper.ProgressDialog;
import imcs.kubementor.helper.SessionManager;
import imcs.kubementor.module.home.adapter.AgendaAdapter;
import imcs.kubementor.module.home.adapter.PostAdapter;
import imcs.kubementor.module.home.adapter.ProdukAdapter;
import imcs.kubementor.module.kelompok.DetailKelompokActivity;
import imcs.kubementor.service.WebService;
import imcs.kubementor.service.WebServiceCallback;

public class ProfileActivity extends AppCompatActivity {

    TextView NamaMentor, Email, Phone, LabelKelompok;

    LinearLayout ListKelompok;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.profile_activity);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setTitle("Profil");

        NamaMentor = findViewById(R.id.nama_mentor);
        Email = findViewById(R.id.email);
        Phone = findViewById(R.id.phone);

        ListKelompok= findViewById(R.id.list_kelompok);
        LabelKelompok= findViewById(R.id.label_kelompok);


        findViewById(R.id.btnSetting).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent setting = new Intent(ProfileActivity.this, SettingActivity.class);
                startActivity(setting);
            }
        });


        initData();

        findViewById(R.id.btnLogout).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                SessionManager sessionManager = new SessionManager(getApplicationContext());
                sessionManager.logout();;
                finish();
            }
        });

    }

    private void initData() {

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
                        // init data

                        JSONObject mentor = jsonObject.getJSONObject("detail_mentor");

                        NamaMentor.setText(mentor.getString("nama_mentor"));
                        Email.setText(mentor.getString("email"));
                        Phone.setText(mentor.getString("telepon"));



                        // Kelompok
                        ListKelompok.removeAllViews();
                        List<Kelompok> list_kelompok= new ArrayList<>();

                        JSONArray dt_kelompok= jsonObject.getJSONArray("kelompok");
                        for(int i=0; i < dt_kelompok.length(); i++)
                        {
                            JSONObject row_kelompok= dt_kelompok.getJSONObject(i);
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
                            list_kelompok.add(kelompok);

                        }

                        for(final Kelompok kelompok : list_kelompok)
                        {
                            View view = LayoutInflater.from(getApplicationContext()).inflate(R.layout.home_cv_kelompok,null,false);
                            TextView Nama = view.findViewById(R.id.nama_kelompok);
                            TextView Alamat= view.findViewById(R.id.alamat);
                            TextView Anggota = view.findViewById(R.id.jumlah_anggota);
                            TextView Keuangan= view.findViewById(R.id.sisa_keuangan);
                            TextView Kategori = view.findViewById(R.id.nama_kategori);
                            CircleImageView Foto = view.findViewById(R.id.foto_kelompok);
                            ProgressBar progress = view.findViewById(R.id.progress_keuangan);

                            Nama.setText(kelompok.getNama());
                            Alamat.setText(kelompok.getAlamat());
                            Anggota.setText(kelompok.getAnggota());
                            Keuangan.setText(kelompok.getP_saldo()+"%");
                            Kategori.setText(kelompok.getKategori());
                            if(!kelompok.getFoto().equals(""))
                            {
                                Glide.with(getApplicationContext()).load(kelompok.getFoto()).centerCrop().into(Foto);
                            }
                            int saldo = Integer.parseInt(kelompok.getP_saldo());
                            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
                                progress.setProgress(saldo,true);
                            }
                            else{
                                progress.setProgress(saldo);
                            }

                            if(saldo < 50)
                            {
                                DrawableCompat.setTint(progress.getProgressDrawable(),getApplicationContext().getResources().getColor(R.color.orange));
                            }

                            view.findViewById(R.id.item).setOnClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View view) {
                                    Intent detail = new Intent(ProfileActivity.this, DetailKelompokActivity.class);
                                    detail.putExtra("latitude",kelompok.getLatitude());
                                    detail.putExtra("longitude",kelompok.getLongitude());
                                    detail.putExtra("id_kelompok",kelompok.getId());
                                    startActivity(detail);
                                }
                            });

                            ListKelompok.addView(view);
                        }

                        if(list_kelompok.size()>0){
                            LabelKelompok.setVisibility(View.VISIBLE);
                        }
                        else{
                            LabelKelompok.setVisibility(View.GONE);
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


        WebService webService = new WebService(this, webServiceCallback, AppConfig.URL_DASHBOARD, Request.Method.GET,params);
        webService.sendRequest();




    }



    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return super.onSupportNavigateUp();
    }
}
