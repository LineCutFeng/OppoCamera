package com.oplus.supertext.core.view;

import android.content.Context;
import com.oplus.aiunit.vision.bil;
import com.oplus.supertext.core.view.supertext.SuperTextView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SuperTextLayout.kt */
/* loaded from: classes5.dex */
public final class a extends Lambda implements Function0<SuperTextView> {
    final /* synthetic */ SuperTextLayout this$0;

    /* compiled from: SuperTextLayout.kt */
    /* renamed from: com.oplus.supertext.core.view.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public static final class C1057a extends bil {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ SuperTextLayout f16018a;

        public C1057a(SuperTextLayout superTextLayout) {
            this.f16018a = superTextLayout;
        }

        @Override // com.oplus.aiunit.vision.bil, com.oplus.aiunit.vision.cil
        public final void i() {
            this.f16018a.getOnDataLoadedCallback();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a(SuperTextLayout superTextLayout) {
        super(0);
        this.this$0 = superTextLayout;
    }

    @Override // kotlin.jvm.functions.Function0
    public final SuperTextView invoke() {
        Context context = this.this$0.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        SuperTextView superTextView = new SuperTextView(context);
        SuperTextLayout superTextLayout = this.this$0;
        superTextView.setDebugMode(superTextLayout.h);
        superTextView.setLongPressTextVibratorEnable(false);
        superTextView.setEnableHighlight(true);
        C1057a aVar = new C1057a(superTextLayout);
        Intrinsics.checkNotNullParameter(aVar, "superTextEventListener");
        superTextView.c.add(aVar);
        return superTextView;
    }
}
