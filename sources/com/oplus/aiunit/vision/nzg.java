package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.thumblinesection.PhotoThumbLineSection;
import com.oplus.gallery.photo_page.widget.recyclerview.ThumbLineRecyclerView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoThumbLineSection.kt */
/* loaded from: classes9.dex */
public final class nzg extends Lambda implements Function0<Unit> {
    final /* synthetic */ PhotoThumbLineSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public nzg(PhotoThumbLineSection photoThumbLineSection) {
        super(0);
        this.this$0 = photoThumbLineSection;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        ThumbLineRecyclerView thumbLineRecyclerView = this.this$0.g;
        if (thumbLineRecyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvThumbLine");
            thumbLineRecyclerView = null;
        }
        thumbLineRecyclerView.setVisibility(0);
    }
}
