package imcs.kubementor.module.monitoring.adapter;

import android.content.Context;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;

import java.util.ArrayList;
import java.util.List;

import de.hdodenhof.circleimageview.CircleImageView;
import imcs.kubementor.R;
import imcs.kubementor.app.model.Kelompok;

public class MonitoringAdapter extends RecyclerView.Adapter<MonitoringAdapter.MonitoringAdapterViewHolder> {

    Context context;
    List<Kelompok> mData, mFilter;
    MonitoringAdapterCallback callback;
    public MonitoringAdapter(Context context, List<Kelompok> mData) {
        this.context = context;
        this.mData = mData;
        this.mFilter = mData;
        callback =  (MonitoringAdapterCallback)context;
    }

    @NonNull
    @Override
    public MonitoringAdapterViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.home_cv_kelompok,parent,false);
        return new MonitoringAdapterViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MonitoringAdapterViewHolder holder, int position) {
        final Kelompok kelompok= mFilter.get(position);

        holder.Item.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                callback.onKelompokClick(kelompok);
            }
        });


        holder.Nama.setText(kelompok.getNama());
        holder.Alamat.setText(kelompok.getAlamat());
        holder.Anggota.setText(kelompok.getAnggota());
        holder.Keuangan.setText(kelompok.getP_saldo()+"%");
        holder.Kategori.setText(kelompok.getKategori());
        if(!kelompok.getFoto().equals(""))
        {
            Glide.with(context).load(kelompok.getFoto()).centerCrop().into(holder.Foto);
        }
        int saldo = Integer.parseInt(kelompok.getP_saldo());
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
            holder.progress.setProgress(saldo,true);
        }
        else{
            holder.progress.setProgress(saldo);
        }

        if(saldo < 50)
        {
            DrawableCompat.setTint(holder.progress.getProgressDrawable(),context.getResources().getColor(R.color.orange));
        }


    }

    public void search(String keyword)
    {
        if(keyword.equals(""))
        {
            this.mFilter = this.mData;
        }
        else
        {
            List<Kelompok> temp = new ArrayList<>();
            for(Kelompok kelompok: this.mData)
            {
                if(kelompok.getNama().toLowerCase().contains(keyword.toLowerCase()))
                {
                    temp.add(kelompok);
                }
            }
            this.mFilter = temp;
        }
        notifyDataSetChanged();
    }

    @Override
    public int getItemCount() {
        return mFilter.size();
    }

    public static class MonitoringAdapterViewHolder extends RecyclerView.ViewHolder{

        LinearLayout Item;

        TextView Nama, Alamat, Anggota,  Keuangan, Kategori;
        CircleImageView Foto;
        ProgressBar progress;


        public MonitoringAdapterViewHolder(@NonNull View view) {
            super(view);
            Item = view.findViewById(R.id.item);
            Nama = view.findViewById(R.id.nama_kelompok);
            Alamat= view.findViewById(R.id.alamat);
            Anggota = view.findViewById(R.id.jumlah_anggota);
            Keuangan= view.findViewById(R.id.sisa_keuangan);
            Kategori = view.findViewById(R.id.nama_kategori);
            Foto = view.findViewById(R.id.foto_kelompok);
            progress = view.findViewById(R.id.progress_keuangan);

        }
    }

    public  interface MonitoringAdapterCallback {
        public void onKelompokClick(Kelompok kelompok);
    }
}
