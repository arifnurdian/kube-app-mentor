package imcs.kubementor.module.monitoring.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.LinearLayout;
import android.widget.TextView;

import java.util.List;

import imcs.kubementor.R;
import imcs.kubementor.app.model.KelompokKategori;
import imcs.kubementor.app.model.Sorting;

public class KategoriAdapter extends BaseAdapter {

    Context context;
    List<KelompokKategori> mData;
    KategoriAdapterCallback callback;

    public KategoriAdapter(Context context, List<KelompokKategori> mData) {
        this.context = context;
        this.mData = mData;
        callback = (KategoriAdapterCallback)context;
    }

    @Override
    public int getCount() {
        return mData.size();
    }

    @Override
    public Object getItem(int i) {
        return mData.get(i);
    }

    @Override
    public long getItemId(int i) {
        return i;
    }

    @Override
    public View getView(int i, View view, ViewGroup viewGroup) {
        View layout = LayoutInflater.from(context).inflate(R.layout.asset_listview,viewGroup,false);
        TextView tvKategori= (TextView)layout.findViewById(R.id.tvLabel);
        LinearLayout item = (LinearLayout)layout.findViewById(R.id.item);

        final KelompokKategori kategori= mData.get(i);
        tvKategori.setText(kategori.getKategori());

        item.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                callback.onSelectKategori(kategori);
            }
        });
        return layout;
    }

    public interface KategoriAdapterCallback {
        void onSelectKategori(KelompokKategori kategori);
    }
}
