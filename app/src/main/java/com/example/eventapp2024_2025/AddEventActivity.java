package com.example.eventapp2024_2025;

import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.provider.MediaStore;
import android.widget.ArrayAdapter;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.ViewModelProvider;

import com.example.eventapp2024_2025.databinding.ActivityAddEventBinding;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class AddEventActivity extends AppCompatActivity {

    ActivityAddEventBinding binding;
    MyViewModel viewModel;
    Bitmap eventPhoto;
    Date eventDate;
    int userId;
    List<Category> categories = new ArrayList<>();
    boolean categoriesAdded = false;

    private final ActivityResultLauncher<Intent> launcher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            new ActivityResultCallback<ActivityResult>() {
                @Override
                public void onActivityResult(ActivityResult o) {
                    if (o.getResultCode() == RESULT_OK && o.getData() != null && o.getData().getExtras() != null) {
                        eventPhoto = (Bitmap) o.getData().getExtras().get("data");
                        if (eventPhoto != null) {
                            binding.eventPhotoIv.setImageBitmap(eventPhoto);
                        }
                    }
                }
            });

    private final ActivityResultLauncher<Intent> galleryLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            new ActivityResultCallback<ActivityResult>() {
                @Override
                public void onActivityResult(ActivityResult o) {
                    if (o.getResultCode() == RESULT_OK && o.getData() != null && o.getData().getData() != null) {
                        try {
                            InputStream input = getContentResolver().openInputStream(o.getData().getData());
                            Bitmap bitmap = BitmapFactory.decodeStream(input);
                            if (input != null) {
                                input.close();
                            }
                            if (bitmap != null) {
                                eventPhoto = bitmap;
                                binding.eventPhotoIv.setImageBitmap(eventPhoto);
                            }
                        } catch (Exception e) {
                            Toast.makeText(AddEventActivity.this, "Error loading image", Toast.LENGTH_SHORT).show();
                        }
                    }
                }
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding = ActivityAddEventBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        viewModel = new ViewModelProvider(this).get(MyViewModel.class);
        userId = getIntent().getIntExtra("userId", -1);

        if (userId <= 0) {
            Toast.makeText(this, "User not found", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        binding.backIv.setOnClickListener(v -> {
            finish();
        });

        binding.chooseImageBt.setOnClickListener(v -> {
            AlertDialog.Builder builder = new AlertDialog.Builder(AddEventActivity.this);
            builder.setTitle("Choose Photo");
            builder.setMessage("Select image source");
            builder.setCancelable(false);

            builder.setPositiveButton("Camera", new DialogInterface.OnClickListener() {
                @Override
                public void onClick(DialogInterface dialogInterface, int i) {
                    Intent intent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
                    launcher.launch(intent);
                }
            });

            builder.setNegativeButton("Gallery", new DialogInterface.OnClickListener() {
                @Override
                public void onClick(DialogInterface dialogInterface, int i) {
                    Intent intent = new Intent(Intent.ACTION_PICK);
                    intent.setType("image/*");
                    galleryLauncher.launch(intent);
                }
            });

            builder.setNeutralButton("Cancel", null);
            builder.show();
        });

        binding.dateBt.setText("Use Today's Date");
        binding.dateBt.setOnClickListener(v -> {
            eventDate = new Date();
            binding.dateBt.setText(eventDate.toString());
        });

        viewModel.getAllCategories().observe(this, categoryList -> {
            if (categoryList != null) {
                categories = categoryList;
                if (categories.isEmpty() && !categoriesAdded) {
                    categoriesAdded = true;
                    viewModel.insertCategory(new Category("Technology"));
                    viewModel.insertCategory(new Category("Education"));
                    viewModel.insertCategory(new Category("Sports"));
                }

                ArrayList<String> names = new ArrayList<>();
                for (Category category : categories) {
                    names.add(category.getCategoryName());
                }
                ArrayAdapter<String> adapter = new ArrayAdapter<>(AddEventActivity.this,
                        android.R.layout.simple_spinner_item, names);
                adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
                binding.categorySp.setAdapter(adapter);
            }
        });

        binding.saveEventBt.setOnClickListener(v -> {
            String title = binding.titleEt.getText().toString().trim();
            String location = binding.locationEt.getText().toString().trim();
            String price = binding.priceEt.getText().toString().trim();
            String tickets = binding.ticketsEt.getText().toString().trim();
            String description = binding.descriptionEt.getText().toString().trim();

            if (title.isEmpty() || location.isEmpty() || price.isEmpty()
                    || tickets.isEmpty() || description.isEmpty()) {
                Toast.makeText(this, "Fill All Fields", Toast.LENGTH_SHORT).show();
            } else if (eventPhoto == null) {
                Toast.makeText(this, "Choose Event Image", Toast.LENGTH_SHORT).show();
            } else if (eventDate == null) {
                Toast.makeText(this, "Select Event Date", Toast.LENGTH_SHORT).show();
            } else if (categories.isEmpty() || binding.categorySp.getSelectedItemPosition() < 0) {
                Toast.makeText(this, "Select Category", Toast.LENGTH_SHORT).show();
            } else {
                try {
                    double ticketPrice = Double.parseDouble(price);
                    int numberOfTickets = Integer.parseInt(tickets);
                    if (ticketPrice < 0 || numberOfTickets <= 0) {
                        Toast.makeText(this, "Invalid Price or Tickets", Toast.LENGTH_SHORT).show();
                    } else {
                        int categoryId = categories.get(binding.categorySp.getSelectedItemPosition()).getCategoryId();
                        if (eventPhoto.getWidth() > 500 || eventPhoto.getHeight() > 500) {
                            int width = eventPhoto.getWidth();
                            int height = eventPhoto.getHeight();
                            if (width >= height) {
                                height = Math.max(1, (int) (height * (500.0 / width)));
                                width = 500;
                            } else {
                                width = Math.max(1, (int) (width * (500.0 / height)));
                                height = 500;
                            }
                            eventPhoto = Bitmap.createScaledBitmap(eventPhoto, width, height, true);
                        }
                        Event event = new Event(title, location, eventDate, userId,
                                ticketPrice, description, categoryId, eventPhoto,
                                binding.virtualSwitch.isChecked(), numberOfTickets);
                        viewModel.insertEvent(event);
                        finish();
                    }
                } catch (NumberFormatException e) {
                    Toast.makeText(this, "Enter Valid Numbers", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}
