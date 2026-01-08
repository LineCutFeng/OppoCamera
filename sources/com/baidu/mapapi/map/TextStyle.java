package com.baidu.mapapi.map;

import android.graphics.Typeface;
import com.baidu.platform.comapi.bmsdk.style.BmTextStyle;

/* loaded from: classes.dex */
public class TextStyle {

    /* renamed from: a  reason: collision with root package name */
    private BmTextStyle f716a;

    public TextStyle() {
        if (OverlayUtil.isOverlayUpgrade()) {
            this.f716a = new BmTextStyle();
            return;
        }
        throw new NullPointerException("BDMapSDKException: TextStyle must be used in Overlay2.0");
    }

    public BmTextStyle getBmTextStyle() {
        return this.f716a;
    }

    public void setBorderColor(int i) {
        if (OverlayUtil.isOverlayUpgrade()) {
            this.f716a.a(i);
        }
    }

    public void setBorderWidth(int i) {
        if (OverlayUtil.isOverlayUpgrade()) {
            this.f716a.b(i);
        }
    }

    public void setFontOption(Typeface typeface) {
        if (OverlayUtil.isOverlayUpgrade()) {
            this.f716a.c(typeface.getStyle());
        }
    }

    public void setTextColor(int i) {
        if (OverlayUtil.isOverlayUpgrade()) {
            this.f716a.d(i);
        }
    }

    public void setTextSize(int i) {
        if (OverlayUtil.isOverlayUpgrade()) {
            this.f716a.e(i);
        }
    }
}
