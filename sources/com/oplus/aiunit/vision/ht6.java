package com.oplus.aiunit.vision;

import com.oplus.supertext.core.view.ExtractionIconView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditorSuperTextState.kt */
/* loaded from: classes10.dex */
public final class ht6 extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ jt6 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ht6(jt6 jt6) {
        super(1);
        this.this$0 = jt6;
    }

    public final void invoke(boolean z) {
        qt6 qt6 = null;
        k3c.a(ddo.a("selected=", z, " isSwitchImmersionInteractive="), this.this$0.D, "EditorSuperTextState", null);
        if (z) {
            jt6 jt6 = this.this$0;
            if (!jt6.O.b) {
                jt6.D = true;
                pe6 pe6 = jt6.h;
                if (pe6 instanceof qt6) {
                    qt6 = (qt6) pe6;
                }
                if (qt6 != null) {
                    boolean F0 = qt6.F0(true);
                    ohl ohl = this.this$0.O;
                    ohl.b = F0;
                    ExtractionIconView extractionIconView = ohl.d;
                    if (extractionIconView != null) {
                        extractionIconView.setVisibility(F0 ^ true ? 0 : 8);
                    }
                }
            }
        }
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }
}
