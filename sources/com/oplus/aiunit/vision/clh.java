package com.oplus.aiunit.vision;

import android.view.View;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PreInflateViewHelper.kt */
/* loaded from: classes9.dex */
public final class clh extends Lambda implements Function0<String> {
    final /* synthetic */ View $inflatedView;
    final /* synthetic */ int $resId;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public clh(View view, int i) {
        super(0);
        this.$inflatedView = view;
        this.$resId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "getCacheView.inflatedView:" + this.$inflatedView + ", resId = " + this.$resId;
    }
}
