package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.transform.Ratio;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TransformVM.kt */
/* loaded from: classes10.dex */
public final class qtm extends Lambda implements Function0<String> {
    final /* synthetic */ Ratio $ratio;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qtm(Ratio ratio) {
        super(0);
        this.$ratio = ratio;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[notifyRatioEntry] ratioEntry: " + this.$ratio;
    }
}
