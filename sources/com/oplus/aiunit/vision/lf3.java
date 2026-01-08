package com.oplus.aiunit.vision;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.oplus.gallery.framework.abilities.ocloudsync.statistics.CloudSyncTrackHelper;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: CloudFileDeletionTrace.java */
/* loaded from: classes9.dex */
public final class lf3 {
    public static final Object c = new Object();
    public static volatile lf3 d;

    /* renamed from: a  reason: collision with root package name */
    public final a f6738a;
    public final HashMap b = new HashMap();

    /* compiled from: CloudFileDeletionTrace.java */
    /* loaded from: classes9.dex */
    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            kg8.f("CloudFileDeletionTrace", null, new kf3(message, 0));
            int i = message.what;
            lf3 lf3 = lf3.this;
            if (i == 1) {
                try {
                    lf3.a(lf3);
                } catch (Exception e) {
                    k85.b("handleMessage, e = ", e, "CloudFileDeletionTrace");
                }
                sendEmptyMessageDelayed(1, 300000);
            } else if (i != 2) {
                super.handleMessage(message);
            } else {
                try {
                    lf3.a(lf3);
                } catch (Exception e2) {
                    k85.b("handleMessage, e = ", e2, "CloudFileDeletionTrace");
                }
            }
        }
    }

    public lf3() {
        HandlerThread handlerThread = new HandlerThread("Cloud-Storage-Trace", 10);
        handlerThread.start();
        this.f6738a = new a(handlerThread.getLooper());
    }

    public static void a(lf3 lf3) {
        lf3.getClass();
        synchronized (lf3.class) {
            if (!lf3.b.isEmpty()) {
                HashMap hashMap = new HashMap(lf3.b);
                lf3.b.clear();
                for (Map.Entry entry : hashMap.entrySet()) {
                    List list = (List) entry.getValue();
                    if (!list.isEmpty()) {
                        Integer valueOf = Integer.valueOf(list.size());
                        SimpleDateFormat simpleDateFormat = CloudSyncTrackHelper.f14198a;
                        do1.b("2006014012", new yu3((String) entry.getKey(), valueOf));
                    }
                }
            }
        }
    }

    public static lf3 c() {
        if (d == null) {
            synchronized (c) {
                if (d == null) {
                    d = new lf3();
                }
            }
        }
        return d;
    }

    public final void b() {
        a aVar = this.f6738a;
        if (aVar != null) {
            aVar.removeMessages(2);
            aVar.sendEmptyMessage(2);
        }
    }

    public final void d(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str)) {
            kg8.o("CloudFileDeletionTrace", "submitTraceRequest file path is null or empty, so return.", null);
            return;
        }
        synchronized (lf3.class) {
            ((List) this.b.computeIfAbsent(str2 + "_" + str3, new fec(2))).add(str);
        }
    }

    public final void e(String str, String str2, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            d((String) it.next(), str, str2);
        }
        b();
    }
}
