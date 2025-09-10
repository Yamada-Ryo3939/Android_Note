package com.app.note;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.app.note.base.BaseActivity;
import com.app.note.db.UserDbHelper;

public class RegisterActivity extends BaseActivity {
    private EditText et_username;
    public EditText et_password;


    @Override
    protected int getLayoutResId() {
        return R.layout.activity_register;
    }

    @Override
    protected void initViews() {
        et_username = findViewById(R.id.et_username);
        et_password = findViewById(R.id.et_password);
    }

    @Override
    protected void setListener() {
        findViewById(R.id.toolbar).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();//回到登陆页面，而不是重新打开一个页面
            }
        });

        findViewById(R.id.btn_register).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String username = et_username.getText().toString();
                String password = et_password.getText().toString();

                //注册业务逻辑
                if(TextUtils.isEmpty(username) || TextUtils.isEmpty(password)){
                    Toast.makeText(RegisterActivity.this, "请输入用户名或密码！", Toast.LENGTH_SHORT).show();
                }else{
                    int row = UserDbHelper.getInstance(RegisterActivity.this).register(username,password,"这是一个默认昵称");
                    if(row>0){
                        Toast.makeText(RegisterActivity.this, "注册成功，快去登录吧！", Toast.LENGTH_SHORT).show();
                        finish();//自动回到登录页面
                    }else{
                        Toast.makeText(RegisterActivity.this, "注册失败咯，请重试~", Toast.LENGTH_SHORT).show();
                    }
                }


                //注册成功
            }
        });
    }


    @Override
    protected void initData() {

    }
}