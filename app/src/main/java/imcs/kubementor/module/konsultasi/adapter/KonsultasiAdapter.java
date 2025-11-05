package imcs.kubementor.module.konsultasi.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.cardview.widget.CardView;

import com.bumptech.glide.Glide;

import java.util.ArrayList;
import java.util.List;

import de.hdodenhof.circleimageview.CircleImageView;
import imcs.kubementor.R;
import imcs.kubementor.app.model.Konsultasi;
import imcs.kubementor.app.model.Post;
import imcs.kubementor.app.model.Sorting;

public class KonsultasiAdapter extends BaseAdapter {

    Context context;
    List<Konsultasi> mData, mFilter;
    KonsultasiAdapterCallback callback;

    public KonsultasiAdapter(Context context, List<Konsultasi> mData) {
        this.context = context;
        this.mData = mData;
        this.mFilter = mData;
        callback = (KonsultasiAdapterCallback)context;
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
        View layout = LayoutInflater.from(context).inflate(R.layout.konsultasi_list,viewGroup,false);
        TextView Nama = layout.findViewById(R.id.nama_kelompok);
        TextView Tanggal = layout.findViewById(R.id.tanggal);
        TextView NumUnread= layout.findViewById(R.id.num_unread);
        LinearLayout item = layout.findViewById(R.id.item);
        CardView Unread = layout.findViewById(R.id.unread);
        CircleImageView Foto = layout.findViewById(R.id.foto);

        final Konsultasi konsultasi = mFilter.get(i);

        if(!konsultasi.getFoto().equals(""))
        {
            Glide.with(context).load(konsultasi.getFoto()).centerCrop().into(Foto);
        }

        Nama.setText(konsultasi.getNama());
        Tanggal.setText(konsultasi.getTanggal());
        if(konsultasi.getUnread()>0)
        {
            NumUnread.setText(String.valueOf(konsultasi.getUnread()));
            Unread.setVisibility(View.VISIBLE);
        }
        else{
            Unread.setVisibility(View.GONE);
        }


        item.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                callback.onItemClick(konsultasi);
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
            List<Konsultasi> temp = new ArrayList<>();
            for(Konsultasi konsultasi: this.mData)
            {
                if(konsultasi.getNama().toLowerCase().contains(keyword.toLowerCase()))
                {
                    temp.add(konsultasi);
                }
            }
            this.mFilter = temp;
        }
        notifyDataSetChanged();
    }

    public interface KonsultasiAdapterCallback {
        void onItemClick(Konsultasi konsultasi);
    }
}
