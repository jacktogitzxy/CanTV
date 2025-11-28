package com.ider.deskcust;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;

import org.json.JSONException;
import org.json.JSONObject;

/**
 * Created by ider-eric on 2016/6/17.
 */
public class TilePosition implements Parcelable {

    public int left, top, width, height;

    public TilePosition(int top, int left, int width, int height) {
        this.top = top;
        this.left = left;
        this.width = width;
        this.height = height;
    }

    public TilePosition(String json) {
        try {
            this.left = Integer.parseInt(json.substring(0,1));
            this.top = Integer.parseInt(json.substring(2,3));
            this.width = Integer.parseInt(json.substring(4,5));
            this.height = Integer.parseInt(json.substring(6,7));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeIntArray(new int[]{ top, left, width, height });
    }

    @Override
    public int describeContents() {
        return 0;
    }

    public static final Parcelable.Creator<TilePosition> CREATOR = new Parcelable.Creator<TilePosition>() {
        @Override
        public TilePosition createFromParcel(Parcel parcel) {
            int[] position = new int[4];
            parcel.readIntArray(position);
            return new TilePosition(position[0], position[1], position[2], position[3]);

        }

        @Override
        public TilePosition[] newArray(int i) {
            return new TilePosition[i];
        }
    };
}
