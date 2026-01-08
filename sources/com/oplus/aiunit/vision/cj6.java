package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditorGroupPhotoUIController.kt */
/* loaded from: classes10.dex */
public final class cj6 extends Lambda implements Function0<Unit> {
    final /* synthetic */ bj6 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public cj6(bj6 bj6) {
        super(0);
        this.this$0 = bj6;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        bj6 bj6 = this.this$0;
        bj6.P = false;
        ni6 K0 = bj6.K0();
        if (K0 != null) {
            K0.Z(new Function1<Boolean, Unit>(this.this$0) { // from class: com.oplus.aiunit.vision.cj6.a
                /* Return type fixed from 'java.lang.Object' to match base method */
                /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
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
}
