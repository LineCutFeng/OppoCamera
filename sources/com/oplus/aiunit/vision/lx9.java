package com.oplus.aiunit.vision;

import android.net.Uri;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: HeifTransformChannel.kt */
/* loaded from: classes6.dex */
public final class lx9 extends Lambda implements Function0<String> {
    final /* synthetic */ tt7 $it;
    final /* synthetic */ Uri $uri;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lx9(tt7 tt7, Uri uri) {
        super(0);
        this.$it = tt7;
        this.$uri = uri;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "transform.onFutureDone uri path = " + f87.f(this.$it.o()) + " uri: " + this.$uri;
    }
}
