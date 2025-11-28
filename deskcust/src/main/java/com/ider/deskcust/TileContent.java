package com.ider.deskcust;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

import org.json.JSONException;
import org.json.JSONObject;

/**
 * Created by ider-eric on 2016/6/17.
 */
public class TileContent implements Parcelable {


    public String ContentTarget;
    public String ContentSource;
    public String YoutubeVid;
    public String ContentPackageName;
    public String ContentPackageVersion;
    public String PlayStoreUrl;
    public String AlternateUrl;
    public int StartTime;
    public String StartIndex;
    public boolean Embeded;       // play width local youtube videoview or open youtube apk
    public boolean UseAlternate;  // use the playstore or alternateurl when download apk

    public TileContent(){}

    public TileContent(JSONObject json) {
        try{
            this.ContentTarget = json.getString("ContentTarget");
            this.ContentSource = json.getString("ContentSource");
            this.YoutubeVid = json.getString("YoutubeVid");
            this.ContentPackageName = json.getString("ContentPackageName");
            this.ContentPackageVersion = json.getString("ContentPackgeVersion");
            this.PlayStoreUrl = json.getString("PlaystoreUrl");
            this.AlternateUrl = json.getString("AlternateUrl");
            this.StartIndex = json.getString("StartIndex");
            this.StartTime = json.getInt("StartTime");
            this.Embeded = Boolean.valueOf(json.getString("Embeded"));
            this.UseAlternate = Boolean.valueOf(json.getString("UseAlternate"));
        }catch (JSONException e) {
            e.printStackTrace();
        }
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel parcel, int i) {
        Bundle bundle = new Bundle();
        bundle.putString("ContentTarget", ContentTarget);
        bundle.putString("ContentSource", ContentSource);
        bundle.putString("YoutubeVid", YoutubeVid);
        bundle.putString("ContentPackageName", ContentPackageName);
        bundle.putString("ContentPackageVersion", ContentPackageVersion);
        bundle.putString("PlayStoreUrl", PlayStoreUrl);
        bundle.putString("AlternateUrl", AlternateUrl);
        bundle.putInt("StartTime", StartTime);
        bundle.putString("StartIndex", StartIndex);
        bundle.putBoolean("Embeded", Embeded);
        bundle.putBoolean("UseAlternate", UseAlternate);
        parcel.writeBundle(bundle);
    }

    public static final Parcelable.Creator<TileContent> CREATOR = new Parcelable.Creator<TileContent>() {
        @Override
        public TileContent createFromParcel(Parcel parcel) {
            Bundle bundle = parcel.readBundle();
            TileContent content = new TileContent();
            content.ContentTarget = bundle.getString("ContentTarget");
            content.ContentSource = bundle.getString("ContentSource");
            content.YoutubeVid = bundle.getString("YoutubeVid");
            content.ContentPackageName = bundle.getString("ContentPackageName");
            content.ContentPackageVersion = bundle.getString("ContentPackageVersion");
            content.PlayStoreUrl = bundle.getString("PlayStoreUrl");
            content.AlternateUrl = bundle.getString("AlternateUrl");
            content.StartTime = bundle.getInt("StartTime");
            content.StartIndex = bundle.getString("StartIndex");
            content.Embeded = bundle.getBoolean("Embeded");
            content.UseAlternate = bundle.getBoolean("UseAlternate");
            return content;
        }

        @Override
        public TileContent[] newArray(int i) {
            return new TileContent[i];
        }
    };

}
