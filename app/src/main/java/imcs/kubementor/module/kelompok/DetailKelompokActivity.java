package imcs.kubementor.module.kelompok;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.error.VolleyError;
import com.bumptech.glide.Glide;
import com.github.mikephil.charting.charts.BarChart;
import com.github.mikephil.charting.charts.PieChart;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.data.PieData;
import com.github.mikephil.charting.data.PieDataSet;
import com.github.mikephil.charting.data.PieEntry;
import com.github.mikephil.charting.formatter.IndexAxisValueFormatter;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import de.hdodenhof.circleimageview.CircleImageView;
import imcs.kubementor.MainActivity;
import imcs.kubementor.R;
import imcs.kubementor.app.config.AppConfig;
import imcs.kubementor.app.model.Anggota;
import imcs.kubementor.app.model.Produk;
import imcs.kubementor.helper.ProgressDialog;
import imcs.kubementor.module.bantuan.BantuanActivity;
import imcs.kubementor.module.home.adapter.ProdukAdapter;
import imcs.kubementor.module.produk.ProdukDetailActivity;
import imcs.kubementor.module.profile.SettingActivity;
import imcs.kubementor.service.WebService;
import imcs.kubementor.service.WebServiceCallback;

import static com.github.mikephil.charting.utils.ColorTemplate.rgb;

public class DetailKelompokActivity extends AppCompatActivity implements OnMapReadyCallback, ProdukAdapter.ProdukAdapterCallback {

    LinearLayout listAnggota;
    GoogleMap map;
    String latitude, longitude;
    TextView NamaKelompok, Alamat, JenisUsaha, JumlahAnggota, JumlahMentor, JumlahProduk;


    PieChart pieChart;
    BarChart barChart;
    String pieText;

