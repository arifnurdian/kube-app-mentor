package imcs.kubementor.module.transaction;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import android.content.DialogInterface;
import android.os.Bundle;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.error.VolleyError;
import com.bumptech.glide.Glide;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;

import imcs.kubementor.R;
import imcs.kubementor.app.config.AppConfig;
import imcs.kubementor.app.model.Transaksi;
import imcs.kubementor.helper.ProgressDialog;
import imcs.kubementor.service.WebService;
import imcs.kubementor.service.WebServiceCallback;

public class TransactionDetailActivity extends AppCompatActivity implements TransactionEdit.TransactionEditCallback {

    TextView Tanggal, NamaAkun, Keterangan, Nominal;
    String id_transaksi, jenis_transaksi;

    CardView Lampiran;
    ImageView Foto;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.transaction_detail_activity_);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        jenis_transaksi = getIntent().getStringExtra("jenis");
        getSupportActionBar().setTitle("Detail "+jenis_transaksi);

        Tanggal = findViewById(R.id.tanggal_transaksi);
        NamaAkun = findViewById(R.id.nama_akun);
        Keterangan = findViewById(R.id.keterangan);
        Nominal = findViewById(R.id.nominal);

        Lampiran = findViewById(R.id.lampiran);
        Foto = findViewById(R.id.foto_lampiran);

        Tanggal.setText(getIntent().getStringExtra("tanggal"));
        NamaAkun.setText(getIntent().getStringExtra("akun"));
        Keterangan.setText(getIntent().getStringExtra("keterangan"));
        Nominal.setText("Rp. "+getIntent().getStringExtra("total"));

        id_transaksi = getIntent().getStringExtra("id_transaksi");

        String lampiran = getIntent().getStringExtra("lampiran");
        if(!lampiran.equals(""))
        {
            Glide.with(this).load(lampiran).centerCrop().into(Foto);
            Lampiran.setVisibility(View.VISIBLE);
        }
        else{
            Lampiran.setVisibility(View.GONE);
        }

    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return super.onSupportNavigateUp();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.transaction_detail_menu,menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        if(id==R.id.action_edit)
        {
            TransactionEdit transactionEdit= new TransactionEdit();
            Bundle bundle = new Bundle();

            bundle.putString("jenis_transaksi",jenis_transaksi);
            bundle.putString("id_transaksi",id_transaksi);
            bundle.putString("akun",getIntent().getStringExtra("akun"));
            bundle.putString("keterangan",getIntent().getStringExtra("keterangan"));
            bundle.putString("tanggal",getIntent().getStringExtra("tanggal"));
            bundle.putString("total",getIntent().getStringExtra("total"));

            transactionEdit.setArguments(bundle);
            transactionEdit.show(getSupportFragmentManager(),"");
        }
        if(id==R.id.action_delete)
        {
            final AlertDialog alertDialog = new AlertDialog.Builder(this)
                    .setTitle("Hapus transaksi")
                    .setMessage("Apakah anda yakin akan menghapus transaksi ?")
                    .setPositiveButton("Ya, Hapus", new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialog, int which) {
                            delete();
                        }
                    })
                    .setNegativeButton("Batal", new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialogInterface, int i) {
                            dialogInterface.dismiss();
                        }
                    })
                    .create();
            alertDialog.show();
        }
        return super.onOptionsItemSelected(item);
    }

    @Override
    public void onEditTrx(Transaksi transaksi) {
        Tanggal.setText(transaksi.getTanggal());
        NamaAkun.setText(transaksi.getAkun());
        Keterangan.setText(transaksi.getNama());
        Nominal.setText("Rp. "+transaksi.getTotal());

        String lampiran = transaksi.getLampiran();
        if(!lampiran.equals(""))
        {
            Glide.with(this).load(lampiran).centerCrop().into(Foto);
            Lampiran.setVisibility(View.VISIBLE);
        }
        else{
            Lampiran.setVisibility(View.GONE);
        }
    }

    private void delete() {

        final ProgressDialog progressDialog = new ProgressDialog();
        progressDialog.show(getSupportFragmentManager(),"");

        final Map<String,String> params = new HashMap<String, String>();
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
                    Toast.makeText(TransactionDetailActivity.this, message, Toast.LENGTH_SHORT).show();
                    if(!error){
                        setResult(RESULT_OK);
                        finish();
                    }

                }
                catch (JSONException e)
                {
                    Toast.makeText(TransactionDetailActivity.this, e.getMessage(), Toast.LENGTH_SHORT).show();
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


        WebService webService = new WebService(this, webServiceCallback, AppConfig.URL_TRANSAKSI_DELETE, Request.Method.POST,params);
        webService.sendRequest();
    }
}
