package com.oplus.gallery.photo_page.ui.section.pagecontainer;

import com.oplus.aiunit.vision.klg;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoContainerSection.kt */
/* loaded from: classes9.dex */
public final class f extends Lambda implements Function0<String> {
    final /* synthetic */ klg $it;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public f(klg klg) {
        super(0);
        this.$it = klg;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[subscribeLiveDataFromViewModel] pageTheme: " + this.$it + ". return";
    }
}
