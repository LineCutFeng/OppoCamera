package com.oplus.gallery.openabilitypage.watermark.operator;

import android.net.Uri;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OliveWatermarkOperator.kt */
/* loaded from: classes9.dex */
public final class c extends Lambda implements Function0<String> {
    final /* synthetic */ Throwable $it;
    final /* synthetic */ Uri $uri;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c(Uri uri, Throwable th) {
        super(0);
        this.$uri = uri;
        this.$it = th;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[getOLiveSubVideoInfo] error, uri:" + this.$uri + ", with exception:" + this.$it;
    }
}
