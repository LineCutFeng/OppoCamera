package com.oplus.aiunit.vision;

import android.app.ActivityManager;
import android.content.Context;
import android.text.format.Formatter;
import android.util.DisplayMetrics;
import android.util.Log;

/* compiled from: MemorySizeCalculator.java */
/* loaded from: classes5.dex */
public final class nwc {

    /* renamed from: a  reason: collision with root package name */
    public final int f7809a;
    public final int b;
    public final int c;

    /* compiled from: MemorySizeCalculator.java */
    /* loaded from: classes5.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final Context f7810a;
        public final ActivityManager b;
        public final b c;
        public final float d;

        public a(Context context) {
            this.d = (float) 1;
            this.f7810a = context;
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            this.b = activityManager;
            this.c = new b(context.getResources().getDisplayMetrics());
            if (activityManager.isLowRamDevice()) {
                this.d = 0.0f;
            }
        }
    }

    /* compiled from: MemorySizeCalculator.java */
    /* loaded from: classes5.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public final DisplayMetrics f7811a;

        public b(DisplayMetrics displayMetrics) {
            this.f7811a = displayMetrics;
        }
    }

    public nwc(a aVar) {
        int i;
        float f;
        boolean z;
        Context context = aVar.f7810a;
        ActivityManager activityManager = aVar.b;
        if (activityManager.isLowRamDevice()) {
            i = 2097152;
        } else {
            i = 4194304;
        }
        this.c = i;
        boolean isLowRamDevice = activityManager.isLowRamDevice();
        float memoryClass = (float) (activityManager.getMemoryClass() * 1024 * 1024);
        if (isLowRamDevice) {
            f = 0.33f;
        } else {
            f = 0.4f;
        }
        int round = Math.round(memoryClass * f);
        DisplayMetrics displayMetrics = aVar.c.f7811a;
        float f2 = (float) (displayMetrics.widthPixels * displayMetrics.heightPixels * 4);
        float f3 = aVar.d;
        int round2 = Math.round(f2 * f3);
        int round3 = Math.round(f2 * 2.0f);
        int i2 = round - i;
        int i3 = round3 + round2;
        if (i3 <= i2) {
            this.b = round3;
            this.f7809a = round2;
        } else {
            float f4 = ((float) i2) / (f3 + 2.0f);
            this.b = Math.round(2.0f * f4);
            this.f7809a = Math.round(f4 * f3);
        }
        if (Log.isLoggable("MemorySizeCalculator", 3)) {
            StringBuilder sb = new StringBuilder("Calculation complete, Calculated memory cache size: ");
            sb.append(Formatter.formatFileSize(context, (long) this.b));
            sb.append(", pool size: ");
            sb.append(Formatter.formatFileSize(context, (long) this.f7809a));
            sb.append(", byte array size: ");
            sb.append(Formatter.formatFileSize(context, (long) i));
            sb.append(", memory class limited? ");
            if (i3 > round) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            sb.append(", max size: ");
            sb.append(Formatter.formatFileSize(context, (long) round));
            sb.append(", memoryClass: ");
            sb.append(activityManager.getMemoryClass());
            sb.append(", isLowMemoryDevice: ");
            sb.append(activityManager.isLowRamDevice());
            Log.d("MemorySizeCalculator", sb.toString());
        }
    }
}
