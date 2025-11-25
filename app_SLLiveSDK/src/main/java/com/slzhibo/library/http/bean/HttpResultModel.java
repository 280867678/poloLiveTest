package com.slzhibo.library.http.bean;

import com.google.android.exoplayer2.util.Log;
import com.slzhibo.library.model.zhibo.PingtaiType;

/* loaded from: classes6.dex */
public class HttpResultModel<T> {
    private int code = 0;
    private T data = null;
    // 新增：处理直接返回数组的情况
    public T pingtai; // 专门处理您的JSON结构

    public T zhubo; // 专门处理您的JSON结构

    private String msg;
    private int status;

    public int getStatus() {
        return this.status;
    }

    public void setStatus(int i) {
        this.status = i;
    }

    public boolean isSuccess() {
        return true;//this.code == 100001 || this.status == 1;
    }

    public boolean isCallFail() {
        return this.code == 200009;
    }

    public String getMessage() {
        return this.msg;
    }

    public void setMessage(String str) {
        this.msg = str;
    }

    public T getData() {
//        if(pingtai instanceof PingtaiType){
//            return pingtai;
//        }else{
//
//        }


//        if(pingtai != null){
//            Log.e("pingtai:",pingtai.toString());
            return zhubo;
//        }
//        if(zhubo != null){
//            Log.e("zhubo:",zhubo.toString());
//            return zhubo;
//        }
//            return pingtai;
//        }
//        return this.data;
    }

    public void setData(T t) {
        this.data = t;
    }

    public int getCode() {
        return this.code;
    }
}
// 修改HttpResultModel以支持泛型数据
//public class HttpResultModel<T> {
//    private int code = 0;
//    private T data = null;
//    private String msg;
//    private int status;
//
//    public int getStatus() {
//        return this.status;
//    }
//
//    public void setStatus(int i) {
//        this.status = i;
//    }
//
//    public boolean isSuccess() {
//        return this.code == 100001 || this.status == 1;
//    }
//
//    public boolean isCallFail() {
//        return this.code == 200009;
//    }
//
//    public String getMessage() {
//        return this.msg;
//    }
//
//    public void setMessage(String str) {
//        this.msg = str;
//    }
//
//    public T getData() {
//        return this.data;
//    }
//
//    public void setData(T t) {
//        this.data = t;
//    }
//
//    public int getCode() {
//        return this.code;
//    }
//}