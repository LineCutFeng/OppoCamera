package com.oplus.aiunit.vision;

import android.view.View;
import com.oplus.support.dmp.aiask.AIAskContainer;
import com.oplus.support.dmp.aiask.viewmodel.AIAskViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;

/* compiled from: AIAskContainer.kt */
/* loaded from: classes8.dex */
public final class j0 extends Lambda implements Function1<View, Unit> {
    final /* synthetic */ String $suggestText;
    final /* synthetic */ AIAskContainer this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public j0(AIAskContainer aIAskContainer, String str) {
        super(1);
        this.this$0 = aIAskContainer;
        this.$suggestText = str;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(View view) {
        invoke(view);
        return Unit.INSTANCE;
    }

    public final void invoke(View view) {
        Intrinsics.checkNotNullParameter(view, "it");
        AIAskViewModel mViewModel = this.this$0.getMViewModel();
        String str = this.$suggestText;
        mViewModel.getClass();
        Intrinsics.checkNotNullParameter(str, "suggestText");
        Job unused = BuildersKt__Builders_commonKt.launch$default(mViewModel.h, null, null, new s0(mViewModel, str, null), 3, null);
    }
}
