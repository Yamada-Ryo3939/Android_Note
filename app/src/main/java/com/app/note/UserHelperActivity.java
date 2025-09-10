package com.app.note;

import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.app.note.base.BaseActivity;

public class UserHelperActivity extends BaseActivity {

    @Override
    protected int getLayoutResId() {
        return R.layout.activity_user_helper;
    }

    @Override
    protected void initViews() {


    }

    @Override
    protected void setListener() {
        findViewById(R.id.toolbar).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

    }

    @Override
    protected void initData() {

    }
}