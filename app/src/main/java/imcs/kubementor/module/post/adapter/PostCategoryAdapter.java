package imcs.kubementor.module.post.adapter;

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
import imcs.kubementor.app.model.PostCategory;
import imcs.kubementor.app.model.ProdukKategori;

public class PostCategoryAdapter extends BaseAdapter {
    Context context;
    List<PostCategory> mData, mFilter;

    PostCategoryAdapterCallback callback;

    public PostCategoryAdapter(Context context, List<PostCategory> mData) {
        this.context = context;
        this.mData = mData;
        this.mFilter = mData;
        callback = (PostCategoryAdapterCallback)context;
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

        final PostCategory kategori= mFilter.get(i);
        tvLabel.setText(kategori.getCategory());
        item.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                callback.onSelectedCategory(kategori);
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
            List<PostCategory> temp = new ArrayList<>();
            for(PostCategory kategori: this.mData)
            {
                if(kategori.getCategory().toLowerCase().contains(keyword.toLowerCase()))
                {
                    temp.add(kategori);
                }
            }
            this.mFilter = temp;
        }
        notifyDataSetChanged();
    }

    public interface PostCategoryAdapterCallback {
        public void onSelectedCategory(PostCategory kategori);
    }
}
