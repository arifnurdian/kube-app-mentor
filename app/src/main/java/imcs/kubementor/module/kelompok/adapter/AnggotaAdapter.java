package imcs.kubementor.module.kelompok.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import com.bumptech.glide.Glide;

import java.util.List;

import de.hdodenhof.circleimageview.CircleImageView;
import imcs.kubementor.R;
import imcs.kubementor.app.model.Anggota;

public class AnggotaAdapter extends BaseAdapter {
    Context context;
    List<Anggota> mData;


    public AnggotaAdapter(Context context, List<Anggota> mData) {
        this.context = context;
        this.mData = mData;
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
        LayoutInflater inflater = (LayoutInflater)context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        View layout = inflater.inflate(R.layout.kelompok_list_anggota,viewGroup,false);
        CircleImageView Foto = layout.findViewById(R.id.foto);
        TextView Nama = layout.findViewById(R.id.nama_anggota);
        TextView Nik = layout.findViewById(R.id.nik);
        TextView Jabatan = layout.findViewById(R.id.jabatan);

        Anggota anggota = mData.get(i);
        Nama.setText(anggota.getNama());
        Nik.setText(anggota.getNik());
        String jabatan = anggota.getJabatan();
        if(jabatan.equals(null) || jabatan.equals("null") || jabatan=="" || jabatan == null)
        {
            jabatan = "";
        }
        Jabatan.setText(jabatan);

        if(!anggota.getFoto().equals(""))
        {
            Glide.with(context).load(anggota.getFoto()).centerCrop().into(Foto);
        }

        return layout;
    }
}
