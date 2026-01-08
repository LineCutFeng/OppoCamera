package com.oplus.aiunit.vision;

import com.baidu.platform.comapi.map.MapBundleKey;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MediaMetadataImpl.kt */
/* loaded from: classes8.dex */
public final class qu implements qyc {

    /* renamed from: a  reason: collision with root package name */
    public final qyc f9165a;
    public final LinkedHashMap b = new LinkedHashMap();
    public boolean c = true;
    public Set<String> d = SetsKt.emptySet();

    public qu(qyc qyc) {
        Intrinsics.checkNotNullParameter(qyc, "delegatedMeta");
        this.f9165a = qyc;
    }

    @Override // com.oplus.aiunit.vision.qyc
    public final Object a(String str) {
        Intrinsics.checkNotNullParameter(str, "key");
        Object obj = this.b.get(str);
        if (obj == null) {
            return this.f9165a.a(str);
        }
        return obj;
    }

    public final void b(Object obj, String str) {
        Intrinsics.checkNotNullParameter(str, "key");
        synchronized (this.b) {
            this.c = true;
            this.b.put(str, obj);
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void c(Map map) {
        Intrinsics.checkNotNullParameter(map, MapBundleKey.MapObjKey.OBJ_SRC);
        if (!map.isEmpty()) {
            synchronized (this.b) {
                this.c = true;
                this.b.putAll(map);
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof qu) && Intrinsics.areEqual(this.f9165a, ((qu) obj).f9165a)) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.qyc
    public final Set<String> getKeys() {
        synchronized (this.b) {
            if (this.c) {
                this.d = SetsKt.plus(this.b.keySet(), (Iterable) this.f9165a.getKeys());
                this.c = false;
                Unit unit = Unit.INSTANCE;
            }
        }
        return this.d;
    }

    public final int hashCode() {
        return this.f9165a.hashCode();
    }

    public final String toString() {
        Intrinsics.checkNotNullParameter(this, "<this>");
        Intrinsics.checkNotNullParameter("AdditionalMediaMetadata", "host");
        return if3.a("AdditionalMediaMetadata(", CollectionsKt___CollectionsKt.joinToString$default(getKeys(), null, null, null, 0, null, new pyc(this), 31, null), ")");
    }
}
