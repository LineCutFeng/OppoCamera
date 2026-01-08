package com.oplus.gallery.photo_page.ui.section.thumblinesection;

import com.oplus.aiunit.vision.e7j;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ThumbLineWindowLoadingStrategy.kt */
/* loaded from: classes9.dex */
public final class g0 extends Lambda implements Function0<String> {
    final /* synthetic */ int $position;
    final /* synthetic */ j0 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public g0(int i, j0 j0Var) {
        super(0);
        this.$position = i;
        this.this$0 = j0Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[updateClimberState] error, position is " + this.$position + " not in range:[0:" + e7j.j(this.this$0.b.b.H());
    }
}
