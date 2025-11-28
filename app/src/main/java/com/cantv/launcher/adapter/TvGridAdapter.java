package com.cantv.launcher.adapter;

import java.util.List;


import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import com.bumptech.glide.Glide;
import com.cantv.launcher.R;
import com.cantv.launcher.model.ConfigApp;
import com.cantv.launcher.model.TagConfig;

public class TvGridAdapter extends TvBaseAdapter {

	
	private List<TagConfig> appList;
	private LayoutInflater inflater;
	private Context context;

	public TvGridAdapter(Context context,List<TagConfig> appList){
		this.inflater=LayoutInflater.from(context);
		this.appList=appList;
		this.context = context;
	}
	
	@Override
	public int getCount() {
		return appList.size();
	}

	@Override
	public Object getItem(int position) {
		return appList.get(position);
	}

	@Override
	public long getItemId(int position) {
		return position;
	}

	public View getView(int position, View contentView, ViewGroup parent) {
		ViewHolder holder=null;
		if (contentView==null) {
			contentView=inflater.inflate(R.layout.item_grid, null);
			holder=new ViewHolder();
			holder.tv_title=(TextView) contentView.findViewById(R.id.tv_title);
			holder.tiv_icon=(ImageView) contentView.findViewById(R.id.tiv_icon);
			contentView.setTag(holder);
		}else{
			holder=(ViewHolder) contentView.getTag();
		}

		ConfigApp config =(ConfigApp)appList.get(position);
		holder.tv_title.setText(config.label);
//		holder.tiv_icon.setBackgroundResource(R.drawable.icon_reco);
		Glide.with(context).load(config.iconUrl).into(holder.tiv_icon);
		//holder.tiv_icon.configImageUrl(app.imageUrl);
		
		return contentView;
	}
	
	public void addItem(TagConfig item) {
		appList.add(item);
	}

	public void clear() {
		appList.clear();
	}

	public void flush(List<TagConfig> appListNew) {
		appList = appListNew;
	}

	
	static class ViewHolder{
		TextView tv_title;
		ImageView tiv_icon;
	}
}
