package com.oplus.aiunit.vision;

import com.oplus.gallery.cobox.solutions.SolutionType;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CollageSolutionTypeViewModel.kt */
/* loaded from: classes8.dex */
public final class wg4 extends Lambda implements Function0<String> {
    final /* synthetic */ SolutionType $solutionType;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wg4(SolutionType solutionType) {
        super(0);
        this.$solutionType = solutionType;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "onSolutionTypeSelected: " + this.$solutionType;
    }
}
