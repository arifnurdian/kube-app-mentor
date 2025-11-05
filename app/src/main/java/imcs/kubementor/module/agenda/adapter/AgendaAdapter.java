package imcs.kubementor.module.agenda.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

import imcs.kubementor.R;
import imcs.kubementor.app.model.Agenda;

public class AgendaAdapter extends RecyclerView.Adapter<AgendaAdapter.AgendaAdapterViewHolder> {

    Context context;
    List<Agenda> mData, mFilter;
    AgendaAdapterCallback callback;
    public AgendaAdapter(Context context, List<Agenda> mData) {
        this.context = context;
        this.mData = mData;
        this.mFilter = mData;
        callback =  (AgendaAdapterCallback)context;
    }

    @NonNull
    @Override
    public AgendaAdapterViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.agenda_cv_item,parent,false);
        return new AgendaAdapterViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AgendaAdapterViewHolder holder, int position) {
        final Agenda agenda= mFilter.get(position);

        holder.Item.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                callback.onAgendaItemClick(agenda);
            }
        });

        holder.Nama.setText(agenda.getName());
        holder.Tanggal.setText(agenda.getTanggal());
        holder.Status.setText(agenda.getStatus());

        if(agenda.getStatus().equals("Selesai")){
            holder.Line.setBackgroundColor(context.getResources().getColor(R.color.gray));
            holder.Nama.setTextColor(context.getResources().getColor(R.color.gray));
            holder.Status.setTextColor(context.getResources().getColor(R.color.gray));
            holder.Status.setBackgroundColor(context.getResources().getColor(R.color.white_gray));
        }
        else{
            holder.Line.setBackgroundColor(context.getResources().getColor(R.color.colorPrimary));
            holder.Nama.setTextColor(context.getResources().getColor(R.color.colorPrimary));
            holder.Status.setTextColor(context.getResources().getColor(R.color.colorPrimary));
            holder.Status.setBackgroundColor(context.getResources().getColor(R.color.white_green));
        }



    }

    public void search(String keyword)
    {
        if(keyword.equals(""))
        {
            this.mFilter = this.mData;
        }
        else
        {
            List<Agenda> temp = new ArrayList<>();
            for(Agenda agenda: this.mData)
            {
                if(agenda.getName().toLowerCase().contains(keyword.toLowerCase()))
                {
                    temp.add(agenda);
                }
            }
            this.mFilter = temp;
        }
        notifyDataSetChanged();
    }

    @Override
    public int getItemCount() {
        return mFilter.size();
    }

    public static class AgendaAdapterViewHolder extends RecyclerView.ViewHolder{

        LinearLayout Item, Line;
        TextView Nama, Tanggal, Status;


        public AgendaAdapterViewHolder(@NonNull View itemView) {
            super(itemView);
            Item = itemView.findViewById(R.id.item);
            Line = itemView.findViewById(R.id.line);
            Nama= itemView.findViewById(R.id.nama_agenda);
            Tanggal = itemView.findViewById(R.id.tanggal_agenda);
            Status = itemView.findViewById(R.id.status_agenda);
        }
    }

    public  interface AgendaAdapterCallback {
        public void onAgendaItemClick(Agenda agenda);
    }
}
