package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import com.oplus.gallery.basebiz.transition.PhotoPageTransitionManager;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPageTransitionManager.kt */
/* loaded from: classes8.dex */
public final class rmg extends Lambda implements Function0<String> {
    final /* synthetic */ Drawable $contentDrawable;
    final /* synthetic */ PhotoPageTransitionManager this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rmg(PhotoPageTransitionManager photoPageTransitionManager, Drawable drawable) {
        super(0);
        this.this$0 = photoPageTransitionManager;
        this.$contentDrawable = drawable;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[replaceEnterTransitionDrawableIfNeed] current=" + this.this$0.b.d() + ", content=" + this.$contentDrawable;
    }
}
