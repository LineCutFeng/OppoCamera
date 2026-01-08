package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.thumblinesection.ThumbLineAdapter;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PlaybackContract.kt */
/* loaded from: classes9.dex */
public final class vbh extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $shouldShow;
    final /* synthetic */ ThumbLineAdapter.ThumbLineVideoVH $vh;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vbh(ThumbLineAdapter.ThumbLineVideoVH thumbLineVideoVH, boolean z) {
        super(0);
        this.$vh = thumbLineVideoVH;
        this.$shouldShow = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[animForegroundVisibility] position=" + this.$vh.getLayoutPosition() + ", shouldShow=" + this.$shouldShow;
    }
}
