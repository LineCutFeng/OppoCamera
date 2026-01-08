package com.baidu.platform.comapi.bmsdk;

import com.baidu.mapapi.map.Polygon;
import com.baidu.platform.comapi.bmsdk.style.BmSurfaceStyle;

/* loaded from: classes.dex */
public class BmPolygon extends BmDrawItem {
    private Polygon i;

    public BmPolygon() {
        super(10, nativeCreate());
    }

    private static native boolean nativeAddGeoElement(long j, long j2);

    private static native boolean nativeAddHoleGeoElement(long j, long j2);

    private static native boolean nativeClearGeoElements(long j);

    private static native long nativeCreate();

    private static native boolean nativeSetBloomAlpha(long j, float f);

    private static native boolean nativeSetBloomBlurTimes(long j, int i);

    private static native boolean nativeSetBloomGradientASpeed(long j, float f);

    private static native boolean nativeSetBloomWidth(long j, float f);

    private static native boolean nativeSetDrawFullscreenMaskFlag(long j, boolean z);

    private static native boolean nativeSetJointType(long j, int i);

    private static native boolean nativeSetLineBloomDirection(long j, int i);

    private static native boolean nativeSetLineBloomMode(long j, int i);

    private static native boolean nativeSetSurfaceStyle(long j, long j2);

    private static native boolean nativeSetThin(long j, int i);

    private static native boolean nativeSetThinFactor(long j, float f);

    public void a(Polygon polygon) {
        this.i = polygon;
    }

    public boolean b(BmGeoElement bmGeoElement) {
        return nativeAddHoleGeoElement(getNativeInstance(), bmGeoElement.getNativeInstance());
    }

    public boolean c() {
        return nativeClearGeoElements(getNativeInstance());
    }

    public Polygon d() {
        return this.i;
    }

    public boolean e(float f) {
        return nativeSetThinFactor(getNativeInstance(), f);
    }

    public boolean f(int i) {
        return nativeSetJointType(getNativeInstance(), i);
    }

    public boolean g(int i) {
        return nativeSetLineBloomDirection(getNativeInstance(), i);
    }

    public boolean h(int i) {
        return nativeSetLineBloomMode(getNativeInstance(), i);
    }

    public boolean i(int i) {
        return nativeSetThin(getNativeInstance(), i);
    }

    public boolean a(BmGeoElement bmGeoElement) {
        return nativeAddGeoElement(getNativeInstance(), bmGeoElement.getNativeInstance());
    }

    public boolean b(float f) {
        return nativeSetBloomAlpha(getNativeInstance(), f);
    }

    public boolean c(float f) {
        return nativeSetBloomGradientASpeed(getNativeInstance(), f);
    }

    public boolean d(float f) {
        return nativeSetBloomWidth(getNativeInstance(), f);
    }

    public boolean e(int i) {
        return nativeSetBloomBlurTimes(getNativeInstance(), i);
    }

    public void a(BmSurfaceStyle bmSurfaceStyle) {
        if (bmSurfaceStyle != null) {
            nativeSetSurfaceStyle(getNativeInstance(), bmSurfaceStyle.getNativeInstance());
        } else {
            nativeSetSurfaceStyle(getNativeInstance(), 0);
        }
    }
}
