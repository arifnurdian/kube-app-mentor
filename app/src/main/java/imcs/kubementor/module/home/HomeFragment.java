package imcs.kubementor.module.home;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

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
import imcs.kubementor.module.agenda.AgendaActivity;
import imcs.kubementor.module.home.adapter.AgendaAdapter;
import imcs.kubementor.module.home.adapter.PostAdapter;
import imcs.kubementor.module.home.adapter.ProdukAdapter;
import imcs.kubementor.module.home.adapter.SummaryAdapter;
import imcs.kubementor.module.kelompok.DetailKelompokActivity;
import imcs.kubementor.module.konsultasi.KonsultasiActivity;
import imcs.kubementor.module.konsultasi.KonsultasiDetailActivity;
import imcs.kubementor.module.laporan.LaporanActivity;
import imcs.kubementor.module.monitoring.MonitoringActivity;
import imcs.kubementor.module.post.PostActivity;
import imcs.kubementor.module.profile.ProfileActivity;
import imcs.kubementor.service.WebService;
import imcs.kubementor.service.WebServiceCallback;

public class HomeFragment extends Fragment {
    Context context;
    SummaryAdapter summaryAdapter;
    PostAdapter postAdapter;
    ProdukAdapter produkAdapter;
    AgendaAdapter agendaAdapter;
    LinearLayout ListPengumuman, ListKelompok;
    RecyclerView rvPost, rvAgenda, rvProduk;

    LinearLayout MenuPost, MenuKonsultasi, MenuMonitoring;

