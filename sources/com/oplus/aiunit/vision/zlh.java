package com.oplus.aiunit.vision;

import android.net.Uri;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PredecodeBitmapRequester.kt */
/* loaded from: classes9.dex */
public final class zlh extends Lambda implements Function0<qlc> {
    final /* synthetic */ Uri $it;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zlh(Uri uri) {
        super(0);
        this.$it = uri;
    }

    @Override // kotlin.jvm.functions.Function0
    public final qlc invoke() {
        return fwb.i(j45.c(this.$it, null), true, false);
    }
}
