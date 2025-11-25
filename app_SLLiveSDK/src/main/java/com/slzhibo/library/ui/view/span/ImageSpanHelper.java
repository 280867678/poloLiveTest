package com.slzhibo.library.ui.view.span;

public interface ImageSpanHelper {

    public enum VerticalAlignType {
        ALIGN_BOTTOM,
        ALIGN_BASELINE
    }

    void setHeight(int i);

    void setMarginBottom(int i);

    void setMarginLeft(int i);

    void setMarginRight(int i);

    void setVerticalAlignType(VerticalAlignType verticalAlignType);

    void setWidth(int i);
}
