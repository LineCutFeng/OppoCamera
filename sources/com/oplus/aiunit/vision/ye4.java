package com.oplus.aiunit.vision;

import android.net.Uri;
import com.oplus.aiunit.vision.ae4;
import com.oplus.aiunit.vision.nd4;
import com.oplus.gallery.collagepage.viewmodel.popout.PopoutResultState;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CollagePopoutViewModel.kt */
/* loaded from: classes8.dex */
public final class ye4 extends Lambda implements Function1<PopoutResultState, Unit> {
    final /* synthetic */ Function1<uih, Unit> $callback;
    final /* synthetic */ int $layoutSlot;
    final /* synthetic */ ajh<Object> $reply;
    final /* synthetic */ Uri $uri;
    final /* synthetic */ ae4 this$0;

    /* compiled from: CollagePopoutViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ PopoutResultState $error;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(PopoutResultState popoutResultState) {
            super(0);
            this.$error = popoutResultState;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[listenToReply] onErrorOccurred = " + this.$error;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.aiunit.vision.uih, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ye4(ae4 ae4, int i, ajh<Object> ajh, Uri uri, Function1<? super uih, Unit> function1) {
        super(1);
        this.this$0 = ae4;
        this.$layoutSlot = i;
        this.$reply = ajh;
        this.$uri = uri;
        this.$callback = function1;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(PopoutResultState popoutResultState) {
        invoke(popoutResultState);
        return Unit.INSTANCE;
    }

    public final void invoke(PopoutResultState popoutResultState) {
        Intrinsics.checkNotNullParameter(popoutResultState, "error");
        this.this$0.u.setValue(new ae4.a.C0089a(this.$layoutSlot));
        ae4 ae4 = this.this$0;
        ajh<Object> ajh = this.$reply;
        Uri uri = this.$uri;
        ajh.release();
        ae4.m.remove(uri);
        ae4.a(this.this$0, popoutResultState);
        md4 e = ae4.e(this.this$0, popoutResultState);
        if (e != null) {
            this.this$0.f1884a.F().b(new nd4.a.b(e));
        }
        this.$callback.invoke(null);
        kg8.c("CollagePopoutViewModel", 3, new a(popoutResultState));
    }
}
