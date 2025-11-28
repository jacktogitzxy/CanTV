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
public class TileEntry implements Parcelable {

    public String id;
    public String name;
    public String subname;
    public String foreimage;
    public String extendimage1;
    public String extendimage2;
    public String action;
    public TilePosition position;
    public String descInfo;
    public String rank;
    public ActionParm actionParam;
    public TileEntry() {
    }

    public TileEntry(JSONObject json) {
        try {
            id = json.getString("id");
            name = json.getString("name");
            subname = json.getString("subname");
            foreimage = json.getString("foreimage");
            extendimage1 = json.getString("extendimage1");
            extendimage2 = json.getString("extendimage2");
            action = json.getString("action");
            position = new TilePosition(json.getString("layout"));
            descInfo = json.getString("descInfo");
            rank = json.getString("rank");
            actionParam = new ActionParm(json.getJSONObject("actionParam"));
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }
    @Override
    public void writeToParcel(Parcel parcel, int flag) {

        parcel.writeString(id);
        parcel.writeString(name);
        parcel.writeString(subname);
        parcel.writeString(foreimage);
        parcel.writeString(extendimage1);
        parcel.writeString(extendimage2);
        parcel.writeString(action);
        parcel.writeParcelable(position, flag);
        parcel.writeString(descInfo);
        parcel.writeString(rank);
        parcel.writeParcelable(actionParam, flag);
    }


    public static final Parcelable.Creator<TileEntry> CREATOR = new Parcelable.Creator<TileEntry>() {
        @Override
        public TileEntry createFromParcel(Parcel parcel) {
            TileEntry entry = new TileEntry();
            entry.id = parcel.readString();
            entry.name = parcel.readString();
            entry.subname = parcel.readString();
            entry.foreimage = parcel.readString();
            entry.extendimage1 = parcel.readString();
            entry.extendimage2 = parcel.readString();
            entry.action = parcel.readString();
            entry.position = parcel.readParcelable(TilePosition.class.getClassLoader());
            entry.descInfo = parcel.readString();
            entry.rank = parcel.readString();
            entry.actionParam = parcel.readParcelable(ActionParm.class.getClassLoader());
            return entry;
        }

        @Override
        public TileEntry[] newArray(int i) {
            return new TileEntry[i];
        }
    };


    @Override
    public boolean equals(Object o) {
        TileEntry r = (TileEntry)o;
        return r.id.equals(id);
    }

    @Override
    public int describeContents() {
        return 0;
    }
}
