package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.brighten.PhotoBrightenSectionCompatLHDR;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoBrightenSectionCompatLHDR.kt */
/* loaded from: classes9.dex */
public final class m8f extends Lambda implements Function0<String> {
    final /* synthetic */ Boolean $value;
    final /* synthetic */ PhotoBrightenSectionCompatLHDR this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public m8f(PhotoBrightenSectionCompatLHDR photoBrightenSectionCompatLHDR, Boolean bool) {
        super(0);
        this.this$0 = photoBrightenSectionCompatLHDR;
        this.$value = bool;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "Folding State changed from " + this.this$0.v + " to " + this.$value;
    }
}
