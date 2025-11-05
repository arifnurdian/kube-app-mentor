package imcs.kubementor.module.home.adapter;

import android.content.Context;
import android.os.Build;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;

import java.util.List;

import imcs.kubementor.R;
import imcs.kubementor.app.model.Post;

public class PostAdapter extends RecyclerView.Adapter<PostAdapter.PostAdapterViewHolder> {

    Context context;
    List<Post> mData;
    PostAdapterCallback callback;
    public PostAdapter(Context context, List<Post> mData) {
        this.context = context;
        this.mData = mData;
        callback =  (PostAdapterCallback)context;
    }

    @NonNull
    @Override
    public PostAdapterViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.home_cv_post,parent,false);
        return new PostAdapterViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull PostAdapterViewHolder holder, int position) {
        final Post post = mData.get(position);
        holder.Title.setText(post.getTitle());
        holder.PostDate.setText(post.getPost_date());
        holder.Item.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                callback.onPostItemClick(post);
            }
        });

        holder.Share.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                callback.onPostItemShare(post);
            }
        });

        if(!post.getIcon_url().equals(""))
        {
            Glide.with(context).load(post.getIcon_url()).centerCrop().into(holder.PostIcon);
        }

        if(Build.VERSION.SDK_INT >= Build.VERSION_CODES.N){
            holder.Content.setText(Html.fromHtml(post.getContent(),Html.FROM_HTML_MODE_COMPACT));
        }
        else{
            holder.Content.setText(Html.fromHtml(post.getContent()));
        }

    }

    @Override
    public int getItemCount() {
        return mData.size();
    }

    public static class PostAdapterViewHolder extends RecyclerView.ViewHolder{

        TextView Title, Content, PostDate;
        LinearLayout Item;
        ImageView PostIcon, Share;


        public PostAdapterViewHolder(@NonNull View itemView) {
            super(itemView);
            Title = itemView.findViewById(R.id.post_title);
            Content = itemView.findViewById(R.id.post_content);
            PostDate = itemView.findViewById(R.id.post_date);
            Item = itemView.findViewById(R.id.item);
            PostIcon = itemView.findViewById(R.id.post_icon);
            Share = itemView.findViewById(R.id.share);
        }
    }

    public  interface PostAdapterCallback{
        public void onPostItemClick(Post post);
        public void onPostItemShare(Post post);
    }
}
