package com.blt.tactical.activities;

import android.os.Bundle;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.blt.tactical.R;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.blt.tactical.fragments.ChildManagerFragment;
import com.blt.tactical.fragments.LiveMonitorFragment;
import com.blt.tactical.fragments.RemoteSettingsFragment;

public class ParentDashboardActivity extends AppCompatActivity {

    private BottomNavigationView bottomNav;
    private ViewPager viewPager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_parent_dashboard);

        bottomNav = findViewById(R.id.bottom_navigation);
        viewPager = findViewById(R.id.view_pager);

        // Setup ViewPager Adapter
        ParentPagerAdapter adapter = new ParentPagerAdapter(getSupportFragmentManager());
        viewPager.setAdapter(adapter);

        // Bottom Navigation Listener
        bottomNav.setOnItemSelectedListener(item -> {
            if (item.getItemId() == R.id.nav_manager) {
                viewPager.setCurrentItem(0);
                return true;
            } else if (item.getItemId() == R.id.nav_monitor) {
                viewPager.setCurrentItem(1);
                return true;
            } else if (item.getItemId() == R.id.nav_settings) {
                viewPager.setCurrentItem(2);
                return true;
            }
            return false;
        });
    }

    private static class ParentPagerAdapter extends FragmentPagerAdapter {

        public ParentPagerAdapter(FragmentManager fm) {
            super(fm, BEHAVIOR_RESUME_ONLY_CURRENT_FRAGMENT);
        }

        @Override
        public Fragment getItem(int position) {
            switch (position) {
                case 0:
                    return new ChildManagerFragment();
                case 1:
                    return new LiveMonitorFragment();
                case 2:
                    return new RemoteSettingsFragment();
                default:
                    return new ChildManagerFragment();
            }
        }

        @Override
        public int getCount() {
            return 3;
        }
    }
}
