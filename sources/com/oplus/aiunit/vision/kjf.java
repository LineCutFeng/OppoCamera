package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.pagecontainer.PhotoContainerSection;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoContainerSection.kt */
/* loaded from: classes9.dex */
public final class kjf extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $isInFloatingWindowMode;
    final /* synthetic */ boolean $isInMultiWindowMode;
    final /* synthetic */ PhotoContainerSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kjf(boolean z, boolean z2, PhotoContainerSection photoContainerSection) {
        super(0);
        this.$isInMultiWindowMode = z;
        this.$isInFloatingWindowMode = z2;
        this.this$0 = photoContainerSection;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[updateBrightnessStateIfNeed] isInMultiWindowMode: " + this.$isInMultiWindowMode + " ,isInFloatingWindowMode: " + this.$isInFloatingWindowMode + " ,hadNotifyScreenBrightness: " + this.this$0.n;
    }
}
