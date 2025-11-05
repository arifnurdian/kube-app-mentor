package imcs.kubementor.module.post.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;

import java.util.ArrayList;
import java.util.List;

import imcs.kubementor.R;
import imcs.kubementor.app.model.Post;

public class PostAdapter extends RecyclerView.Adapter<PostAdapter.PostAdapterViewHolder> {

    Context context;
    List<Post> mData, mFilter;
    PostAdapterCallback callback;
    public PostAdapter(Context context, List<Post> mData) {
        this.context = context;
        this.mData = mData;
        this.mFilter = mData;
        callback =  (PostAdapterCallback)context;
    }

    @NonNull
    @Override
    public PostAdapterViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.post_cv_item,parent,false);
        return new PostAdapterViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull PostAdapterViewHolder holder, int position) {
        final Post post= mFilter.get(position);

        holder.Item.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                callback.onPostItemClick(post);
            }
        });

        holder.Judul.setText(post.getTitle());
        holder.Author.setText(post.getAuthor());
        holder.Tanggal.setText(post.getPost_date());

        if(!post.getPicture().equals("")){
            Glide.with(context).load(post.getPicture()).centerCrop().into(holder.Picture);
        }

        if(!post.getIcon_url().equals("")){
            Glide.with(context).load(post.getIcon_url()).centerCrop().into(holder.Icon);
        }

        holder.btnShare.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                callback.onSharePost(post);
            }
        });


    }

    public void search(String keyword)
    {
        if(keyword.equals(""))
        {
            this.mFilter = this.mData;
        }
        else
        {
            List<Post> temp = new ArrayList<>();
            for(Post post: this.mData)
            {
                if(post.getTitle().toLowerCase().contains(keyword.toLowerCase()))
                {
                    temp.add(post);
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

    public static class PostAdapterViewHolder extends RecyclerView.ViewHolder{

        LinearLayout Item;
        ImageView Picture, Icon, btnShare;
        TextView Judul, Author, Tanggal;



        public PostAdapterViewHolder(@NonNull View itemView) {
            super(itemView);
            Item = itemView.findViewById(R.id.item);
            Picture = itemView.findViewById(R.id.post_picture);
            Icon = itemView.findViewById(R.id.post_icon);
            btnShare= itemView.findViewById(R.id.btnShare);
            Judul = itemView.findViewById(R.id.post_title);
            Author = itemView.findViewById(R.id.post_author);
            Tanggal = itemView.findViewById(R.id.post_date);

        }
    }

    public  interface PostAdapterCallback {
        public void onPostItemClick(Post post);
        public void onSharePost(Post post);
    }
}
