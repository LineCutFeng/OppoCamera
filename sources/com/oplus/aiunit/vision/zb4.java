package com.oplus.aiunit.vision;

import android.net.Uri;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CollageMenuFragment.kt */
/* loaded from: classes8.dex */
public final class zb4 extends Lambda implements Function0<String> {
    final /* synthetic */ Uri $uri;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zb4(Uri uri) {
        super(0);
        this.$uri = uri;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[jumpToPhotoPage] " + hma.l(this.$uri.toString());
    }
}
