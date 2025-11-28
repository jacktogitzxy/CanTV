package com.ider.deskcust;

import android.os.Parcel;
import android.os.Parcelable;

import org.json.JSONException;
import org.json.JSONObject;

/**
 * Created by ider-eric on 2016/6/17.
 */
public class TileButton implements Parcelable {

    public String Label;
    public String IconUrl;
    public String ButtonTarget;
    public String ButtonPackageName;

    public TileButton() {}

    public TileButton(JSONObject json) {
        try {
            Label = json.getString("Label");
            IconUrl = json.getString("IconUrl");
            ButtonTarget = json.getString("ButtonTarget");
            ButtonPackageName = json.getString("ButtonPackageName");
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }


    @Override
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeStringArray(new String[]{Label, IconUrl, ButtonTarget, ButtonPackageName});
    }

    @Override
    public int describeContents() {
        return 0;
    }

    public static final Parcelable.Creator<TileButton> CREATOR = new Parcelable.Creator<TileButton>() {
        @Override
        public TileButton createFromParcel(Parcel parcel) {
            String[] array = new String[4];
            parcel.readStringArray(array);
            TileButton button = new TileButton();
            button.Label = array[0];
            button.IconUrl = array[1];
            button.ButtonTarget = array[2];
            button.ButtonPackageName = array[3];
            return button;
        }

        @Override
        public TileButton[] newArray(int i) {
            return new TileButton[i];
        }
    };
}
