package com.oplus.aiunit.vision;

import android.net.Uri;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: CollagePopoutViewModel.kt */
/* loaded from: classes8.dex */
public final class ze4 extends Lambda implements Function1<bjh<Object>, Unit> {
    final /* synthetic */ Function1<uih, Unit> $callback;
    final /* synthetic */ int $layoutSlot;
    final /* synthetic */ ajh<Object> $reply;
    final /* synthetic */ Uri $uri;
    final /* synthetic */ ae4 this$0;

    /* compiled from: CollagePopoutViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ Object $output;
        final /* synthetic */ bjh<Object> $result;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Object obj, bjh<Object> bjh) {
            super(0);
            this.$output = obj;
            this.$result = bjh;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[listenToReply] onCompleted = " + this.$output + " , isCancelled = " + this.$result.b;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.aiunit.vision.uih, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ze4(ajh<Object> ajh, Uri uri, ae4 ae4, int i, Function1<? super uih, Unit> function1) {
        super(1);
        this.$reply = ajh;
        this.$uri = uri;
        this.this$0 = ae4;
        this.$layoutSlot = i;
        this.$callback = function1;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v2, resolved type: kotlin.jvm.functions.Function1<com.oplus.aiunit.vision.uih, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [T extends com.oplus.aiunit.vision.uih, com.oplus.aiunit.vision.uih, java.lang.Object] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void invoke(com.oplus.aiunit.vision.bjh<java.lang.Object> r5) {
        /*
            r4 = this;
            java.lang.String r0 = "result"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            T extends com.oplus.aiunit.vision.uih r0 = r5.f2396a
            com.oplus.aiunit.vision.ze4$a r1 = new com.oplus.aiunit.vision.ze4$a
            r1.<init>(r0, r5)
            java.lang.String r2 = "CollagePopoutViewModel"
            r3 = 3
            com.oplus.aiunit.vision.kg8.c(r2, r3, r1)
            com.oplus.aiunit.vision.ae4 r1 = r4.this$0
            com.oplus.aiunit.vision.ajh<java.lang.Object> r2 = r4.$reply
            android.net.Uri r3 = r4.$uri
            r2.release()
            java.util.LinkedHashMap r1 = r1.m
            r1.remove(r3)
            com.oplus.aiunit.vision.ae4 r1 = r4.this$0
            com.oplus.gallery.collagepage.viewmodel.CollageViewModel r1 = r1.f1884a
            com.oplus.aiunit.vision.nd4 r1 = r1.F()
            com.oplus.aiunit.vision.nd4$a$c r2 = new com.oplus.aiunit.vision.nd4$a$c
            r3 = 0
            r2.<init>(r3)
            r1.b(r2)
            if (r0 == 0) goto L_0x003f
            boolean r5 = r5.b
            if (r5 == 0) goto L_0x0039
            goto L_0x003f
        L_0x0039:
            kotlin.jvm.functions.Function1<com.oplus.aiunit.vision.uih, kotlin.Unit> r4 = r4.$callback
            r4.invoke(r0)
            goto L_0x0053
        L_0x003f:
            com.oplus.aiunit.vision.ae4 r5 = r4.this$0
            kotlinx.coroutines.flow.MutableStateFlow<com.oplus.aiunit.vision.ae4$a> r5 = r5.u
            com.oplus.aiunit.vision.ae4$a$a r0 = new com.oplus.aiunit.vision.ae4$a$a
            int r1 = r4.$layoutSlot
            r0.<init>(r1)
            r5.setValue(r0)
            kotlin.jvm.functions.Function1<com.oplus.aiunit.vision.uih, kotlin.Unit> r4 = r4.$callback
            r5 = 0
            r4.invoke(r5)
        L_0x0053:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ze4.invoke(com.oplus.aiunit.vision.bjh):void");
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(bjh<Object> bjh) {
        invoke(bjh);
        return Unit.INSTANCE;
    }
}
