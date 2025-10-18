package com.example.editlist;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    EditText etName, etAge;
    Button btnAdd, btnRemove;
    ListView lvStudents;

    ArrayList<String> students;
    ArrayAdapter<String> adapter;
    ArrayList<String> selectedStudents;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etName = findViewById(R.id.etName);
        etAge = findViewById(R.id.etAge);
        btnAdd = findViewById(R.id.btnAdd);
        btnRemove = findViewById(R.id.btnRemove);
        lvStudents = findViewById(R.id.lvStudents);

        students = new ArrayList<>();
        students.add("Иван Петров, 20");
        students.add("Анна Смирнова, 22");

        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_multiple_choice, students);
        lvStudents.setAdapter(adapter);

        selectedStudents = new ArrayList<>();

        lvStudents.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                String selected = students.get(position);
                if (lvStudents.isItemChecked(position)) {
                    selectedStudents.add(selected);
                } else {
                    selectedStudents.remove(selected);
                }
            }
        });

        btnAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name = etName.getText().toString().trim();
                String age = etAge.getText().toString().trim();

                if (name.isEmpty() || age.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Введите имя и возраст", Toast.LENGTH_SHORT).show();
                    return;
                }

                String newStudent = name + ", " + age;
                adapter.add(newStudent);
                adapter.notifyDataSetChanged();

                etName.setText("");
                etAge.setText("");
            }
        });

        btnRemove.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                for (String student : selectedStudents) {
                    adapter.remove(student);
                }
                selectedStudents.clear();
                adapter.notifyDataSetChanged();
            }
        });
    }
}
