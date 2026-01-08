package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.thumblinesection.ThumbLineLayoutManager;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ThumbLineLayoutManager.kt */
/* loaded from: classes9.dex */
public final class u3m extends Lambda implements Function0<String> {
    final /* synthetic */ int $newSelection;
    final /* synthetic */ ThumbLineLayoutManager this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public u3m(int i, ThumbLineLayoutManager thumbLineLayoutManager) {
        super(0);
        this.$newSelection = i;
        this.this$0 = thumbLineLayoutManager;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[requestUpdateSelection] newSelection: " + this.$newSelection + " , positionOfCenterView: " + this.this$0.e();
    }
}
