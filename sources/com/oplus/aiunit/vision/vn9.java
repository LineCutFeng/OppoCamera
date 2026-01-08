package com.oplus.aiunit.vision;

import android.util.Log;
import androidx.annotation.GuardedBy;
import androidx.annotation.VisibleForTesting;
import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: HardwareConfigState.java */
/* loaded from: classes5.dex */
public final class vn9 {
    public static final File d = new File("/proc/self/fd");
    public static volatile vn9 e;
    @GuardedBy("this")
    public int b;
    @GuardedBy("this")
    public boolean c = true;

    /* renamed from: a  reason: collision with root package name */
    public final int f11343a = 20000;

    @VisibleForTesting
    public vn9() {
        new AtomicBoolean(false);
    }

    public static vn9 a() {
        if (e == null) {
            synchronized (vn9.class) {
                if (e == null) {
                    e = new vn9();
                }
            }
        }
        return e;
    }

    public final boolean b(int i, int i2, boolean z, boolean z2) {
        boolean z3;
        boolean z4;
        if (!z) {
            if (Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed by caller");
            }
            return false;
        } else if (z2) {
            if (Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed because exif orientation is required");
            }
            return false;
        } else if (i < 0 || i2 < 0) {
            if (Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed because of invalid dimensions");
            }
            return false;
        } else {
            synchronized (this) {
                int i3 = this.b + 1;
                this.b = i3;
                if (i3 >= 50) {
                    this.b = 0;
                    int length = d.list().length;
                    long j = (long) this.f11343a;
                    if (((long) length) < j) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    this.c = z4;
                    if (!z4 && Log.isLoggable("Downsampler", 5)) {
                        Log.w("Downsampler", "Excluding HARDWARE bitmap config because we're over the file descriptor limit, file descriptors " + length + ", limit " + j);
                    }
                }
                z3 = this.c;
            }
            if (z3) {
                return true;
            }
            if (Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed because there are insufficient FDs");
            }
            return false;
        }
    }
}
