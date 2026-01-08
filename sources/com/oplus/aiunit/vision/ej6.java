package com.oplus.aiunit.vision;

import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditorGroupPhotoUIController.kt */
/* loaded from: classes10.dex */
public final class ej6 extends Lambda implements Function0<Unit> {
    final /* synthetic */ View $view;
    final /* synthetic */ bj6 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ej6(View view, bj6 bj6) {
        super(0);
        this.$view = view;
        this.this$0 = bj6;
    }

    public static final void invoke$lambda$0(bj6 bj6) {
        Intrinsics.checkNotNullParameter(bj6, "this$0");
        ni6 K0 = bj6.K0();
        if (K0 != null) {
            K0.a0(new Function1<Boolean, Unit>(bj6) { // from class: com.oplus.aiunit.vision.ej6.a
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    invoke(bool.booleanValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(boolean z) {
                    bj6.D0((bj6) this.receiver, z);
                }
            });
        }
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        this.$view.postDelayed(new b9(this.this$0, 7), 100);
    }
}
