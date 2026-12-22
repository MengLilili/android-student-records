package com.example.student_manger_system.database;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

import com.example.student_manger_system.entity.Student;

import java.util.ArrayList;

public class StudentDBHelper {
    SqlitHelper sqlitHelper;
    SQLiteDatabase st;
    String Table_student="Student_data";
    String COL1="_id";
    String COL2="StudentNumber";
    String COL3="Name";
    String COL4="sex";
    String COL5="grader";
    String COL6="collage";
    String COL7="major";

    public StudentDBHelper(Context context) {
        //打开数据库
        this.sqlitHelper = new SqlitHelper(context);
        //连接数据库，--初始化 管理员
        try {
            // 数据库的写
            this.st = this.sqlitHelper.getWritableDatabase();
            this.st = this.sqlitHelper.getReadableDatabase();
        } catch (Exception e) {
            // 数据库的读
            this.st = this.sqlitHelper.getReadableDatabase();
        }
        String sql=" create table if not exists " + Table_student + "(" +
                COL1 + " integer primary key autoincrement , " +
                COL2 + "  varchar(10)," +
                COL3 + "  varchar(10)," +
                COL4 + "  varchar(10)," +
                COL5 + "  varchar(10)," +
                COL6 + "  varchar(100) ," +
                COL7 + "  varchar(200) )";
        try {
            this.st.execSQL(sql);
        } catch (Exception e) {
            Log.e("StudentDBHelper",e.toString());
        }

    }
    /*
     *添加 student 数据
     * return n
     */
    public long insert_Student(Student tem){
        ContentValues values=new ContentValues();
        values.put(COL2, tem.getStudentNumber());
        values.put(COL3, tem.getName());
        values.put(COL4, tem.getSex());
        values.put(COL5, tem.getGrader());
        values.put(COL6, tem.getCollage());
        values.put(COL7, tem.getMajor());
        long n = this.st.insert(Table_student, null, values);
        this.free();
        return n;
    }
    /*
     *删除 student 数据
     * return n
     */
    public long delete_student(String Student_number, String Student_name){
        long n=this.st.delete(Table_student, COL2 + "=? and " + COL3 + "=?", new String[]{Student_number, Student_name});
        Log.d("Student","delete");
        this.st.close();
        this.sqlitHelper.close();
        return n;
    }
    /*
     *查询所有 student 数据
     * return n
     */
    public ArrayList<Student> getStudentData(){
        ArrayList<Student> adata = new ArrayList<Student>();
        //查询所有学生信息
        String sql="select * from  " + Table_student;
        //管理员发送查询指令
        Cursor cursor=this.st.rawQuery(sql, null);
        //从结果中逐条取出相关记录
        while(cursor.moveToNext()){
            //查询成功取出记录
            @SuppressLint("Range")
            int id=cursor.getInt(cursor.getColumnIndex(COL1));
            @SuppressLint("Range")
            String num = cursor.getString(cursor.getColumnIndex(COL2));
            @SuppressLint("Range")
            String name = cursor.getString(cursor.getColumnIndex(COL3));
            @SuppressLint("Range")
            String sex = cursor.getString(cursor.getColumnIndex(COL4));
            @SuppressLint("Range")
            String grader = cursor.getString(cursor.getColumnIndex(COL5));
            @SuppressLint("Range")
            String collage = cursor.getString(cursor.getColumnIndex(COL6));
            @SuppressLint("Range")
            String major = cursor.getString(cursor.getColumnIndex(COL7));
            //创建一个学生的对象，初始化学生的相关bean
            Student tem=new Student();
            //用初始化的字段进行设置相关的信息
            tem.setId(id);
            tem.setStudentNumber(num);
            tem.setName(name);
            tem.setSex(sex);
            tem.setGrader(grader);
            tem.setCollage(collage);
            tem.setMajor(major);
            //将相关的数据进行添加到初始化的学生信息表相关存储中
            adata.add(tem);
        }
        cursor.close();//关闭查询
        this.st.close();//关闭管理员命令
        this.sqlitHelper.close();//关闭数据库连接
        return adata;
    }
    /**
     *查询 student 数据
     * return n
     */
    public ArrayList<Student> getStudentnumData(String Student_num, String Student_name){
        ArrayList<Student> adata=new ArrayList<Student>();
        //根据用户输入的学号和姓名进行查询
        String sql="select * from  " + Table_student+"  where " + COL2 + "=? and " + COL3 + "=?";
        //管理员发送查询指令
        Cursor cursor=this.st.rawQuery(sql, new  String[]{Student_num, Student_name});
        //从结果中逐条取出相关记录
        if(cursor.moveToNext()){
            //查询成功取出记录
            @SuppressLint("Range")
            int id=cursor.getInt(cursor.getColumnIndex(COL1));
            @SuppressLint("Range")
            String num = cursor.getString(cursor.getColumnIndex(COL2));
            @SuppressLint("Range")
            String name = cursor.getString(cursor.getColumnIndex(COL3));
            @SuppressLint("Range")
            String sex = cursor.getString(cursor.getColumnIndex(COL4));
            @SuppressLint("Range")
            String grader = cursor.getString(cursor.getColumnIndex(COL5));
            @SuppressLint("Range")
            String collage = cursor.getString(cursor.getColumnIndex(COL6));
            @SuppressLint("Range")
            String major = cursor.getString(cursor.getColumnIndex(COL7));
            //创建一个学生的对象，初始化学生的相关bean
            Student tem = new Student();
            //用初始化的字段进行设置相关的信息
            tem.setId(id);
            tem.setStudentNumber(num);
            tem.setName(name);
            tem.setSex(sex);
            tem.setGrader(grader);
            tem.setCollage(collage);
            tem.setMajor(major);
            //将相关的数据进行添加到初始化的学生信息表相关存储中
            adata.add(tem);
        }
        cursor.close();
        this.st.close();
        this.sqlitHelper.close();
        return adata;
    }
    /*
     *修改 student 数据
     * return n
     */
    public long update_student(Student tem){
        ContentValues values = new ContentValues();
        //
        values.put(COL2, tem.getStudentNumber());
        values.put(COL3, tem.getName());
        values.put(COL4, tem.getSex());
        values.put(COL5, tem.getGrader());
        values.put(COL6, tem.getCollage());
        values.put(COL7, tem.getMajor());
        //
        long n=this.st.update(Table_student, values, COL2 + "=?", new String[]{String.valueOf(tem.getStudentNumber())});
        this.free();
        return n;
    }
    private void free() {
        this.st.close();
        this.sqlitHelper.close();
    }
    public  static void main(String args[]){
//			AddStudentInfoDao adao=new AddStudentInfoDao();
    }
}
