package imcs.kubementor.module.profile;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.bumptech.glide.Glide;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;

import java.util.ArrayList;
import java.util.List;

import de.hdodenhof.circleimageview.CircleImageView;
import imcs.kubementor.R;
import imcs.kubementor.app.model.Anggota;

public class ProfileFragment extends Fragment implements OnMapReadyCallback {
    Context context;

    LinearLayout listAnggota;
    GoogleMap map;
    String latitude, longitude;

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.profile_fragment,container,false);
        listAnggota = view.findViewById(R.id.list_anggota);

        latitude = "-6.8323402";
        longitude = "107.9203417";
        // build the map
        SupportMapFragment mapFragment = (SupportMapFragment) getChildFragmentManager().findFragmentById(R.id.map);
        mapFragment.getMapAsync(this);

        iniData();

        Button Setting = view.findViewById(R.id.btnSetting);
        Setting.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(context, SettingActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                startActivity(intent);
            }
        });
        return view;
    }

    @Override
    public void onAttach(Context context) {
        super.onAttach(context);
        this.context = context;
    }

    private void iniData() {
        // load anggota
        List<Anggota> anggotaList = new ArrayList<>();
        anggotaList.add(new Anggota("Nandang K","32180218512158","https://instagram.fbdo4-1.fna.fbcdn.net/v/t51.2885-19/s150x150/67161624_1319199304902861_6828367563865456640_n.jpg?_nc_ht=instagram.fbdo4-1.fna.fbcdn.net&_nc_cat=109&_nc_ohc=fapj_COzLtcAX9Lfy9B&oh=a4fdf9bef20e6aabf0c7fb5c1132fce2&oe=5F90B18F","Ketua"));
        anggotaList.add(new Anggota("Khalid","32180218512158","https://instagram.fbdo4-1.fna.fbcdn.net/v/t51.2885-19/s150x150/67161624_1319199304902861_6828367563865456640_n.jpg?_nc_ht=instagram.fbdo4-1.fna.fbcdn.net&_nc_cat=109&_nc_ohc=fapj_COzLtcAX9Lfy9B&oh=a4fdf9bef20e6aabf0c7fb5c1132fce2&oe=5F90B18F","Anggota"));
        anggotaList.add(new Anggota("Ihin","32180218512158","https://instagram.fbdo4-1.fna.fbcdn.net/v/t51.2885-19/s150x150/67161624_1319199304902861_6828367563865456640_n.jpg?_nc_ht=instagram.fbdo4-1.fna.fbcdn.net&_nc_cat=109&_nc_ohc=fapj_COzLtcAX9Lfy9B&oh=a4fdf9bef20e6aabf0c7fb5c1132fce2&oe=5F90B18F","Anggota"));
        anggotaList.add(new Anggota("Iqbal","32180218512158","https://instagram.fbdo4-1.fna.fbcdn.net/v/t51.2885-19/s150x150/67161624_1319199304902861_6828367563865456640_n.jpg?_nc_ht=instagram.fbdo4-1.fna.fbcdn.net&_nc_cat=109&_nc_ohc=fapj_COzLtcAX9Lfy9B&oh=a4fdf9bef20e6aabf0c7fb5c1132fce2&oe=5F90B18F","Anggota"));

        listAnggota.removeAllViews();
        for(Anggota anggota : anggotaList)
        {
            View layout= LayoutInflater.from(context).inflate(R.layout.kelompok_list_anggota,null,false);
            CircleImageView Foto = layout.findViewById(R.id.foto);
            TextView Nama = layout.findViewById(R.id.nama_anggota);
            TextView Nik = layout.findViewById(R.id.nik);
            TextView Jabatan = layout.findViewById(R.id.jabatan);

            Nama.setText(anggota.getNama());
            Nik.setText(anggota.getNik());
            Jabatan.setText(anggota.getJabatan());

            if(!anggota.getFoto().equals(""))
            {
                Glide.with(context).load(anggota.getFoto()).centerCrop().into(Foto);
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
}
