package com.oplus.aiunit.vision;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CacheManager.kt */
/* loaded from: classes10.dex */
public final class nu2 extends Lambda implements Function1<xl7<h16, ?>, h16> {
    public static final nu2 INSTANCE = new nu2();

    public nu2() {
        super(1);
    }

    public final h16 invoke(xl7<h16, ?> xl7) {
        Object obj;
        Intrinsics.checkNotNullParameter(xl7, "it");
        synchronized (xl7) {
            obj = null;
            if (xl7.f8146a.isEmpty()) {
                kg8.o(xl7.h(), "[pop] error because saveEntryList is empty", null);
            } else {
                Object removeLast = CollectionsKt.removeLast(xl7.f8146a);
                if (removeLast != 0) {
                    xl7.c = xl7.f8146a.size() - 1;
                    obj = xl7.i(null, removeLast);
                    if (obj != null) {
                        ((ex7) xl7.b.getValue()).c();
                    }
                }
            }
        }
        return (h16) obj;
    }
}