    TextView LabelPengumuman, LabelKelompok, LabelMart, LabelPost, LabelAgenda, NamaMentor;
    CircleImageView FotoMentor;


    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.home_fragment,container,false);

        rvPost = view.findViewById(R.id.rvPost);
        rvAgenda= view.findViewById(R.id.rvAgenda);
        rvProduk= view.findViewById(R.id.rvProduk);
        ListPengumuman = view.findViewById(R.id.list_pengumuman);
        LabelPengumuman = view.findViewById(R.id.label_pengumuman);
        ListKelompok= view.findViewById(R.id.list_kelompok);
        LabelKelompok= view.findViewById(R.id.label_kelompok);
        LabelMart = view.findViewById(R.id.label_mart);
        LabelPost = view.findViewById(R.id.label_post);
        LabelAgenda = view.findViewById(R.id.label_agenda);

        LabelAgenda.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getContext(), AgendaActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                startActivity(intent);
            }
        });

        FotoMentor = view.findViewById(R.id.foto_mentor);
        NamaMentor = view.findViewById(R.id.nama_mentor);


        view.findViewById(R.id.menu_monitoring).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getContext(), MonitoringActivity.class);
                startActivity(intent);
            }
        });


        initData();







        MenuPost= view.findViewById(R.id.menu_post);
        MenuPost.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getContext(), PostActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                startActivity(intent);
            }
        });



        MenuKonsultasi= view.findViewById(R.id.menu_konsultasi);
        MenuKonsultasi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getContext(), KonsultasiActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                startActivity(intent);
            }
        });


        view.findViewById(R.id.menu_laporan).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent lap = new Intent(getContext(), LaporanActivity.class);
                lap.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                startActivity(lap);
            }
        });


        return view;
    }

    private void initData() {

        final ProgressDialog progressDialog = new ProgressDialog();
        progressDialog.show(getChildFragmentManager(),"");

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

                        String foto_mentor = mentor.getString("foto_mentor");
                        if(!foto_mentor.equals("")){
                            Glide.with(context).load(foto_mentor).centerCrop().into(FotoMentor);
                        }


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
                            View view = LayoutInflater.from(context).inflate(R.layout.home_cv_kelompok,null,false);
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
                                Glide.with(context).load(kelompok.getFoto()).centerCrop().into(Foto);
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
                                DrawableCompat.setTint(progress.getProgressDrawable(),context.getResources().getColor(R.color.orange));
                            }

                            view.findViewById(R.id.item).setOnClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View view) {
                                    Intent detail = new Intent(getContext(), DetailKelompokActivity.class);
                                    detail.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                                    detail.putExtra("id_kelompok",kelompok.getId());
                                    detail.putExtra("latitude",kelompok.getLatitude());
                                    detail.putExtra("longitude",kelompok.getLongitude());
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


                        // Pengumuman
                        ListPengumuman.removeAllViews();
                        List<Pengumuman> list_pengumuman = new ArrayList<>();

                        JSONArray dt_pengumuman = jsonObject.getJSONArray("pengumuman");
                        for(int i=0; i < dt_pengumuman.length(); i++)
                        {
                            JSONObject row_pengumuman = dt_pengumuman.getJSONObject(i);
                            list_pengumuman.add(new Pengumuman(row_pengumuman.getString("notice_id"),row_pengumuman.getString("tanggal"),row_pengumuman.getString("text")));

                        }

                        for(Pengumuman pengumuman : list_pengumuman)
                        {
                            View view = LayoutInflater.from(context).inflate(R.layout.home_cv_pengumuman,null,false);
                            TextView Tanggal = view.findViewById(R.id.tanggal_pengumuman);
                            TextView TxtPengumuman = view.findViewById(R.id.txt_pengumuman);
                            Tanggal.setText(pengumuman.getTanggal());
                            TxtPengumuman.setText(pengumuman.getPengumuman());
                            ListPengumuman.addView(view);
                        }

                        if(list_pengumuman.size()>0){
                            LabelPengumuman.setVisibility(View.VISIBLE);
                        }
                        else{
                            LabelPengumuman.setVisibility(View.GONE);
                        }


                        // Post
                        List<Post> postList = new ArrayList<>();
                        JSONArray dt_post = jsonObject.getJSONArray("post");
                        for(int i=0; i < dt_post.length(); i++)
                        {
                            JSONObject row_post= dt_post.getJSONObject(i);
                            postList.add(new Post(row_post.getString("post_id"),row_post.getString("title"),row_post.getString("post_date"),row_post.getString("content"),row_post.getString("author_picture"),row_post.getString("username"),row_post.getString("post_picture"), row_post.getString("link_post")));
                        }

                        postAdapter = new PostAdapter(context,postList);
                        LinearLayoutManager postLayout = new LinearLayoutManager(context, LinearLayoutManager.HORIZONTAL,false);
                        rvPost.setLayoutManager(postLayout);
                        rvPost.setAdapter(postAdapter);

                        if(postAdapter.getItemCount()>0)
                        {
                            LabelPost.setVisibility(View.VISIBLE);
                        }
                        else{
                            LabelPost.setVisibility(View.GONE);
                        }

                        // Agenda
                        List<Agenda> agendaList= new ArrayList<>();
                        JSONArray dt_agenda = jsonObject.getJSONArray("agenda");
                        for(int i=0; i < dt_agenda.length(); i++) {
                            JSONObject row_agenda= dt_agenda.getJSONObject(i);
                            agendaList.add(new Agenda(row_agenda.getString("id_agenda"),row_agenda.getString("nama_agenda"),row_agenda.getString("deskripsi"),row_agenda.getString("poster_agenda"),row_agenda.getString("tanggal_mulai"),row_agenda.getString("status_agenda"),row_agenda.getString("penyelenggara"),row_agenda.getString("link_logo_penyelenggara"),row_agenda.getString("alamat"),row_agenda.getString("latitude"),row_agenda.getString("longitude"),row_agenda.getString("link_agenda")));
                        }

                        agendaAdapter = new AgendaAdapter(context,agendaList);
                        LinearLayoutManager agendaLayout = new LinearLayoutManager(context, LinearLayoutManager.HORIZONTAL,false);
                        rvAgenda.setLayoutManager(agendaLayout);
                        rvAgenda.setAdapter(agendaAdapter);

                        if(agendaAdapter.getItemCount()>0){
                            LabelAgenda.setVisibility(View.VISIBLE);
                        }
                        else{
                            LabelAgenda.setVisibility(View.GONE);
                        }

                        // Produk

                        List<Produk> produkList= new ArrayList<>();

                        JSONArray dt_produk= jsonObject.getJSONArray("produk");
                        for(int i=0; i < dt_produk.length(); i++) {

                            JSONObject row_produk = dt_produk.getJSONObject(i);

                            ArrayList<String> foto_produk = new ArrayList<>();
                            ArrayList<String> file_foto= new ArrayList<>();
                            JSONArray dt_foto = row_produk.getJSONArray("foto_produk");

                            for(int y = 0; y < dt_foto.length(); y++)
                            {
                                JSONObject lamp = dt_foto.getJSONObject(y);
                                foto_produk.add(lamp.getString("foto_produk"));
                                file_foto.add(lamp.getString("file"));
                            }


                            Produk produk= new Produk(
                                    row_produk.getString("id_produk"),
                                    row_produk.getString("nama_produk"),
                                    row_produk.getString("link_foto"),
                                    row_produk.getString("nama_kategori_produk"),
                                    row_produk.getString("harga_produk"),
                                    row_produk.getString("deskripsi"),
                                    row_produk.getString("stock"),
                                    row_produk.getString("link_whatsapp"),
                                    row_produk.getString("link_bukalapak"),
                                    row_produk.getString("link_shopee"),
                                    row_produk.getString("link_tokopedia"),
                                    foto_produk
                            );
                            produk.setUrl(row_produk.getString("url"));
                            produk.setFile_foto(file_foto);
                            produkList.add(produk);

                        }

                        produkAdapter= new ProdukAdapter(context,produkList);
                        LinearLayoutManager produkLayout = new LinearLayoutManager(context, LinearLayoutManager.HORIZONTAL,false);
                        rvProduk.setLayoutManager(produkLayout);
                        rvProduk.setAdapter(produkAdapter);

                        if(produkAdapter.getItemCount()>0)
                        {
                            LabelMart.setVisibility(View.VISIBLE);
                        }
                        else{
                            LabelMart.setVisibility(View.GONE);
                        }
                    }
                    else
                    {
                        String message = jsonObject.getString("message");
                        Toast.makeText(context, message, Toast.LENGTH_SHORT).show();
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


        WebService webService = new WebService(context, webServiceCallback, AppConfig.URL_DASHBOARD, Request.Method.GET,params);
        webService.sendRequest();




    }

    @Override
    public void onAttach(Context context) {
        super.onAttach(context);
        this.context = context;
    }
}
