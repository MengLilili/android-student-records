package com.example.student_manger_system;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.example.student_manger_system.database.ComData;
import com.example.student_manger_system.database.StudentDBHelper;
import com.example.student_manger_system.util.ToastUtil;

public class Info_Delete_Activity extends AppCompatActivity implements View.OnClickListener {
    EditText ed_delete_Student_number,ed_delete_Student_name;
    Button btn_delete_student_manger;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_info_delete);
        ed_delete_Student_number = findViewById(R.id.ed_delete_Student_number);
        ed_delete_Student_name = findViewById(R.id.ed_delete_Student_name);
        btn_delete_student_manger = findViewById(R.id.btn_delete_student_manger);
        btn_delete_student_manger.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        if (v.getId() == R.id.btn_delete_student_manger) {
            CloseDialog();
            Log.e("delete_Student","onClick");
        }
    }
    /**
     * @Description 弹出关闭应用的对话窗口
     */
    public void CloseDialog() {
        String tip_con="conent";
        tip_con="确定删除学生信息吗？";
        //创造一个builder的构造器
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        //设置标题、设置消息内容、设置setPositiveButton确定按钮（当点击OK后，new是要去做啥事情）
        builder.setMessage(tip_con)
                .setPositiveButton("确定", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {
                        String Student_num = ed_delete_Student_number.getText().toString();
                        String Student_name = ed_delete_Student_name.getText().toString();
                        deleteAction(Student_num,Student_name);
                        //设置需要弹出对话框信息
                        System.exit(0);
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
    /**
     * @Description
     */
    private void deleteAction(String num, String name){
        //调用方法 删除相关信息
        Log.e("delete_Student","delete");
        StudentDBHelper studentDBHelper=new StudentDBHelper(this);
        long n = studentDBHelper.delete_student(num, name);
        String mes = "学生信息删除失败";
        if(n>0){
            mes = "学生信息删除成功";
            Intent intent7 = new Intent(getApplicationContext(), Manger_Menu.class);
            startActivity(intent7);
        }
        Toast.makeText(this, mes, Toast.LENGTH_LONG).show();
    }
}