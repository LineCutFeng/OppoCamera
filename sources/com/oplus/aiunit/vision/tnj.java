package com.oplus.aiunit.vision;

import com.oplus.gallery.videoeditorpage.widget.SectionSeekBarTextLayout;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SectionSeekBarTextLayout.kt */
/* loaded from: classes11.dex */
public final class tnj extends Lambda implements Function0<String> {
    final /* synthetic */ int $newCount;
    final /* synthetic */ SectionSeekBarTextLayout this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public tnj(SectionSeekBarTextLayout sectionSeekBarTextLayout, int i) {
        super(0);
        this.this$0 = sectionSeekBarTextLayout;
        this.$newCount = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[modifyChildViewNumber] childCount: " + this.this$0.getChildCount() + ", newCount: " + this.$newCount;
    }
}
