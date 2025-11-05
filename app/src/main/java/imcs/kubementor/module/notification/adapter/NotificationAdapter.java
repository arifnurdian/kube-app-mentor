package imcs.kubementor.module.notification.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;

import java.util.List;

import imcs.kubementor.R;
import imcs.kubementor.app.model.Notification;

public class NotificationAdapter extends RecyclerView.Adapter<NotificationAdapter.NotificationAdapterViewHolder> {

    Context context;
    List<Notification> mData;
    NotificationAdapterCallback callback;
    public NotificationAdapter(Context context, List<Notification> mData) {
        this.context = context;
        this.mData = mData;
        callback =  (NotificationAdapterCallback)context;
    }

    @NonNull
    @Override
    public NotificationAdapterViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.notification_cv_item,parent,false);
        return new NotificationAdapterViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull NotificationAdapterViewHolder holder, int position) {
        final Notification notif= mData.get(position);

        holder.Item.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                callback.onNotificationItemClick(notif);
            }
        });

        if(!notif.getFoto1().equals(""))
        {
            holder.Foto.setVisibility(View.VISIBLE);
            holder.Foto1.setVisibility(View.VISIBLE);
            Glide.with(context).load(notif.getFoto1()).centerCrop().into(holder.Foto1);
        }
        else{
            holder.Foto.setVisibility(View.GONE);
            holder.Foto1.setVisibility(View.GONE);
        }
        if(!notif.getFoto2().equals(""))
        {
            holder.Foto2.setVisibility(View.VISIBLE);
            Glide.with(context).load(notif.getFoto2()).centerCrop().into(holder.Foto2);
        }
        else{
            holder.Foto2.setVisibility(View.GONE);
        }

        if(!notif.getFoto3().equals(""))
        {
            holder.Foto3.setVisibility(View.VISIBLE);
            Glide.with(context).load(notif.getFoto3()).centerCrop().into(holder.Foto3);
        }
        else{
            holder.Foto3.setVisibility(View.GONE);
        }
        holder.Tanggal.setText(notif.getTanggal());
        holder.Notifikasi.setText(notif.getNotifikasi());

        if(notif.getIs_last().equals("Y"))
        {
            holder.Line.setVisibility(View.GONE);
        }
        else{
            holder.Line.setVisibility(View.VISIBLE);
        }

    }

    @Override
    public int getItemCount() {
        return mData.size();
    }

    public static class NotificationAdapterViewHolder extends RecyclerView.ViewHolder{

        LinearLayout Item, Foto, Line;
        ImageView Foto1, Foto2, Foto3;
        TextView Tanggal, Notifikasi;



        public NotificationAdapterViewHolder(@NonNull View itemView) {
            super(itemView);
            Item = itemView.findViewById(R.id.item);
            Foto = itemView.findViewById(R.id.foto);
            Line = itemView.findViewById(R.id.line);
            Foto1 = itemView.findViewById(R.id.foto1);
            Foto2 = itemView.findViewById(R.id.foto2);
            Foto3 = itemView.findViewById(R.id.foto3);
            Tanggal = itemView.findViewById(R.id.tanggal);
            Notifikasi = itemView.findViewById(R.id.notifikasi);

        }
    }

    public  interface NotificationAdapterCallback {
        public void onNotificationItemClick(Notification notif);
    }
}
