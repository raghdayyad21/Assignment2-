package com.example.events;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

import java.util.ArrayList;
import java.util.List;

public class pagerAdapter extends FragmentStateAdapter {
    private  List<Fragment> fragment = new ArrayList<>();

    public pagerAdapter(@NonNull FragmentActivity fragmentActivity) {
        super(fragmentActivity);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        return fragment.get(position);
    }

    @Override
    public int getItemCount() {
        return fragment.size();
    }
    public void setFragments(ArrayList<Fragment> fragments) {
        fragment = fragments;
        notifyDataSetChanged();
    }
}
