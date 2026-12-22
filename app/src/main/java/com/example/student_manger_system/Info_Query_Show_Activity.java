package com.example.student_manger_system;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.ImageButton;
import android.widget.ListView;
import android.widget.TextView;

import com.example.student_manger_system.database.StudentDBHelper;
import com.example.student_manger_system.entity.Student;

import java.util.ArrayList;

public class Info_Query_Show_Activity extends AppCompatActivity implements View.OnClickListener {
    ImageButton Im_query_return_menu;
    ListView Li_query_show;
    ArrayList<Student> adata;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_info_query_show);
        Im_query_return_menu = findViewById(R.id.Im_query_return_menu);
        Li_query_show = findViewById(R.id.Li_query_show);
        Im_query_return_menu.setOnClickListener(this);
        showData();
    }
    @Override
    public void onClick(View v) {
        if (v.getId() == R.id.Im_query_return_menu) {
            Intent intent11 = new Intent(this, Manger_Menu.class);
            startActivity(intent11);
        }
    }
    /**
     *查询所有学生信息 数据表并显示
     */
    private void showData(){
        //1.调用 相关方法  插寻数据
        StudentDBHelper studentDBHelper = new StudentDBHelper(this);
        this.adata = studentDBHelper.getStudentData();
        //2.构建列表搜需要的数据源
        ArrayList<String> sdata = new ArrayList<String>();
        for(int i=0;i<this.adata.size();i++){
            //从仓库中读取第i条记录
            Student tem = this.adata.get(i);
            //构建列表 每行显示内容
            String str = tem.getStudentNumber()+"\t\t"+tem.getName()+"\t\t"+tem.getSex()+"\t\t"+tem.getGrader()+"\t\t"+tem.getCollage()+"\t\t"+tem.getMajor();
            //添加数据源
            sdata.add(str);
        }
        //数据源 与 列表 “桥”
        ArrayAdapter adapter=new ArrayAdapter(this, android.R.layout.simple_list_item_1, sdata);
        //设置列表的配置器
        this.Li_query_show.setAdapter(adapter);
    }
}