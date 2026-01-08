package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.thumblinesection.PhotoCoordinateLayoutInfoManager;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ThumbLineContract.kt */
/* loaded from: classes9.dex */
public final class y2m extends Lambda implements Function0<String> {
    final /* synthetic */ PhotoCoordinateLayoutInfoManager.PresentationType $presentationType;
    final /* synthetic */ int $selection;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public y2m(int i, PhotoCoordinateLayoutInfoManager.PresentationType presentationType) {
        super(0);
        this.$selection = i;
        this.$presentationType = presentationType;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[onCoordinateSelectionLayoutInfo] selection=" + this.$selection + ", presentationType=" + this.$presentationType + ", isMappedViewDataContentChanged=true";
    }
}
