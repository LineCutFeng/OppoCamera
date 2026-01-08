package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.olive.OliveSection;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: OliveSection.kt */
/* loaded from: classes10.dex */
public final class s1e extends Lambda implements Function1<Integer, Unit> {
    final /* synthetic */ boolean $isFromUIConfigChange;
    final /* synthetic */ OliveSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public s1e(OliveSection oliveSection, boolean z) {
        super(1);
        this.this$0 = oliveSection;
        this.$isFromUIConfigChange = z;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i) {
        OliveSection oliveSection = this.this$0;
        doj doj = OliveSection.j0;
        han.e(oliveSection.j, "OliveVM/LoadThumbnailList", Long.valueOf((long) i), Boolean.valueOf(this.$isFromUIConfigChange));
    }
}
