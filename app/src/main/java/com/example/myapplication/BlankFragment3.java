package com.example.myapplication;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;


public class BlankFragment3 extends Fragment {

    private Button exitBtn;

    public BlankFragment3() {

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_blank3, container, false);


        exitBtn = view.findViewById(R.id.exit);


        exitBtn.setOnClickListener(v -> {
            if (getActivity() != null) {
                getActivity().finish(); // This closes the activity (and app if it’s the main one)
            }
        });


        return view;
    }
}