package com.ider.deskcust;

import android.os.Parcel;
import android.os.Parcelable;

/**
 * Created by ider-eric on 2016/6/16.
 */
public class DateTime implements Parcelable {

    public String date;
    public String time;
    public String timezone;

    public DateTime() {

    }

    public DateTime(String string) {
        String zoneDirection;
        if (string.contains("+")) {
            zoneDirection = "+";
        } else if (string.contains("-")) {
            zoneDirection = "-";
        } else {
            date = "1970-01-01";
            time = "00:00:00";
            timezone = "+00:00";
            return;
        }
        date = string.substring(0, string.indexOf("T"));
        time = string.substring(string.indexOf("T") + 1, string.indexOf(zoneDirection));
        timezone = string.substring(string.indexOf(zoneDirection), string.length());
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel parcel, int i) {
        String[] array = new String[]{date, time, timezone};
        parcel.writeStringArray(array);
    }

    public static Parcelable.Creator<DateTime> CREATOR = new Parcelable.Creator<DateTime>() {
        @Override
        public DateTime[] newArray(int i) {
            return new DateTime[i];
        }

        @Override
        public DateTime createFromParcel(Parcel parcel) {
            String[] array = new String[3];
            parcel.readStringArray(array);
            DateTime dt = new DateTime();
            dt.date = array[0];
            dt.time = array[1];
            dt.timezone = array[2];
            return dt;
        }
    };


    @Override
    public String toString() {
        return String.format("date : %s /time : %s /timezone : %s", date, time, timezone);
    }
}
