package com.slzhibo.library.http.bean;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes6.dex */
//public class HttpResultPageModel<T> {
//    public int adapterSpanPosition;
//    public int pageNumber = 1;
//    public int pageSize = 0;
//    public int totalRowsCount = 0;
//    public int totalPageCount = 1;
//    public String totalPrice = "0";
//    public String totalGold = "0";
//    public List<T> dataList = new ArrayList();
//
//    private T zhubo;
//    public boolean isHasBanner = false;
//
//    public boolean isMorePage() {
//        int i;
//        int i2 = this.totalPageCount;
//        return i2 == 0 || (i = this.pageNumber) == 0 || i >= i2;
//    }
//
//    public boolean isNoEmptyData() {
//        return this.totalRowsCount > 0;
//    }
//
//    public String toString() {
//        return "HttpResultPageModel{dataList=" + this.dataList + '}';
//    }
//
//
//}
public class HttpResultPageModel<T> {
//    public int adapterSpanPosition;
//    public int pageNumber = 1;
//    public int pageSize = 0;
//    public int totalRowsCount = 0;
//    public int totalPageCount = 1;
//    public String totalPrice = "0";
//    public String totalGold = "0";
//    public List<T> dataList = new ArrayList<>();

    // 新增字段来匹配JSON中的zhubo数组
    public List<T> zhubo = new ArrayList<>();

    private T zhuboItem; // 如果需要单个对象可以使用这个
    public boolean isHasBanner = false;

    public boolean isMorePage() {
//        int i;
//        int i2 = this.totalPageCount;
//        return i2 == 0 || (i = this.pageNumber) == 0 || i >= i2;
        return false;
    }

    public boolean isNoEmptyData() {
        return   (zhubo != null && !zhubo.isEmpty());
    }

    public String toString() {
        return "HttpResultPageModel{dataList="   + ", zhubo=" + this.zhubo + '}';
    }

    // 添加一个方法来获取数据（优先返回zhubo，如果没有则返回dataList）
    public List<T> getData() {
        if (zhubo != null && !zhubo.isEmpty()) {
            return zhubo;
        }
        return zhubo;
    }
}