package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HeyUnionCache.kt */
/* loaded from: classes6.dex */
public final class h5n implements yrc<Object> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ i5n f4927a;

    /* JADX WARN: Incorrect args count in method signature: ()V */
    public h5n(i5n i5n) {
        this.f4927a = i5n;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: ImmutableList{[java.lang.String, java.util.List<java.lang.Object>]} */
    @Override // com.oplus.aiunit.vision.yrc
    public final void a(String str, List<? extends Object> list) {
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(list, "data");
        this.f4927a.f5360a.put(str, list);
    }

    @Override // com.oplus.aiunit.vision.yrc
    public final boolean b(String str) {
        Intrinsics.checkNotNullParameter(str, "key");
        return this.f4927a.f5360a.containsKey(str);
    }

    public final void c(String str) {
        Intrinsics.checkNotNullParameter(str, "key");
        this.f4927a.f5360a.remove(str);
    }

    @Override // com.oplus.aiunit.vision.yrc
    public final List<Object> get(String str) {
        Intrinsics.checkNotNullParameter(str, "key");
        List<Object> list = (List) this.f4927a.f5360a.get(str);
        if (list != null) {
            return list;
        }
        return CollectionsKt.emptyList();
    }
}
