package com.example.a07barralateral.ui.airplane;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.example.a07barralateral.databinding.FragmentAirplanemodeBinding;

public class AirplaneModeFragment extends Fragment {

    private FragmentAirplanemodeBinding binding;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        AirplaneModeViewModel galleryViewModel =
                new ViewModelProvider(this).get(AirplaneModeViewModel.class);

        binding = FragmentAirplanemodeBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        final TextView textView = binding.textAirplane;
        galleryViewModel.getText().observe(getViewLifecycleOwner(), textView::setText);
        return root;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}