package com.oplus.aiunit.vision;

import android.os.Handler;
import android.os.HandlerThread;
import java.util.ArrayList;
import java.util.List;

/* compiled from: SlimmingUsageTimeUtils.java */
/* loaded from: classes9.dex */
public final class qvk {

    /* renamed from: a  reason: collision with root package name */
    public static final long f9188a = System.currentTimeMillis();
    public static final ArrayList<String> b = new ArrayList<>();
    public static volatile Handler c = null;

    public static void a(a aVar) {
        if (c == null) {
            synchronized (qvk.class) {
                if (c == null) {
                    HandlerThread handlerThread = new HandlerThread("AlbumSlimming");
                    handlerThread.start();
                    c = new Handler(handlerThread.getLooper());
                }
            }
        }
        Handler handler = c;
        if (handler != null) {
            handler.post(aVar);
            return;
        }
        kg8.K("SlimmingUsageTimeUtils", "postTask, handler=" + handler + ", runnable=" + aVar, null);
    }

    /* compiled from: SlimmingUsageTimeUtils.java */
    /* loaded from: classes9.dex */
    public static class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public final int f9189a = 1;
        public final List<fue> b;
        public final List<String> c;
        public final boolean d;

        public a(List<String> list, boolean z) {
            this.c = list;
            this.d = z;
        }

        public static void a(boolean z, ArrayList arrayList) {
            if (!arrayList.isEmpty()) {
                int size = arrayList.size();
                String[] strArr = new String[size];
                arrayList.toArray(strArr);
                if (size > 0) {
                    e01.c().M0(strArr, z, System.currentTimeMillis());
                }
            }
        }

        /* JADX WARNING: Removed duplicated region for block: B:79:0x00ea A[SYNTHETIC] */
        /* JADX WARNING: Removed duplicated region for block: B:82:0x00db A[SYNTHETIC] */
        @Override // java.lang.Runnable
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void run() {
            /*
            // Method dump skipped, instructions count: 407
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.qvk.a.run():void");
        }

        public a(List<fue> list) {
            this.b = list;
        }
    }
}
