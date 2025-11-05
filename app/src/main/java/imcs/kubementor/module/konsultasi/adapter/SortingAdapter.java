package imcs.kubementor.module.konsultasi.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.LinearLayout;
import android.widget.TextView;

import java.util.List;

import imcs.kubementor.R;
import imcs.kubementor.app.model.Sorting;

public class SortingAdapter extends BaseAdapter {

    Context context;
    List<Sorting> mData;
    SortingAdapterCallback callback;

    public SortingAdapter(Context context, List<Sorting> mData) {
        this.context = context;
        this.mData = mData;
        callback = (SortingAdapterCallback)context;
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
        TextView tvSorting = (TextView)layout.findViewById(R.id.tvLabel);
        LinearLayout item = (LinearLayout)layout.findViewById(R.id.item);

        final Sorting sorting = mData.get(i);
        tvSorting.setText(sorting.getDescription());

        item.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                callback.onSelectSort(sorting);
            }
        });
        return layout;
    }

    public interface SortingAdapterCallback{
        void onSelectSort(Sorting sorting);
    }
}
