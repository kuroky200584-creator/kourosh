package ir.kourosh.kourosh;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView rvContacts;
    private ContactsAdapter adapter;
    private List<Contact> contactList;
    private FloatingActionButton fabAdd;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 초기 سازی لیست
        contactList = new ArrayList<>();

        // پیدا کردن ویوها
        rvContacts = findViewById(R.id.rvContacts);
        fabAdd = findViewById(R.id.fabAdd);

        // تنظیم آداپتر و RecyclerView
        adapter = new ContactsAdapter(contactList);
        rvContacts.setLayoutManager(new LinearLayoutManager(this));
        rvContacts.setAdapter(adapter);

        // پیاده‌سازی Listener برای حذف
        adapter.setOnDeleteClickListener(position -> {
            // اینجا مخاطب حذف می‌شود
            adapter.removeItem(position);
            Toast.makeText(MainActivity.this, "Contact Deleted", Toast.LENGTH_SHORT).show();
        });

        // کلیک دکمه اضافه کردن برای نمایش Dialog
        fabAdd.setOnClickListener(v -> showAddContactDialog());
    }

    private void showAddContactDialog() {
        // ساختن دیالوگ
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        LayoutInflater inflater = getLayoutInflater();
        View dialogView = inflater.inflate(R.layout.dialog_add_contact, null);
        builder.setView(dialogView);

        EditText etName = dialogView.findViewById(R.id.etName);
        EditText etPhoneNumber = dialogView.findViewById(R.id.etPhoneNumber);

        builder.setTitle("Add New Contact")
                .setPositiveButton("Add", (dialog, which) -> {
                    String name = etName.getText().toString();
                    String number = etPhoneNumber.getText().toString();

                    if (!name.isEmpty() && !number.isEmpty()) {
                        // اضافه کردن مخاطب جدید
                        Contact newContact = new Contact(name, number);
                        adapter.addItem(newContact);
                    } else {
                        Toast.makeText(MainActivity.this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                    }
                })
                .setNegativeButton("Cancel", (dialog, which) -> dialog.cancel());

        builder.show();
    }
}