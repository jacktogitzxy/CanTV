package com.cantv.launcher.views;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.widget.TextView;

public class FineSizeTextView extends TextView {

	public FineSizeTextView(Context context, AttributeSet attrs) {
		super(context, attrs);
		Typeface fontFace = Typeface.createFromAsset(context.getAssets(),
                "myriad_pro.ttf");
		setTypeface(fontFace);
		setTextColor(Color.WHITE);
	}

	@Override
	public boolean isFocused() {
		return true;
	}
}
