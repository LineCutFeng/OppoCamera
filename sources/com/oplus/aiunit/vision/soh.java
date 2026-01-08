package com.oplus.aiunit.vision;

import com.oplus.gallery.cast_page.viewmodel.PresentationContentViewModel;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PresentationContentViewModel.kt */
/* loaded from: classes8.dex */
public final class soh extends Lambda implements Function0<String> {
    final /* synthetic */ f2l $sourceData;
    final /* synthetic */ PresentationContentViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public soh(PresentationContentViewModel presentationContentViewModel, f2l f2l) {
        super(0);
        this.this$0 = presentationContentViewModel;
        this.$sourceData = f2l;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[resetSourceData] lastSourceData=" + this.this$0.P + " newSourceData=" + this.$sourceData;
    }
}
