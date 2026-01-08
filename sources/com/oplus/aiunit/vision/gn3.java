package com.oplus.aiunit.vision;

import android.os.StatFs;
import android.text.TextUtils;
import android.util.Log;
import com.oplus.log.ISimpleLog;
import com.oplus.log.Logger;
import java.io.File;
import java.nio.file.Files;
import org.apache.commons.io.FileUtils;

/* compiled from: CloudNearLog.java */
/* loaded from: classes6.dex */
public final class gn3 {
    public rnk c;
    public String d;
    public String g;

    /* renamed from: a  reason: collision with root package name */
    public Logger f4662a = null;
    public ISimpleLog b = null;
    public volatile long e = 0;
    public volatile boolean f = true;

    /* compiled from: CloudNearLog.java */
    /* loaded from: classes6.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public static final gn3 f4663a = new gn3();
    }

    public static void b(String str) {
        try {
            c(str);
        } catch (Exception e) {
            StringBuilder sb = new StringBuilder("deleteLogFiles exception e:");
            sb.append(e);
            sb.append(" msg:");
            df1.a(e, sb, "CloudNearLog");
        }
    }

    public static void c(String str) {
        File[] listFiles;
        if (!TextUtils.isEmpty(str)) {
            File file = new File(str);
            if (file.exists() && file.isDirectory() && (listFiles = file.listFiles()) != null) {
                Log.w("CloudNearLog", "deleteLogFiles delete logFiles.length:" + listFiles.length + " logPath:" + str);
                for (File file2 : listFiles) {
                    if (file2 != null) {
                        Files.delete(file2.toPath());
                    }
                }
            }
        }
    }

    public final boolean a() {
        boolean z = false;
        if (this.b == null) {
            return false;
        }
        if (Thread.currentThread().getName().startsWith("CloudKitLogThread ")) {
            Log.e("CloudNearLog", "break loop executeLogRunnable call checkEnableWriteLog");
            return false;
        }
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - this.e > 180000) {
            z = true;
        }
        if (z) {
            dv3.b(new Runnable(currentTimeMillis) { // from class: com.oplus.aiunit.vision.bn3
                public final /* synthetic */ long b;

                {
                    this.b = r2;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    boolean z2;
                    gn3 gn3 = gn3.this;
                    long j = this.b;
                    boolean z3 = true;
                    if (j - gn3.e > 180000) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        if (gn3.d() || gn3.e()) {
                            z3 = false;
                        }
                        gn3.f = z3;
                        if (!gn3.f) {
                            Log.w("CloudNearLog", "checkEnableWriteLog LocalStorageNotEnough enableWriteLog=false, currentTs:" + j);
                        }
                    }
                    gn3.e = j;
                }
            });
        }
        return this.f;
    }

    public final boolean d() {
        String str = this.d;
        try {
            StatFs statFs = new StatFs(str);
            long availableBlocksLong = statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong();
            if (availableBlocksLong > FileUtils.ONE_GB) {
                return false;
            }
            Log.i("CloudNearLog", "isLocalStorageNotEnough not enough availableStorage:" + availableBlocksLong + "<= 1073741824, checkPath:" + str);
            return true;
        } catch (Exception e) {
            df1.a(e, new StringBuilder("isLocalStorageNotEnough exception "), "CloudNearLog");
            return false;
        }
    }

    public final boolean e() {
        try {
            return f();
        } catch (Exception e) {
            StringBuilder sb = new StringBuilder("isXLogFileSizeTooLarger exception ");
            sb.append(e);
            sb.append(", msg:");
            df1.a(e, sb, "CloudNearLog");
            return false;
        }
    }

    public final boolean f() {
        File[] listFiles;
        boolean z = false;
        if (this.g == null) {
            return false;
        }
        File file = new File(this.g);
        if (!(file.exists() && file.isDirectory() && (listFiles = file.listFiles()) != null)) {
            return false;
        }
        long j = 0;
        for (File file2 : listFiles) {
            if (file2 != null) {
                j = file2.length() + j;
            }
        }
        if (j > FileUtils.ONE_GB) {
            z = true;
        }
        if (z) {
            Log.e("CloudNearLog", "isXLogFileSizeTooLarger true totalSize:" + j + ", MAX_TOTAL_LOG_SIZE:1073741824");
        }
        return z;
    }
}
