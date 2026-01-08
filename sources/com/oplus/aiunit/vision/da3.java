package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Handler;
import android.util.ArrayMap;
import com.oplus.aiunit.vision.n5o;

/* compiled from: ChattyEventTracker.java */
/* loaded from: classes11.dex */
public final class da3 {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayMap f3169a = new ArrayMap();
    public int b;

    /* compiled from: ChattyEventTracker.java */
    /* loaded from: classes11.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public final String f3170a;
        public final String b;
        public final String c;
        public int d;

        public a(String str, String str2, String str3) {
            this.f3170a = str;
            this.b = str2;
            this.c = str3;
        }
    }

    /* compiled from: ChattyEventTracker.java */
    /* loaded from: classes11.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public static final da3 f3171a = new da3();
    }

    public final void a(Context context) {
        for (a aVar : this.f3169a.values()) {
            zl4 zl4 = new zl4(context, 0);
            ArrayMap arrayMap = new ArrayMap();
            arrayMap.put("app_id", String.valueOf(aVar.f3170a));
            arrayMap.put("log_tag", aVar.b);
            arrayMap.put("event_id", aVar.c);
            arrayMap.put("times", String.valueOf(aVar.d));
            zl4.d(arrayMap);
            xl4.m(context, zl4);
        }
        this.b = 0;
        this.f3169a.clear();
        int i = n5o.d;
        n5o n5o = n5o.b.f7446a;
        synchronized (n5o) {
            Handler handler = n5o.c;
            if (handler != null) {
                handler.removeMessages(1);
            } else {
                n5o.b.remove(1);
            }
        }
    }
}
