package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.uq5;
import com.oplus.aiunit.vision.wh5;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HeyUnionCache.kt */
/* loaded from: classes6.dex */
public final class i5n<T> implements sy9<T> {

    /* renamed from: a  reason: collision with root package name */
    public final ConcurrentHashMap<String, List<T>> f5360a = new ConcurrentHashMap<>();
    public final ExecutorService b;

    public i5n(ExecutorService executorService) {
        this.b = executorService;
    }

    @Override // com.oplus.aiunit.vision.sy9
    public final mmh a(wh5.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "queryAction");
        return new mmh(new h5n(this), cVar, this.b);
    }

    @Override // com.oplus.aiunit.vision.sy9
    public final h5n b() {
        return new h5n(this);
    }

    @Override // com.oplus.aiunit.vision.sy9
    public final wui c(uq5.e.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "requestAction");
        return new wui(new h5n(this), aVar, this.b);
    }

    @Override // com.oplus.aiunit.vision.sy9
    public final k65 d(Function0 function0) {
        Intrinsics.checkNotNullParameter(function0, "queryAction");
        return new k65(new h5n(this), function0, this.b);
    }
}
