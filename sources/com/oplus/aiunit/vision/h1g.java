package com.oplus.aiunit.vision;

import android.net.Uri;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoLnSViewModel.kt */
/* loaded from: classes8.dex */
public final class h1g extends Lambda implements Function0<String> {
    final /* synthetic */ Uri $savedResultUri;
    final /* synthetic */ String $tip;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public h1g(Uri uri, String str) {
        super(0);
        this.$savedResultUri = uri;
        this.$tip = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[handleAsyncSaveCallback] save failed, file path: ");
        Uri uri = this.$savedResultUri;
        sb.append(f87.f(uri != null ? uri.getPath() : null));
        sb.append(", cause: ");
        sb.append(this.$tip);
        return sb.toString();
    }
}
