package com.ider.deskcust;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/**
 * Created by ider-eric on 2016/6/17.
 */
public class TilePoster implements Parcelable {

//    public String orignal;
    public String profile;
    public String thumbnail;
    public String[] tiles;
    public String tileRotateDuration;

    public TilePoster(){}

    public TilePoster(JSONObject json) {
        try{
//            this.orignal = json.getString("Orignal");
            this.profile = json.getString("Profile");
            this.thumbnail = json.getString("Thumbnail");
            this.tileRotateDuration = json.getString("TileRotateDuration");
            JSONArray array = json.getJSONArray("Tile");
            tiles = new String[array.length()];
            for(int i = 0; i < array.length(); i++) {
                tiles[i] = array.getString(i);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }

    }


    @Override
    public void writeToParcel(Parcel parcel, int i) {
        Bundle bundle = new Bundle();
//        bundle.putString("Orignal", orignal);
        bundle.putString("Profile", profile);
        bundle.putString("Thumbnail", thumbnail);
        bundle.putStringArray("Tiles", tiles);
        bundle.putString("TileRotateDuration",tileRotateDuration);
        parcel.writeBundle(bundle);
    }

    @Override
    public int describeContents() {
        return 0;
    }

    public static final Parcelable.Creator<TilePoster> CREATOR = new Parcelable.Creator<TilePoster>() {
        @Override
        public TilePoster createFromParcel(Parcel parcel) {
            Bundle bundle = parcel.readBundle();
            TilePoster poster = new TilePoster();
//            poster.orignal = bundle.getString("Orignal");
            poster.profile = bundle.getString("Profile");
            poster.thumbnail = bundle.getString("Thumbnail");
            poster.tiles = bundle.getStringArray("Tiles");
            poster.tileRotateDuration = bundle.getString("TileRotateDuration");
            return poster;
        }

        @Override
        public TilePoster[] newArray(int i) {
            return new TilePoster[i];
        }
    };
}
