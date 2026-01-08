package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ExifInterfaceExt.kt */
/* loaded from: classes8.dex */
public final class qd7 extends Lambda implements Function0<String> {
    final /* synthetic */ long $tagFlags;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qd7(long j) {
        super(0);
        this.$tagFlags = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return aw.a("[extractHdrScheme] Unrecognized HDR flag: ", this.$tagFlags);
    }
}
