package imcs.kubementor.module.notification;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.error.VolleyError;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import imcs.kubementor.R;
import imcs.kubementor.app.config.AppConfig;
import imcs.kubementor.app.model.Agenda;
import imcs.kubementor.app.model.Bantuan;
import imcs.kubementor.app.model.Notification;
import imcs.kubementor.helper.ProgressDialog;
import imcs.kubementor.module.konsultasi.KonsultasiDetailActivity;
import imcs.kubementor.module.laporan.LaporanActivity;
import imcs.kubementor.module.notification.adapter.NotificationAdapter;
import imcs.kubementor.module.post.PostActivity;
import imcs.kubementor.module.produk.ProdukActivity;
import imcs.kubementor.module.transaction.TransactionActivity;
import imcs.kubementor.service.WebService;
import imcs.kubementor.service.WebServiceCallback;

public class NotificationActivity extends AppCompatActivity implements NotificationAdapter.NotificationAdapterCallback {

    NotificationAdapter notificationAdapter;
    List<Notification> notificationList;

    RecyclerView rvNotif;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.notification_activity);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        rvNotif = findViewById(R.id.rvNotifikasi);


        notificationList = new ArrayList<>();

        notificationAdapter = new NotificationAdapter(this,notificationList);

        rvNotif.setLayoutManager(new GridLayoutManager(this,1));
        rvNotif.setAdapter(notificationAdapter);

        loadData();

    }

    private void loadData() {




        final ProgressDialog progressDialog = new ProgressDialog();
        progressDialog.show(getSupportFragmentManager(),"");

        final Map<String,String> params = new HashMap<String, String>();



        WebServiceCallback webServiceCallback = new WebServiceCallback() {
            @Override
            public void success(String response) {
                progressDialog.dismiss();
                //Log.d("_debug","response: "+response);

                try {
                    JSONObject jsonObject = new JSONObject(response);

                    Boolean error = jsonObject.getBoolean("error");
                    if(!error){

                        JSONArray data= jsonObject.getJSONArray("data");
                        for (int i = 0; i < data.length(); i++) {
                            JSONObject row = data.getJSONObject(i);
                            Notification notif = new Notification(
                                    row.getString("notification_id"),
                                    row.getString("notif_date"),
                                    row.getString("message")
                            );

                            JSONArray raw_data = row.getJSONArray("raw_data");

                            for(int x=0 ; x < raw_data.length() ; x++){
                                String url = raw_data.getString(x);
                                if(x==0){
                                    notif.setFoto1(url);
                                }
                                if(x==1){
                                    notif.setFoto2(url);
                                }
                                if(x==2){
                                    notif.setFoto3(url);
                                }
                            }

                            int last = i + 1;
                            if(last==data.length())
                            {
                                notif.setIs_last("Y");
                            }

                            notif.setAction(row.getString("data"));

                            notificationList.add(notif);
                        }


                        notificationAdapter.notifyDataSetChanged();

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

        WebService webService = new WebService(this, webServiceCallback, AppConfig.URL_GET_NOTIFICATION, Request.Method.GET,params);
        webService.sendRequest();


    }



    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return super.onSupportNavigateUp();
    }

    @Override
    public void onNotificationItemClick(Notification notif) {
        String click_action  = notif.getAction();
        Intent intent = null;
        if (click_action.equals("post")) {
            intent = new Intent(this, PostActivity.class);
        }
        if (click_action.equals("konsultasi")) {
            intent = new Intent(this, KonsultasiDetailActivity.class);
        }
        if (click_action.equals("agenda")) {
            intent = new Intent(this, Agenda.class);
        }
        if (click_action.equals("batuan")) {
            intent = new Intent(this, Bantuan.class);
        }
        if (click_action.equals("transaksi")) {
            intent = new Intent(this, TransactionActivity.class);
        }
        if (click_action.equals("laporan")) {
            intent = new Intent(this, LaporanActivity.class);
        }
        if (click_action.equals("produk")) {
            intent = new Intent(this, ProdukActivity.class);
        }

        if(intent == null){
            finish();
        }
        else{
            startActivity(intent);
        }
    }
}
