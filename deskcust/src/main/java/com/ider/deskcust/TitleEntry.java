package com.ider.deskcust;

import android.os.Parcel;
import android.os.Parcelable;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.Arrays;

/**
 * Created by ider-eric on 2016/5/23.
 * 此类实现了可序列化Parcelable接口
 */
public class TitleEntry implements Parcelable {

    public String id;
    public String name;
    public String action;



    public TitleEntry() {
    }

    public TitleEntry(JSONObject json) {
        try {
            id = json.getString("id");
            name = json.getString("name");
            action = json.getString("action");
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }
    @Override
    public void writeToParcel(Parcel parcel, int flag) {

        parcel.writeString(id);
        parcel.writeString(name);
        parcel.writeString(action);

    }


    public static final Creator<TitleEntry> CREATOR = new Creator<TitleEntry>() {
        @Override
        public TitleEntry createFromParcel(Parcel parcel) {
            TitleEntry entry = new TitleEntry();
            entry.id = parcel.readString();
            entry.name = parcel.readString();
            entry.action = parcel.readString();
            return entry;
        }

        @Override
        public TitleEntry[] newArray(int i) {
            return new TitleEntry[i];
        }
    };


    @Override
    public boolean equals(Object o) {
        TitleEntry r = (TitleEntry)o;
        return r.id.equals(id);
    }

    @Override
    public int describeContents() {
        return 0;
    }
}
