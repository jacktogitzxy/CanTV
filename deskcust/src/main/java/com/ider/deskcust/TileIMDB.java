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
public class TileIMDB implements Parcelable {

    public String title;
    public String[] metaline;
    public String[] description;

    public TileIMDB() {};
    public TileIMDB(JSONObject json) {
        try {
            title = json.getString("Title");
            JSONArray ml = json.getJSONArray("Metaline");
            JSONArray dct = json.getJSONArray("Description");
            metaline = new String[ml.length()];
            description = new String[dct.length()];
            for(int i = 0; i < ml.length(); i++) {
                metaline[i] = ml.getString(i);
            }
            for(int i = 0; i < dct.length(); i++) {
                description[i] = dct.getString(i);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void writeToParcel(Parcel parcel, int i) {
        Bundle bundle = new Bundle();
        bundle.putString("Title", title);
        bundle.putStringArray("Metaline", metaline);
        bundle.putStringArray("Description", description);
        parcel.writeBundle(bundle);

    }

    @Override
    public int describeContents() {
        return 0;
    }

    public static final Parcelable.Creator<TileIMDB> CREATOR = new Parcelable.Creator<TileIMDB>() {
        @Override
        public TileIMDB createFromParcel(Parcel parcel) {
            Bundle bundle = parcel.readBundle();
            TileIMDB imdb = new TileIMDB();
            imdb.title = bundle.getString("Title");
            imdb.metaline = bundle.getStringArray("Metaline");
            imdb.description = bundle.getStringArray("Description");
            return imdb;
        }

        @Override
        public TileIMDB[] newArray(int i) {
            return new TileIMDB[i];
        }
    };
}
