package com.app.note.fragment;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.Toast;

import com.app.note.NoteDetailActivity;
import com.app.note.R;
import com.app.note.adapter.SearchListAdapter;
import com.app.note.base.BaseFragment;
import com.app.note.db.NoteDbHelper;
import com.app.note.entity.NoteInfo;

import java.util.List;

public class SearchFragment extends BaseFragment {
    private EditText et_search;
    private SearchListAdapter mListAdapter;
    private RecyclerView recyclerview;
    private LinearLayoutCompat ll_empty;


    @Override
    protected int getLayoutResId() {
        return R.layout.fragment_search;
    }

    @Override
    protected void initView() {
        et_search = rootView.findViewById(R.id.et_search);
        ll_empty = rootView.findViewById(R.id.ll_empty);
        recyclerview = rootView.findViewById(R.id.recyclerview);

        //初始化适配器
        mListAdapter = new SearchListAdapter();
        //设置适配器
        recyclerview.setAdapter(mListAdapter);
        //mListAdapter点击跳转详情页
        mListAdapter.setOnItemClickListener(new SearchListAdapter.onItemClickListener() {
            @Override
            public void onItemClick(int position, NoteInfo noteInfo) {
                Intent intent = new Intent(getActivity(), NoteDetailActivity.class);
                intent.putExtra("noteInfo",noteInfo);
                startActivity(intent);
            }
        });

    }

    @Override
    protected void setListener() {
        rootView.findViewById(R.id.btn_search).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String content = et_search.getText().toString();
                if(TextUtils.isEmpty(content)){
                    Toast.makeText(getActivity(),"搜索内容不能为空哦！",Toast.LENGTH_SHORT).show();
                }else{
                    List<NoteInfo> noteInfoList = NoteDbHelper.getInstance(getActivity()).searchNote(content);

                    if(null!=mListAdapter){
                        mListAdapter.setmNoteInfoList(noteInfoList);
                    }

                    if(noteInfoList.size() == 0){
                        ll_empty.setVisibility(View.VISIBLE);
                    } else{
                        ll_empty.setVisibility(View.GONE);
                    }

                }
            }
        });

    }

    @Override
    protected void initData() {

    }
}