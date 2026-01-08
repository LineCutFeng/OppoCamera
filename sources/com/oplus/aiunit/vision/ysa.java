package com.oplus.aiunit.vision;

import android.net.Uri;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ImageEncoderImpl.kt */
/* loaded from: classes8.dex */
public final class ysa extends Lambda implements Function0<String> {
    final /* synthetic */ Throwable $it;
    final /* synthetic */ Uri $uri;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ysa(Uri uri, Throwable th) {
        super(0);
        this.$uri = uri;
        this.$it = th;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        Uri uri = this.$uri;
        Throwable th = this.$it;
        return "[saveBitmapToFile] exception for:" + uri + " exception:" + th;
    }
}
