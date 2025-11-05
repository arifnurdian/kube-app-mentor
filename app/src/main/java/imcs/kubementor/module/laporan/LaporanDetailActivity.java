package imcs.kubementor.module.laporan;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.smarteist.autoimageslider.IndicatorAnimations;
import com.smarteist.autoimageslider.SliderAnimations;
import com.smarteist.autoimageslider.SliderView;

import java.util.ArrayList;

import imcs.kubementor.R;
import imcs.kubementor.module.laporan.adapter.LampiranAdapter;

public class LaporanDetailActivity extends AppCompatActivity {

    TextView Judul, Tanggal, Status, Isi;
    ImageView Lampiran;

    String judul, tanggal, status, isi;

    ArrayList<String> lampiran;

    LinearLayout Row_lampiran;

    LampiranAdapter lampiranAdapter;
    SliderView sliderView;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.laporan_detail_activity);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        sliderView = (SliderView)findViewById(R.id.imageSlider);

        initData();
    }

    private void initData() {
        Judul = findViewById(R.id.judul_laporan);
        Tanggal = findViewById(R.id.tanggal_laporan);
        Status = findViewById(R.id.status_laporan);
        Isi = findViewById(R.id.isi_laporan);

        Row_lampiran = findViewById(R.id.row_lampiran);

        judul = getIntent().getStringExtra("judul");
        tanggal = getIntent().getStringExtra("tanggal");
        status= getIntent().getStringExtra("status");
        isi= getIntent().getStringExtra("isi");
        //lampiran = getIntent().getStringExtra("lampiran");

        lampiran = getIntent().getStringArrayListExtra("lampiran");

        Judul.setText(judul);
        Tanggal.setText(tanggal);
        Status.setText(status);
        Isi.setText(isi);

        if(status.equals("Terverifikasi"))
        {
            Status.setBackground(getResources().getDrawable(R.drawable.button_primary_round));
        }
        else
        {
            Status.setBackground(getResources().getDrawable(R.drawable.button_disabled_round));
        }

        if(lampiran.size()>0)
        {
            //Log.d("_debug",lampiran.toString());
            Row_lampiran.setVisibility(View.VISIBLE);

            lampiranAdapter = new LampiranAdapter(this,lampiran);
            sliderView.setSliderAdapter(lampiranAdapter);

            sliderView.setIndicatorAnimation(IndicatorAnimations.SLIDE); //set indicator animation by using SliderLayout.IndicatorAnimations. :WORM or THIN_WORM or COLOR or DROP or FILL or NONE or SCALE or SCALE_DOWN or SLIDE and SWAP!!
            sliderView.setSliderTransformAnimation(SliderAnimations.SIMPLETRANSFORMATION);
            sliderView.setAutoCycleDirection(SliderView.AUTO_CYCLE_DIRECTION_BACK_AND_FORTH);
            sliderView.setAutoCycle(true);

            sliderView.startAutoCycle();

        }
        else{
            Row_lampiran.setVisibility(View.GONE);
        }
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return super.onSupportNavigateUp();
    }
}
