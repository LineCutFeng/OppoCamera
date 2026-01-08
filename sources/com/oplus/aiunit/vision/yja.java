package com.oplus.aiunit.vision;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: IRequest.kt */
/* loaded from: classes6.dex */
public final class yja {

    /* renamed from: a  reason: collision with root package name */
    public final String f12577a;
    public final Map<String, String> b;
    public final Map<String, String> c;
    public final Map<String, Object> d;

    /* compiled from: IRequest.kt */
    /* loaded from: classes6.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public String f12578a;
        public final ConcurrentHashMap b = new ConcurrentHashMap();
        public final ConcurrentHashMap c = new ConcurrentHashMap();
        public final ConcurrentHashMap d = new ConcurrentHashMap();

        public final void a(String str, String str2) {
            Intrinsics.checkParameterIsNotNull(str, "key");
            Intrinsics.checkParameterIsNotNull(str2, "value");
            this.b.put(str, str2);
        }

        public final yja b() {
            boolean z;
            String str = this.f12578a;
            if (str == null || str.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                String str2 = this.f12578a;
                if (str2 == null) {
                    str2 = "";
                }
                return new yja(str2, this.b, this.c, this.d);
            }
            throw new IllegalArgumentException("make sure you have correct url ..., current is null");
        }

        public final void c(int i, int i2, int i3) {
            ConcurrentHashMap concurrentHashMap = this.d;
            if (i > 0) {
                concurrentHashMap.put("OKHTTP_CONNECT_TIME_OUT", Integer.valueOf(i));
            }
            if (i2 > 0) {
                concurrentHashMap.put("OKHTTP_READ_TIME_OUT", Integer.valueOf(i2));
            }
            if (i3 > 0) {
                concurrentHashMap.put("OKHTTP_WRITE_TIME_OUT", Integer.valueOf(i3));
            }
        }
    }

    public yja() {
        throw null;
    }

    public yja(String str, ConcurrentHashMap concurrentHashMap, ConcurrentHashMap concurrentHashMap2, ConcurrentHashMap concurrentHashMap3) {
        this.f12577a = str;
        this.b = concurrentHashMap;
        this.c = concurrentHashMap2;
        this.d = concurrentHashMap3;
    }
}
