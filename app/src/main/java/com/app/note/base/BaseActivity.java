package com.app.note.base;

import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

public abstract class BaseActivity extends AppCompatActivity {
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);


        setContentView(getLayoutResId());

        initViews();

        setListener();

        initData();
    }

    /**
     * 加载布局文件
     * @return
     */
    protected abstract int getLayoutResId();


    /**
     *
     * 初始化控件
     */
    protected abstract void initViews();


    /**
     *
     * 点击事件
     */
    protected abstract void setListener();

    /**
     *
     * 初始化数据
     */
    protected abstract void initData();
}
