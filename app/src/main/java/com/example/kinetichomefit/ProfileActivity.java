package com.example.kinetichomefit;

import android.app.Activity;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;
import java.io.ByteArrayOutputStream;

public class ProfileActivity extends Activity {

    EditText editTextName, editTextAge, editTextWeight;
    ImageView profileImageView;
    Button btnSaveProfile, btnUploadImage;
    DBHelper dbHelper;

    static final int REQUEST_IMAGE_CAPTURE = 1;
    byte[] imageBytes = null;
    String userEmail;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        editTextName = findViewById(R.id.editTextName);
        editTextAge = findViewById(R.id.editTextAge);
        editTextWeight = findViewById(R.id.editTextWeight);
        profileImageView = findViewById(R.id.profileImageView);
        btnSaveProfile = findViewById(R.id.btnSaveProfile);
        btnUploadImage = findViewById(R.id.btnUploadImage);

        dbHelper = new DBHelper(this);

        userEmail = getIntent().getStringExtra("userEmail");

        // Load profile if exists
        Cursor cursor = dbHelper.getUserProfile(userEmail);
        if (cursor != null && cursor.moveToFirst()) {
            editTextName.setText(cursor.getString(0));
            editTextAge.setText(cursor.getString(1));
            editTextWeight.setText(cursor.getString(2));

            byte[] image = cursor.getBlob(3);
            if (image != null) {
                Bitmap bitmap = BitmapFactory.decodeByteArray(image, 0, image.length);
                profileImageView.setImageBitmap(bitmap);
                imageBytes = image;
            }
        }

        btnUploadImage.setOnClickListener(v -> {
            Intent takePictureIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
            if (takePictureIntent.resolveActivity(getPackageManager()) != null) {
                startActivityForResult(takePictureIntent, REQUEST_IMAGE_CAPTURE);
            }
        });

        btnSaveProfile.setOnClickListener(v -> {
            String name = editTextName.getText().toString();
            String age = editTextAge.getText().toString();
            String weight = editTextWeight.getText().toString();

            if (name.isEmpty() || age.isEmpty() || weight.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            } else {
                boolean success = dbHelper.updateUserProfile(userEmail, name, age, weight, imageBytes);
                if (success) {
                    Toast.makeText(this, "Profile Updated", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(this, "Error updating profile", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == REQUEST_IMAGE_CAPTURE && resultCode == RESULT_OK) {
            Bundle extras = data.getExtras();
            Bitmap imageBitmap = (Bitmap) extras.get("data");
            profileImageView.setImageBitmap(imageBitmap);

            // Convert to byte array
            ByteArrayOutputStream stream = new ByteArrayOutputStream();
            imageBitmap.compress(Bitmap.CompressFormat.PNG, 100, stream);
            imageBytes = stream.toByteArray();
        }
    }
}
