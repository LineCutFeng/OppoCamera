package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.LayoutInflater;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: BestTakeChoosePopView.kt */
/* loaded from: classes10.dex */
public final class w12 extends Lambda implements Function0<LayoutInflater> {
    final /* synthetic */ Context $context;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public w12(Context context) {
        super(0);
        this.$context = context;
    }

    @Override // kotlin.jvm.functions.Function0
    public final LayoutInflater invoke() {
        return LayoutInflater.from(this.$context);
    }
}
