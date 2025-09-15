package com.example.simpledashboard;

import android.annotation.SuppressLint;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class EditProfile extends AppCompatActivity {
    ImageView instaLogo, linkedinLogo, whatsappLogo, youtubeLogo;
    TextView btnBackProfile, txtAbhi,txtAbhiBio;

    @SuppressLint({"UseSwitchCompatOrMaterialCode", "MissingInflatedId"})
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_edit_profile);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.llEditPriile), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        btnBackProfile = findViewById(R.id.profileBack);
        txtAbhi = findViewById(R.id.txtAbhi);
        txtAbhiBio = findViewById(R.id.txtAbhiBio);

        instaLogo = findViewById(R.id.instaLogo);
        linkedinLogo = findViewById(R.id.linkdinLogo);
        whatsappLogo = findViewById(R.id.whatsappLogo);
        youtubeLogo = findViewById(R.id.youtubeLogo);

        Switch btnSwitch = findViewById(R.id.btnSwitch);

        btnSwitch.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(@NonNull CompoundButton buttonView, boolean isChecked) {

                LinearLayout llEditPriile = findViewById(R.id.llEditPriile);

                if (isChecked){
                    llEditPriile.setBackgroundColor(getResources().getColor(R.color.onSwitch,null));
                }else {
                    llEditPriile.setBackgroundColor(getResources().getColor(R.color.offSwitch,null));
                }
            }
        });

        btnBackProfile.setOnClickListener(v -> finish());

        instaLogo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String userName = "the_abhi.111";
                Uri uri = Uri.parse("https://www.instagram.com/"+userName);
                Intent iInsta = new Intent(Intent.ACTION_VIEW, uri);
                iInsta.setPackage("com.instagram.android");

                try {
                    startActivity(iInsta);
                } catch (ActivityNotFoundException e) {
                    startActivity(new Intent(Intent.ACTION_VIEW,
                            Uri.parse("https://instagram.com/" + userName)));
                }
            }
        });
        youtubeLogo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String youtubeUsernsme = "@AbhiUmale";
                Uri uri = Uri.parse("https://www.youtube.com/"+youtubeUsernsme);
                Intent iYoutube = new Intent(Intent.ACTION_VIEW,uri);
                iYoutube.setPackage("com.youtube.android");

                try {
                    startActivity(iYoutube);
                }catch (ActivityNotFoundException e){
                    startActivity(new Intent(Intent.ACTION_VIEW,
                            Uri.parse("https://www.youtube.com/" + youtubeUsernsme)));
                }
            }
        });
        linkedinLogo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String linkDinUsername = "abhishek-umale-142358367";
                Uri uri = Uri.parse("https://www.linkedin.com/in/" + linkDinUsername);
                Intent iLinkdin = new Intent(Intent.ACTION_VIEW,uri);
                iLinkdin.setPackage("com.linkedin.android");
                try {
                    startActivity(iLinkdin);
                } catch (ActivityNotFoundException e) {
                    startActivity(new Intent(Intent.ACTION_VIEW,
                            Uri.parse("https://www.linkedin.com/in/"+ linkDinUsername)));
                }
            }
        });
        whatsappLogo.setOnClickListener(new View.OnClickListener() {
            @SuppressLint("QueryPermissionsNeeded")
            @Override
            public void onClick(View v) {
                Intent iWhatsapp = new Intent(Intent.ACTION_SEND);
                iWhatsapp.putExtra(Intent.EXTRA_TEXT,"Can you send me more information about your app");
                iWhatsapp.setType("text/plain");
                iWhatsapp.setPackage("com.whatsapp");
                try{
                    startActivity(iWhatsapp);
                } catch (ActivityNotFoundException e){
                    Toast.makeText(EditProfile.this, "Whatsapp is not installed", Toast.LENGTH_SHORT).show();
                }
            }
        });

    }
}