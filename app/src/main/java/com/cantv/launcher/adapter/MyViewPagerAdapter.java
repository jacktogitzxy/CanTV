package com.cantv.launcher.adapter;

import android.content.Context;
import android.support.v4.view.PagerAdapter;
import android.view.View;
import android.view.ViewGroup;

import java.util.List;

public class MyViewPagerAdapter extends PagerAdapter {
		private List<View> mListViews;
		Context context;
		
		public MyViewPagerAdapter(List<View> mListViews , Context context) {
			this.mListViews = mListViews;//
			this.context = context ;
		}

		@Override
		public void destroyItem(ViewGroup container, int position, Object object) 	{
			container.removeView(mListViews.get(position));//
		}


		@Override
		public Object instantiateItem(ViewGroup container, int position) {	//
			 container.addView(mListViews.get(position), 0);//
//			 ImageView testImageView = (ImageView) mListViews.get(position).findViewById(R.id.test_linear).findViewById(R.id.one_care_one);
//			 Picasso.with(context).load("http://api.halfticket.tv:27444/res/images/page1/1.png").into(testImageView);
//				.load("http://api.halfticket.tv:27444/res/images/page1/1.png");
			 return mListViews.get(position);
		}

		@Override
		public int getCount() {			
			return  mListViews.size();//
		}
		
		@Override
		public boolean isViewFromObject(View arg0, Object arg1) {
			return arg0==arg1;//
		}
		
		
		
	}


