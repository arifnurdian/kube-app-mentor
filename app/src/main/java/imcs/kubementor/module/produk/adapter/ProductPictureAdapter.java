package imcs.kubementor.module.produk.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import com.bumptech.glide.Glide;
import com.smarteist.autoimageslider.SliderViewAdapter;

import java.util.ArrayList;
import java.util.List;

import imcs.kubementor.R;
import imcs.kubementor.app.model.ProductPicture;

public class ProductPictureAdapter extends SliderViewAdapter<ProductPictureAdapter.SliderAdapterVH> {
    private Context context;
    private List<ProductPicture> productPictures = new ArrayList<>();



    public ProductPictureAdapter(Context context, List<ProductPicture> list) {
        this.context = context;
        this.productPictures = list;
    }

    @Override
    public SliderAdapterVH onCreateViewHolder(ViewGroup parent) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.product_picture, null);


        return new SliderAdapterVH(view);
    }

    @Override
    public void onBindViewHolder(SliderAdapterVH viewHolder, final int position) {
        ProductPicture productPicture = productPictures.get(position);

        Glide.with(viewHolder.itemView)
                .load(productPicture.getImageUrl())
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
        return productPictures.size();
    }

    class SliderAdapterVH extends SliderViewAdapter.ViewHolder {
        View itemView;
        ImageView imageViewBackground;


        public SliderAdapterVH(View itemView) {
            super(itemView);
            imageViewBackground = itemView.findViewById(R.id.iv_auto_image_slider);

            this.itemView = itemView;
        }
    }
}
