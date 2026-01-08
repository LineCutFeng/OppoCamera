package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.framework.abilities.transform.TransformMode;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HdrVideoTransformChannel.kt */
/* loaded from: classes6.dex */
public final class du9 extends kq {
    public final String t = "HdrVideoTransformChannel";

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public du9(Context context, t5o t5o, TransformMode transformMode) {
        super(context, t5o, transformMode);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(t5o, "workerSession");
        Intrinsics.checkNotNullParameter(transformMode, "transformMode");
    }

    @Override // com.oplus.aiunit.vision.kq
    public final String i() {
        return this.t;
    }

    @Override // com.oplus.aiunit.vision.kq
    public final tpa j() {
        Boolean valueOf = Boolean.valueOf(Intrinsics.areEqual(this.f.get("force_use_open_uri"), Boolean.TRUE));
        return new zl9(this.f11892a, this.s, this.c, valueOf);
    }
}
