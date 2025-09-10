package com.app.note;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.app.note.base.BaseActivity;
import com.app.note.db.UserDbHelper;
import com.app.note.entity.UserInfo;

public class LoginActivity extends BaseActivity {
    private EditText et_username;
    private EditText et_password;
    private CheckBox checkBox;
    private boolean is_login;
    private SharedPreferences mSharePreferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

    }

    @Override
    protected int getLayoutResId() {
        return R.layout.activity_login;
    }

    @Override
    protected void initViews() {
        et_username = findViewById(R.id.et_username);
        et_password = findViewById(R.id.et_password);
        checkBox = findViewById(R.id.checkbox);
    }

    @Override
    protected void setListener() {
        findViewById(R.id.btn_register).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(LoginActivity.this, RegisterActivity.class));
            }
        });

        checkBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                is_login = isChecked;
            }
        });

        findViewById(R.id.btn_login).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String username = et_username.getText().toString();
                String password = et_password.getText().toString();

                if (TextUtils.isEmpty(username) || TextUtils.isEmpty(password)) {
                    Toast.makeText(LoginActivity.this, "请输入用户名或密码！", Toast.LENGTH_SHORT).show();
                } else {
                    UserInfo userInfo = UserDbHelper.getInstance(LoginActivity.this).login(username);
                    if (userInfo != null) {
                        // 如果账号存在，但密码不匹配，就弹出密码错误的提示
                        if (!userInfo.getPassword().equals(password)) {
                            Toast.makeText(LoginActivity.this, "密码错误咯~", Toast.LENGTH_SHORT).show();
                        } else {
                            SharedPreferences.Editor edit = mSharePreferences.edit();
                            edit.putString("username",username);
                            edit.putString("password",password);
                            edit.putBoolean("is_login",is_login);//是否登录
                            edit.commit();
                            //保存用户信息
                            UserInfo.setsUserInfo(userInfo);

                            // 登录成功的情况
                            startActivity(new Intent(LoginActivity.this, MainActivity.class));

                            finish();

                        }
                    } else {
                        Toast.makeText(LoginActivity.this, "该账号尚未注册！", Toast.LENGTH_SHORT).show();
                    }
                }
            }
        });
    }



    @Override
    protected void initData() {

        //获取SharedPreferences实例
        mSharePreferences = getSharedPreferences("user_info",MODE_PRIVATE);

        is_login = mSharePreferences.getBoolean("is_login",false);
        String username = mSharePreferences.getString("username","");
        String password = mSharePreferences.getString("password","");
        if(is_login){
            et_username.setText(username);
            et_password.setText(password);
            checkBox.setChecked(true);
        }
    }
}