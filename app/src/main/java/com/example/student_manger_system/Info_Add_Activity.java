package com.example.student_manger_system;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Toast;

import com.example.student_manger_system.database.StudentDBHelper;
import com.example.student_manger_system.entity.Student;
import com.example.student_manger_system.util.ToastUtil;

public class Info_Add_Activity extends AppCompatActivity implements View.OnClickListener, RadioGroup.OnCheckedChangeListener {
    private final static String[] item_major = {"物理与电子工程学院","计算机与科学学院","文学院","音乐学院","美术学院","外国语学院","马克思主义与原理学院","化学与材料学院"};
    EditText ed_input_Student_number,ed_input_student_name,ed_input_student_grade,ed_input_major;
    Button btn_add_student_manger,btn_clear_student_manger;
    Spinner Spinner_select;
    RadioButton Ra_student_man,Ra_student_woman;
    String sex;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_info_add);
        ed_input_Student_number = findViewById(R.id.ed_input_Student_number);
        ed_input_student_name = findViewById(R.id.ed_input_student_name);
        ed_input_student_grade = findViewById(R.id.ed_input_student_grade);
        ed_input_major = findViewById(R.id.ed_input_major);
        btn_add_student_manger = findViewById(R.id.btn_add_student_manger);
        btn_clear_student_manger = findViewById(R.id.btn_clear_student_manger);
        RadioGroup Ra_student_sex = findViewById(R.id.Ra_student_sex);
        Ra_student_man = findViewById(R.id.Ra_student_man);
        Ra_student_woman = findViewById(R.id.Ra_student_woman);
        Spinner_select = findViewById(R.id.Spinner_select);
        // 声明一个下拉列表的数组适配器
        ArrayAdapter<String> dorp = new ArrayAdapter<>(this, R.layout.item_select, item_major);
        Spinner_select.setAdapter(dorp);
        // 设置下拉框默认显示第一项
        Spinner_select.setSelection(0);

        // 给Ra_student_sex设置单选监听器
        Ra_student_sex.setOnCheckedChangeListener(this);

        btn_add_student_manger.setOnClickListener(this);
        btn_clear_student_manger.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        if (v.getId() == R.id.btn_add_student_manger) {
            addaction();
            Intent intent4 = new Intent(this, Manger_Menu.class);
            startActivity(intent4);
            ToastUtil.show(this, "学生信息添加成功");
        } else {

        }
    }

    @Override
    public void onCheckedChanged(RadioGroup group, int checkedId) {
        if (checkedId == R.id.Ra_student_man) {
            sex = "男";
        } else {
            sex = "女";
        }
    }

    private void addaction() {
        //1.获取用户输入的信息
        String Student_number = this.ed_input_Student_number.getText().toString();
        String student_name = this.ed_input_student_name.getText().toString();
        String student_grade = this.ed_input_student_grade.getText().toString();
        String student_collge = this.Spinner_select.getSelectedItem().toString();
        String student_major = this.ed_input_major.getText().toString();
        //2.调用相关 存储添加学生信息
        Student tem = new Student();
        tem.setStudentNumber(Student_number);
        tem.setName(student_name);
        tem.setSex(sex);
        tem.setGrader(student_grade);
        tem.setCollage(student_collge);
        tem.setMajor(student_major);
        StudentDBHelper studentDBHelper=new StudentDBHelper(this);
        long n = studentDBHelper.insert_Student(tem);
        String mes="学生信息添加失败";
        if(n>0){
            mes="学生信息添加成功";
        }
        Toast.makeText(this, mes, Toast.LENGTH_LONG).show();
    }

}