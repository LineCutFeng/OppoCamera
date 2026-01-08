package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MediaTypeAlbumSet.kt */
/* loaded from: classes8.dex */
public final class yoc extends Lambda implements Function0<String> {
    final /* synthetic */ Throwable $it;
    final /* synthetic */ xoc this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public yoc(Throwable th, xoc xoc) {
        super(0);
        this.$it = th;
        this.this$0 = xoc;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[getSubMediaSet] error " + this.$it + ' ' + this.this$0.b;
    }
}
