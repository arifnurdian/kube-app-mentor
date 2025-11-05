package imcs.kubementor.module.produk.adapter;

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

public class ItemAdapter extends RecyclerView.Adapter<ItemAdapter.ItemAdapterViewHolder> {

    Context context;
    List<Produk> mData;
    ItemAdapterCallback callback;
    public ItemAdapter(Context context, List<Produk> mData) {
        this.context = context;
        this.mData = mData;
        callback =  (ItemAdapterCallback)context;
    }

    @NonNull
    @Override
    public ItemAdapterViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.produk_cv_item,parent,false);
        return new ItemAdapterViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ItemAdapterViewHolder holder, int position) {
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
        holder.Kategori.setText(produk.getKategori());
        holder.Harga.setText(produk.getHarga());
    }

    @Override
    public int getItemCount() {
        return mData.size();
    }

    public static class ItemAdapterViewHolder extends RecyclerView.ViewHolder{

        LinearLayout Item;
        ImageView Foto;
        TextView NamaProduk, Kategori, Harga;



        public ItemAdapterViewHolder(@NonNull View itemView) {
            super(itemView);
            Item = itemView.findViewById(R.id.item);
            Foto = itemView.findViewById(R.id.foto_produk);
            NamaProduk = itemView.findViewById(R.id.nama_produk);
            Kategori = itemView.findViewById(R.id.kategori_produk);
            Harga = itemView.findViewById(R.id.harga_produk);
        }
    }

    public  interface ItemAdapterCallback {
        public void onProdukItemClick(Produk produk);
    }
}
