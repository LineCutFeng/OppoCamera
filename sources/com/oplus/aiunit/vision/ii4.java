package com.oplus.aiunit.vision;

import com.oplus.gallery.collagepage.viewmodel.CollageViewModel;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CollageViewModel.kt */
/* loaded from: classes8.dex */
public final class ii4 extends Lambda implements Function0<String> {
    final /* synthetic */ szk $solution;
    final /* synthetic */ CollageViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ii4(szk szk, CollageViewModel collageViewModel) {
        super(0);
        this.$solution = szk;
        this.this$0 = collageViewModel;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[switchSolution] solution: " + this.$solution + " solutionType: " + this.this$0.M().b.getValue();
    }
}
