package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.iq4;
import com.oplus.backup.sdk.common.utils.Constants;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LocalDiskCacheInterceptor.kt */
/* loaded from: classes9.dex */
public final class fvb extends hl {
    public final dna b;

    public fvb(dna dna) {
        Intrinsics.checkNotNullParameter(dna, "diskStorage");
        this.b = dna;
    }

    @Override // com.oplus.aiunit.vision.dna
    public final void a(rq4 rq4, l7a l7a) {
        Intrinsics.checkNotNullParameter(rq4, "configNode");
        Intrinsics.checkNotNullParameter(l7a, "listener");
        this.b.a(rq4, l7a);
    }

    @Override // com.oplus.aiunit.vision.dna
    public final Object b(Object obj, rq4 rq4) {
        Intrinsics.checkNotNullParameter(rq4, "configNode");
        return this.b.b(obj, rq4);
    }

    @Override // com.oplus.aiunit.vision.dna
    public final String c(rq4 rq4, String str) {
        Intrinsics.checkNotNullParameter(rq4, "configNode");
        return this.b.c(rq4, str);
    }

    @Override // com.oplus.aiunit.vision.dna
    public final Object d(rq4 rq4, iq4.a aVar, Object obj) {
        Intrinsics.checkNotNullParameter(rq4, "configNode");
        Intrinsics.checkNotNullParameter(aVar, Constants.MessagerConstants.ARGS_KEY);
        return this.b.d(rq4, aVar, obj);
    }

    @Override // com.oplus.aiunit.vision.dna
    public final void e(Set<rq4> set) {
        Intrinsics.checkNotNullParameter(set, "configNodeSet");
        this.b.e(set);
    }

    @Override // com.oplus.aiunit.vision.dna
    public final boolean f(rq4 rq4) {
        Intrinsics.checkNotNullParameter(rq4, "configNode");
        return this.b.f(rq4);
    }

    @Override // com.oplus.aiunit.vision.dna
    public final Boolean g(rq4 rq4, boolean z) {
        Intrinsics.checkNotNullParameter(rq4, "configNode");
        return this.b.g(rq4, z);
    }

    @Override // com.oplus.aiunit.vision.dna
    public final Long h(rq4 rq4, long j) {
        Intrinsics.checkNotNullParameter(rq4, "configNode");
        return this.b.h(rq4, j);
    }

    @Override // com.oplus.aiunit.vision.dna
    public final Integer i(rq4 rq4, int i) {
        Intrinsics.checkNotNullParameter(rq4, "configNode");
        return this.b.i(rq4, i);
    }

    @Override // com.oplus.aiunit.vision.dna
    public final void j(rq4 rq4, l7a l7a) {
        Intrinsics.checkNotNullParameter(rq4, "configNode");
        Intrinsics.checkNotNullParameter(l7a, "listener");
        this.b.j(rq4, l7a);
    }

    @Override // com.oplus.aiunit.vision.dna
    public final void k(Object obj, rq4 rq4) {
        Intrinsics.checkNotNullParameter(rq4, "configNode");
        this.b.k(obj, rq4);
    }
}
