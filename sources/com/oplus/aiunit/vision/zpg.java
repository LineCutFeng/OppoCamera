package com.oplus.aiunit.vision;

import com.oplus.anim.EffectiveAnimationView;
import com.oplus.gallery.photo_page.ui.section.playback.overlay.PhotoPlaybackOverlayLoadingView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPlaybackOverlayLoadingView.kt */
/* loaded from: classes9.dex */
public final class zpg extends Lambda implements Function0<Unit> {
    final /* synthetic */ Function0<Unit> $onHideAnimCompleted;
    final /* synthetic */ PhotoPlaybackOverlayLoadingView this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zpg(PhotoPlaybackOverlayLoadingView photoPlaybackOverlayLoadingView, Function0<Unit> function0) {
        super(0);
        this.this$0 = photoPlaybackOverlayLoadingView;
        this.$onHideAnimCompleted = function0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        this.this$0.setVisibility(8);
        Function0<Unit> function0 = this.$onHideAnimCompleted;
        if (function0 != null) {
            function0.invoke();
        }
        EffectiveAnimationView effectiveAnimationView = this.this$0.f14469a;
        if (effectiveAnimationView != null) {
            effectiveAnimationView.pauseAnimation();
        }
    }
}
