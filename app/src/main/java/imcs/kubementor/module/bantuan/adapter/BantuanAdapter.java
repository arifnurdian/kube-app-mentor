package imcs.kubementor.module.bantuan.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

import imcs.kubementor.R;
import imcs.kubementor.app.model.Bantuan;

public class BantuanAdapter extends RecyclerView.Adapter<BantuanAdapter.BantuanAdapterViewHolder> {

    Context context;
    List<Bantuan> mData;
    BantuanAdapterCallback callback;
    public BantuanAdapter(Context context, List<Bantuan> mData) {
        this.context = context;
        this.mData = mData;
        callback =  (BantuanAdapterCallback)context;
    }

    @NonNull
    @Override
    public BantuanAdapterViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.bantuan_cv_item,parent,false);
        return new BantuanAdapterViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull BantuanAdapterViewHolder holder, int position) {
        final Bantuan bantuan= mData.get(position);

        holder.Item.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                callback.onBantuanItemClick(bantuan);
            }
        });

        holder.Nama.setText(bantuan.getNama());
        holder.Tanggal.setText(bantuan.getTanggal());
        holder.Total.setText(bantuan.getTotal());

    }

    @Override
    public int getItemCount() {
        return mData.size();
    }

    public static class BantuanAdapterViewHolder extends RecyclerView.ViewHolder{

        LinearLayout Item;
        TextView Nama, Tanggal, Total;



        public BantuanAdapterViewHolder(@NonNull View itemView) {
            super(itemView);
            Item = itemView.findViewById(R.id.item);
            Nama= itemView.findViewById(R.id.nama_bantuan);
            Tanggal= itemView.findViewById(R.id.tanggal_bantuan);
            Total= itemView.findViewById(R.id.total_bantuan);

        }
    }

    public  interface BantuanAdapterCallback {
        public void onBantuanItemClick(Bantuan bantuan);
    }
}
