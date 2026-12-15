package com.example.listview; // Keep your existing package name here

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ListView listView = findViewById(R.id.listview);


        ArrayList<String> items = new ArrayList<>();
        items.add("Item 1");
        items.add("Item 2");
        items.add("Item 3");
        items.add("Item 4");
        items.add("Item 11");
        items.add("Item 21");
        items.add("Item 31");
        items.add("Item 41");
        items.add("Item 12");
        items.add("Item 22");
        items.add("Item 32");
        items.add("Item 42");
        items.add("Item 13");
        items.add("Item 23");
        items.add("Item 34");
        items.add("Item 43");
        items.add("Item 14");
        items.add("Item 24");
        items.add("Item 34");
        items.add("Item 44");


        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                items
        );


        listView.setAdapter(adapter);

    }
}
