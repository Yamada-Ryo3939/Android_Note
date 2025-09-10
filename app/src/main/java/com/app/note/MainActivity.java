package com.app.note;

import android.os.Bundle;
import android.view.MenuItem;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.FragmentTransaction;

import com.app.note.base.BaseActivity;
import com.app.note.fragment.HomeFragment;
import com.app.note.fragment.MineFragment;
import com.app.note.fragment.SearchFragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends BaseActivity {
    private HomeFragment mHomeFragment;
    private SearchFragment mSearchFragment;
    private MineFragment mMineFragment;
    private BottomNavigationView mbottomNavigationView;
    @Override
    protected int getLayoutResId() {
        return R.layout.activity_main;
    }

    @Override
    protected void initViews() {
        mbottomNavigationView = findViewById(R.id.bottomNavigationView);
    }

    @Override
    protected void setListener() {

        mbottomNavigationView.setOnNavigationItemSelectedListener(new BottomNavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                if(item.getItemId() == R.id.home){
                    selectedFragment(0);
                }else if(item.getItemId() == R.id.search){
                    selectedFragment(1);
                }else{
                    selectedFragment(2);
                }
                return true;
            }
        });

    }

    @Override
    protected void initData() {


        selectedFragment(0);
    }

    private void selectedFragment(int position) {
        //获取fragmentManager管理器
        FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();
        hideFragment(transaction);
        if (position == 0) {
            if (mHomeFragment == null) {
                mHomeFragment = new HomeFragment();
                transaction.add(R.id.content, mHomeFragment);
            } else {
                transaction.show(mHomeFragment);
            }
        } else if (position == 1) {
            if (mSearchFragment == null) {
                mSearchFragment = new SearchFragment();
                transaction.add(R.id.content, mSearchFragment);
            } else {
                transaction.show(mSearchFragment);

            }
        } else {
            if (mMineFragment == null) {
                mMineFragment = new MineFragment();
                transaction.add(R.id.content, mMineFragment);
            } else {
                transaction.show(mMineFragment);
            }
        }

        //最后设置提交     注意：这句话一定不能少！！！！！！
        transaction.commit();

    }


    private void hideFragment(FragmentTransaction fragmentTransaction) {
        if (mHomeFragment != null) {
            fragmentTransaction.hide(mHomeFragment);
        }
        if (mMineFragment != null) {
            fragmentTransaction.hide(mMineFragment);
        }
        if (mSearchFragment != null) {
            fragmentTransaction.hide(mSearchFragment);
        }

    }
}