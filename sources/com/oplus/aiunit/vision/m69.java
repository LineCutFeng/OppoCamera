package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GifThumbnailLoader.kt */
/* loaded from: classes10.dex */
public final class m69 extends Lambda implements Function0<String> {
    final /* synthetic */ n69 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public m69(n69 n69) {
        super(0);
        this.this$0 = n69;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[onCreateLoadJob] error to request bitmap, path=" + hma.l(this.this$0.f2179a.b.toString());
    }
}
