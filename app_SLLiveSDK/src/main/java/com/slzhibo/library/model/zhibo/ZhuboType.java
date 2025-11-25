package com.slzhibo.library.model.zhibo;

import android.os.Parcel;
import android.os.Parcelable;

import com.chad.library.adapter.base.entity.MultiItemEntity;

import java.util.List;
import java.util.ArrayList;

// 首先，需要修改ZhuboType类，添加Parcelable实现
public class ZhuboType implements Parcelable, MultiItemEntity {
    public String address;
    public String img;
    public String title;

    // Constructors
    public ZhuboType() {}

    protected ZhuboType(Parcel in) {
        address = in.readString();
        img = in.readString();
        title = in.readString();
    }

    public static final Creator<ZhuboType> CREATOR = new Creator<ZhuboType>() {
        @Override
        public ZhuboType createFromParcel(Parcel in) {
            return new ZhuboType(in);
        }

        @Override
        public ZhuboType[] newArray(int size) {
            return new ZhuboType[size];
        }
    };

    // Getters and Setters (使用正确的命名规范)
    public String getaddress() {
        return address;
    }

    public void setaddress(String address) {
        this.address = address;
    }

    public String getimg() {
        return img;
    }

    public void setimg(String img) {
        this.img = img;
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
        dest.writeString(img);
        dest.writeString(title);
    }

    @Override
    public int getItemType() {
        return 1;
    }
}