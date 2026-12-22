package com.example.student_manger_system;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Toast;

import com.example.student_manger_system.database.ComData;
import com.example.student_manger_system.database.UserDBHelper;
import com.example.student_manger_system.entity.User;

public class Log_in_Activity extends AppCompatActivity implements View.OnClickListener {
    EditText ed_input_User,ed_input_Passward;
    Button btn_log_in,btn_sign_in;
    CheckBox ch_remember_Passward;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_log_in);
        ed_input_User = findViewById(R.id.ed_input_User);
        ed_input_Passward = findViewById(R.id.ed_input_Passward);
        btn_log_in = findViewById(R.id.btn_log_in);
        btn_sign_in = findViewById(R.id.btn_sign_in);
        ch_remember_Passward = findViewById(R.id.ch_remember_Passward);
        //调用方法 读取保存的用户信息
        this.readLoginInfo();
        //添加按钮监听事件
        btn_log_in.setOnClickListener(this);
        btn_sign_in.setOnClickListener(this);
    }
    @Override
    public void onClick(View v) {
        if (v.getId() == R.id.btn_log_in) {
            //点击登录按钮
            loginAction();
        } else {
            //点击注册按钮
            Intent intent1 = new Intent(this, Sign_in_ACtivity.class);
            startActivity(intent1);
        }
    }
    /**
     * 登录按钮功能
     */
    public void loginAction() {
        //1.获取用户输入的用户名与密码
        String name = this.ed_input_User.getText().toString();
        String passward = this.ed_input_Passward.getText().toString();
        //2.判断输入是否为空
        if (name.length() == 0 || passward.length() == 0) {
            Toast.makeText(this, "数据输入不完整，请修改", Toast.LENGTH_LONG).show();
            return;
        }
        //3.调用相关方法进行在用户信息表里查询数据库
        UserDBHelper userDBHelper = new UserDBHelper(this);
        User user_name = userDBHelper.checkUser_exit(name);
        User utem = userDBHelper.checkUser(name, passward);
        //4.处理结果
        if (user_name == null) {
            //如果用户信息表中用户输入错误
            Toast.makeText(this, "用户不存在，请注册！", Toast.LENGTH_LONG).show();
        } else if (utem == null) {
            Toast.makeText(this, "用户密码输入错误，请修改！", Toast.LENGTH_LONG).show();
        } else {
            //如果用户信息表中有用户信息--登录成功--合法用户
            Toast.makeText(this, "用户登录成功！", Toast.LENGTH_LONG).show();
            SharedPreferences sharesave = getSharedPreferences("loginfo", Context.MODE_PRIVATE);
            SharedPreferences.Editor editor = sharesave.edit();
            if (this.ch_remember_Passward.isChecked()) {
                //用户选择了保存用户信息 显示用户名与密码
                editor.putString("uname", name);
                editor.putString("upass", passward);
                //提交
                editor.commit();
            } else {
                //用户未选择保存 清空---或者清空 以保存内容
                editor.clear();
                //只进行显示用户登录过的用户名不显示密码
                editor.putString("uname", name);
                editor.commit();
            }
            //合法用户--登陆成功--跳转到用户使用界面
            ComData.utem = utem;
            Intent intent1 = new Intent(getApplicationContext(), Manger_Menu.class);
            startActivity(intent1);
            //销毁登陆注册界面--返回直接退出
            //this.finish();
        }
    }
    /**
     * 读取保存的用户名 和 密码
     */
    public void readLoginInfo(){
        SharedPreferences sharelogin=getSharedPreferences("loginfo",Context.MODE_PRIVATE);
        //                           ”根据键名进行读取“   “未读取到显示默认的空值”  Context.private
        String uname=sharelogin.getString("uname", "");
        String upass=sharelogin.getString("upass", "");
        //在用户名与密码的框里进行显示读取到的内容
        this.ed_input_User.setText(uname);
        this.ed_input_Passward.setText(upass);
    }
}