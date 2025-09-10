package com.app.note;

import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import com.app.note.base.BaseActivity;
import com.app.note.db.UserDbHelper;
import com.app.note.entity.UserInfo;

public class UpdatePwdActivity extends BaseActivity {
    private EditText et_new_password;
    private EditText et_confirm_password;

    @Override
    protected int getLayoutResId() {
        return R.layout.activity_update_pwd;
    }

    @Override
    protected void initViews() {
        //初始化控件
        et_new_password = findViewById(R.id.et_new_password);
        et_confirm_password = findViewById(R.id.et_confirm_password);

    }

    @Override
    protected void setListener() {

        //返回
        findViewById(R.id.toolbar).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        findViewById(R.id.btn_update_pwd).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String new_pwd = et_new_password.getText().toString();
                String confirm_pwd = et_confirm_password.getText().toString();

                if(TextUtils.isEmpty(new_pwd) || TextUtils.isEmpty(confirm_pwd)){
                    Toast.makeText(UpdatePwdActivity.this, "信息不可为空", Toast.LENGTH_SHORT).show();
                }else if(!new_pwd.equals(confirm_pwd)){
                    Toast.makeText(UpdatePwdActivity.this, "两次输入密码不一致，请再次确认密码！", Toast.LENGTH_SHORT).show();
                }else {
                    UserInfo userInfo = UserInfo.getsUserInfo();
                    if(null!=userInfo){
                        int row = UserDbHelper.getInstance(UpdatePwdActivity.this).updatePwd(userInfo.getUsername(),new_pwd);
                        if(row>0){
                            Toast.makeText(UpdatePwdActivity.this, "密码修改成功！请重新登录~", Toast.LENGTH_SHORT).show();
                            setResult(2000);
                            finish();
                        }else {
                            Toast.makeText(UpdatePwdActivity.this, "修改失败!", Toast.LENGTH_SHORT).show();
                        }
                    }
                }
            }
        });

    }

    @Override
    protected void initData() {

    }
}