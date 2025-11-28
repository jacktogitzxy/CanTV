package com.cantv.launcher.views;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ImageView.ScaleType;
import android.widget.TextView;

import com.bumptech.glide.Glide;
import com.cantv.launcher.Constant;
import com.cantv.launcher.R;
import com.cantv.launcher.applist.AppListActivity;
import com.cantv.launcher.utils.PreferenceManager;
import com.ider.deskcust.TileEntry;




@SuppressLint("Recycle")
public class ATool extends FrameLayout {
	private static final String TAG = "ATOOL";
	private PreferenceManager preManager;
	private int iconWidth;
	private int iconHeight;
	private int icon_hiden =0;
	private ImageView icon;
	public TextView label;
	private String title;
	private int iconRes;
	private Context context;
	private View view;//tool  view
	private TileEntry tile;
	private boolean isivonFull = true;

	public ATool(Context context) {
		super(context);
		setFocusable(true);
		preManager = PreferenceManager.getInstance(context);
		LayoutInflater inflater = LayoutInflater.from(context);
		view = inflater.inflate(R.layout.tool_item, this);
		this.context = context;
		initViews();

	}
	public ATool(Context context, AttributeSet attrs){
		super(context, attrs);
		this.context = context;
		preManager = PreferenceManager.getInstance(context);
		LayoutInflater inflater = LayoutInflater.from(context);
		view = inflater.inflate(R.layout.tool_item, this);
		TypedArray typeArray = context.obtainStyledAttributes(attrs,
				R.styleable.ToolItem);
		iconRes = typeArray.getResourceId(R.styleable.ToolItem_tool_icon, 0);
		title = typeArray.getString(R.styleable.ToolItem_tool_label);
		isivonFull = typeArray.getBoolean(R.styleable.ToolItem_icon_full,false);
		iconWidth = typeArray.getInteger(R.styleable.ToolItem_icon_width,100);
		iconHeight = typeArray.getInteger(R.styleable.ToolItem_icon_height,100);
		icon_hiden = typeArray.getInteger(R.styleable.ToolItem_icon_hiden,0);
		initViews();
	}


	public void setIconRes(int iconRes) {
		this.iconRes = iconRes;
		icon.setImageResource(iconRes);
	}

	public ImageView getIcon() {
		return icon;
	}





	public void hideTitle() {
		label.setVisibility(View.INVISIBLE);
	}


	private void initViews() {
		icon = (ImageView) findViewById(R.id.tool_icon);
		setIconRes(iconRes);
		icon.setVisibility(View.VISIBLE);
		label = (TextView) findViewById(R.id.tool_label);
		label.setText(title);

		LayoutParams lp = null;
		if(isivonFull) {
			lp = new LayoutParams(LayoutParams.MATCH_PARENT,
					LayoutParams.MATCH_PARENT);
		}else{
			lp = new LayoutParams(iconWidth,iconHeight);
			lp.gravity= Gravity.CENTER_HORIZONTAL;
			lp.topMargin=(int)getResources().getDimension(R.dimen.px40);
		}
		icon.setLayoutParams(lp);
		icon.setScaleType(ScaleType.FIT_XY);
		view.setOnClickListener(clickListener);
	}
	OnClickListener clickListener = new OnClickListener() {

		@Override
		public void onClick(View view) {
			Intent intent = null;
			if(tile!=null) {
				if (tile.action.equals(Constant.OPEN_DETAIL)) {
					intent = new Intent(Constant.ACTION_OPEN_DETAIL);
					intent.putExtra("programSeriesId", tile.actionParam.id);
					intent.putExtra("pageid", Constant.SERVER_PAGEID);
				} else if (tile.action.equals(Constant.OPEN_PROGRAM_LIST)) {
					intent = new Intent(Constant.ACTION_OPEN_PROGRAM_LIST);
					intent.putExtra("id", tile.actionParam.id);
					intent.putExtra("contentName", tile.actionParam.contentName);
					Log.i(TAG, "onClick: name ==" + tile.actionParam.contentName);
				} else if (tile.action.equals(Constant.LAUNCH_APP)) {
					intent = new Intent(Constant.LAUNCH_APP_DOWNLOAD);
					intent.putExtra("down_actionParam", tile.actionParam.actionParamJson);
					intent.putExtra("down_action", Constant.LAUNCH_APP);
					Log.i(TAG, "onClick: ******" + tile.actionParam.actionParamJson);
				}
			}else {
				if(icon_hiden!=0){
					switch (icon_hiden){
						case 1:
							intent = new Intent(Constant.ACTION_HISTORY);
							break;
						case 2:
							intent = new Intent(Constant.ACTION_FAVORITE);
							break;
						case 3:
							intent = new Intent(Constant.ACTION_LOGIN);
							intent.putExtra("appId",Constant.SERVER_IDER);
							intent.putExtra("partnerId",Constant.SERVER_IDER);
							break;
						case 4:
							intent = new Intent(Constant.ACTION_VIP_LIST);
							break;
						case 5:
							intent = new Intent(context, AppListActivity.class);
							break;
						case 6:
							intent = new Intent(Constant.ACTION_CANTV_MESSAGE);
							break;
						case 7:
//							intent = new Intent(Constant.ACTION_FAVORITE);
							break;
						case 8:
//							intent = new Intent(Constant.ACTION_FAVORITE);
							break;


					}
				}
			}
			if(intent!=null) {
				context.startActivity(intent);
			}
		}
	};


	public TileEntry getTile() {
		return tile;
	}
	public void setTile(TileEntry tile) {
		this.tile = tile;
	}

	public void updateTile(TileEntry tile,boolean flag){
		String imgurl = null;
		if(flag){//H
			imgurl = tile.foreimage;
		}else{//V
			imgurl = tile.extendimage1;
		}
		Glide.with(context).load(tile.foreimage).into(icon);
		setTile(tile);
	}
	public void setToolwidthAndheight(int width,int height){
		this.iconHeight=height;
		this.iconWidth = width;
	}

}
