package imcs.kubementor.module.produk.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.LinearLayout;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.List;

import imcs.kubementor.R;
import imcs.kubementor.app.model.ProdukKategori;

public class KategoriProdukAdapter extends BaseAdapter {
    Context context;
    List<ProdukKategori> mData, mFilter;

    KategoriProdukAdapterCallback callback;

    public KategoriProdukAdapter(Context context, List<ProdukKategori> mData) {
        this.context = context;
        this.mData = mData;
        this.mFilter = mData;
        callback = (KategoriProdukAdapterCallback)context;
    }

    @Override
    public int getCount() {
        return mFilter.size();
    }

    @Override
    public Object getItem(int i) {
        return mFilter.get(i);
    }

    @Override
    public long getItemId(int i) {
        return i;
    }

    @Override
    public View getView(int i, View view, ViewGroup viewGroup) {
        View layout = LayoutInflater.from(context).inflate(R.layout.asset_listview,viewGroup,false);
        TextView tvLabel= (TextView)layout.findViewById(R.id.tvLabel);
        LinearLayout item = (LinearLayout)layout.findViewById(R.id.item);

        final ProdukKategori kategori= mFilter.get(i);
        tvLabel.setText(kategori.getKategori());
        item.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                callback.onSelectedKategori(kategori);
            }
        });

        return layout;
    }

    public void search(String keyword)
    {
        if(keyword.equals(""))
        {
            this.mFilter = this.mData;
        }
        else
        {
            List<ProdukKategori> temp = new ArrayList<>();
            for(ProdukKategori kategori: this.mData)
            {
                if(kategori.getKategori().toLowerCase().contains(keyword.toLowerCase()))
                {
                    temp.add(kategori);
                }
            }
            this.mFilter = temp;
        }
        notifyDataSetChanged();
    }

    public interface KategoriProdukAdapterCallback{
        public void onSelectedKategori(ProdukKategori kategori);
    }
}
