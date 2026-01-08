package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: TimelineTabConfig.kt */
/* loaded from: classes10.dex */
public final class bem extends Lambda implements Function0<String> {
    final /* synthetic */ Ref.IntRef $blockWidth;
    final /* synthetic */ int $height;
    final /* synthetic */ int $orientation;
    final /* synthetic */ AppUiResponder.ScreenMode $screenMode;
    final /* synthetic */ int $width;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bem(Ref.IntRef intRef, int i, int i2, AppUiResponder.ScreenMode screenMode, int i3) {
        super(0);
        this.$blockWidth = intRef;
        this.$width = i;
        this.$height = i2;
        this.$screenMode = screenMode;
        this.$orientation = i3;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "parseBlockWidth. blockWidth=" + this.$blockWidth.element + ", width=" + this.$width + ", height=" + this.$height + ", screenMode=" + this.$screenMode + ", orientation=" + this.$orientation;
    }
}
