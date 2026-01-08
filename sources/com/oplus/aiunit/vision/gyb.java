package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.mapability.location.LocationFactory$LocationSource;

/* compiled from: LocationFactory.kt */
/* loaded from: classes9.dex */
public final /* synthetic */ class gyb {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ int[] f4845a;

    static {
        int[] iArr = new int[LocationFactory$LocationSource.values().length];
        try {
            iArr[LocationFactory$LocationSource.SystemNet.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[LocationFactory$LocationSource.SystemGps.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f4845a = iArr;
    }
}
