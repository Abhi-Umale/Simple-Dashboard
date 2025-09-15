package com.example.simpledashboard;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {
    private static final String ROOT_FRAGMENT_TAG ="root_fragment";
    ImageView imgBackArrow, imgShare;
    Button btnTodoList, btnEdtProfile;
    LinearLayout contribute, practice, learn, interest, help, setting;
    BottomNavigationView bnView;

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

        imgBackArrow = findViewById(R.id.imgBackArrow);
        imgShare = findViewById(R.id.imgShare);

        btnTodoList = findViewById(R.id.btn1Txt);
        btnEdtProfile = findViewById(R.id.btn2Txt);

        contribute = findViewById(R.id.btnContribute);
        practice = findViewById(R.id.btnPractice);
        learn = findViewById(R.id.btnLearn);
        interest = findViewById(R.id.btnInterest);
        help = findViewById(R.id.btnHelp);
        setting = findViewById(R.id.btnSetting);

        bnView = findViewById(R.id.bnView);


        imgBackArrow.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finishAffinity();
            }
        });

        imgShare.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent iShare = new Intent(Intent.ACTION_SEND   );
                iShare.setType("text/plain");
                iShare.putExtra(Intent.EXTRA_TEXT,"Hello Welcome to My Application, Please Share this message to your friends and connect my app.");
                startActivity(Intent.createChooser(iShare,"Share Via"));
            }
        });

        ToDoList();
        EdtProfile();

        //Code for bottom navigation.

        bnView.setOnNavigationItemSelectedListener(new BottomNavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem menuItem) {
                loadFrag(new HomeFragment(),0);

                int id = menuItem.getItemId();

                if (id == R.id.bnHome){
                    loadFrag(new HomeFragment(),1);
                } else if (id == R.id.bnSearch) {
                    loadFrag(new SearchFragment(),1);
                } else if (id == R.id.bnTasks){
                    loadFrag(new TasksFragment(),1);
                } else {  //Profile
                    loadFrag(new ProfileFragment(),1);
                }

                return true;
            }
        });

    }

    public void ToDoList(){
        btnTodoList.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent iTodoNotes = new Intent(MainActivity.this, TodoNotes.class);
                startActivity(iTodoNotes);
            }
        });
    }

    public void EdtProfile(){
        btnEdtProfile.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent iEditProfile = new Intent(MainActivity.this, EditProfile.class);
                startActivity(iEditProfile);
            }
        });
    }

    public void loadFrag(Fragment fragment, int flag){
        FragmentManager fm = getSupportFragmentManager();
        FragmentTransaction ft = fm.beginTransaction();
        if (flag == 0){
            ft.add(R.id.Container,fragment);
            fm.popBackStack(ROOT_FRAGMENT_TAG,FragmentManager.POP_BACK_STACK_INCLUSIVE);
            ft.addToBackStack(ROOT_FRAGMENT_TAG);
        } else {
            ft.replace(R.id.Container,fragment);
            ft.addToBackStack(null);
        }
        ft.commit();
    }
}