package imcs.kubementor.module.laporan.adapter;

import android.view.View;
import android.widget.ImageView;

import com.smarteist.autoimageslider.SliderViewAdapter;

import imcs.kubementor.R;


public  class SliderVH extends SliderViewAdapter.ViewHolder {
    View itemView;
    ImageView imageViewBackground;


    public SliderVH(View itemView) {
        super(itemView);
        imageViewBackground = itemView.findViewById(R.id.iv_auto_image_slider);

        this.itemView = itemView;
    }
}
