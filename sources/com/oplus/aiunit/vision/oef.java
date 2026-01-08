package com.oplus.aiunit.vision;

import com.oplus.gallery.concisephotopage.ui.section.masktips.PhotoConciseMaskTipsSection;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoConciseMaskTipsSection.kt */
/* loaded from: classes8.dex */
public final class oef extends Lambda implements Function0<String> {
    final /* synthetic */ PhotoConciseMaskTipsSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public oef(PhotoConciseMaskTipsSection photoConciseMaskTipsSection) {
        super(0);
        this.this$0 = photoConciseMaskTipsSection;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[showMaskTipsIfNeeded] skip, can't get activity from pageInstance(" + this.this$0.f13946a.w1() + ')';
    }
}
