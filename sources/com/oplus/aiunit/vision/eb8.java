package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.cb8;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: FrameProviderManagerImpl.kt */
/* loaded from: classes8.dex */
public final class eb8 extends Lambda implements Function1<cb8.b, Boolean> {
    final /* synthetic */ xa8 $fp;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public eb8(xa8 xa8) {
        super(1);
        this.$fp = xa8;
    }

    public final Boolean invoke(cb8.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "it");
        return Boolean.valueOf(Intrinsics.areEqual(bVar.f2706a, this.$fp));
    }
}
