package imcs.kubementor.service;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.graphics.Color;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Build;
import android.util.Log;

import androidx.core.app.NotificationCompat;

import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.RemoteMessage;
import imcs.kubementor.MainActivity;
import imcs.kubementor.R;
import imcs.kubementor.app.config.AppConfig;
import imcs.kubementor.app.model.Agenda;
import imcs.kubementor.app.model.Bantuan;
import imcs.kubementor.helper.GeneralHelper;
import imcs.kubementor.module.konsultasi.KonsultasiActivity;
import imcs.kubementor.module.konsultasi.KonsultasiDetailActivity;
import imcs.kubementor.module.laporan.LaporanActivity;
import imcs.kubementor.module.post.PostActivity;
import imcs.kubementor.module.produk.ProdukActivity;
import imcs.kubementor.module.transaction.TransactionActivity;

import org.json.JSONArray;
import org.json.JSONException;

import java.util.Map;



/**
 * Created by nurdian on 11/1/2017.
 */

public class FirebaseMsgService extends FirebaseMessagingService {

    private String notification_id;

    @Override
    public void onMessageReceived(RemoteMessage remoteMessage) {
        //super.onMessageReceived(remoteMessage);
        Log.d("_debug","message from : "+remoteMessage.getFrom());

        if(remoteMessage==null)
            return;

        if(remoteMessage.getNotification()!=null)
        {
            Log.d("_debug","notification message : "+remoteMessage.getNotification().getBody());
            Log.d("_debug","notification title: "+remoteMessage.getNotification().getTitle());

            //Intent pushNotification = new Intent(AppConfig.PUSH_NOTIFICATION);
            //pushNotification.putExtra("message",remoteMessage.getNotification().getTitle());
            //LocalBroadcastManager.getInstance(this).sendBroadcast(pushNotification);
            //handleNotification(remoteMessage.getNotification().getBody());
        }

        //Log.d("debug","remoteMessage: "+remoteMessage.getNotification().toString());
        if(remoteMessage.getData().size() > 0)
        {
            Log.d("_debug","Data payload : "+remoteMessage.getData().toString());
            try{
                Map<String,String> json = remoteMessage.getData();
                String title = json.get("title");
                String message = json.get("message");
                String click_action = json.get("click_action");
                String raw_data = json.get("raw_data");
                sendNotification(title, message,click_action,raw_data);
                //handleMessageData(json);
            }
            catch (Exception e)
            {
                Log.d("_debug","exception:"+e.getMessage());
            }
        }
    }

    private void sendNotification(String title,String messageBody, String click_action, String raw_data) {
        Intent intent;
        intent = new Intent(this, MainActivity.class);
        GeneralHelper helper = new GeneralHelper(getApplicationContext());

        try {
            JSONArray DATA = new JSONArray(raw_data);
            if (click_action.equals("post")) {
                intent = new Intent(this, PostActivity.class);
            }
            if (click_action.equals("konsultasi")) {
                intent = new Intent(this, KonsultasiActivity.class);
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

        }
        catch (JSONException e)
        {
            Log.d("_debug",e.getMessage());
        }

        intent.putExtra("flag", "notification");
        intent.putExtra("click_action", click_action);

        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);

        PendingIntent pendingIntent = PendingIntent.getActivity(this, 0 /* Request code */, intent,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_ONE_SHOT);

        Uri defaultSoundUri= RingtoneManager.getDefaultUri(RingtoneManager.TYPE_NOTIFICATION);

        String CHANNEL_ID = getPackageName();
        String CHANNEL_DESC = getResources().getString(R.string.app_name);
        NotificationManager notificationManager = (NotificationManager)getApplicationContext().getSystemService(NOTIFICATION_SERVICE);
        if(Build.VERSION.SDK_INT >= Build.VERSION_CODES.O){
            if (Build.VERSION.SDK_INT >= 26) {
                NotificationChannel notificationChannel = new NotificationChannel(CHANNEL_ID,CHANNEL_DESC,NotificationManager.IMPORTANCE_HIGH);
                // Configure the notification channel.
                notificationChannel.setDescription(CHANNEL_DESC);
                notificationChannel.enableLights(true);
                notificationChannel.setLightColor(Color.RED);
                notificationChannel.setVibrationPattern(new long[]{0, 1000, 500, 1000});
                notificationChannel.enableVibration(true);
                notificationManager.createNotificationChannel(notificationChannel);
            }
        }



        NotificationCompat.Builder notificationBuilder = new NotificationCompat.Builder(this, CHANNEL_ID)
                .setSmallIcon(R.drawable.logo)
                .setContentTitle(title)
                .setContentText(messageBody)
                .setAutoCancel(true)
                .setSound(defaultSoundUri)
                //.setGroup(KEY_GROUP)
                .setContentIntent(pendingIntent);
        if(Build.VERSION.SDK_INT >=26)
        {
            notificationBuilder.setPriority(NotificationManager.IMPORTANCE_HIGH);
        }
        else{
            notificationBuilder.setPriority(NotificationCompat.PRIORITY_HIGH);
        }


        notificationManager.notify(AppConfig.NOTIFICATION_ID /* ID of notification */, notificationBuilder.build());
    }


}
