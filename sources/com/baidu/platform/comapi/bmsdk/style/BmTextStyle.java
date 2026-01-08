package com.baidu.platform.comapi.bmsdk.style;

import com.baidu.platform.comapi.bmsdk.BmObject;

/* loaded from: classes.dex */
public class BmTextStyle extends BmObject implements Cloneable {

    /* renamed from: a  reason: collision with root package name */
    private int f1057a = -13421773;
    private int b = 22;
    private int c = 0;
    private int d = 0;
    private int e = 0;

    public BmTextStyle() {
        super(54, nativeCreate());
    }

    private static native long nativeCreate();

    private static native boolean nativeSetBorderColor(long j, int i);

    private static native boolean nativeSetBorderWidth(long j, int i);

    private static native boolean nativeSetFontOption(long j, int i);

    private static native boolean nativeSetTextColor(long j, int i);

    private static native boolean nativeSetTextSize(long j, int i);

    public boolean a(int i) {
        this.c = i;
        return nativeSetBorderColor(this.nativeInstance, a.a(i));
    }

    public boolean b(int i) {
        this.d = i;
        return nativeSetBorderWidth(this.nativeInstance, i);
    }

    public boolean c(int i) {
        this.e = i;
        return nativeSetFontOption(this.nativeInstance, i);
    }

    public boolean d(int i) {
        this.f1057a = i;
        return nativeSetTextColor(this.nativeInstance, a.a(i));
    }

    public boolean e(int i) {
        this.b = i;
        return nativeSetTextSize(this.nativeInstance, i);
    }

    /* renamed from: a */
    public BmTextStyle clone() {
        BmTextStyle bmTextStyle = new BmTextStyle();
        bmTextStyle.d(this.f1057a);
        bmTextStyle.e(this.b);
        bmTextStyle.a(this.c);
        bmTextStyle.b(this.d);
        bmTextStyle.c(this.e);
        return bmTextStyle;
    }
}
