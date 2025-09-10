package com.app.note.adapter;

import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.app.note.R;
import com.app.note.entity.NoteInfo;

import java.util.ArrayList;
import java.util.List;

public class NoteListAdapter extends RecyclerView.Adapter<NoteListAdapter.MyHolder> {

    List<NoteInfo> mNoteInfoList = new ArrayList<>();

    public void setmNoteInfoList(List<NoteInfo> mNoteInfoList) {
        this.mNoteInfoList = mNoteInfoList;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public MyHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.note_list_item, parent, false);
        return new MyHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MyHolder holder, int position) {
        //绑定数据
        NoteInfo noteInfo = mNoteInfoList.get(position);

        //设置数据
        holder.tv_note_create_time.setText(noteInfo.getNote_create_time());
        holder.tv_note_content.setText(noteInfo.getNote_content());
        holder.tv_note_title.setText(noteInfo.getNote_title());

        //取月份
        String[] split = noteInfo.getNote_create_time().split("-");
        holder.tv_date.setText(split[1]);
        holder.tv_month.setText("/"+split[2]);

        if(noteInfo.getNote_is_top() == 1){
            holder.iv_not_top.setVisibility(View.VISIBLE);
            Typeface typeface = Typeface.create(Typeface.DEFAULT,Typeface.BOLD);
            holder.tv_note_title.setTypeface(typeface);
            holder.tv_note_content.setTypeface(typeface);
        }else{
            holder.iv_not_top.setVisibility(View.GONE);

            Typeface typeface = Typeface.create(Typeface.DEFAULT,Typeface.NORMAL);
            holder.tv_note_title.setTypeface(typeface);
            holder.tv_note_content.setTypeface(typeface);
        }
//---------------------------修改的点-------------------------------
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(null != mOnItemClickListener){
                    int adapterPosition = holder.getAdapterPosition(); // 获取适配器中的最新位置
                    NoteInfo noteInfo = mNoteInfoList.get(adapterPosition); // 根据最新位置获取数据
                    mOnItemClickListener.onItemClick(adapterPosition, noteInfo);
                }
            }
        });

        holder.iv_more.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (null != mOnItemClickListener) {
                    int currentPosition = holder.getAdapterPosition(); // 获取当前适配器位置
                    if (currentPosition != RecyclerView.NO_POSITION) { // 确保位置有效
                        mOnItemClickListener.onMore(currentPosition, noteInfo);
                    }
                }
            }
        });
    }

    @Override
    public int getItemCount() {
        return mNoteInfoList.size();
    }

    static class MyHolder extends RecyclerView.ViewHolder{

        TextView tv_note_title;
        TextView tv_note_content;
        TextView tv_note_create_time;
        ImageView iv_more;
        TextView tv_date;
        TextView tv_month;
        ImageView iv_not_top;


        public MyHolder(@NonNull View itemView) {
            super(itemView);
            tv_note_title = itemView.findViewById(R.id.tv_note_title);
            tv_note_content = itemView.findViewById(R.id.tv_note_content);
            tv_note_create_time = itemView.findViewById(R.id.tv_note_create_time);
            tv_note_content = itemView.findViewById(R.id.tv_note_content);
            iv_more = itemView.findViewById(R.id.iv_more);
            iv_not_top = itemView.findViewById(R.id.iv_not_top);
            tv_date = itemView.findViewById(R.id.tv_date);
            tv_month = itemView.findViewById(R.id.tv_month);
        }
    }

    private  onItemClickListener mOnItemClickListener;

    public void setOnItemClickListener(onItemClickListener onItemClickListener) {
        mOnItemClickListener = onItemClickListener;
    }

    public interface onItemClickListener{
        void onItemClick(int position,NoteInfo noteInfo);

        //回调
        void onMore(int position,NoteInfo noteInfo);
    }
}
