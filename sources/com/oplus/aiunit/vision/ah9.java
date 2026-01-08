package com.oplus.aiunit.vision;

import android.util.Log;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;

/* compiled from: GussianBlur.java */
/* loaded from: classes4.dex */
public final class ah9 {

    /* renamed from: a  reason: collision with root package name */
    public final double[] f1929a = new double[10];

    public ah9() {
        double d = 0.0d;
        for (int i = 0; i < 10; i++) {
            double d2 = (double) (9 - i);
            double d3 = (double) 1;
            this.f1929a[i] = (Math.exp(Math.pow(d2 / d3, 2.0d) * -0.5d) / Math.sqrt(6.283185307179586d)) / d3;
            if (d2 > 0.0d) {
                double[] dArr = this.f1929a;
                dArr[i] = dArr[i] * 2.0d;
            }
            d += this.f1929a[i];
            StringBuilder a2 = be8.a(SysPerformanceCollector.APP_CPU_INFO_SEPARATOR, i, SysPerformanceCollector.APP_CPU_INFO_SEPARATOR);
            a2.append(this.f1929a[i]);
            Log.e("xlab", a2.toString());
        }
        Log.e("xlab", "sum: " + d);
    }
}
