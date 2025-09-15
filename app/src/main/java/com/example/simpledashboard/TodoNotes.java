package com.example.simpledashboard;

import android.annotation.SuppressLint;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.security.PrivateKey;

public class TodoNotes extends AppCompatActivity {
    private static final String CHENNAL_ID = "Message Id";
    private static final int NOTIFICATION_ID = 100;
    private static final  int REQ_CODE = 100;
    ImageView todoBack;
    EditText edtName, edtDate, edtReminder, edtDescription;
    SeekBar seekBar;
    TextView txtSeekBar;
    Button btnSave;

    @SuppressLint({"UseCompatLoadingForDrawables", "ResourceAsColor", "MissingInflatedId"})
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_todo_notes);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        todoBack = findViewById(R.id.btnTodoBack);
        btnSave = findViewById(R.id.btnSave);
        edtName = findViewById(R.id.edtTask);
        edtDate = findViewById(R.id.edtDate);
        edtReminder = findViewById(R.id.edtSetReminder);
        txtSeekBar = findViewById(R.id.txtSeekbar);
        seekBar = findViewById(R.id.setPriority);
        edtDescription = findViewById(R.id.edtDescription);

        int progressValue = seekBar.getProgress();
        txtSeekBar.setText(String.valueOf(progressValue));

        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                txtSeekBar.setText(String.valueOf(progress));
            }
            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {

            }
            @SuppressLint("SetTextI18n")
            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {
                int progress = seekBar.getProgress();

                if (progress >= 0 && progress <= 40){
                    txtSeekBar.setText("LOW");
                } else if (41 <= progress &&  progress <= 80 ) {
                    txtSeekBar.setText("MEDIUM");
                }else {
                    txtSeekBar.setText("HIGH");
                }

            }
        });

        todoBack.setOnClickListener(v -> finish());

        btnSave.setOnClickListener(v -> {

            // Code for Notification
            Drawable drawable = ResourcesCompat.getDrawable(getResources(),R.drawable.practice,null);
            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
            assert bitmapDrawable != null;
            Bitmap largIcon =bitmapDrawable.getBitmap();

            NotificationManager nm =(NotificationManager) getSystemService(NOTIFICATION_SERVICE);
            Notification notification ;

            Intent i = new Intent(getApplicationContext(),MainActivity.class);
            i.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);

            PendingIntent pi = PendingIntent.getActivity(this,REQ_CODE,i,PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);

            //Big Picture style
            Notification.BigPictureStyle bigPictureStyle = new Notification.BigPictureStyle()
                    .bigPicture(((BitmapDrawable) ResourcesCompat.getDrawable(getResources(),R.drawable.learn,null)).getBitmap())
                    .bigLargeIcon(largIcon)
                    .setBigContentTitle("Message sent by simple dashboard app.")
                    .setSummaryText("Message for creating your task successfully!");

            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                notification = new Notification.Builder(this)
                        .setLargeIcon(largIcon)
                        .setSmallIcon(R.drawable.interest)
                        .setContentText("Task Create Successful!")
                        .setSubText("New message from simple Dashoard app.")
                        .setChannelId(CHENNAL_ID)
                        .setContentIntent(pi)
                        .setStyle(bigPictureStyle)
                        .setOngoing(true)
                        .build();

                nm.createNotificationChannel(new NotificationChannel(CHENNAL_ID,"New Channel",NotificationManager.IMPORTANCE_HIGH));

            } else {
                notification = new Notification.Builder(this)
                        .setLargeIcon(largIcon)
                        .setSmallIcon(R.drawable.interest)
                        .setContentText("Task Create Successful!")
                        .setSubText("New message from simple Dashoard app.")
                        .setOngoing(true)
                        .setContentIntent(pi)
                        .setStyle(bigPictureStyle)
                        .build();
            }


            //code for getting value from user
            String taskName = edtName.getText().toString();
            String endDate = edtDate.getText().toString();
            String setReminder =edtReminder.getText().toString();
            String description = edtDescription.getText().toString();

            if (!(taskName.isEmpty() && endDate.isEmpty() && setReminder.isEmpty() && description.isEmpty())){
                Toast.makeText(this, "Your task saved successfully", Toast.LENGTH_SHORT).show();

                nm.notify(NOTIFICATION_ID,notification);

                finish();
            }else {
                Toast.makeText(TodoNotes.this, "Declare a task first", Toast.LENGTH_SHORT).show();
            }
        });

    }
}