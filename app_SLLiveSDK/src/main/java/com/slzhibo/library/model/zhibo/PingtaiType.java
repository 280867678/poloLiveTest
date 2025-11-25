package com.slzhibo.library.model.zhibo;

import android.os.Parcel;
import android.os.Parcelable;

import com.slzhibo.library.model.UserEntity;

import java.util.List;
import java.util.ArrayList;
//import com.fasterxml.jackson.annotation.JsonProperty;

public class PingtaiType implements  Parcelable{
    private String address;
    private String xinimg;
    private String Number;
    private String title;

    // Constructors
    public PingtaiType() {}

    public PingtaiType(String str) {
        title = str;
    }


    public PingtaiType(Parcel in) {
        address = in.readString();
        xinimg = in.readString();
        Number = in.readString();
        title = in.readString();
    }

    public static final Creator<PingtaiType> CREATOR = new Creator<PingtaiType>() {
        @Override
        public PingtaiType createFromParcel(Parcel in) {
            return new PingtaiType(in);
        }

        @Override
        public PingtaiType[] newArray(int size) {
            return new PingtaiType[size];
        }
    };

    // Getters and Setters
    public String getaddress() {
        return address;
    }

    public void setaddress(String address) {
        this.address = address;
    }

    public String getxinimg() {
        return xinimg;
    }

    public void setxinimg(String xinimg) {
        this.xinimg = xinimg;
    }

    public String getNumber() {
        return Number;
    }

    public void setNumber(String Number) {
        this.Number = Number;
    }

    public String gettitle() {
        return title;
    }

    public void settitle(String title) {
        this.title = title;
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(address);
        dest.writeString(xinimg);
        dest.writeString(Number);
        dest.writeString(title);
    }
}

