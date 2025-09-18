package com.example.nguyen_duy_truong_1150070048;

import android.app.Activity;
import android.os.Bundle;
import android.util.Log;
import android.widget.ListView;
import android.widget.ArrayAdapter;
import android.widget.AdapterView;
import android.view.View;
import android.widget.Toast;
import java.util.List;
import java.util.ArrayList;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        DatabaseHandler db = new DatabaseHandler(this);
        // XÓA TOÀN BỘ CONTACT ĐỂ ĐẢM BẢO KHÔNG BỊ LẶP (lab/demo)
        List<Contact> allContacts = db.getAllContacts();
        for (Contact c : allContacts) {
            db.deleteContact(c);
        }

        // Chỉ thêm dữ liệu mẫu nếu database chưa có dữ liệu
        if (db.getAllContacts().size() == 0) {
            Log.d("Insert: ", "Inserting sample data..");
            db.addContact(new Contact("yến", "9156000000"));
            db.addContact(new Contact("tú", "1704444456"));
            db.addContact(new Contact("hoàng", "9522276222"));
            db.addContact(new Contact("mai", "9533330933"));
        }

        // Đọc tất cả contact
        Log.e("Reading: ", "Reading all contacts..");
        List<Contact> contacts = db.getAllContacts();
        for (Contact cn : contacts) {
            String log = "Id: " + cn.getID() + " ,Name: " + cn.getName() +
                    " ,Phone: " + cn.getPhoneNumber();
            Log.e("Name: ", log);
        }

        // HIỂN THỊ RA LISTVIEW + XÓA BẰNG LONG CLICK
        ListView listView = findViewById(R.id.listView);
        List<String> contactNames = new ArrayList<>();
        for (Contact c : contacts) {
            contactNames.add(c.getName() + " - " + c.getPhoneNumber());
        }
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, contactNames);
        listView.setAdapter(adapter);

        listView.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(AdapterView<?> parent, View view, int position, long id) {
                Contact toDelete = contacts.get(position);
                db.deleteContact(toDelete);
                contacts.remove(position);
                contactNames.remove(position);
                adapter.notifyDataSetChanged();
                Toast.makeText(MainActivity.this, "Đã xóa!", Toast.LENGTH_SHORT).show();
                return true;
            }
        });
    }
}
