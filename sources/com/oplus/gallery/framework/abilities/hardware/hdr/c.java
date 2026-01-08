package com.oplus.gallery.framework.abilities.hardware.hdr;

import com.oplus.gallery.framework.abilities.hardware.hdr.b;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AbsBrightenStateMachine.kt */
/* loaded from: classes9.dex */
public final class c extends Lambda implements Function0<String> {
    final /* synthetic */ int $what;
    final /* synthetic */ b.a this$0;
    final /* synthetic */ b this$1;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c(b.a aVar, b bVar, int i) {
        super(0);
        this.this$0 = aVar;
        this.this$1 = bVar;
        this.$what = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[State: " + this.this$0.b + "][Key: " + this.this$1.d + "] uninterrupt message " + this.$what;
    }
}
