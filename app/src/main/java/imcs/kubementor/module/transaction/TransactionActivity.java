package imcs.kubementor.module.transaction;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.viewpager.widget.ViewPager;

import com.google.android.material.tabs.TabLayout;

import imcs.kubementor.R;
import imcs.kubementor.app.model.Transaksi;
import imcs.kubementor.module.transaction.adapter.TransaksiAdapter;
import imcs.kubementor.module.transaction.ui.main.SectionsPagerAdapter;

public class TransactionActivity extends AppCompatActivity implements TransaksiAdapter.TransaksiAdapterCallback, TransactionAdd.TransactionAddCallback {

    SectionsPagerAdapter sectionsPagerAdapter;
    ViewPager viewPager;
    TabLayout tabs;

    final int REQ_DETAIL = 100;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.transaction_activity);
        sectionsPagerAdapter = new SectionsPagerAdapter(this, getSupportFragmentManager());
        viewPager = findViewById(R.id.view_pager);
        tabs = findViewById(R.id.tabs);

        viewPager.setAdapter(sectionsPagerAdapter);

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
    public void onSelectTrx(Transaksi trx) {
        Intent intent = new Intent(TransactionActivity.this, TransactionDetailActivity.class);
        intent.putExtra("id_transaksi",trx.getId());
        intent.putExtra("tanggal",trx.getTanggal());
        intent.putExtra("keterangan",trx.getNama());
        intent.putExtra("total",trx.getTotal());
        intent.putExtra("lampiran",trx.getLampiran());
        intent.putExtra("akun",trx.getAkun());
        intent.putExtra("jenis",trx.getJenis());
        startActivityForResult(intent,REQ_DETAIL);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        Log.d("_debug","req:"+requestCode);
        Log.d("_debug","res:"+resultCode);
        if(requestCode==REQ_DETAIL)
        {
            refresh();
        }
    }

    private void refresh() {
        LocalBroadcastManager broadcastManager = LocalBroadcastManager.getInstance(this);
        Intent intent = new Intent("TRX_REFRESH");
        broadcastManager.sendBroadcast(intent);
        Log.d("_debug","refresh..");
    }

    @Override
    public void onAddTrx(String jenis) {
        refresh();
    }


}