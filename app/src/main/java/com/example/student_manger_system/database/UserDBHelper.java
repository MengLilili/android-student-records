package com.example.student_manger_system.database;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

import com.example.student_manger_system.entity.User;

import java.util.ArrayList;
import java.util.List;

public class UserDBHelper{

    SqlitHelper sqlithelper;
    SQLiteDatabase st;
    String  TAG = "UserDBHelper";
    String Table_User = "user_date";
    String COL1="_id";
    String COL2="UserName";
    String COL3="Passward";

    /*
    *创建 user 数据库，执行建表语句
     */
    public UserDBHelper(Context context) {
        //打开数据库
        this.sqlithelper = new SqlitHelper(context);
        //连接数据库，--初始化 管理员
        try {
            // 数据库的写
            this.st = this.sqlithelper.getWritableDatabase();
            this.st = this.sqlithelper.getReadableDatabase();
        } catch (Exception e) {
            // 数据库的读
            this.st = this.sqlithelper.getReadableDatabase();
        }
        String sql="create table if not exists " + Table_User + "(" +
                COL1 + "integer primary key autoincrement , " +
                COL2 + "  vachar(20)," +
                COL3 + "  varchar(20))";


        //建表
        try {
            //通过管理员发送指令
            this.st.execSQL(sql);
        } catch (Exception e) {
            Log.e(TAG,e.toString());
        }
    }
    /*
     *添加 user 数据
     * return n
     */
    public long insert_user(String username, String userpass) {
        ContentValues values = new ContentValues();
        values.put(COL2, username);
        values.put(COL3, userpass);
        long n = this.st.insert(Table_User, null, values);
        Log.d("SingIn", String.valueOf(n));
        return n;
    }
    /*
    *根据用户名 和 密码 --判断用户合法性
    * return utem
     */
    public User checkUser(String name,String pass) {
        User utem = null;
        String sql = "select * from " + Table_User+" where " + COL2 + "=? and " + COL3 + "=?";
        //发送 查询语句进行查询
        Cursor cursor = this.st.rawQuery(sql, new String[]{name, pass});
        //判断 结果集是否有数据
        if(cursor.moveToNext()){
            //取出当前记录
            @SuppressLint("Range") //忽略警告
            int _id = cursor.getInt(cursor.getColumnIndex(COL1));
            //初始化  utem
            utem=new User(); //本句执行 完后 ，utem值不等于null
            //设置属性
            utem.setId(_id);
            utem.setUsername(name);
            utem.setUserpass(pass);
        }
        return utem;
    }
    /*
     *判断用户是否存在
     * return user_exit
     */
    public User checkUser_exit(String name) {
        User user_exit = null;
        String sql="select * from " + Table_User+" where " + COL2 + "=?";
        //发送 查询语句进行查询
        Cursor cursor = this.st.rawQuery(sql, new String[]{name});
        //判断 结果集是否有数据
        if(cursor.moveToNext()){
            //取出当前记录
            @SuppressLint("Range") //忽略警告
            int _id=cursor.getInt(cursor.getColumnIndex(COL1));
            //初始化  utem
            user_exit = new User(); //本句执行 完后 ，utem_exit值不等于null
            //设置属性
            user_exit.setId(_id);
            user_exit.setUsername(name);
        }
        return user_exit;
    }
}
