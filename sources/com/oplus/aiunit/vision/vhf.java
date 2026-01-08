package com.oplus.aiunit.vision;

import android.graphics.Rect;
import com.oplus.gallery.basebiz.transition.PhotoPageTransitionManager;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoContainerSection.kt */
/* loaded from: classes9.dex */
public final class vhf extends Lambda implements Function0<String> {
    final /* synthetic */ PhotoPageTransitionManager.ExitTransitionFromType $exitTransitionFromType;
    final /* synthetic */ Rect $transitionEndPosition;
    final /* synthetic */ Rect $transitionStartPosition;
    final /* synthetic */ PhotoPageTransitionManager.TransitionType $transitionType;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vhf(PhotoPageTransitionManager.TransitionType transitionType, PhotoPageTransitionManager.ExitTransitionFromType exitTransitionFromType, Rect rect, Rect rect2) {
        super(0);
        this.$transitionType = transitionType;
        this.$exitTransitionFromType = exitTransitionFromType;
        this.$transitionStartPosition = rect;
        this.$transitionEndPosition = rect2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[requestFinishPage] transitionType=" + this.$transitionType + ", exitTransitionFromType=" + this.$exitTransitionFromType + ", transitionPosition=[" + this.$transitionStartPosition + " -> " + this.$transitionEndPosition + ']';
    }
}
