package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.details.widget.OverlayConstraintLayout;
import com.oplus.gallery.photo_page.ui.section.intelliRecommend.PhotoIntelliFuncComponent;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OverlayLayoutManager.kt */
/* loaded from: classes9.dex */
public final class boe extends Lambda implements Function0<PhotoIntelliFuncComponent> {
    final /* synthetic */ wne this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public boe(wne wne) {
        super(0);
        this.this$0 = wne;
    }

    @Override // kotlin.jvm.functions.Function0
    public final PhotoIntelliFuncComponent invoke() {
        PhotoIntelliFuncComponent photoIntelliFuncComponent = new PhotoIntelliFuncComponent(this.this$0.f11782a);
        photoIntelliFuncComponent.e((OverlayConstraintLayout) this.this$0.i.getValue());
        return photoIntelliFuncComponent;
    }
}
