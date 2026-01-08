package com.oplus.aiunit.vision;

import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PreviewVM.kt */
/* loaded from: classes10.dex */
public final class pvh extends Lambda implements Function1<ioa, Boolean> {
    final /* synthetic */ gvh this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pvh(gvh gvh) {
        super(1);
        this.this$0 = gvh;
    }

    public final Boolean invoke(ioa ioa) {
        Intrinsics.checkNotNullParameter(ioa, "compareTexture");
        ioa.L();
        LinkedHashMap linkedHashMap = this.this$0.d0;
        wyl k = ioa.k();
        k.getClass();
        linkedHashMap.put(0, new hnn(k));
        return Boolean.TRUE;
    }
}
