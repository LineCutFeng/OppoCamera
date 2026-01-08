package com.oplus.aiunit.vision;

import android.net.Uri;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CoBoxImageLoader.kt */
/* loaded from: classes8.dex */
public final class j24 extends Lambda implements Function0<String> {
    final /* synthetic */ Throwable $it;
    final /* synthetic */ Uri $uri;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public j24(Throwable th, Uri uri) {
        super(0);
        this.$it = th;
        this.$uri = uri;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[loadContentResolveImage] error, errorMessage: " + this.$it.getMessage() + ", uri: " + this.$uri + ", suggestion: Need to check if the file exists And Is the resource loading method correct";
    }
}
