package com.oplus.aiunit.vision;

import com.android.providers.downloads.Downloads;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: CoordinateMappingManager.kt */
/* loaded from: classes8.dex */
public final class oy3 extends Lambda implements Function2<String, ra7, Unit> {
    final /* synthetic */ Function1<g38, Boolean> $action;
    final /* synthetic */ boolean $invert;
    final /* synthetic */ int $layoutSlot;
    final /* synthetic */ Ref.BooleanRef $result;
    final /* synthetic */ ny3 this$0;

    /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.aiunit.vision.g38, java.lang.Boolean> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public oy3(int i, ny3 ny3, boolean z, Ref.BooleanRef booleanRef, Function1<? super g38, Boolean> function1) {
        super(2);
        this.$layoutSlot = i;
        this.this$0 = ny3;
        this.$invert = z;
        this.$result = booleanRef;
        this.$action = function1;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(String str, ra7 ra7) {
        invoke(str, ra7);
        return Unit.INSTANCE;
    }

    public final void invoke(String str, ra7 ra7) {
        clb clb;
        Intrinsics.checkNotNullParameter(str, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(ra7, Downloads.Impl.COLUMN_APP_DATA);
        t71 t71 = (t71) pz9.c(ra7, t71.d);
        if ((t71 != null && t71.b == this.$layoutSlot) && (clb = (clb) pz9.c(ra7, clb.t)) != null) {
            ny3 ny3 = this.this$0;
            boolean z = this.$invert;
            Ref.BooleanRef booleanRef = this.$result;
            Function1<g38, Boolean> function1 = this.$action;
            pt4 pt4 = (pt4) pz9.c(ra7, pt4.n);
            if (pt4 != null) {
                g38 g38 = ny3.d;
                g38.s();
                g38.U0(pt4.g);
                g38.L1(clb.c, clb.d, 0.0f);
                g38 g382 = ny3.d;
                if (z) {
                    g382.Q(null);
                }
                booleanRef.element = function1.invoke(g382).booleanValue();
            }
        }
    }
}
