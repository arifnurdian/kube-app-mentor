package imcs.kubementor.module.agenda;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import com.bumptech.glide.Glide;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;

import imcs.kubementor.R;

public class AgendaDetailActivity extends AppCompatActivity implements OnMapReadyCallback {

    ImageView Banner, Logo, btnShare;
    TextView Nama, Penyelenggara, Tanggal, Deskripsi, Alamat, Status;

    GoogleMap map;

    String latitude, longitude;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.agenda_detail_activity);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setTitle("Lihat Agenda");

        Banner = findViewById(R.id.banner);
        Logo = findViewById(R.id.logo_penyelenggara);
        Nama = findViewById(R.id.nama_agenda);
        btnShare = findViewById(R.id.btnShare);
        Penyelenggara = findViewById(R.id.penyelenggara);
        Tanggal = findViewById(R.id.tanggal_agenda);
        Deskripsi = findViewById(R.id.deskripsi);
        Alamat = findViewById(R.id.alamat_agenda);
        Status = findViewById(R.id.status_agenda);


        String banner = getIntent().getStringExtra("banner");
        if(!banner.equals("")){
            Glide.with(this).load(banner).centerCrop().into(Banner);
        }
        String logo = getIntent().getStringExtra("logo");
        if(!logo.equals("")){
            Glide.with(this).load(logo).centerCrop().into(Logo);
        }

        Nama.setText(getIntent().getStringExtra("nama"));
        Penyelenggara.setText(getIntent().getStringExtra("penyelenggara"));
        Tanggal.setText(getIntent().getStringExtra("tanggal"));
        Deskripsi.setText(getIntent().getStringExtra("deskripsi"));
        Alamat.setText(getIntent().getStringExtra("alamat"));
        Status.setText(getIntent().getStringExtra("status"));

        latitude = getIntent().getStringExtra("lat");
        longitude = getIntent().getStringExtra("lng");

        SupportMapFragment mapFragment = (SupportMapFragment) getSupportFragmentManager().findFragmentById(R.id.map);
        mapFragment.getMapAsync(this);

        btnShare.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String url = getIntent().getStringExtra("url");
                String msg = getIntent().getStringExtra("nama") + " \n \n"+ url;
                Intent intent = new Intent();
                intent.setAction(Intent.ACTION_SEND);
                intent.putExtra(Intent.EXTRA_TEXT,msg);
                intent.setType("text/plain");

                Intent share = Intent.createChooser(intent,null);
                startActivity(share);

            }
        });

    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return super.onSupportNavigateUp();
    }

    @Override
    public void onMapReady(GoogleMap googleMap) {
        if(!latitude.equals("") && !longitude.equals("")) {
            LatLng latLng = new LatLng(Double.parseDouble(latitude), Double.parseDouble(longitude));
            map = googleMap;
            map.addMarker(new MarkerOptions()
                    .position(latLng));
            map.animateCamera(CameraUpdateFactory.newLatLngZoom(latLng, 17.0f));
        }

    }
}
