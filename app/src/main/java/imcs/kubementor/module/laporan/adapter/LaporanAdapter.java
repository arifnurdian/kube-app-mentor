package imcs.kubementor.module.laporan.adapter;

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
import imcs.kubementor.app.model.Laporan;

public class LaporanAdapter extends RecyclerView.Adapter<LaporanAdapter.AgendaAdapterViewHolder> {

    Context context;
    List<Laporan> mData;
    LaporanAdapterCallback callback;
    public LaporanAdapter(Context context, List<Laporan> mData) {
        this.context = context;
        this.mData = mData;
        callback =  (LaporanAdapterCallback)context;
    }

    @NonNull
    @Override
    public AgendaAdapterViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.laporan_cv_riwayat,parent,false);
        return new AgendaAdapterViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AgendaAdapterViewHolder holder, int position) {
        final Laporan laporan= mData.get(position);

        holder.Item.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                callback.onLaporanItemClick(laporan);
            }
        });

        holder.Judul.setText(laporan.getJudul());
        holder.Tanggal.setText(laporan.getTanggal());
        holder.Kelompok.setText(laporan.getKelompok());

    }

    @Override
    public int getItemCount() {
        return mData.size();
    }

    public static class AgendaAdapterViewHolder extends RecyclerView.ViewHolder{

        LinearLayout Item;
        TextView Judul, Tanggal, Kelompok;
        ImageView Flag;


        public AgendaAdapterViewHolder(@NonNull View itemView) {
            super(itemView);
            Item = itemView.findViewById(R.id.item);
            Judul= itemView.findViewById(R.id.judul_laporan);
            Tanggal= itemView.findViewById(R.id.tanggal_laporan);
            Kelompok= itemView.findViewById(R.id.nama_kelompok);
            Flag = itemView.findViewById(R.id.flag);
        }
    }

    public  interface LaporanAdapterCallback {
        public void onLaporanItemClick(Laporan laporan);
    }
}