    ArrayList<PieEntry> pieList;
    ArrayList<BarEntry> pengeluaranList;
    ArrayList<BarEntry> pemasukanList;
    String[] months;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.kelompok_detail_activity);
        NamaKelompok = findViewById(R.id.nama_kelompok);
        Alamat = findViewById(R.id.alamat_kelompok);
        JenisUsaha = findViewById(R.id.jenis_usaha);
        JumlahAnggota = findViewById(R.id.jumlah_anggota);
        JumlahMentor = findViewById(R.id.jumlah_mentor);
        JumlahProduk = findViewById(R.id.jumlah_produk);

        listAnggota = findViewById(R.id.list_anggota);



        loadData();

        findViewById(R.id.label_bantuan).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(DetailKelompokActivity.this, BantuanActivity.class);
                intent.putExtra("id_kelompok",getIntent().getStringExtra("id_kelompok"));
                startActivity(intent);
            }
        });

        longitude = getIntent().getStringExtra("longitude");
        latitude = getIntent().getStringExtra("latitude");


        Log.d("_debug",longitude+"/"+latitude);
        // build the map
        SupportMapFragment mapFragment = (SupportMapFragment) getSupportFragmentManager().findFragmentById(R.id.map);
        mapFragment.getMapAsync(this);



    }



    private void loadCart()
    {
        pieChart = findViewById(R.id.pie_chart);
        barChart = findViewById(R.id.bar_chart);

        PieDataSet pieDataSet = new PieDataSet(pieList,"");

        int[] COLORS = {
                rgb("#00B1A5"), rgb("#81CB62")
        };
        pieDataSet.setColors(COLORS);
        pieDataSet.setValueTextColor(Color.WHITE);
        pieDataSet.setValueTextSize(14f);
        //pieDataSet.setDrawValues(false);

        PieData pieData = new PieData(pieDataSet);

        pieChart.setData(pieData);
        pieChart.invalidate();
        pieChart.getDescription().setEnabled(false);

        pieChart.setDrawEntryLabels(false);



        pieChart.setCenterText(pieText);

        pieChart.animate();






        BarDataSet dataSetPengeluaran = new BarDataSet(pengeluaranList,"Pengeluaran");
        dataSetPengeluaran.setColor(getApplicationContext().getResources().getColor(R.color.green));

        BarDataSet dataSetPemasukan= new BarDataSet(pemasukanList,"Pemasukan");
        dataSetPemasukan.setColor(getApplicationContext().getResources().getColor(R.color.colorPrimary));

        BarData barData = new BarData(dataSetPemasukan,dataSetPengeluaran);

        barChart.setData(barData);
        barChart.getDescription().setEnabled(false);



        XAxis xAxis = barChart.getXAxis();
        xAxis.setValueFormatter(new IndexAxisValueFormatter(months));
        xAxis.setCenterAxisLabels(true);
        xAxis.setPosition(XAxis.XAxisPosition.BOTTOM);



        xAxis.setGranularity(1);
        xAxis.setGranularityEnabled(true);

        barChart.setDragEnabled(true);
        barChart.setVisibleXRangeMaximum(3);

        float barSpace = 0.1f;
        float groupSpace = 0.5f;

        barData.setBarWidth(0.15f);
        barChart.getXAxis().setAxisMinimum(0);

        barChart.groupBars(0,groupSpace,barSpace);
        barChart.invalidate();

        barChart.getAxisLeft().setDrawGridLines(false);
        barChart.getXAxis().setDrawGridLines(false);

        barChart.getAxisRight().setDrawLabels(false);
        barChart.getAxisLeft().setDrawLabels(false);
    }



    private void loadData() {

        final ProgressDialog progressDialog = new ProgressDialog();
        progressDialog.show(getSupportFragmentManager(),"");

        final Map<String,String> params = new HashMap<String, String>();
        params.put("id_kelompok",getIntent().getStringExtra("id_kelompok"));


        WebServiceCallback webServiceCallback = new WebServiceCallback() {
            @Override
            public void success(String response) {
                progressDialog.dismiss();
                //Log.d("_debug","response: "+response);
                try {
                    JSONObject jsonObject = new JSONObject(response);

                    Boolean error = jsonObject.getBoolean("error");
                    if(!error){

                        JSONObject data = jsonObject.getJSONObject("data");
                        NamaKelompok.setText(data.getString("nama_kelompok"));
                        Alamat.setText(data.getString("alamat"));
                        JenisUsaha.setText(data.getString("nama_jenis_usaha"));



                        JumlahAnggota.setText(String.valueOf(jsonObject.getInt("jumlah_anggota")));
                        JumlahMentor.setText(String.valueOf(jsonObject.getInt("jumlah_mentor")));
                        JumlahProduk.setText(String.valueOf(jsonObject.getInt("jumlah_produk")));

                        latitude = data.getString("latitude");
                        longitude = data.getString("longitude");

                        Log.d("_debug",longitude+"//"+latitude);

                        JSONArray dt_anggota= jsonObject.getJSONArray("anggota");
                        List<Anggota> anggotaList = new ArrayList<>();
                        for(int i=0;i<dt_anggota.length(); i++)
                        {
                            JSONObject row = dt_anggota.getJSONObject(i);
                            Anggota anggota = new Anggota(
                                    row.getString("nama"),
                                row.getString("nik"),
                                row.getString("foto_anggota"),
                                row.getString("jabatan")
                                );
                            anggotaList.add(anggota);
                        }
                        iniAnggota(anggotaList);



                        JSONObject summary = jsonObject.getJSONObject("summary");

                        int p_pemasukan =  Integer.parseInt(summary.getString("p_pemasukan"));
                        int p_pengeluaran = Integer.parseInt(summary.getString("p_pengeluaran"));

                        pieList= new ArrayList<>();
                        pieList.add(new PieEntry(p_pemasukan,"Pemasukan"));
                        pieList.add(new PieEntry(p_pengeluaran,"Pengeluaran"));

                        pieText = "Total : Rp. "+summary.getString("nf_total");

                        JSONObject monthly = jsonObject.getJSONObject("monthly");

                        JSONArray dt_pemasukan = monthly.getJSONArray("pemasukan");
                        JSONArray dt_pengeluaran= monthly.getJSONArray("pengeluaran");
                        JSONArray dt_label = monthly.getJSONArray("label");

                        pengeluaranList = new ArrayList<>();
                        pemasukanList = new ArrayList<>();
                        months = new String[dt_label.length()];
                        for(int y=0;y < dt_label.length(); y++)
                        {
                            pemasukanList.add(new BarEntry((y+1),dt_pemasukan.getInt(y)));
                            pengeluaranList.add(new BarEntry((y+1),dt_pengeluaran.getInt(y)));
                            months[y] = dt_label.getString(y);
                        }



                        loadCart();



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

                        ProdukAdapter produkAdapter= new ProdukAdapter(DetailKelompokActivity.this,produkList);
                        LinearLayoutManager produkLayout = new LinearLayoutManager(DetailKelompokActivity.this, LinearLayoutManager.HORIZONTAL,false);
                        RecyclerView rvProduk = findViewById(R.id.rvProduk);
                        rvProduk.setLayoutManager(produkLayout);
                        rvProduk.setAdapter(produkAdapter);

                        if(produkAdapter.getItemCount()>0)
                        {
                            findViewById(R.id.label_mart).setVisibility(View.VISIBLE);
                        }
                        else{
                            findViewById(R.id.label_mart).setVisibility(View.GONE);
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

        WebService webService = new WebService(this, webServiceCallback, AppConfig.URL_KELOMPOK_DETAIL, Request.Method.POST,params);
        webService.sendRequest();

    }


    private void iniAnggota(List<Anggota> anggotaList) {

        // load anggota

        listAnggota.removeAllViews();
        for(Anggota anggota : anggotaList)
        {
            View layout= LayoutInflater.from(getApplicationContext()).inflate(R.layout.kelompok_list_anggota,null,false);
            CircleImageView Foto = layout.findViewById(R.id.foto);
            TextView Nama = layout.findViewById(R.id.nama_anggota);
            TextView Nik = layout.findViewById(R.id.nik);
            TextView Jabatan = layout.findViewById(R.id.jabatan);

            Nama.setText(anggota.getNama());
            Nik.setText(anggota.getNik());
            String jabatan = anggota.getJabatan();
            if(jabatan.equals(null) || jabatan.equals("null") || jabatan=="" || jabatan == null)
            {
                jabatan = "";
            }
            Jabatan.setText(jabatan);

            if(!anggota.getFoto().equals(""))
            {
                Glide.with(getApplicationContext()).load(anggota.getFoto()).centerCrop().into(Foto);
            }

            listAnggota.addView(layout);

        }
    }

    @Override
    public void onMapReady(GoogleMap googleMap) {
        LatLng latLng = new LatLng(Double.parseDouble(latitude),Double.parseDouble(longitude));
        map =  googleMap;
        map.addMarker(new MarkerOptions()
                .position(latLng));
        map.animateCamera(CameraUpdateFactory.newLatLngZoom(latLng,17.0f));
    }

    @Override
    public void onProdukItemClick(Produk produk) {
        Intent intent = new Intent(DetailKelompokActivity.this, ProdukDetailActivity.class);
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
