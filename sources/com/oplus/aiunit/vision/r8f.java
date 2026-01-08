package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.brighten.PhotoBrightenSectionCompatLHDR;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoBrightenSectionCompatLHDR.kt */
/* loaded from: classes9.dex */
public final class r8f extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $value;
    final /* synthetic */ PhotoBrightenSectionCompatLHDR this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public r8f(PhotoBrightenSectionCompatLHDR photoBrightenSectionCompatLHDR, boolean z) {
        super(0);
        this.this$0 = photoBrightenSectionCompatLHDR;
        this.$value = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("<pageBrightenStateValid> Current section ");
        sb.append(this.this$0.hashCode());
        sb.append(" pageBrightenStateValid set to ");
        return c21.b(sb, this.$value, " start notifyRendererValidState!");
    }
}
