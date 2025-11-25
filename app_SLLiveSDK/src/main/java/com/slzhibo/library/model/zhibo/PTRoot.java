package com.slzhibo.library.model.zhibo;

import android.os.Parcel;
import android.os.Parcelable;

import java.util.List;

public class PTRoot implements Parcelable {
    private List<PingtaiType> pingtai;

    // Constructors
    public PTRoot() {}

    protected PTRoot(Parcel in) {
    }

    public static final Creator<PTRoot> CREATOR = new Creator<PTRoot>() {
        @Override
        public PTRoot createFromParcel(Parcel in) {
            return new PTRoot(in);
        }

        @Override
        public PTRoot[] newArray(int size) {
            return new PTRoot[size];
        }
    };

    // Getters and Setters
    public List<PingtaiType> getpingtai() {
        return pingtai;
    }

    public void setpingtai(List<PingtaiType> pingtai) {
        this.pingtai = pingtai;
    }


    @Override
    public int describeContents() {
        return 0;
    }


    @Override
    public void writeToParcel(Parcel dest, int flags) {
    }
}

