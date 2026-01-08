package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.j62;
import com.oplus.aiunit.vision.l62;
import com.oplus.gallery.business_lib.cache.CacheType;
import java.util.LinkedList;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SDCardMediaCacheManager.kt */
/* loaded from: classes8.dex */
public final class j8j {

    /* renamed from: a  reason: collision with root package name */
    public static final LinkedList<ojc> f5803a = new LinkedList<>();
    public static String b;

    public static final void a(long j, ojc ojc) {
        if (j - ojc.f8084a >= 5000) {
            return;
        }
        if (m6m.j(ojc.c)) {
            bl5.a(new ora(ojc.b, CacheType.IMAGE_BLOB_CACHE, ojc.c, ojc.e));
            Lazy<j62> lazy = j62.c;
            j62 a2 = j62.c.a();
            int i = ojc.d;
            long j2 = ojc.e;
            long j3 = ojc.f;
            String str = ojc.g;
            a2.getClass();
            Intrinsics.checkNotNullParameter(str, "cropInfo");
            for (Map.Entry entry : a2.b.entrySet()) {
                l62 l62 = (l62) entry.getValue();
                synchronized (l62) {
                    Intrinsics.checkNotNullParameter(str, "cropInfo");
                    l62.h().removeItem(l62.c.a(j2, j3, i, str));
                }
            }
        } else if (m6m.h(ojc.c)) {
            bl5.a(new ora(ojc.b, CacheType.IMAGE_EXTEND_BLOB_CACHE, ojc.c, ojc.e));
        }
    }

    @JvmStatic
    public static final void b(qwb qwb, int i) {
        Intrinsics.checkNotNullParameter(qwb, "localItem");
        LinkedList<ojc> linkedList = f5803a;
        synchronized (linkedList) {
            long currentTimeMillis = System.currentTimeMillis();
            fue fue = qwb.b;
            Intrinsics.checkNotNullExpressionValue(fue, "getPath(...)");
            int z = qwb.z();
            long p = qwb.p();
            long x = qwb.x();
            String str = qwb.b0;
            Intrinsics.checkNotNullExpressionValue(str, "getCropRectSet(...)");
            linkedList.addLast(new ojc(currentTimeMillis, fue, i, z, p, x, str));
            if (linkedList.size() > 64) {
                linkedList.removeFirst();
            }
            Unit unit = Unit.INSTANCE;
        }
    }
}
