package com.oplus.aiunit.vision;

import com.oplus.gallery.business.renderer.olive.OLiveState;
import com.oplus.gallery.photo_page.ui.section.olive.PhotoOliveSection;
import com.oplus.gallery.photo_page.viewmodel.olive.OliveScrollPlayableState;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoOliveSection.kt */
/* loaded from: classes9.dex */
public final class ygg extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $isOlive;
    final /* synthetic */ boolean $isScrolling;
    final /* synthetic */ OLiveState $oliveState;
    final /* synthetic */ OliveScrollPlayableState $scrollPlayableState;
    final /* synthetic */ boolean $shouldShowByOliveState;
    final /* synthetic */ boolean $visible;
    final /* synthetic */ PhotoOliveSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ygg(PhotoOliveSection photoOliveSection, OLiveState oLiveState, boolean z, boolean z2, boolean z3, OliveScrollPlayableState oliveScrollPlayableState, boolean z4) {
        super(0);
        this.this$0 = photoOliveSection;
        this.$oliveState = oLiveState;
        this.$shouldShowByOliveState = z;
        this.$isOlive = z2;
        this.$isScrolling = z3;
        this.$scrollPlayableState = oliveScrollPlayableState;
        this.$visible = z4;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "<tryUpdateFunctionAreaVisibleState>, index:" + e7j.g(this.this$0.D().H()) + ", oliveState=" + this.$oliveState + ",shouldShowByOliveState=" + this.$shouldShowByOliveState + " isOlive=" + this.$isOlive + ", isScrolling=" + this.$isScrolling + ", scrollPlayableState=" + this.$scrollPlayableState + ", visible=" + this.$visible;
    }
}
