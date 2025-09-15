package com.example.simpledashboard;

import android.content.Intent;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatButton;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;

public class HomeFragment extends Fragment {
    AppCompatButton fragHomeTodoBtn, fragHomeProfilebtn;
    LinearLayout fragHomeBtnContribute, fragHomeBtnPractice, fragHomeBtnLearn, fragHomeBtnInterest, fragHomeBtnHelp, fragHomeBtnSetting;

    public HomeFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_home, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        fragHomeTodoBtn = view.findViewById(R.id.fragHomeTodoBtn);
        fragHomeProfilebtn = view.findViewById(R.id.fragHomeProfilebtn);

        fragHomeBtnContribute = view.findViewById(R.id.fragHomeBtnContribute);
        fragHomeBtnPractice = view.findViewById(R.id.fragHomeBtnPractice);
        fragHomeBtnLearn = view.findViewById(R.id.fragHomeBtnLearn);
        fragHomeBtnInterest = view.findViewById(R.id.fragHomeBtnInterest);
        fragHomeBtnHelp = view.findViewById(R.id.fragHomeBtnHelp);
        fragHomeBtnSetting = view.findViewById(R.id.fragHomeBtnSetting);

        ToDoList();
        EdtProfile();

    }
    public void ToDoList(){
       fragHomeTodoBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent iTodoNotes = new Intent(getActivity(), TodoNotes.class);
                startActivity(iTodoNotes);
            }
        });
    }

    public void EdtProfile(){
        fragHomeProfilebtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent iEditProfile = new Intent(getActivity(), EditProfile.class);
                startActivity(iEditProfile);
            }
        });
    }
}