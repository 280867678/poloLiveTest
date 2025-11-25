package com.slzhibo.library.http.function;

public class ZhuboResponseModel<T> {
//    private T zhubo;
//
//    public T getZhubo() {
//        return zhubo;
//    }
//
//    public void setZhubo(T zhubo) {
//        this.zhubo = zhubo;
//    }
//
//    public boolean isSuccess() {
//        return zhubo != null;
//    }
//
//    public T getData() {
//        return zhubo;
//    }
//
//    private int code = 0;
//    public int getCode() {
//        return this.code;
//    }
//    private String msg;
//    public String getMessage() {
//        return this.msg;
//    }



    private int code = 0;
    private T data = null;
    // 新增：处理直接返回数组的情况
    private T pingtai; // 专门处理您的JSON结构

    private T zhubo; // 专门处理您的JSON结构

    private String msg;
    private int status;

    public int getStatus() {
        return this.status;
    }

    public void setStatus(int i) {
        this.status = i;
    }

    public boolean isSuccess() {
        return zhubo!=null;//this.code == 100001 || this.status == 1;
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
//        if(data instanceof PingtaiType){
        return zhubo;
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
