package ru.mirea.belkinaed.fragmentapp;

import android.os.Bundle;
import android.util.Log;

import androidx.fragment.app.Fragment;

public class BlankFragment extends Fragment {

    public static final String TAG = "BlankFragment";
    private static final String ARG_NUMBER_STUDENT = "my_number_student";

    private int numberStudent;

    public BlankFragment() {
        // Required empty public constructor
    }

    public static BlankFragment newInstance(int numberStudent) {
        BlankFragment fragment = new BlankFragment();
        Bundle args = new Bundle();
        args.putInt(ARG_NUMBER_STUDENT, numberStudent);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            numberStudent = getArguments().getInt(ARG_NUMBER_STUDENT);
            Log.d(TAG, "Student Number: " + numberStudent);
        }
    }
}