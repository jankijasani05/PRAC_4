package com.example.prac_4;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    EditText itembox;
    Button addbutton;
    ListView listview;
    ArrayList<String> items = new ArrayList<>();
    ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        itembox = findViewById(R.id.itembox);
        addbutton = findViewById(R.id.addbutton);
        listview = findViewById(R.id.listview);

        items.add("Apple");
        items.add("Banana");
        items.add("Mango");

        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, items);
        listview.setAdapter(adapter);

        addbutton.setOnClickListener(v -> {
            String text = itembox.getText().toString();
            if (text.isEmpty()) {
                Toast.makeText(MainActivity.this, "Please type something", Toast.LENGTH_SHORT).show();
                return;
            }
            items.add(text);
            adapter.notifyDataSetChanged();
            itembox.setText("");
        });

        listview.setOnItemClickListener((parent, view, position, id) -> {
            String selected = items.get(position);
            Toast.makeText(MainActivity.this, "You selected " + selected, Toast.LENGTH_SHORT).show();
        });

        listview.setOnItemLongClickListener((parent, view, position, id) -> {
            String removed = items.get(position);
            items.remove(position);
            adapter.notifyDataSetChanged();
            Toast.makeText(MainActivity.this, removed + " deleted", Toast.LENGTH_SHORT).show();
            return true;
        });
    }
}