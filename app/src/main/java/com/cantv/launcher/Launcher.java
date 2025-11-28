package com.cantv.launcher;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.IntEvaluator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Instrumentation;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.ServiceConnection;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.BitmapDrawable;
import android.os.Handler;
import android.os.IBinder;
import android.os.RemoteException;
import android.support.v4.app.Fragment;
import android.os.Bundle;
import android.support.v4.app.FragmentActivity;
import android.support.v4.view.ViewPager;
import android.support.v7.app.AppCompatActivity;
import android.util.Log;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.cantv.launcher.adapter.MyViewPagerAdapter;
import com.cantv.launcher.adapter.TvGridAdapter;
import com.cantv.launcher.databases.DBManager;
import com.cantv.launcher.model.ConfigApp;
import com.cantv.launcher.model.TagConfig;
import com.cantv.launcher.services.ConfigService;
import com.cantv.launcher.utils.FastBlur;
import com.cantv.launcher.utils.NetUtil;
import com.cantv.launcher.utils.ViewUtil;
import com.cantv.launcher.views.ATool;
import com.cantv.launcher.views.BottomView;
import com.cantv.launcher.views.TvHorizontalGridView;
import com.cantv.launcher.views.TvRelativeLayoutAsGroup;
import com.ider.deskcust.DeskConstant;
import com.ider.deskcust.IDeskService;
import com.ider.deskcust.PageEntry;
import com.ider.deskcust.TileEntry;
import com.ider.deskcust.TitleEntry;

import java.util.ArrayList;
import java.util.List;

import zxy.launchercust.DeskService;

