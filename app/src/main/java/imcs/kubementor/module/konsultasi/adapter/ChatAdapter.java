package imcs.kubementor.module.konsultasi.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;

import java.util.List;

import imcs.kubementor.R;
import imcs.kubementor.app.model.Chat;
import imcs.kubementor.helper.SessionManager;

public class ChatAdapter extends RecyclerView.Adapter<ChatAdapter.KonsultasiAdapterViewHolder> {

    Context context;
    List<Chat> mData;

    final int MESSAGE_TYPE_TEXT_LEFT =1;
    final int MESSAGE_TYPE_TEXT_RIGHT =2;

    final int MESSAGE_TYPE_IMAGE_LEFT =3;
    final int MESSAGE_TYPE_IMAGE_RIGHT =4;

    String user_id;
    SessionManager  sessionManager;

    public ChatAdapter(Context context, List<Chat> mData) {
        this.context = context;
        this.mData = mData;
        sessionManager = new SessionManager(context);
        this.user_id = sessionManager.getUserID();

    }

    @NonNull
    @Override
    public KonsultasiAdapterViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        if(viewType== MESSAGE_TYPE_TEXT_LEFT){
            view = LayoutInflater.from(context).inflate(R.layout.konsultasi_chat_text_left,parent,false);
        }
        else if(viewType== MESSAGE_TYPE_TEXT_RIGHT){
            view = LayoutInflater.from(context).inflate(R.layout.konsultasi_chat_text_right,parent,false);
        }
        else if(viewType== MESSAGE_TYPE_IMAGE_LEFT){
            view = LayoutInflater.from(context).inflate(R.layout.konsultasi_chat_image_left,parent,false);
        }
        else{
            view = LayoutInflater.from(context).inflate(R.layout.konsultasi_chat_image_right,parent,false);
        }

        return new KonsultasiAdapterViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull KonsultasiAdapterViewHolder holder, int position) {
        Chat chat= mData.get(position);
        String last_message_date = "";
        String last_sender ="xxx";
        if(position>0){
            int i = position - 1;
            Chat last = mData.get(i);
            last_message_date = last.getDate();
            last_sender = last.getSender();
        }



        if(chat.getType().equals("text")){
            holder.MessageText.setText(chat.getMessage());

            if(!chat.getSender_image().equals("")){
                Glide.with(context).load(chat.getSender_image()).centerCrop().into(holder.SenderImage);
            }

            if(chat.getSender().equals(last_sender)){
                holder.cvSenderImage.setVisibility(View.GONE);
            }
            else{
                holder.cvSenderImage.setVisibility(View.VISIBLE);
            }
        }
        else{
            Glide.with(context).load(chat.getMessage()).centerCrop().into(holder.MessageImage);
        }




        holder.MessageTime.setText(chat.getTime());
        holder.MessageDate.setText(chat.getDate());

        if(chat.getDate().equals(last_message_date)){
            holder.MessageDate.setVisibility(View.GONE);
        }
        else{
            holder.MessageDate.setVisibility(View.VISIBLE);
        }
    }

    @Override
    public int getItemCount() {
        return mData.size();
    }

    public static class KonsultasiAdapterViewHolder extends RecyclerView.ViewHolder{

        TextView MessageDate, MessageText, MessageTime;
        ImageView SenderImage, MessageImage;
        CardView cvSenderImage;

        public KonsultasiAdapterViewHolder(@NonNull View itemView) {
            super(itemView);

            try{
                MessageDate = itemView.findViewById(R.id.message_date);
                MessageText = itemView.findViewById(R.id.message_text);
                MessageTime= itemView.findViewById(R.id.message_time);
                SenderImage = itemView.findViewById(R.id.sender_image);
                MessageImage = itemView.findViewById(R.id.message_image);
                cvSenderImage = itemView.findViewById(R.id.cvSenderImage);
            }
            catch (Exception e)
            {

            }
        }
    }

    @Override
    public int getItemViewType(int position) {

        Chat chat = mData.get(position);

        if(chat.getSender().equals(this.user_id)){
            if(chat.getType().equals("text")){
                return MESSAGE_TYPE_TEXT_LEFT;
            }
            else{
                return MESSAGE_TYPE_IMAGE_LEFT;
            }
        }
        else {
            if(chat.getType().equals("text")){
                return MESSAGE_TYPE_TEXT_RIGHT;
            }
            else{
                return MESSAGE_TYPE_IMAGE_RIGHT;
            }
        }

    }
}
