package com.oplusos.vfxsdk.forecast;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;

/* compiled from: NativeForecast.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplusos/vfxsdk/forecast/NativeForecast;", "", "<init>", "()V", "com.oplusos.vfxsdk.forecast.5.0.18_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class NativeForecast {
    static {
        System.loadLibrary("forecast");
    }

    @JvmStatic
    public static final native long create(long j);

    @JvmStatic
    public static final native void destroy(long j);

    @JvmStatic
    public static final native TouchPointInfo predictTouchPoint(long j);

    @JvmStatic
    public static final native void pushTouchPoint(long j, TouchPointInfo touchPointInfo);

    @JvmStatic
    public static final native void reset(long j);

    @JvmStatic
    public static final native void setDpi(long j, float f, float f2);

    @JvmStatic
    public static final native void setMaxPredictTime(long j, float f);

    @JvmStatic
    public static final native void setRefreshRate(long j, float f);
}
