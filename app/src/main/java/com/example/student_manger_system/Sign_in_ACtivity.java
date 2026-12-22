package com.example.student_manger_system;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.example.student_manger_system.database.UserDBHelper;

public class Sign_in_ACtivity extends AppCompatActivity implements View.OnClickListener {
    EditText ed_input_SignIn_User, ed_input_SignIn_Passward, ed_inputAgain_SignIn_Passward;
    Button btn_log_in;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sign_in);
        ed_input_SignIn_User = findViewById(R.id.ed_input_SignIn_User);
        ed_input_SignIn_Passward = findViewById(R.id.ed_input_SignIn_Passward);
        ed_inputAgain_SignIn_Passward = findViewById(R.id.ed_inputAgain_SignIn_Passward);
        btn_log_in = findViewById(R.id.btn_log_in);
        btn_log_in.setOnClickListener(this);
    }
    @Override
    public void onClick(View v) {
        if (v.getId() == R.id.btn_log_in) {
            //调用保存 方法 -- saveAction
            saveAction();
        }
    }
    private void saveAction() {
        //1.获取
        String name = this.ed_input_SignIn_User.getText().toString();
        String passward = this.ed_input_SignIn_Passward.getText().toString();
        String passward_again = this.ed_inputAgain_SignIn_Passward.getText().toString();
        //2.判断输入是否为空
        if(name.length()==0||passward.length()==0||passward_again.length()==0){
            Toast.makeText(this,"输入数据不完整，请修改",Toast.LENGTH_LONG).show();
            //返回
            return;
        }
        //3.判断密码两次是否一致
        if(!passward.equals(passward_again)){
            //两次密码不一致
            Toast.makeText(this,"两次密码不一致，请修改",Toast.LENGTH_LONG).show();
            //返回
            return;
        }
        //4.调用相关方法 修改 数据库内容
        UserDBHelper userDBHelper=new UserDBHelper(this);
        long n=userDBHelper.insert_user(name, passward);
        if(n>0){
            //添加 --注册成功
            Toast.makeText(this,"新用户注册成功",Toast.LENGTH_LONG).show();
			Log.d("", "n>0");
            //从新用户注册界面进行跳转到用户的登录界面
            Intent intent2 = new Intent(this, Log_in_Activity.class);
            startActivity(intent2);
            //跳转后 进行销毁新用户注册界面
            //this.finish();
        }else{
            //添加--注册失败
            Toast.makeText(this,"新用户注册失败",Toast.LENGTH_LONG).show();
        }
    }
}