package com.example.simpledashboard;

import android.annotation.SuppressLint;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

import java.util.Objects;

@SuppressLint("UseSwitchCompatOrMaterialCode")
public class ProfileFragment extends Fragment {
    TextView fragProfileBack;
    Switch fragBtnSwitch;
    ImageView fragInstaLogo, fragLinkedinLogo, fragWhatsappLogo, fragYoutubeLogo;

    public ProfileFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_profile, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        fragProfileBack =  view.findViewById(R.id.fragProfileBack);
        fragBtnSwitch = view.findViewById(R.id.fragBtnSwitch);

        fragInstaLogo = view.findViewById(R.id.fragInstaLogo);
        fragLinkedinLogo = view.findViewById(R.id.fragLinkdinLogo);
        fragWhatsappLogo = view.findViewById(R.id.fragWhatsappLogo);
        fragYoutubeLogo = view.findViewById(R.id.fragYoutubeLogo);

        fragProfileBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (getActivity() != null){
                    getActivity().getSupportFragmentManager().popBackStack();
                }
            }
        });

        fragBtnSwitch.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(@NonNull CompoundButton buttonView, boolean isChecked) {

                LinearLayout fragLLProfile = view.findViewById(R.id.fragLLProfile);

                if (isChecked){
                    fragLLProfile.setBackgroundColor(getResources().getColor(R.color.onSwitch,null));
                } else {
                    fragLLProfile.setBackgroundColor(getResources().getColor(R.color.offSwitch,null));
                }
            }
        });

        fragInstaLogo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String userName = "the_abhi.111";
                Uri uri = Uri.parse("https://www.instagram.com/" + userName);
                Intent iInsta = new Intent(Intent.ACTION_VIEW,uri);
                iInsta.setPackage("com.instagram.android");
                try {
                    startActivity(iInsta);
                } catch (ActivityNotFoundException e){
                    startActivity(new Intent(Intent.ACTION_VIEW,
                            Uri.parse("https://instagram.com/"+uri)));
                }
            }
        });
        fragLinkedinLogo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String LinkedinUserName = "abhishek-umale-142358367";
                Uri uri = Uri.parse("https://www.linkedin.com/in/"+LinkedinUserName);
                Intent iLinkedin = new Intent(Intent.ACTION_VIEW,uri);
                iLinkedin.setPackage("com.linkedin.android");

                try {
                    startActivity(iLinkedin);
                }catch (ActivityNotFoundException e){
                    startActivity(new Intent(Intent.ACTION_VIEW,
                            Uri.parse("https://www.linkedin.com/in/"+LinkedinUserName)));
                }
            }
        });
        fragYoutubeLogo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                   String youTubeUserName ="@AbhiUmale" ;
                   Uri uri =Uri.parse("https://www.youtube.com/"+youTubeUserName);
                   Intent iYoutube = new Intent(Intent.ACTION_VIEW,uri);
                   iYoutube.setPackage("com.youtube.android");

                   try {
                       startActivity(iYoutube);
                   }catch (ActivityNotFoundException e){
                       startActivity(new Intent(Intent.ACTION_VIEW,
                               Uri.parse("https://www.youtube.com/" + youTubeUserName)));
                   }
            }
        });
        fragWhatsappLogo.setOnClickListener(new View.OnClickListener() {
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
                    Toast.makeText(requireContext(), "Whatsapp is not installed", Toast.LENGTH_SHORT).show();
                }
            }
        });

    }
}