package com.oplus.aiunit.vision;

import android.net.Uri;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ImageFrameProviderImpl.kt */
/* loaded from: classes8.dex */
public final class ota extends Lambda implements Function0<String> {
    final /* synthetic */ Uri $uri;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ota(Uri uri) {
        super(0);
        this.$uri = uri;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        Uri uri = this.$uri;
        return "[decodeImageUsingImageDecoder], " + uri + " is a incomplete image.";
    }
}
