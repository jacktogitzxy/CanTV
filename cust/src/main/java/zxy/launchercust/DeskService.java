package zxy.launchercust;

import android.app.Service;
import android.content.Intent;
import android.os.AsyncTask;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;

import com.ider.deskcust.DateTime;
import com.ider.deskcust.DeskConstant;
import com.ider.deskcust.IDeskService;
import com.ider.deskcust.PageEntry;
import com.ider.deskcust.TileEntry;
import com.ider.deskcust.TitleEntry;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Timer;
import java.util.TimerTask;



public class DeskService extends Service {
    private static String TAG = "launchrcust";

    private IDeskService service;
    @Override
    public void onCreate() {
        super.onCreate();
    }

    @Override
    public IBinder onBind(Intent intent) {
        IDeskServiceImpl service = new IDeskServiceImpl();
        this.service = service;
        return service;
    }

    @Override
    public void onDestroy() {

        super.onDestroy();
    }



    class IDeskServiceImpl extends IDeskService.Stub {
        public IDeskServiceImpl() {
            super();
        }

        @Override
        public void basicTypes(int i, long l, boolean b, float v, double v1, String s) throws RemoteException {

        }


        @Override
        public void loadPageDetail(String detailurl) throws RemoteException {
            final String navId = detailurl.substring(74,detailurl.lastIndexOf("&vender"));
            new AsyncTask<String, Object, String>() {
                @Override
                protected void onPostExecute(String result) {
                    Intent intent = new Intent();
                    intent.setAction(DeskConstant.ACTION_UPDATE_PAGE_DETAIL);
                    if(result == null) {
                        intent.putExtra(DeskConstant.PAGE_DETAIL_STATE, false);
                    } else {
                        try {
                            JSONObject mainjson = new JSONObject(result);
//                            Log.i(TAG, "onPostExecute:result= "+result);
                            PageEntry pageEntry = new PageEntry(mainjson.getJSONArray("itemGroupList").getJSONObject(0));

                            intent.putExtra(DeskConstant.PAGE_DETAIL_STATE, true);
                            intent.putExtra(DeskConstant.PAGE_DETAIL_ENTRIES, pageEntry);
                            intent.putExtra(DeskConstant.PAGE_DETAIL_NUMBER, navId);
                        } catch (JSONException e) {
                            e.printStackTrace();
                            intent.putExtra(DeskConstant.PAGE_DETAIL_STATE, false);
                        }
                    }
                    sendBroadcast(intent);
                }
                @Override
                protected String doInBackground(String... strings) {

                    try {
                        String result = OKhttpManager.exuteFromServer(strings[0]);
                        return result;
                    } catch (IOException e) {
                        return null;
                    }
                }
            }.execute(detailurl);
        }

        @Override
        public void loadPages(String url) throws RemoteException {
            Log.i(TAG, "loadPages: url=="+url);
            new AsyncTask<String, Object, String>() {
                @Override
                protected void onPostExecute(String s) {
                    Intent intent = new Intent();
                    intent.setAction(DeskConstant.ACTION_UPDATE_PAGE_COUNT);
                    if(s == null) {
                        intent.putExtra(DeskConstant.PAGE_COUNT_STATE, false);
                        sendBroadcast(intent);
                        return;
                    }
                    try{
                        JSONObject object = new JSONObject(s);
                        Log.i(TAG, "onPostExecute: objectString=="+s);
                        JSONArray array = object.getJSONArray("data");
                        ArrayList<TitleEntry> list = new ArrayList<>();
                        for(int i = 0; i < array.length(); i++) {
                            TitleEntry title = new TitleEntry(array.getJSONObject(i));
                            list.add(title);
                        }
                        intent.putExtra(DeskConstant.PAGE_COUNT_STATE, true);
                        intent.putExtra(DeskConstant.PAGE_COUNT, list.size());
                        intent.putExtra(DeskConstant.PAGE_URL, list);
                        sendBroadcast(intent);
                    } catch (JSONException e) {
                        intent.putExtra(DeskConstant.PAGE_COUNT_STATE, false);
                        sendBroadcast(intent);
                    }
                }

                @Override
                protected String doInBackground(String... strings) {
                    try{
                        return OKhttpManager.exuteFromServer(strings[0]);
                    } catch (Exception e) {
                        return null;
                    }
                }
            }.execute(url);
        }

    }

}
