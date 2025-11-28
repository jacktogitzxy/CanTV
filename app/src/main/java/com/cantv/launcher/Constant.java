package com.cantv.launcher;

import android.os.Environment;

/**
 * Created by Administrator on 2017/3/16.
 * all of  intent to cibn
 */

public class Constant {
    public static final String LAUNCHER_CODE = "ider863327";
    public static final String ACTION_CLEAN_MASTER = "com.cantv.action.CLEAN_MASTER";//一键清理
    public static final String ACTION_OPEN_PROGRAM_LIST= "com.cantv.action.OPEN_PROGRAM_LIST";//一级分类
    public static final String ACTION_OPEN_DETAIL= "com.cantv.launcher.action.program.detail";//详情页
    public static final String LAUNCH_APP_DOWNLOAD= "com.acntv.launcher.OPEN_APP";//打开app
    public static final String ACTION_OPEN_SPECIAL_INDEX= "OPEN_SPECIAL_INDEX";//专题首页
    public static final String ACTION_VIP_LIST= "com.cantv.action.VIP_LIST";//会员专区
    public static final String ACTION_HISTORY= "com.cantv.action.History";//历史页
    public static final String ACTION_FAVORITE= "com.cantv.action.Favorite";//收藏页
    public static final String ACTION_LOGIN= "com.cantv.action.Login";//登录页
    public static final String ACTION_SIGNUP= "com.cantv.action.Signup";//注册页
    public static final String ACTION_CANTV_MESSAGE= "com.cantv.action.CANTV_MESSAGE";//消息页
    public static final String ACTION_MASSACTINATION= "com.cantv.action.massactivation";//激活页
    public static final String SERVER_NET="osp.cms.can.cibntv.net";//cantv server
    public static final String SERVER_PAGEID="2017030817";//cantv pageid
    public static final String SERVER_IDER="ider863327";//cantv ider
    public static final String SERVER_URL="http://osp.cms.can.cibntv.net/V2/nav/getMenuList?pageid=%s&vender=%s";//title  url
    public static final String RECOMMAND_URL="http://osp.cms.can.cibntv.net/V2/nav/getRecommend?Pageid=%s&navid=%s&vender=%s";//content  url
    public static final String CACHE_PATH = Environment.getExternalStorageDirectory().getPath()+ "/cache/Images";
    public static final String OPEN_PROGRAM_LIST= "OPEN_PROGRAM_LIST";//打开2级分类
    public static final String OPEN_DETAIL= "OPEN_DETAIL";//打开详情页
    public static final String LAUNCH_APP= "LAUNCH_APP";//打开app
}
