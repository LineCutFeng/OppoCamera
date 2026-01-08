package com.oplus.aiunit.vision;

import android.net.Uri;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: BrightenEffect.kt */
/* loaded from: classes8.dex */
public final class de2 extends Lambda implements Function0<String> {
    final /* synthetic */ Uri $mediaUri;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public de2(Uri uri) {
        super(0);
        this.$mediaUri = uri;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "<fetchTransformData> get null, mediaUri=" + this.$mediaUri;
    }
}
