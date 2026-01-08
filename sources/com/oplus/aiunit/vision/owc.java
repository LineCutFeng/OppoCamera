package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.iq4;
import com.oplus.backup.sdk.common.utils.Constants;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: MemoryStorage.kt */
@SourceDebugExtension({"SMAP\nMemoryStorage.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MemoryStorage.kt\ncom/oplus/gallery/framework/abilities/config/storage/MemoryStorage\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,134:1\n215#2,2:135\n1855#3,2:137\n*S KotlinDebug\n*F\n+ 1 MemoryStorage.kt\ncom/oplus/gallery/framework/abilities/config/storage/MemoryStorage\n*L\n91#1:135,2\n105#1:137,2\n*E\n"})
/* loaded from: classes9.dex */
public final class owc implements dna {

    /* renamed from: a  reason: collision with root package name */
    public static final owc f8256a = new owc();
    public static final LinkedHashMap b = new LinkedHashMap();
    public static final LinkedHashMap c = new LinkedHashMap();

    public static String l(rq4 rq4, iq4.a aVar) {
        String str = rq4.f9574a + "+" + aVar.toString();
        Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
        return str;
    }

    public static Object m(rq4 rq4) {
        Object obj = b.get(rq4);
        if (obj != null) {
            return obj;
        }
        return null;
    }

    @Override // com.oplus.aiunit.vision.dna
    public final void a(rq4 rq4, l7a l7a) {
        Intrinsics.checkNotNullParameter(rq4, "configNode");
        Intrinsics.checkNotNullParameter(l7a, "listener");
    }

    @Override // com.oplus.aiunit.vision.dna
    public final Object b(Object obj, rq4 rq4) {
        Intrinsics.checkNotNullParameter(rq4, "configNode");
        return m(rq4);
    }

    @Override // com.oplus.aiunit.vision.dna
    public final String c(rq4 rq4, String str) {
        Intrinsics.checkNotNullParameter(rq4, "configNode");
        Object m = m(rq4);
        if (m instanceof String) {
            return (String) m;
        }
        return null;
    }

    @Override // com.oplus.aiunit.vision.dna
    public final Object d(rq4 rq4, iq4.a aVar, Object obj) {
        Object obj2;
        Intrinsics.checkNotNullParameter(rq4, "configNode");
        Intrinsics.checkNotNullParameter(aVar, Constants.MessagerConstants.ARGS_KEY);
        String l = l(rq4, aVar);
        synchronized (this) {
            obj2 = c.get(l);
        }
        return obj2;
    }

    @Override // com.oplus.aiunit.vision.dna
    public final void e(Set<rq4> set) {
        Intrinsics.checkNotNullParameter(set, "configNodeSet");
        synchronized (this) {
            for (rq4 rq4 : set) {
                b.remove(rq4);
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // com.oplus.aiunit.vision.dna
    public final boolean f(rq4 rq4) {
        Intrinsics.checkNotNullParameter(rq4, "configNode");
        return false;
    }

    @Override // com.oplus.aiunit.vision.dna
    public final Boolean g(rq4 rq4, boolean z) {
        Intrinsics.checkNotNullParameter(rq4, "configNode");
        Object m = m(rq4);
        if (m instanceof Boolean) {
            return (Boolean) m;
        }
        return null;
    }

    @Override // com.oplus.aiunit.vision.dna
    public final Long h(rq4 rq4, long j) {
        Intrinsics.checkNotNullParameter(rq4, "configNode");
        Object m = m(rq4);
        if (m instanceof Long) {
            return (Long) m;
        }
        return null;
    }

    @Override // com.oplus.aiunit.vision.dna
    public final Integer i(rq4 rq4, int i) {
        Intrinsics.checkNotNullParameter(rq4, "configNode");
        Object m = m(rq4);
        if (m instanceof Integer) {
            return (Integer) m;
        }
        return null;
    }

    @Override // com.oplus.aiunit.vision.dna
    public final void j(rq4 rq4, l7a l7a) {
        Intrinsics.checkNotNullParameter(rq4, "configNode");
        Intrinsics.checkNotNullParameter(l7a, "listener");
    }

    @Override // com.oplus.aiunit.vision.dna
    public final void k(Object obj, rq4 rq4) {
        Intrinsics.checkNotNullParameter(rq4, "configNode");
        synchronized (this) {
            b.put(rq4, obj);
            Unit unit = Unit.INSTANCE;
        }
    }
}
