package com.slzhibo.library.model.zhibo;

import java.util.List;

// 创建对应的响应模型类来匹配JSON结构
public class ZhuboListResponse {
    private List<ZhuboType> zhubo;

    public List<ZhuboType> getZhubo() {
        return zhubo;
    }

    public void setZhubo(List<ZhuboType> zhubo) {
        this.zhubo = zhubo;
    }
}

