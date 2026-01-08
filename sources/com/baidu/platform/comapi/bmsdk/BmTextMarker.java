package com.baidu.platform.comapi.bmsdk;

import com.baidu.mapapi.map.Text;
import com.baidu.platform.comapi.bmsdk.style.BmTextStyle;

/* loaded from: classes.dex */
public class BmTextMarker extends BmBaseMarker {
    private String w;
    private BmTextStyle x;
    private Text y;

    public BmTextMarker() {
        super(5, nativeCreate());
    }

    private static native long nativeCreate();

    private static native boolean nativeSetStyle(long j, long j2);

    private static native boolean nativeSetText(long j, String str);

    public void a(Text text) {
        this.y = text;
    }

    public boolean b(String str) {
        this.w = str;
        return nativeSetText(this.nativeInstance, str);
    }

    public Text d() {
        return this.y;
    }

    public boolean a(BmTextStyle bmTextStyle) {
        this.x = bmTextStyle;
        if (bmTextStyle != null) {
            return nativeSetStyle(this.nativeInstance, bmTextStyle.nativeInstance);
        }
        return nativeSetStyle(this.nativeInstance, 0);
    }
}
