package imcs.kubementor.module.home.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

import imcs.kubementor.R;
import imcs.kubementor.app.model.Summary;

public class SummaryAdapter extends RecyclerView.Adapter<SummaryAdapter.SummaryAdapterViewHolder> {

    Context context;
    List<Summary> mData;
    SummaryAdapterCallback callback;

    public SummaryAdapter(Context context, List<Summary> mData) {
        this.context = context;
        this.mData = mData;

        callback = (SummaryAdapterCallback) context;
    }

    @NonNull
    @Override
    public SummaryAdapterViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.home_cv_summary,parent,false);
        return new SummaryAdapterViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull SummaryAdapterViewHolder holder, int position) {
        final Summary summary = mData.get(position);
        holder.Label.setText(summary.getLabel());
        holder.Amount.setText(summary.getAmount());
        if(summary.getType().equals("produk"))
        {
            holder.Item.setBackgroundColor(context.getResources().getColor(R.color.orange));
        }
        else{
            holder.Item.setBackgroundColor(context.getResources().getColor(R.color.colorPrimary));
        }

        holder.Item.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                callback.onSummaryClick(summary);
            }
        });
    }

    @Override
    public int getItemCount() {
        return mData.size();
    }

    public static class SummaryAdapterViewHolder extends RecyclerView.ViewHolder{

        TextView Label, Amount, Detail;
        LinearLayout Item;


        public SummaryAdapterViewHolder(@NonNull View itemView) {
            super(itemView);
            Label = itemView.findViewById(R.id.txtLabel);
            Amount = itemView.findViewById(R.id.txtAmount);
            Detail = itemView.findViewById(R.id.btnDetail);
            Item = itemView.findViewById(R.id.item);
        }
    }

    public interface SummaryAdapterCallback{
        public void onSummaryClick(Summary summary);
    }
}
