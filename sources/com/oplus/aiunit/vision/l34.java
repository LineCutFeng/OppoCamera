package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KProperty;

/* compiled from: CoBoxPresentationManager.kt */
/* loaded from: classes8.dex */
public final class l34 extends Lambda implements Function1<tii, Unit> {
    final /* synthetic */ j34 this$0;

    /* compiled from: CoBoxPresentationManager.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ tii $previewArea;
        final /* synthetic */ j34 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(j34 j34, tii tii) {
            super(0);
            this.this$0 = j34;
            this.$previewArea = tii;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            Function1<? super tii, Unit> function1 = this.this$0.k;
            if (function1 == null) {
                return null;
            }
            function1.invoke(this.$previewArea);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public l34(j34 j34) {
        super(1);
        this.this$0 = j34;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(tii tii) {
        invoke(tii);
        return Unit.INSTANCE;
    }

    public final void invoke(tii tii) {
        Intrinsics.checkNotNullParameter(tii, "previewArea");
        j34 j34 = this.this$0;
        KProperty<Object>[] kPropertyArr = j34.B;
        j34.W0().a(new a(this.this$0, tii));
    }
}
