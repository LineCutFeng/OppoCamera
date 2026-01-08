package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.thumblinesection.climber.f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ThumbLineLoadingProxy.kt */
/* loaded from: classes9.dex */
public final class e4m extends Lambda implements Function0<String> {
    final /* synthetic */ int $position;
    final /* synthetic */ f this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public e4m(int i, f fVar) {
        super(0);
        this.$position = i;
        this.this$0 = fVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "bindData error, position is " + this.$position + " not in range:[0:" + e7j.j(this.this$0.f14540a.H());
    }
}
