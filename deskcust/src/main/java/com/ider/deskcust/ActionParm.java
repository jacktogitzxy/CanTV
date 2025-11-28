package com.ider.deskcust;

import android.os.Parcel;
import android.os.Parcelable;

import org.json.JSONException;
import org.json.JSONObject;

/**
 * Created by ider-eric on 2016/5/23.
 * 此类实现了可序列化Parcelable接口
 */
public class ActionParm implements Parcelable {

    public String id;
    public String contentName;
    public String subsetid;
    public String actionParamJson;


    public ActionParm() {
    }

    public ActionParm(JSONObject json) {
        try {
            id = json.getString("id");
            contentName = json.getString("contentName");
            actionParamJson = json.toString();
            try {
                subsetid = json.getString("subsetid");
            }catch (Exception e){
                subsetid=null;
                e.printStackTrace();
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }
    @Override
    public void writeToParcel(Parcel parcel, int flag) {

        parcel.writeString(id);
        parcel.writeString(contentName);
        parcel.writeString(subsetid);
        parcel.writeString(actionParamJson);
    }


    public static final Creator<ActionParm> CREATOR = new Creator<ActionParm>() {
        @Override
        public ActionParm createFromParcel(Parcel parcel) {
            ActionParm entry = new ActionParm();
            entry.id = parcel.readString();
            entry.contentName = parcel.readString();
            entry.subsetid = parcel.readString();
            entry.actionParamJson = parcel.readString();
            return entry;
        }

        @Override
        public ActionParm[] newArray(int i) {
            return new ActionParm[i];
        }
    };


    @Override
    public boolean equals(Object o) {
        ActionParm r = (ActionParm)o;
        return r.id.equals(id);
    }

    @Override
    public int describeContents() {
        return 0;
    }
}
