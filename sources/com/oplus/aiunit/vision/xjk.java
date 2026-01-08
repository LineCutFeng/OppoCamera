package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ShortcutAlbumSet.kt */
/* loaded from: classes8.dex */
public final class xjk extends Lambda implements Function0<String> {
    final /* synthetic */ Throwable $it;
    final /* synthetic */ vjk this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xjk(Throwable th, vjk vjk) {
        super(0);
        this.$it = th;
        this.this$0 = vjk;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[getSubMediaSet] error " + this.$it + ' ' + this.this$0.b;
    }
}
