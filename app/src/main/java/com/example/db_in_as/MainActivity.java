package com.example.db_in_as;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ListView;
import android.widget.SimpleAdapter;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.HashMap;

public class MainActivity extends AppCompatActivity {

    private ListView list;
    private Button btn1;
    private Button btn2;
    private Button btn3;
    private DbHelper helper;
    private SQLiteDatabase db;

    private ArrayList<HashMap<String, String>> select(Integer categoryId) {
        ArrayList<HashMap<String, String>> products = new ArrayList<>();

        Cursor cursor = db.rawQuery(
                "SELECT p.name, p.desc, p.price FROM products p JOIN categories c ON p.cat_id = c.id WHERE c.id = ?",
                new String[]{String.valueOf(categoryId)}
        );

        if (cursor != null) {
            if (cursor.moveToFirst()) {
                do {
                    HashMap<String, String> product = new HashMap<>();
                    product.put("name", cursor.getString(0));
                    product.put("desc", cursor.getString(1));
                    product.put("price", cursor.getString(2) + " руб.");

                    products.add(product);
                } while (cursor.moveToNext());
            }
            cursor.close();
        }
        return products;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        list = findViewById(R.id.list_view);
        btn1 = findViewById(R.id.eat_btn);
        btn2 = findViewById(R.id.clothes_btn);
        btn3 = findViewById(R.id.toys_btn);

        btn1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                helper = new DbHelper(MainActivity.this);
                db = helper.getReadableDatabase();

                ArrayList<HashMap<String, String>> products = select(1);

                SimpleAdapter adapter = new SimpleAdapter(MainActivity.this, products,
                        R.layout.listview_item,
                        new String[]{"name", "desc", "price"},
                        new int[]{R.id.textName, R.id.textDesc, R.id.textPrice});
                list.setAdapter(adapter);

                db.close();
                helper.close();
            }
        });

        btn2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                helper = new DbHelper(MainActivity.this);
                db = helper.getReadableDatabase();

                ArrayList<HashMap<String, String>> products = select(2);

                SimpleAdapter adapter = new SimpleAdapter(MainActivity.this, products,
                        R.layout.listview_item,
                        new String[]{"name", "desc", "price"},
                        new int[]{R.id.textName, R.id.textDesc, R.id.textPrice});
                list.setAdapter(adapter);

                db.close();
                helper.close();
            }
        });

        btn3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                helper = new DbHelper(MainActivity.this);
                db = helper.getReadableDatabase();

                ArrayList<HashMap<String, String>> products = select(3);

                SimpleAdapter adapter = new SimpleAdapter(MainActivity.this, products,
                        R.layout.listview_item,
                        new String[]{"name", "desc", "price"},
                        new int[]{R.id.textName, R.id.textDesc, R.id.textPrice});
                list.setAdapter(adapter);

                db.close();
                helper.close();
            }
        });
    }



}