package com.baidu.platform.comapi.bmsdk;

import com.baidu.platform.comapi.bmsdk.animation.BmAnimation;

/* loaded from: classes.dex */
public abstract class BmDrawItem extends BmObject {
    int d;

    /* renamed from: a  reason: collision with root package name */
    protected int f1042a = 1;
    protected float b = 1.0f;
    protected String c = "";
    private int e = 4;
    private int f = 22;
    long g = -1;
    protected BmAnimation h = null;

    private BmDrawItem() {
        super(2, 0);
    }

    private static native boolean nativeSetAnimation(long j, long j2);

    private static native boolean nativeSetClickable(long j, boolean z);

    private static native boolean nativeSetHoleClickable(long j, boolean z);

    private static native boolean nativeSetOpacity(long j, float f);

    private static native boolean nativeSetShowLevel(long j, int i, int i2);

    private static native boolean nativeSetVisibility(long j, int i);

    public long a() {
        return this.g;
    }

    public int b() {
        return this.d;
    }

    public boolean c(int i) {
        this.f1042a = i;
        return nativeSetVisibility(getNativeInstance(), i);
    }

    @Override // com.baidu.platform.comapi.bmsdk.BmObject, java.lang.AutoCloseable
    public void close() {
        super.close();
    }

    public void d(int i) {
        this.d = i;
    }

    public void a(long j) {
        this.g = j;
    }

    public boolean b(int i) {
        return nativeSetShowLevel(this.nativeInstance, i, this.f);
    }

    public boolean a(int i, int i2) {
        this.e = i;
        this.f = i2;
        return nativeSetShowLevel(this.nativeInstance, i, i2);
    }

    public boolean b(boolean z) {
        return nativeSetHoleClickable(getNativeInstance(), z);
    }

    public boolean a(int i) {
        return nativeSetShowLevel(getNativeInstance(), this.e, i);
    }

    public boolean a(float f) {
        this.b = f;
        return nativeSetOpacity(getNativeInstance(), f);
    }

    public BmDrawItem(int i, long j) {
        super(i, j);
    }

    public boolean a(boolean z) {
        return nativeSetClickable(getNativeInstance(), z);
    }

    public boolean a(BmAnimation bmAnimation) {
        this.h = bmAnimation;
        return nativeSetAnimation(getNativeInstance(), bmAnimation == null ? 0 : bmAnimation.getNativeInstance());
    }
}
