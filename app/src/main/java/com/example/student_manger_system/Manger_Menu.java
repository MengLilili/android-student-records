package com.example.student_manger_system;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.Toast;

import com.example.student_manger_system.util.ToastUtil;

import java.io.IOException;

public class Manger_Menu extends AppCompatActivity implements View.OnClickListener {
    ImageButton Im_info_add,Im_info_delete,Im_info_query,Im_info_update,Im_help,Im_quit;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_manger_menu);
        Im_info_add = findViewById(R.id.Im_info_add);
        Im_info_delete = findViewById(R.id.Im_info_delete);
        Im_info_query = findViewById(R.id.Im_info_query);
        Im_info_update = findViewById(R.id.Im_info_update);
        Im_help = findViewById(R.id.Im_help);
        Im_quit = findViewById(R.id.Im_quit);

        Im_info_add.setOnClickListener(this);
        Im_info_delete.setOnClickListener(this);
        Im_info_query.setOnClickListener(this);
        Im_info_update.setOnClickListener(this);
        Im_help.setOnClickListener(this);
        Im_quit.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        if (v.getId() == R.id.Im_info_add) {
            Intent intent4 = new Intent(this, Info_Add_Activity.class);
            startActivity(intent4);
        } else if (v.getId() == R.id.Im_info_delete) {
            Intent intent6 = new Intent(this, Info_Delete_Activity.class);
            startActivity(intent6);
        } else if (v.getId() == R.id.Im_info_query) {
            Intent intent8 = new Intent(this, Info_Query_Activity.class);
            startActivity(intent8);
        } else if (v.getId() == R.id.Im_info_update) {
            Intent intent13 = new Intent(this, Info_Updata_Activity.class);
            startActivity(intent13);
        } else if (v.getId() == R.id.Im_help) {
            Intent intent15 = new Intent(this, Info_Help_Activity.class);
            startActivity(intent15);
        } else if (v.getId() == R.id.Im_quit) {
            CloseDialog();
        }
    }
    /**
     * @Description 弹出关闭应用的对话窗口
     */
    public void CloseDialog() {
        String tip_title="title",tip_con="conent";
        tip_title="退出登陆";
        tip_con="确定退出登录吗？";
        //创造一个builder的构造器
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        //设置标题、设置消息内容、设置setPositiveButton确定按钮（当点击OK后，new是要去做啥事情）
        builder.setTitle(tip_title)
                .setMessage(tip_con)
                .setPositiveButton("确定", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {
                        //设置需要弹出对话框信息
                        Toast.makeText(Manger_Menu.this,"登录已退出",Toast.LENGTH_SHORT).show();
                        System.exit(0);
                        Intent intent17 = new Intent(getApplicationContext(), Log_in_Activity.class);
                        startActivity(intent17);
                    }
                })
                .setNegativeButton("取消", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {//设置需要弹出对话框信息
                        // Toast.makeText(MainActivity.this,"取消",Toast.LENGTH_SHORT).show();
                    }
                });
        AlertDialog ad = builder.create();
        ad.show();
    }
}