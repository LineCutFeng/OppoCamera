package com.oplus.aiunit.vision;

import android.view.View;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ChooseDefinitionDialog.kt */
/* loaded from: classes10.dex */
public final class bb3 extends Lambda implements Function0<String> {
    final /* synthetic */ View $anchorView;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bb3(View view) {
        super(0);
        this.$anchorView = view;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "show anchorView=" + this.$anchorView;
    }
}
