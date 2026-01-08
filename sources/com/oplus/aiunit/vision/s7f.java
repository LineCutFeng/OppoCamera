package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.brighten.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoBrightenPreviewRelay.kt */
/* loaded from: classes9.dex */
public final class s7f extends Lambda implements Function0<String> {
    final /* synthetic */ a this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public s7f(a aVar) {
        super(0);
        this.this$0 = aVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "<initBrightenParams> failed for " + this.this$0.f + " is null.";
    }
}
