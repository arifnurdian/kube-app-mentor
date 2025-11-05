package imcs.kubementor.module.laporan.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.bumptech.glide.Glide;
import com.smarteist.autoimageslider.SliderViewAdapter;

import java.util.ArrayList;
import java.util.List;

import imcs.kubementor.R;

public class LampiranAdapter extends SliderViewAdapter<SliderVH> {
    private Context context;
    private List<String> list = new ArrayList<>();



    public LampiranAdapter(Context context, List<String> list) {
        this.context = context;
        this.list = list;
    }

    @Override
    public SliderVH onCreateViewHolder(ViewGroup parent) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.laporan_lampiran, null);


        return new SliderVH(view);
    }

    @Override
    public void onBindViewHolder(SliderVH viewHolder, final int position) {
        String lampiran = list.get(position);

        Glide.with(viewHolder.itemView)
                .load(lampiran)
                //.fitCenter()
                .centerCrop()
                .into(viewHolder.imageViewBackground);
        viewHolder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //Toast.makeText(context, "TODO : click " + position, Toast.LENGTH_SHORT).show();
            }
        });


    }

    @Override
    public int getCount() {
        return list.size();
    }


}