public class Launcher extends FragmentActivity {
    public static final String TAG = "Launcher";
    public static IDeskService service;
    private ViewPager viewPager;
    private RelativeLayout Title_group;
    private List<View> views;
    private List<TextView> viewsTitle;
    private ArrayList<PageEntry> pages = new ArrayList<PageEntry>();
    private int lastPage =0;
    private boolean lastFocus=false;
    private ConfigService configService;
    private ViewPropertyAnimator topDialogAnimator;
    private BottomView bottomView;
    private ImageView blurBackground;
    private TvHorizontalGridView downloadGrid,serverGrid;
    private TvGridAdapter serverAdater;
    private DBManager dbManager;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_launcehr);
        dbManager = DBManager.getInstance(Appcontext.getAppContext());
        registReceivers();
        bindMyService();
        bindServices();
        initViews();
    }
    @Override
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        if(keyCode==145){
                showBottomView();
            }
        if(keyCode==146){
                hideTopDialog();
            }
        return super.onKeyDown(keyCode, event);
    }

    private void initViews() {
        viewPager = (ViewPager) findViewById(R.id.viewPager);
        Title_group = (RelativeLayout) findViewById(R.id.Title_group);
        bottomView = (BottomView) findViewById(R.id.view_mybottom);
        blurBackground = (ImageView) findViewById(R.id.blur_bg);
        serverGrid = (TvHorizontalGridView) bottomView.findViewById(R.id.grid_notdownload);
        downloadGrid = (TvHorizontalGridView) bottomView.findViewById(R.id.grid_download);
        topDialogAnimator = bottomView.animate();
        initLocalData();
    }

    private void initLocalData() {
        List<TagConfig> loaclTag = dbManager.findAllConfig();
        serverAdater = new TvGridAdapter(Appcontext.getAppContext(),loaclTag);
        serverGrid.setAdapter(serverAdater);
//        for(int i =0;i<loaclTag.size();i++){
//            ConfigApp tag = (ConfigApp) loaclTag.get(i);
//            Log.i(TAG, "initLocalData: tag="+tag.tag+"***"+tag.status+"***"+tag.apkUrl+"***"+tag.description+"**"+tag.pkgName);
//        }
    }

    private void registReceivers() {
        IntentFilter filter;

        filter = new IntentFilter();
        filter.addAction(DeskConstant.ACTION_UPDATE_BASEURL);
        filter.addAction(DeskConstant.ACTION_UPDATE_TIME);
        filter.addAction(DeskConstant.ACTION_UPDATE_WEATHER);
        filter.addAction(DeskConstant.ACTION_UPDATE_PAGE_COUNT);
        filter.addAction(DeskConstant.ACTION_UPDATE_PAGE_DETAIL);
        filter.addAction(DeskConstant.ACTION_UPDATE_LOADMORE);
        filter.addAction(DeskConstant.ACTION_SEASON_COUNT);
        filter.addAction(DeskConstant.ACTION_EPISODES_OF_SEASON);
        filter.addAction(DeskConstant.ACTION_DETAIL_PAGE_ID);
        registerReceiver(custreceiver, filter);

        filter = new IntentFilter();
        filter.addAction(NetUtil.CONNECTIVITY_CHANGE);
        filter.addAction(NetUtil.RSSI_CHANGE);
        filter.addAction(NetUtil.WIFI_STATE_CHANGE);
        filter.addAction("ider.launcher.url");
        registerReceiver(netReceiver, filter);

        filter = new IntentFilter();
        filter.addAction(ConfigService.ACTION_CONFIG_UPDATE);
        registerReceiver(sixReceiver, filter);
    }
    private void bindMyService() {
        Intent in = new Intent();
        in.setAction(DeskConstant.DESK_SERVICE_ACTION);
        Intent intent = new Intent(this, DeskService.class);
        bindService(intent, connection, Context.BIND_AUTO_CREATE);
    }
    ServiceConnection connection = new ServiceConnection() {
        @Override
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            Log.i(TAG, "onServiceConnected: service connected !!!!!!!!!!!");
            service = IDeskService.Stub.asInterface(iBinder);
            String url = String.format(Constant.SERVER_URL, "2017030817", "ider863327");
            try {
                service.loadPages(url);
            } catch (Exception e) {
                e.printStackTrace();
            }

        }

        @Override
        public void onServiceDisconnected(ComponentName componentName) {
            Log.i(TAG, "onServiceDisconnected: service ServiceDisconnected !!!!!!!!!!!");
            bindMyService();
        }
    };


    BroadcastReceiver custreceiver = new BroadcastReceiver() {

        @Override
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if (DeskConstant.ACTION_UPDATE_PAGE_COUNT.equals(action)){
                boolean state = intent.getBooleanExtra(DeskConstant.PAGE_COUNT_STATE, false);
                if (state) {
                    int pageCount = intent.getIntExtra(DeskConstant.PAGE_COUNT, 0);

                    ArrayList<TitleEntry> list = intent.getParcelableArrayListExtra(DeskConstant.PAGE_URL);
                    Log.i(TAG, "onReceive: pageCount=="+pageCount);
                    if(list!=null){
                        LayoutInflater lf =  getLayoutInflater().from(Launcher.this);
                        View viewbase =null;

                        views = new ArrayList<View>();
                        viewsTitle = new ArrayList<TextView>();
                        for (int i = 0 ;i < list.size();i++){
                            viewsTitle.add(addTitle(list.get(i).name,i+""));
                            viewbase = lf.inflate(R.layout.baserelative, null);
                            viewbase.setTag(list.get(i).id);
                            views.add(viewbase);
                            String url = String.format(Constant.RECOMMAND_URL, Constant.SERVER_PAGEID,list.get(i).id, Constant.SERVER_IDER);
                            try {
                                service.loadPageDetail(url);
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }


                            Log.i(TAG, "onReceive: name ="+list.get(i).name);
                        }
                        viewsTitle.add(addTitle("专属",viewsTitle.size()+""));
                        View viewmy = lf.inflate(R.layout.myfunction, null);
                        viewmy.setTag("mytab");
                        views.add(viewmy);
                        viewPager.setAdapter(new MyViewPagerAdapter(views, Launcher.this));
                        viewPager.setOnPageChangeListener(onpaged);
                        for (int i = 0; i < viewsTitle.size(); i++) {
                            TextView title = (TextView) viewsTitle.get(i);
                            int titleWidth =  (int)getResources().getDimension(R.dimen.px150);
                            int titleheight = (int)getResources().getDimension(R.dimen.px140);
                            RelativeLayout.LayoutParams rlp = new RelativeLayout.LayoutParams(
                                    titleWidth ,titleheight
                                    );
                            // 默认居中
                            rlp.setMargins(((int)getResources().getDimension(R.dimen.px30) + titleWidth) * i + 0, 0,
                                    0, 0);
                            Title_group.addView(title, rlp);
                        }

                        setTitleGroupColor(lastPage);
                    }
                }
            }else if(action.equals(DeskConstant.ACTION_UPDATE_PAGE_DETAIL)){
                boolean state = intent.getBooleanExtra(DeskConstant.PAGE_DETAIL_STATE, false);
                if(state){
                    PageEntry page = intent.getParcelableExtra(DeskConstant.PAGE_DETAIL_ENTRIES);
                    String pageNum = intent.getStringExtra(DeskConstant.PAGE_DETAIL_NUMBER);
                    if(page!=null){
                        pages.add(page);
                        for (int i =0;i<views.size()-1;i++){
                            String tag = (String)views.get(i).getTag();
                            if(tag.equals(pageNum)){
                                TileEntry[] tileEntrys = page.tileEntrys;
                                updatePageTile(tileEntrys,views.get(i),pageNum,page.groupName);
                            }
                        }

                    }
                }
            }
        }
    };


    BroadcastReceiver netReceiver = new BroadcastReceiver() {

        @Override
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if (NetUtil.CONNECTIVITY_CHANGE.equals(action)) {
                    //networking
                checkUpdate(true);
            }
        }
    };
    BroadcastReceiver sixReceiver = new BroadcastReceiver() {
        @Override
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            Log.i(TAG, "onRececive, " + action);
            ArrayList<TagConfig> data = intent.getParcelableArrayListExtra("configs");
            Log.i(TAG, "onReceive: data=="+data.size());
            serverAdater = new TvGridAdapter(Appcontext.getAppContext(),data);
            serverGrid.removeAllViews();
            serverGrid.setAdapter(serverAdater);
        }
    };
    @Override
    protected void onDestroy() {
        try{
            unregisterReceiver(netReceiver);
            unregisterReceiver(custreceiver);
            unregisterReceiver(sixReceiver);
            unbindService(connection);
            unbindService(connectionmy);
        }catch (Exception e){
            e.printStackTrace();
        }
        super.onDestroy();
    }

    public void updatePageTile(TileEntry[] tilentrys,View fragment,String navid,String pageNmae){
        TvRelativeLayoutAsGroup rl = (TvRelativeLayoutAsGroup) fragment.findViewById(R.id.baseview);
        for (int i =0;i<tilentrys.length;i++){
            ATool tool = createATool(tilentrys[i]);
            rl.bindEvent(tool);
            rl.addView(tool);
        }
    }

    public ATool createATool(TileEntry tile){
        ATool tool = new ATool(Launcher.this);
        RelativeLayout.LayoutParams lp;
        int width = ((tile.position.width * 24 * 14) + ((tile.position.width * 14) - 20))*2/3;
        int height = ((tile.position.height * 14 * 30 / 2) - 15)*2/3;
        lp = new RelativeLayout.LayoutParams(ViewUtil.Px2Dp(getApplicationContext(),width), ViewUtil.Px2Dp(getApplicationContext(),height));
        lp.leftMargin = ViewUtil.Px2Dp(getApplicationContext(),(((tile.position.left) * 24 * 14 + (tile.position.left) * 10 + 30))*2/3+50);
        lp.topMargin = ViewUtil.Px2Dp(getApplicationContext(),((tile.position.top) * 30 * 14 / 2 + 20)*2/3);
        tool.setLayoutParams(lp);
        tool.setToolwidthAndheight(lp.width, lp.height);
        tool.updateTile(tile,tile.position.width>tile.position.height);
        if(tile.position.left==0&&tile.position.top==0){//左上
            tool.setTag("focusToolright");
        }
        if(tile.position.left==4&&tile.position.top==0){//右上
            tool.setTag("focusToolleft");
        }
        return tool;
    }


    public TextView addTitle(String title,String tag){
        TextView tv = new TextView(getApplicationContext());
        tv.setFocusable(true);
        tv.setTextColor(Resources.getSystem().getColor(android.R.color.holo_blue_dark));
        tv.setTextSize(ViewUtil.Px2Dp(getApplicationContext(), getResources().getDimension(R.dimen.px36)));
        tv.setText(title);
        tv.setGravity(Gravity.CENTER);
        tv.setOnFocusChangeListener(onf);
        tv.setTag(tag);
        tv.setId(Integer.parseInt(tag));
        return tv;
    }
    View.OnFocusChangeListener onf = new View.OnFocusChangeListener() {
        @Override
        public void onFocusChange(View view, boolean b) {
            TextView tv = (TextView) view;
            if(b){
                Log.i(TAG, "onFocusChange: last=="+lastFocus);
                if(!lastFocus) {
                    tv = viewsTitle.get(lastPage);
                    tv.requestFocus();
                }
                tv.setTextColor(Resources.getSystem().getColor(android.R.color.white));
                int currentPage = Integer.parseInt((String)tv.getTag());
                viewPager.setCurrentItem(currentPage);
                TvRelativeLayoutAsGroup viewbase  = (TvRelativeLayoutAsGroup)views.get(currentPage);
                viewbase.hiddenCurse(true);
                setBorderParams(tv);
                scaleToLarge(tv);
                lastFocus = true;
            }else{
                lastFocus = checkFocues();
                setTitleGroupColor(lastPage);
                scaleToNormal(tv);
                if(cursor!=null){
                    cursor.setVisibility(View.INVISIBLE);
                }
            }
        }
    };

    public boolean checkFocues(){
        for (int i = 0 ;i<viewsTitle.size();i++){
            if(viewsTitle.get(i).hasFocus()){
                return true;
            }
        }
        return false;
    }
    private AnimatorSet animatorSet;
    private ObjectAnimator largeX;
    public void scaleToNormal(View item) {
        if (animatorSet == null) {
            return;
        }
        if (animatorSet.isRunning()) {
            animatorSet.cancel();
        }
        ObjectAnimator oa = ObjectAnimator.ofFloat(item, "ScaleX", 1f);
        oa.setDuration(100);
        oa.start();
        ObjectAnimator oa2 = ObjectAnimator.ofFloat(item, "ScaleY", 1f);
        oa2.setDuration(100);
        oa2.start();
    }
    private void scaleToLarge(View item) {
        if (!item.isFocused()) {
            return;
        }

         animatorSet = new AnimatorSet();
        largeX = ObjectAnimator.ofFloat(item, "ScaleX", 1f, 1.1f);
        ObjectAnimator largeY = ObjectAnimator.ofFloat(item, "ScaleY", 1f,
                1.1f);


        animatorSet.setDuration(400);
        animatorSet.play(largeX).with(largeY);
        animatorSet.start();
    }
    /**
     * 指定光标相对位置
     */
    View cursor=null;
    private void setBorderParams(final View item) {
        if(cursor==null){
            cursor = new View(getApplicationContext());
            cursor.setLayoutParams(new RelativeLayout.LayoutParams((int)getResources().getDimension(R.dimen.px150),(int)getResources().getDimension(R.dimen.px50)));
            cursor.setBackground(getResources().getDrawable(R.mipmap.cursor_shine));
            Title_group.addView(cursor);
        }
        cursor.clearAnimation();
        cursor.setVisibility(View.VISIBLE);
        final RelativeLayout.LayoutParams params = (RelativeLayout.LayoutParams) item
                .getLayoutParams();
        final int l = params.leftMargin;
        final int t = params.topMargin;
        final int r = params.leftMargin + params.width ;
        final int b = params.topMargin + params.height;
        item.bringToFront();
        cursor.bringToFront();
        ValueAnimator animator = ValueAnimator.ofInt(0, 100);
        animator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            private IntEvaluator mEvaluator = new IntEvaluator();
            RelativeLayout.LayoutParams params2 = (RelativeLayout.LayoutParams) cursor
                    .getLayoutParams();
            @Override
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                int value = (Integer) valueAnimator.getAnimatedValue();
                float fraction = value / 100f;
                int leftMargin = mEvaluator.evaluate(fraction, params2.leftMargin, l);
                int topMargin = mEvaluator.evaluate(fraction, params2.topMargin, t+50);
                int rightmargin = mEvaluator.evaluate(fraction, params2.leftMargin+cursor.getWidth(), r);
                int bmargin = mEvaluator.evaluate(fraction, params2.bottomMargin+cursor.getHeight(), b);
                params2.setMargins(leftMargin,topMargin,rightmargin,bmargin);
                cursor.setLayoutParams(params2);
                Title_group.requestLayout();
            }
        });
        animator.setDuration(4*100);
        animator.setInterpolator(new DecelerateInterpolator());
        animator.start();

    }
    ViewPager.OnPageChangeListener onpaged = new ViewPager.OnPageChangeListener() {
    @Override
    public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {

    }

    @Override
    public void onPageSelected(int position) {
        Log.i(TAG, "onPageSelected: position="+position);
        setTitleGroupColor(position);
        if(!lastFocus) {
            try {
                if (lastPage > position) {
                    views.get(position).findViewWithTag("focusToolleft").requestFocus();
                } else {
                    views.get(position).findViewWithTag("focusToolright").requestFocus();
                }
            }catch (Exception e){
                Log.i(TAG, "onPageSelected: focusView==null");
            }
        }
        lastPage =position;

    }

    @Override
    public void onPageScrollStateChanged(int state) {

    }
};

    public void setTitleGroupColor(int position) {
        for (int i = 0;i<viewsTitle.size();i++){
            if(i==position){
                viewsTitle.get(i).setTextColor(Resources.getSystem().getColor(android.R.color.white));
            }else{
                viewsTitle.get(i).setTextColor(Resources.getSystem().getColor(android.R.color.holo_blue_dark));
            }
        }
    }

    private void checkUpdate(boolean force) {
        if (configService != null) {
            configService.checkUpdate(force);
        }
    }
    private void bindServices() {
        if (configService == null || !configService.isBinded) {
            Intent intent = new Intent(Launcher.this, ConfigService.class);
            this.bindService(intent, connectionmy, BIND_AUTO_CREATE);
        }
    }
    ServiceConnection connectionmy = new ServiceConnection() {
        @Override
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            ConfigService.MBinder binder = (ConfigService.MBinder) iBinder;
            configService = binder.getService();
            checkUpdate(true);
        }

        @Override
        public void onServiceDisconnected(ComponentName componentName) {

        }
    };

    public void showBottomView() {
        showAnimBlurBackground(0);
        pullDownTopDialog(getResources().getDimension(R.dimen.h_310),1);
    }
    public void showAnimBlurBackground(int brightness) {
        blurBackground.bringToFront();
        blur(getScreenBitmapforbg(), blurBackground, brightness);
        ObjectAnimator animator = ObjectAnimator.ofFloat(blurBackground, "alpha", 0.0f, 1.0f);
        animator.setDuration(300);
        animator.start();
    }
    public void pullDownTopDialog(Float y,int direction) {
        bottomView.bringToFront();
        bottomView.setArrowDirection(direction);
        topDialogAnimator.x(0);
        topDialogAnimator.y(y);
        topDialogAnimator.setDuration(300);
        topDialogAnimator.setListener(new Animator.AnimatorListener() {
            @Override
            public void onAnimationStart(Animator animation) {

            }

            @Override
            public void onAnimationEnd(Animator animation) {

            }

            @Override
            public void onAnimationCancel(Animator animation) {

            }

            @Override
            public void onAnimationRepeat(Animator animation) {

            }
        });
        topDialogAnimator.start();

    }
    static Bitmap screenBitmap;
    static Bitmap blurBitmap;
    private void blur(Bitmap bkg, ImageView view, int brightness) {
        float scaleFactor = 8;
        float radius = 10;
        if (blurBitmap != null && !blurBitmap.isRecycled()) {
            blurBitmap.recycle();
        }
        blurBitmap = Bitmap.createBitmap(
                (int) (view.getMeasuredWidth() / scaleFactor),
                (int) (view.getMeasuredHeight() / scaleFactor),
                Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(blurBitmap);
        canvas.translate(-view.getLeft() / scaleFactor, -view.getTop()
                / scaleFactor);
        canvas.scale(1 / scaleFactor, 1 / scaleFactor);
        Paint paint = new Paint();

        if (brightness != 0) {
            ColorMatrix cMatrix = new ColorMatrix();
            cMatrix.set(new float[]{1, 0, 0, 0, brightness, 0, 1,
                    0, 0, brightness,// 改变亮度
                    0, 0, 1, 0, brightness, 0, 0, 0, 1, 0});

            paint.setColorFilter(new ColorMatrixColorFilter(cMatrix));
        }
        paint.setFlags(Paint.FILTER_BITMAP_FLAG);
        canvas.drawBitmap(bkg, 0, 0, paint);

        blurBitmap = FastBlur.doBlur(blurBitmap, (int) radius, true);
        view.setBackground(new BitmapDrawable(getResources(), blurBitmap));
        if (bkg != null && !bkg.isRecycled()) {
            bkg.recycle();
        }
    }

    public Bitmap getScreenBitmapforbg() {
        View decorview = getWindow().getDecorView();
        decorview.setDrawingCacheEnabled(true);
        if (screenBitmap != null && !screenBitmap.isRecycled()) {
            screenBitmap.recycle();
            screenBitmap = null;
        }
        screenBitmap = Bitmap.createBitmap(decorview.getDrawingCache());
        decorview.destroyDrawingCache();
        return screenBitmap;
    }

    public void hideTopDialog() {
        pullDownTopDialog(getResources().getDimension(R.dimen.h_610),0);
        hideAnimBlurBackground();

    }
    public void hideAnimBlurBackground() {
        ObjectAnimator animator = ObjectAnimator.ofFloat(blurBackground, "alpha", 1.0f, 0.0f);
        animator.setDuration(300);
        animator.start();

    }
}
