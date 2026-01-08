package com.oplus.aiunit.vision;

import android.net.Uri;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: LocalVideoBitmapRequester.kt */
/* loaded from: classes9.dex */
public final class mxb extends Lambda implements Function0<String> {
    final /* synthetic */ Uri $contentUri;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mxb(Uri uri) {
        super(0);
        this.$contentUri = uri;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[decodeVideoThumbnailWithKeyFrame] contentUri=" + this.$contentUri;
    }
}
