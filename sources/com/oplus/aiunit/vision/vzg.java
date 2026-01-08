package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.thumblinesection.PhotoThumbLineSection;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoThumbLineSection.kt */
/* loaded from: classes9.dex */
public final class vzg extends Lambda implements Function0<Integer> {
    final /* synthetic */ PhotoThumbLineSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vzg(PhotoThumbLineSection photoThumbLineSection) {
        super(0);
        this.this$0 = photoThumbLineSection;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Integer invoke() {
        return Integer.valueOf(PhotoThumbLineSection.b0(this.this$0).S().f.b.getValue().b);
    }
}
