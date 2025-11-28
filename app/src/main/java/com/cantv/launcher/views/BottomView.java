package com.cantv.launcher.views;

import android.content.Context;
import android.graphics.drawable.AnimationDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;

import com.cantv.launcher.R;

/**
 * Created by Administrator on 2017/3/23.
 */

public class BottomView extends RelativeLayout {
    private AnimationDrawable animationDrawable;
    private ImageView animationView;
    private int DIRECTION_UP = 0;
    private final int DIRECTION_DOWN = 1;
    public BottomView(Context context) {
        super(context);
        LayoutInflater.from(context).inflate(R.layout.bottom_layout, this);
        initViews();
    }

    private void initViews() {
        animationView = (ImageView)findViewById(R.id.anim_iv2);
//        animationView.setImageResource(R.drawable.animation2);
        animationDrawable = (AnimationDrawable) animationView.getDrawable();
        animationDrawable.start();
    }

    public BottomView(Context context, AttributeSet attrs) {
        super(context, attrs);
        LayoutInflater.from(context).inflate(R.layout.bottom_layout, this);
        initViews();
    }

    public BottomView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        LayoutInflater.from(context).inflate(R.layout.bottom_layout, this);
        initViews();
    }
    public void setArrowDirection(int direction) {

        if (direction == DIRECTION_UP) {
            animationView.setImageResource(R.drawable.animation1);
        } else if (direction == DIRECTION_DOWN) {
            animationView.setImageResource(R.drawable.animation2);
        }

    }

}
