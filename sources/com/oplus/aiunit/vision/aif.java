package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.pagecontainer.PhotoContainerSection;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoContainerSection.kt */
/* loaded from: classes9.dex */
public final class aif extends Lambda implements Function0<Unit> {
    final /* synthetic */ boolean $needDelayShow;
    final /* synthetic */ PhotoContainerSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public aif(PhotoContainerSection photoContainerSection, boolean z) {
        super(0);
        this.this$0 = photoContainerSection;
        this.$needDelayShow = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        if (PhotoContainerSection.a0(this.this$0)) {
            this.this$0.getClass();
        }
    }
}
