package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AbsGalleryImageBitmapRequester.kt */
/* loaded from: classes9.dex */
public final class dm extends Lambda implements Function0<String> {
    final /* synthetic */ Throwable $it;
    final /* synthetic */ sl this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dm(sl slVar, Throwable th) {
        super(0);
        this.this$0 = slVar;
        this.$it = th;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("decodeFromMediaThumbnail mediaId:");
        sb.append(this.this$0.b.d());
        sb.append(" error:");
        return hb5.b(this.$it, sb);
    }
}
