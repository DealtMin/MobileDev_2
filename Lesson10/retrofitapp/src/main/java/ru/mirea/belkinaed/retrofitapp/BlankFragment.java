package ru.mirea.belkinaed.retrofitapp;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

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
        }
    }
}
