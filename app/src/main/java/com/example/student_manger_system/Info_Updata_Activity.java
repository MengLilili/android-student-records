package com.example.student_manger_system;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Toast;

import com.example.student_manger_system.database.ComData;
import com.example.student_manger_system.database.StudentDBHelper;
import com.example.student_manger_system.entity.Student;
import com.example.student_manger_system.util.ToastUtil;

import java.util.ArrayList;

public class Info_Updata_Activity extends AppCompatActivity implements View.OnClickListener, RadioGroup.OnCheckedChangeListener {
    private final static String[] update_item_major = {"物理与电子工程学院","计算机与科学学院","文学院","音乐学院",
            "美术学院","外国语学院","马克思主义与原理学院","化学与材料学院"};
    EditText ed_update_Student_number,ed_update_Student_name,ed_update_student_grade,ed_update_major;
    Button btn_find_old_info,btn_update_student_manger;
    Spinner Spinner_updata_select;
    RadioButton Ra_update_student_man,Ra_update_student_woman;
    ArrayList<Student> adata;
    String sex;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_info_updata);
        ed_update_Student_number = findViewById(R.id.ed_update_Student_number);
        ed_update_Student_name = findViewById(R.id.ed_update_Student_name);
        ed_update_student_grade = findViewById(R.id.ed_update_student_grade);
        ed_update_major = findViewById(R.id.ed_update_major);
        btn_find_old_info = findViewById(R.id.btn_find_old_info);
        btn_update_student_manger = findViewById(R.id.btn_update_student_manger);
        btn_find_old_info.setOnClickListener(this);
        btn_update_student_manger.setOnClickListener(this);
        RadioGroup Ra_upadte_student_sex = findViewById(R.id.Ra_upadte_student_sex);
        Ra_update_student_man = findViewById(R.id.Ra_update_student_man);
        Ra_update_student_woman = findViewById(R.id.Ra_update_student_woman);
        Spinner_updata_select = findViewById(R.id.Spinner_updata_select);
        // 声明一个下拉列表的数组适配器
        ArrayAdapter<String> update_dorp = new ArrayAdapter<>(this, R.layout.item_select, update_item_major);
        Spinner_updata_select.setAdapter(update_dorp);
        // 设置下拉框默认显示第一项
        Spinner_updata_select.setSelection(0);
        // 给Ra_upadte_student_sex设置单选监听器
        Ra_upadte_student_sex.setOnCheckedChangeListener(this);

    }
    @Override
    public void onClick(View v) {
        if (v.getId() == R.id.btn_update_student_manger) {
            Log.d("update", "update");
            update_student();
            Intent intent14 = new Intent(this, Manger_Menu.class);
            startActivity(intent14);
        } else {
            this.showOldStudentData();
        }
    }

    @Override
    public void onCheckedChanged(RadioGroup group, int checkedId) {
        if (checkedId == R.id.Ra_update_student_man) {
            sex = "男";
        } else {
            sex = "女";
        }
    }
    /**
     * 从公共数据区 获取数据并显示
     */
    private void showOldStudentData(){
        //获取存储的数据
        StudentDBHelper studentDBHelper = new StudentDBHelper(this);
        this.adata = studentDBHelper.getStudentData();
        Student tem = null;
        for(int i=0;i<this.adata.size();i++){
            //从仓库中读取第i条记录
            tem = this.adata.get(i);
        }
        ComData.item = tem;
        //显示获取的数据
        this.ed_update_Student_number.setText(tem.getStudentNumber());
        this.ed_update_Student_name.setText(tem.getName());

        this.ed_update_student_grade.setText(tem.getGrader());
        if(tem.getSex().equals("男"))
        {
            Ra_update_student_man.setChecked(true);
        }
        else
        {
            Ra_update_student_woman.setChecked(true);
        }
        int n=0;
        String select = tem.getCollage();
        if (select.equals("物理与电子工程学院")){
            n=0;
        } else if(select.equals("计算机与科学学院")){
            n=1;
        } else if(select.equals("文学院")){
            n=2;
        } else if(select.equals("音乐学院")){
            n=3;
        } else if(select.equals("美术学院")){
            n=4;
        } else if(select.equals("外国语学院")){
            n=5;
        } else if(select.equals("化学与材料学院")){
            n=6;
        } else{
            n=7;
        }
        this.Spinner_updata_select.setSelection(n);
        this.ed_update_major.setText(tem.getMajor());
    }
    /**
     * 保存学生信息按钮事件功能
     */
    private void update_student(){
        //1.获取用户输入的信息（用户修改的信息）
        String num = this.ed_update_Student_number.getText().toString();
        String name = this.ed_update_Student_name.getText().toString();
        String grade = this.ed_update_student_grade.getText().toString();
        String collage = this.Spinner_updata_select.getSelectedItem().toString();
        String major = this.ed_update_major.getText().toString();
        //修改公共数据库相关信息
        ComData.item.setStudentNumber(num);
        ComData.item.setName(name);
        ComData.item.setSex(sex);
        ComData.item.setGrader(grade);
        ComData.item.setCollage(collage);
        ComData.item.setMajor(major);
        //调用 相关方法 修改数据库
        StudentDBHelper studentDBHelper = new StudentDBHelper(this);
        long n = studentDBHelper.update_student(ComData.item);
        //根据结果显示
        String mes = "学生信息修改失败";
        if(n>0){
            mes="学生信息修改成功";
        }
        Toast.makeText(this, mes, Toast.LENGTH_LONG).show();
    }
}