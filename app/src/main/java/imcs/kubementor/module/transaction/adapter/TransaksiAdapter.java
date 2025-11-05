package imcs.kubementor.module.transaction.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.LinearLayout;
import android.widget.TextView;

import java.util.List;

import imcs.kubementor.R;
import imcs.kubementor.app.model.Transaksi;

public class TransaksiAdapter extends BaseAdapter {
    Context context;
    List<Transaksi> mData;
    TransaksiAdapterCallback callback;

    public TransaksiAdapter(Context context, List<Transaksi> mData) {
        this.context = context;
        this.mData = mData;
        callback = (TransaksiAdapterCallback) context;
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
        View layout = LayoutInflater.from(context).inflate(R.layout.transaction_listview,viewGroup,false);

        LinearLayout item = (LinearLayout)layout.findViewById(R.id.item);

        TextView Flag = layout.findViewById(R.id.flag);
        TextView Nama = layout.findViewById(R.id.nama_transaksi);
        TextView Jumlah = layout.findViewById(R.id.jumlah_transaksi);
        TextView Tanggal = layout.findViewById(R.id.tanggal_transaksi);

        final Transaksi trx= mData.get(i);


        item.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                callback.onSelectTrx(trx);
            }
        });

        Nama.setText(trx.getNama());
        Jumlah.setText(trx.getTotal());
        Tanggal.setText(trx.getTanggal());

        if(trx.getJenis().equals("pemasukan")){
            Flag.setBackground(context.getResources().getDrawable(R.drawable.button_primary));
        }
        else{
            Flag.setBackground(context.getResources().getDrawable(R.drawable.button_green));
        }

        return layout;
    }

    public interface TransaksiAdapterCallback {
        void onSelectTrx(Transaksi trx);
    }
}
