package imcs.kubementor.module.home.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;

import java.util.List;

import imcs.kubementor.R;
import imcs.kubementor.app.model.Agenda;

public class AgendaAdapter extends RecyclerView.Adapter<AgendaAdapter.AgendaAdapterViewHolder> {

    Context context;
    List<Agenda> mData;
    AgendaAdapterCallback callback;
    public AgendaAdapter(Context context, List<Agenda> mData) {
        this.context = context;
        this.mData = mData;
        callback =  (AgendaAdapterCallback)context;
    }

    @NonNull
    @Override
    public AgendaAdapterViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.home_cv_agenda,parent,false);
        return new AgendaAdapterViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AgendaAdapterViewHolder holder, int position) {
        final Agenda agenda= mData.get(position);

        holder.Item.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                callback.onAgendaItemClick(agenda);
            }
        });

        if(!agenda.getBanner().equals(""))
        {
            Glide.with(context).load(agenda.getBanner()).centerCrop().into(holder.Banner);
        }

    }

    @Override
    public int getItemCount() {
        return mData.size();
    }

    public static class AgendaAdapterViewHolder extends RecyclerView.ViewHolder{

        LinearLayout Item;
        ImageView Banner;


        public AgendaAdapterViewHolder(@NonNull View itemView) {
            super(itemView);
            Item = itemView.findViewById(R.id.item);
            Banner= itemView.findViewById(R.id.banner);
        }
    }

    public  interface AgendaAdapterCallback {
        public void onAgendaItemClick(Agenda agenda);
    }
}
