package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SecurityShareCacheFileUtils.kt */
/* loaded from: classes8.dex */
public final class noj implements hha {
    @JvmStatic
    public static final String b() {
        String g = OplusEnvironment.g();
        if (g == null) {
            return null;
        }
        StringBuilder a2 = wdo.a(g);
        a2.append((String) j21.f5721a.getValue());
        return a2.toString();
    }

    @Override // com.oplus.aiunit.vision.hha
    public List a(CopyOnWriteArrayList copyOnWriteArrayList) {
        Intrinsics.checkNotNullParameter(copyOnWriteArrayList, "inetAddresses");
        return CollectionsKt.sortedWith(copyOnWriteArrayList, aha.f1930a);
    }
}
