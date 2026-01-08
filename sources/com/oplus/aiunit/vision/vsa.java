package com.oplus.aiunit.vision;

import android.net.Uri;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ImageEncoderImpl.kt */
/* loaded from: classes8.dex */
public final class vsa extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $result;
    final /* synthetic */ Uri $uri;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vsa(Uri uri, boolean z) {
        super(0);
        this.$uri = uri;
        this.$result = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        Uri uri = this.$uri;
        boolean z = this.$result;
        return "[saveBitmapToFile] Failed to compress bitmap to " + uri + ", result: " + z;
    }
}
