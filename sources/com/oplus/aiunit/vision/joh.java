package com.oplus.aiunit.vision;

import com.oplus.gallery.cast_page.viewmodel.PresentationContentViewModel;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PresentationContentView.kt */
/* loaded from: classes8.dex */
public final class joh extends Lambda implements Function0<String> {
    final /* synthetic */ PresentationContentViewModel.g $diff;
    final /* synthetic */ ynh this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public joh(ynh ynh, PresentationContentViewModel.g gVar) {
        super(0);
        this.this$0 = ynh;
        this.$diff = gVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[updateFocusSlotViewData] updating. currentFocus: " + this.this$0.a() + " diff=" + this.$diff;
    }
}
