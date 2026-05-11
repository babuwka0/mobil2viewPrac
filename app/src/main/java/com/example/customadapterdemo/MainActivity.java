package com.example.customadapterdemo;



import androidx.appcompat.app.AppCompatActivity;


import android.os.Bundle;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;



import org.json.JSONArray;

import org.json.JSONObject;



import java.io.BufferedReader;

import java.io.InputStream;

import java.io.InputStreamReader;

import java.nio.charset.StandardCharsets;

import java.util.ArrayList;



public class MainActivity extends AppCompatActivity {



    UserListAdapter adapter;

    ListView listView;



    @Override

    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);

        listView = findViewById(R.id.list);



        ArrayList<User> users = loadUsersFromAssets("users.json");



        adapter = new UserListAdapter(this, users);

        listView.setAdapter(adapter);



        Button btnName = findViewById(R.id.btn_sort_name);

        Button btnPhone = findViewById(R.id.btn_sort_phone);

        Button btnSex = findViewById(R.id.btn_sort_sex);



        btnName.setOnClickListener(v -> adapter.sortByName());

        btnPhone.setOnClickListener(v -> adapter.sortByPhoneNumber());

        btnSex.setOnClickListener(v -> adapter.sortBySex());

    }



    private ArrayList<User> loadUsersFromAssets(String fileName) {

        ArrayList<User> list = new ArrayList<>();

        try {

            InputStream is = getAssets().open(fileName);

            BufferedReader reader = new BufferedReader(

                    new InputStreamReader(is, StandardCharsets.UTF_8));

            StringBuilder sb = new StringBuilder();

            String line;

            while ((line = reader.readLine()) != null) {

                sb.append(line);

            }

            reader.close();



            JSONArray arr = new JSONArray(sb.toString());

            for (int i = 0; i < arr.length(); i++) {

                JSONObject o = arr.getJSONObject(i);

                String name = o.getString("name");

                String phone = o.getString("phoneNumber");

                Sex sex = Sex.valueOf(o.getString("sex"));

                list.add(new User(name, phone, sex));

            }

        } catch (Exception e) {

            e.printStackTrace();

            Toast.makeText(this, "Ошибка чтения JSON: " + e.getMessage(), Toast.LENGTH_LONG).show();

        }

        return list;

    }

}


