package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.widget.PhotoAnimatedReplacementView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoAnimatedReplacementView.kt */
/* loaded from: classes8.dex */
public final class m6f extends Lambda implements Function0<String> {
    final /* synthetic */ PhotoAnimatedReplacementView this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public m6f(PhotoAnimatedReplacementView photoAnimatedReplacementView) {
        super(0);
        this.this$0 = photoAnimatedReplacementView;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[addViewStrictCount] oldestIndex is out of bound: " + this.this$0.getOldestIndex() + ", childCount: " + this.this$0.getChildCount();
    }
}
