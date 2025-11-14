package com.mph.anypets.ui.home;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.mph.anypets.MainActivity;
import com.mph.anypets.R;
import com.mph.anypets.adapter.SliderAdapter;
import com.mph.anypets.model.SliderItem;

import com.smarteist.autoimageslider.IndicatorView.animation.type.IndicatorAnimationType;
import com.smarteist.autoimageslider.SliderAnimations;
import com.smarteist.autoimageslider.SliderView;

public class HomeFragment extends Fragment {


    public HomeFragment() {
        // Required empty public constructor
    }



    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);


    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        MainActivity activity =(MainActivity) getActivity();
        activity.showBottomNavigationView(true);
        return inflater.inflate(R.layout.fragment_home, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState){
        super.onViewCreated(view, savedInstanceState);

        SliderView sliderView = view.findViewById(R.id.imageSlider);
        SliderAdapter sliderAdapter = new SliderAdapter(view.getContext());
        sliderAdapter.addItem(new SliderItem("", "https://cdn.slidemodel.com/wp-content/uploads/7452-01-pets-powerpoint-shapes-16x9-15.jpg"));
        sliderAdapter.addItem(new SliderItem("", "https://cdn.shopify.com/s/files/1/1199/8502/files/Fresh-Foods-Mobile-Size_1024x1024.jpg?v=1647342946"));
        sliderAdapter.addItem(new SliderItem("", "https://static.wixstatic.com/media/2b6a76_55e49525628e42e780dcb942573c9c66.jpg/v1/fill/w_978,h_367,al_c,q_80,usm_0.66_1.00_0.01,enc_auto/2b6a76_55e49525628e42e780dcb942573c9c66.jpg"));

        sliderView.setSliderAdapter(sliderAdapter);

        sliderView.setIndicatorAnimation(IndicatorAnimationType.WORM);
        sliderView.setSliderTransformAnimation(SliderAnimations.SIMPLETRANSFORMATION);
        sliderView.setScrollTimeInSec(5);
        sliderView.startAutoCycle();
    }
}