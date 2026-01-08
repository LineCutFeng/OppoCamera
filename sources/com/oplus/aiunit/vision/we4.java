package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.nd4;
import com.oplus.gallery.collagepage.viewmodel.popout.PopoutResultState;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.TimeoutCancellationException;

/* compiled from: CollagePopoutViewModel.kt */
/* loaded from: classes8.dex */
public final class we4 extends Lambda implements Function1<Throwable, Unit> {
    final /* synthetic */ int $layoutSlot;
    final /* synthetic */ ae4 this$0;

    /* compiled from: CollagePopoutViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Throwable th) {
            super(0);
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[listenToCancel] cancel is invoked , throwable = " + this.$it;
        }
    }

    /* compiled from: CollagePopoutViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[listenToCancel] manual cancel.";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public we4(ae4 ae4, int i) {
        super(1);
        this.this$0 = ae4;
        this.$layoutSlot = i;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
        invoke(th);
        return Unit.INSTANCE;
    }

    public final void invoke(Throwable th) {
        kg8.c("CollagePopoutViewModel", 3, new a(th));
        this.this$0.i(this.$layoutSlot, false);
        if (th instanceof TimeoutCancellationException) {
            PopoutResultState popoutResultState = PopoutResultState.PopoutTimeoutError;
            ae4.a(this.this$0, popoutResultState);
            md4 e = ae4.e(this.this$0, popoutResultState);
            if (e != null) {
                this.this$0.f1884a.F().b(new nd4.a.b(e));
                return;
            }
            return;
        }
        kg8.c("CollagePopoutViewModel", 3, b.INSTANCE);
    }
}
