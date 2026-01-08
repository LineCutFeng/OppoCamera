package com.oplus.aiunit.vision;

import android.graphics.RectF;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditorAiIDPhotoState.kt */
/* loaded from: classes10.dex */
public final class kc6 extends Lambda implements Function0<String> {
    final /* synthetic */ RectF $displayRect;
    final /* synthetic */ boolean $hasGLNeverLayoutYet;
    final /* synthetic */ boolean $isPreview;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kc6(RectF rectF, boolean z, boolean z2) {
        super(0);
        this.$displayRect = rectF;
        this.$hasGLNeverLayoutYet = z;
        this.$isPreview = z2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[dealOnGLLayout] displayRect=" + this.$displayRect + ", hasGLNeverLayoutYet=" + this.$hasGLNeverLayoutYet + ", isPreview=" + this.$isPreview;
    }
}
