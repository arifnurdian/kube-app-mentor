package imcs.kubementor.module.home.adapter;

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
import imcs.kubementor.app.model.Produk;

public class ProdukAdapter extends RecyclerView.Adapter<ProdukAdapter.ProdukAdapterViewHolder> {

    Context context;
    List<Produk> mData;
    ProdukAdapterCallback callback;
    public ProdukAdapter(Context context, List<Produk> mData) {
        this.context = context;
        this.mData = mData;
        callback =  (ProdukAdapterCallback)context;
    }

    @NonNull
    @Override
    public ProdukAdapterViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.home_cv_produk,parent,false);
        return new ProdukAdapterViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ProdukAdapterViewHolder holder, int position) {
        final Produk produk= mData.get(position);

        holder.Item.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                callback.onProdukItemClick(produk);
            }
        });

        if(!produk.getFoto().equals(""))
        {
            Glide.with(context).load(produk.getFoto()).centerCrop().into(holder.Foto);
        }
        holder.NamaProduk.setText(produk.getNama_produk());

    }

    @Override
    public int getItemCount() {
        return mData.size();
    }

    public static class ProdukAdapterViewHolder extends RecyclerView.ViewHolder{

        LinearLayout Item;
        ImageView Foto;
        TextView NamaProduk;


        public ProdukAdapterViewHolder(@NonNull View itemView) {
            super(itemView);
            Item = itemView.findViewById(R.id.item);
            Foto = itemView.findViewById(R.id.foto_produk);
            NamaProduk = itemView.findViewById(R.id.nama_produk);
        }
    }

    public  interface ProdukAdapterCallback {
        public void onProdukItemClick(Produk produk);
    }
}
