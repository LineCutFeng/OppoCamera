package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.d4a;
import com.oplus.tbluniformeditor.plugins.adjustment.data.Const;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: AutoAdjustmentProxyImpl.kt */
/* loaded from: classes10.dex */
public final class ve1 extends Lambda implements Function1<mp6, Unit> {
    final /* synthetic */ Ref.ObjectRef<gv> $autoRecord;
    final /* synthetic */ long $callAlgoStartTime;
    final /* synthetic */ Function1<gv, Unit> $resultListener;
    final /* synthetic */ d4a $this_apply;
    final /* synthetic */ d4a.a $valueObserver;
    final /* synthetic */ le1 this$0;

    /* compiled from: AutoAdjustmentProxyImpl.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ Ref.ObjectRef<gv> $autoRecord;
        final /* synthetic */ long $callAlgoStartTime;
        final /* synthetic */ mp6 $state;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(mp6 mp6, long j, Ref.ObjectRef<gv> objectRef) {
            super(0);
            this.$state = mp6;
            this.$callAlgoStartTime = j;
            this.$autoRecord = objectRef;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("requestAutoAdjustmentResult, step3 onResult: ");
            sb.append(this.$state);
            sb.append(", costTime=");
            long j = this.$callAlgoStartTime;
            kg8 kg8 = kg8.f6299a;
            edo.a(j, sb, ", autoRecord ok?=");
            sb.append(this.$autoRecord.element != null);
            return sb.toString();
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.aiunit.vision.gv, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ve1(d4a d4a, d4a.a aVar, Function1<? super gv, Unit> function1, Ref.ObjectRef<gv> objectRef, le1 le1, long j) {
        super(1);
        this.$this_apply = d4a;
        this.$valueObserver = aVar;
        this.$resultListener = function1;
        this.$autoRecord = objectRef;
        this.this$0 = le1;
        this.$callAlgoStartTime = j;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(mp6 mp6) {
        invoke(mp6);
        return Unit.INSTANCE;
    }

    public final void invoke(mp6 mp6) {
        Intrinsics.checkNotNullParameter(mp6, "state");
        kg8.c("AiCompositionProxy.Adjustment", 3, new a(mp6, this.$callAlgoStartTime, this.$autoRecord));
        this.$this_apply.h(Const.KEY_ADJUSTMENT_AUTO, this.$valueObserver);
        Function1<gv, Unit> function1 = this.$resultListener;
        if (function1 != null) {
            gv gvVar = this.$autoRecord.element;
            if (gvVar == null) {
                gvVar = new gv(0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, false, null, -1, 15);
            }
            function1.invoke(gvVar);
        }
        this.this$0.b();
    }
}
