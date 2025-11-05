package imcs.kubementor.module.agenda;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager.widget.ViewPager;

import com.google.android.material.tabs.TabLayout;

import imcs.kubementor.R;
import imcs.kubementor.app.model.Agenda;
import imcs.kubementor.module.agenda.adapter.AgendaAdapter;
import imcs.kubementor.module.agenda.ui.main.SectionsPagerAdapter;

public class AgendaActivity extends AppCompatActivity implements AgendaAdapter.AgendaAdapterCallback {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.agenda_activity);
        SectionsPagerAdapter sectionsPagerAdapter = new SectionsPagerAdapter(this, getSupportFragmentManager());
        ViewPager viewPager = findViewById(R.id.view_pager);
        viewPager.setAdapter(sectionsPagerAdapter);
        TabLayout tabs = findViewById(R.id.tabs);
        tabs.setupWithViewPager(viewPager);

        ImageView btnBack = findViewById(R.id.btnBack);
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });
    }

    @Override
    public void onAgendaItemClick(Agenda agenda) {

        Intent detail = new Intent(AgendaActivity.this, AgendaDetailActivity.class);
        detail.putExtra("nama",agenda.getName());
        detail.putExtra("banner",agenda.getBanner());
        detail.putExtra("logo",agenda.getLogo_penyelenggara());
        detail.putExtra("penyelenggara",agenda.getPenyelenggara());
        detail.putExtra("tanggal",agenda.getTanggal());
        detail.putExtra("deskripsi",agenda.getDescription());
        detail.putExtra("alamat",agenda.getAlamat());
        detail.putExtra("status",agenda.getStatus());
        detail.putExtra("lat",agenda.getLat());
        detail.putExtra("lng",agenda.getLng());
        detail.putExtra("url",agenda.getUrl());

        startActivity(detail);

    }
}