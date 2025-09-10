package com.example.events;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.events.databinding.FragmentHomeBinding;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

import java.util.ArrayList;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link HomeFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class HomeFragment extends Fragment {


    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";


    private String mParam1;
    private String mParam2;

    public HomeFragment() {
        // Required empty public constructor
    }


    public static HomeFragment newInstance() {
        HomeFragment fragment = new HomeFragment();
        Bundle args = new Bundle();
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {

        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        FragmentHomeBinding binding=FragmentHomeBinding.inflate(getLayoutInflater());
        ArrayList<String> tabs =new ArrayList<>();
        tabs.add("Classical");
        tabs.add("Rock");
        tabs.add("Soul");
        tabs.add("Opera");

        ArrayList<Fragment>fragments=new ArrayList<>();
          for (int i = 0; i< tabs.size(); i++){
           fragments.add(SecondFragment.newInstance(tabs.get(i)));
          }
          pagerAdapter adapter=new pagerAdapter(getActivity());
          adapter.setFragments(fragments);
          binding.pager.setAdapter(adapter);
      new TabLayoutMediator(binding.tabLayout, binding.pager, new TabLayoutMediator.TabConfigurationStrategy() {
          @Override
          public void onConfigureTab(@NonNull TabLayout.Tab tab, int position) {
              tab.setText(tabs.get(position));
          }
      }).attach();

        return binding.getRoot();
    }
}