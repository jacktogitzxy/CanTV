package com.cantv.launcher;

import android.app.*;
import android.content.Context;

/**
 * Created by zxy on 2017/3/22.
 */

public class Appcontext extends android.app.Application{
    private static Context context;

    public void onCreate(){
        super.onCreate();
        Appcontext.context = getApplicationContext();
    }

    public static Context getAppContext() {
        return Appcontext.context;
    }
}
