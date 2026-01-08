package com.oplus.gallery.photo_page.ui.section.thumblinesection;

import androidx.recyclerview.widget.OrientationHelper;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ThumbLineLayoutManager.kt */
/* loaded from: classes9.dex */
public final class d0 extends Lambda implements Function0<OrientationHelper> {
    final /* synthetic */ ThumbLineLayoutManager this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public d0(ThumbLineLayoutManager thumbLineLayoutManager) {
        super(0);
        this.this$0 = thumbLineLayoutManager;
    }

    @Override // kotlin.jvm.functions.Function0
    public final OrientationHelper invoke() {
        ThumbLineLayoutManager thumbLineLayoutManager = this.this$0;
        return OrientationHelper.createOrientationHelper(thumbLineLayoutManager, thumbLineLayoutManager.getOrientation());
    }
}
