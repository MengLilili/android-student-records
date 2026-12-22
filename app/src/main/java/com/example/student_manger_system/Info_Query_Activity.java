package com.example.student_manger_system;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;

import com.example.student_manger_system.database.StudentDBHelper;
import com.example.student_manger_system.entity.Student;
import com.example.student_manger_system.util.ToastUtil;

import java.util.ArrayList;

public class Info_Query_Activity extends AppCompatActivity implements View.OnClickListener {
    EditText ed_query_Student_number,ed_query_Student_name;
    Button btn_query_student_manger,btn_query_all_student_manger;
    ListView Li_query;
    ArrayList<Student> adata;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_info_query);
        ed_query_Student_number = findViewById(R.id.ed_query_Student_number);
        ed_query_Student_name = findViewById(R.id.ed_query_Student_name);
        btn_query_student_manger = findViewById(R.id.btn_query_student_manger);
        btn_query_all_student_manger = findViewById(R.id.btn_query_all_student_manger);
        Li_query = findViewById(R.id.Li_query);
        btn_query_student_manger.setOnClickListener(this);
        btn_query_all_student_manger.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        if (v.getId() == R.id.btn_query_student_manger) {
            String Student_number = ed_query_Student_number.getText().toString();
            String Student_name = ed_query_Student_name.getText().toString();
            shownumData(Student_number, Student_name);
            //Intent intent9 = new Intent(this, Info_Query_Show_Activity.class);
            //startActivity(intent9);
        } else {
            //查询所有学生信息
            Intent intent10 = new Intent(this, Info_Query_Show_Activity.class);
            startActivity(intent10);
        }
    }


    /**
     *根据学号查询单个学生信息 数据并显示
     */
    public void shownumData(String num, String name){
        //1.调用 相关方法  查询数据
        StudentDBHelper studentDBHelper = new StudentDBHelper(this);
        this.adata = studentDBHelper.getStudentnumData(num, name);
        //2.构建列表搜需要的数据源
        ArrayList<String> sdata=new ArrayList<String>();
        for(int i=0;i<this.adata.size();i++){
            //从仓库中 读取 第i条 记录
            Student tem=this.adata.get(i);
            //构建列表 每行显示内容
            String str=tem.getStudentNumber()+"\t\t"+tem.getName()+"\t\t"+tem.getSex()+"\t\t"+tem.getGrader()+"\t\t"+tem.getCollage()+"\t\t"+tem.getMajor();
            //添加数据源
            sdata.add(str);
        }
        //数据源 与 列表 “桥”
        ArrayAdapter adapter=new ArrayAdapter(this, android.R.layout.simple_list_item_1, sdata);
        //设置列表的配置器
        this.Li_query.setAdapter(adapter);
    }
}