package com.app.note.fragment;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;


import androidx.annotation.Nullable;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import com.app.note.AboutActivity;
import com.app.note.LoginActivity;
import com.app.note.R;
import com.app.note.UpdatePwdActivity;
import com.app.note.UserHelperActivity;
import com.app.note.base.BaseFragment;
import com.app.note.entity.UserInfo;


public class MineFragment extends BaseFragment {
    private TextView tv_username;
    private TextView tv_nickname;



    @Override
    protected int getLayoutResId() {
        return R.layout.fragment_mine;
    }

    @Override
    protected void initView() {
        tv_username = rootView.findViewById(R.id.tv_username);
        tv_nickname = rootView.findViewById(R.id.tv_nickname);

    }

    @Override
    protected void setListener() {

        rootView.findViewById(R.id.btn_edit_pwd).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getActivity(), UpdatePwdActivity.class);
                startActivityForResult(intent,2000);
            }
        });

        //清理缓存就是弹出一个弹窗
        rootView.findViewById(R.id.btn_clean).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(getActivity(), "清理完成！", Toast.LENGTH_SHORT).show();
            }
        });

        //使用帮助
        rootView.findViewById(R.id.btn_helper).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(getActivity(), UserHelperActivity.class));
            }
        });

        rootView.findViewById(R.id.btn_about).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(getActivity(), AboutActivity.class));
            }
        });

        rootView.findViewById(R.id.btn_exit).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                new AlertDialog.Builder(getContext())
                        .setTitle("提示：")
                        .setMessage("确定要退出登录吗?")
                        .setNegativeButton("取消", new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {

                            }
                        }).setPositiveButton("确定", new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                //打开登录界面
                                Intent intent = new Intent(getActivity(),LoginActivity.class);
                                startActivity(intent);
                                Toast.makeText(getActivity(), "退出登录成功！", Toast.LENGTH_SHORT).show();
                                //退出登录的逻辑
                                getActivity().finish();
                            }
                        }).show();
            }
        });

    }

    @Override
    protected void initData() {
        UserInfo userInfo = UserInfo.getsUserInfo();
        if(null!=userInfo){
            tv_username.setText(userInfo.getUsername());
            tv_nickname.setText(userInfo.getNickname());
        }

    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if(resultCode == 2000){
            Intent intent = new Intent(getActivity(), LoginActivity.class);
            startActivity(intent);
            getActivity().finish();
        }
    }
}