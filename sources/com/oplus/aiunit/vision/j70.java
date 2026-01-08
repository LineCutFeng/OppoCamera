package com.oplus.aiunit.vision;

import android.view.View;
import com.oplus.gallery.photoeditor.editingvvm.ailighting.AiLightingSection;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AiLightingSection.kt */
/* loaded from: classes10.dex */
public final class j70 extends Lambda implements Function1<View, Unit> {
    final /* synthetic */ AiLightingSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public j70(AiLightingSection aiLightingSection) {
        super(1);
        this.this$0 = aiLightingSection;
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
        this.this$0.f0(view, null);
    }
}
