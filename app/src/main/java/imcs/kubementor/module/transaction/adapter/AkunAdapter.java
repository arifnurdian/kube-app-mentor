package imcs.kubementor.module.transaction.adapter;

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

import java.util.ArrayList;
import java.util.List;

import imcs.kubementor.R;
import imcs.kubementor.app.model.Akun;

public class AkunAdapter extends RecyclerView.Adapter<AkunAdapter.AdapterViewHolder> {

    Context context;
    List<Akun> mData, mFilter;
    AkunAdapterCallback callback;
    public AkunAdapter(Context context, List<Akun> mData) {
        this.context = context;
        this.mData = mData;
        this.mFilter = mData;
        callback =  (AkunAdapterCallback)context;
    }

    @NonNull
    @Override
    public AdapterViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.transaction_cv_akun,parent,false);
        return new AdapterViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AdapterViewHolder holder, int position) {
        final Akun akun= mFilter.get(position);

        holder.Item.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                callback.onAkunItemClick(akun);
            }
        });

        holder.Nama.setText(akun.getNama_akun());
        holder.Deskripsi.setText(akun.getDeskripsi());

        if(akun.getJenis().equals("pemasukan"))
        {
            Glide.with(context).load(R.drawable.ic_circle_primary).into(holder.Flag);
        }
        else{
            Glide.with(context).load(R.drawable.ic_circle_green).into(holder.Flag);
        }
    }

    @Override
    public int getItemCount() {
        return mFilter.size();
    }

    public void search(String keyword)
    {
        if(keyword.equals(""))
        {
            this.mFilter = this.mData;
        }
        else
        {
            List<Akun> temp = new ArrayList<>();
            for(Akun akun: this.mData)
            {
                if(akun.getNama_akun().toLowerCase().contains(keyword.toLowerCase()) || akun.getDeskripsi().toLowerCase().contains(keyword.toLowerCase()))
                {
                    temp.add(akun);
                }
            }
            this.mFilter = temp;
        }
        notifyDataSetChanged();
    }

    public static class AdapterViewHolder extends RecyclerView.ViewHolder{

        LinearLayout Item;
        TextView Nama, Deskripsi;
        ImageView Flag;


        public AdapterViewHolder(@NonNull View itemView) {
            super(itemView);
            Item = itemView.findViewById(R.id.item);
            Nama= itemView.findViewById(R.id.nama_akun);
            Deskripsi= itemView.findViewById(R.id.deskripsi);
            Flag = itemView.findViewById(R.id.flag);
        }
    }

    public  interface AkunAdapterCallback {
        public void onAkunItemClick(Akun akun);
    }
}
