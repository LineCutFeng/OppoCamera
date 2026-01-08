package com.oplus.aiunit.vision;

import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import org.apache.commons.io.FileUtils;

/* compiled from: RamSizeUtil.kt */
/* loaded from: classes8.dex */
public final class rei {

    /* renamed from: a  reason: collision with root package name */
    public static final Map<Integer, Double> f9402a = MapsKt.mapOf(TuplesKt.to(4, Double.valueOf(3.5d)), TuplesKt.to(6, Double.valueOf(4.5d)), TuplesKt.to(8, Double.valueOf(6.5d)), TuplesKt.to(10, Double.valueOf(8.5d)), TuplesKt.to(12, Double.valueOf(10.5d)), TuplesKt.to(16, Double.valueOf(12.5d)), TuplesKt.to(18, Double.valueOf(16.5d)), TuplesKt.to(24, Double.valueOf(18.5d)));

    @JvmStatic
    public static final boolean a(int i) {
        long j;
        synchronized (v1c.class) {
            if (v1c.f11066a) {
                v1c.a();
                v1c.f11066a = false;
            }
            j = v1c.b;
        }
        if ((((double) j) * 1.0d) / ((double) FileUtils.ONE_GB) > f9402a.getOrDefault(Integer.valueOf(i), Double.valueOf((double) i)).doubleValue()) {
            return true;
        }
        return false;
    }
}
