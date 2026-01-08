package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.hca;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BaseInterceptorChain.kt */
/* loaded from: classes9.dex */
public abstract class eq1<Param, Result> implements hca.a<Param, Result> {

    /* renamed from: a  reason: collision with root package name */
    public final List<hca<Param, Result>> f3798a;
    public final int b;
    public final Param c;

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.util.List<? extends com.oplus.aiunit.vision.hca<Param, Result>> */
    /* JADX WARN: Multi-variable type inference failed */
    public eq1(List<? extends hca<Param, Result>> list, int i, Param param) {
        Intrinsics.checkNotNullParameter(list, "interceptors");
        this.f3798a = list;
        this.b = i;
        this.c = param;
    }

    @Override // com.oplus.aiunit.vision.hca.a
    public final Param getParam() {
        return this.c;
    }
}
