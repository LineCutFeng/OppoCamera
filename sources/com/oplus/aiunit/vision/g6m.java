package com.oplus.aiunit.vision;

import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.oplus.gallery.photo_page.widget.seekbar.ThumbnailSeekBar;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ThumbnailSeekBar.kt */
/* loaded from: classes8.dex */
public final class g6m extends Lambda implements Function0<COUIDynamicAnimation.OnAnimationEndListener> {
    final /* synthetic */ ThumbnailSeekBar this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public g6m(ThumbnailSeekBar thumbnailSeekBar) {
        super(0);
        this.this$0 = thumbnailSeekBar;
    }

    /* access modifiers changed from: private */
    public static final void invoke$lambda$0(ThumbnailSeekBar thumbnailSeekBar, COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
        boolean z2;
        Intrinsics.checkNotNullParameter(thumbnailSeekBar, "this$0");
        thumbnailSeekBar.Q.setValue(1.0f);
        if (f == 0.0f) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            thumbnailSeekBar.S = 0;
        }
        thumbnailSeekBar.invalidate();
    }

    @Override // kotlin.jvm.functions.Function0
    public final COUIDynamicAnimation.OnAnimationEndListener invoke() {
        return new COUIDynamicAnimation.OnAnimationEndListener() { // from class: com.oplus.aiunit.vision.f6m
            @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
            public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
                g6m.invoke$lambda$0(ThumbnailSeekBar.this, cOUIDynamicAnimation, z, f, f2);
            }
        };
    }
}
