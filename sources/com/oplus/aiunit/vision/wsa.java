package com.oplus.aiunit.vision;

import android.net.Uri;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ImageEncoderImpl.kt */
/* loaded from: classes8.dex */
public final class wsa extends Lambda implements Function0<String> {
    final /* synthetic */ Throwable $it;
    final /* synthetic */ Uri $uri;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wsa(Throwable th, Uri uri) {
        super(0);
        this.$it = th;
        this.$uri = uri;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        Throwable th = this.$it;
        Uri uri = this.$uri;
        return "[saveBitmapToFile] sync outputStream fd fail: " + th + ", uri: " + uri;
    }
}
