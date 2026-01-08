package com.oplus.aiunit.vision;

import android.net.Uri;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PictureWatermarkOperator.kt */
/* loaded from: classes9.dex */
public final class o9h extends Lambda implements Function0<String> {
    final /* synthetic */ Uri $uri;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public o9h(Uri uri) {
        super(0);
        this.$uri = uri;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[removeWatermark] openFileDescriptor by Uri err. src_uri = " + this.$uri;
    }
}
