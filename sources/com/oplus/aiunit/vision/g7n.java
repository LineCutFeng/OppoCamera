package com.oplus.aiunit.vision;

import android.net.Uri;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: UriExt.kt */
/* loaded from: classes8.dex */
public final class g7n extends Lambda implements Function0<String> {
    final /* synthetic */ Uri $this_getStatSize;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public g7n(Uri uri) {
        super(0);
        this.$this_getStatSize = uri;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return zxh.a("[getStatSize] failed to get file size for ", this.$this_getStatSize);
    }
}
