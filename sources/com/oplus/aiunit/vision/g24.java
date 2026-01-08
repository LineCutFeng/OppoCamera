package com.oplus.aiunit.vision;

import com.oplus.gallery.cobox.hdr.HdrTransformType;
import com.oplus.gallery.cobox.hdr.a;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CoBoxImageExporter.kt */
/* loaded from: classes8.dex */
public final class g24 extends Lambda implements Function0<d24> {
    public static final g24 INSTANCE = new g24();

    public g24() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final d24 invoke() {
        HdrTransformType hdrTransformType = HdrTransformType.GPU;
        Lazy lazy = a.f13776a;
        Intrinsics.checkNotNullParameter(hdrTransformType, "transformType");
        if (a.C0715a.f13777a[hdrTransformType.ordinal()] == 1) {
            return new e24(false);
        }
        throw new NoWhenBranchMatchedException();
    }
}
