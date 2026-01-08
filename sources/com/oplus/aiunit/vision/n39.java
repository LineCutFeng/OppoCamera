package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: GifSynthesisPreviewOperator.kt */
@DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisPreviewOperator$startPlay$2$1", f = "GifSynthesisPreviewOperator.kt", i = {0, 0, 1, 1}, l = {277, 289}, m = "invokeSuspend", n = {"$this$consume$iv", "$this$invokeSuspend_u24lambda_u243", "$this$consume$iv", "$this$invokeSuspend_u24lambda_u243"}, s = {"L$0", "L$2", "L$0", "L$2"})
@SourceDebugExtension({"SMAP\nGifSynthesisPreviewOperator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GifSynthesisPreviewOperator.kt\ncom/oplus/gallery/pictureeditorpage/app/gifsynthesis/viewmodel/GifSynthesisPreviewOperator$startPlay$2$1\n+ 2 Channels.common.kt\nkotlinx/coroutines/channels/ChannelsKt__Channels_commonKt\n*L\n1#1,569:1\n82#2,11:570\n*S KotlinDebug\n*F\n+ 1 GifSynthesisPreviewOperator.kt\ncom/oplus/gallery/pictureeditorpage/app/gifsynthesis/viewmodel/GifSynthesisPreviewOperator$startPlay$2$1\n*L\n274#1:570,11\n*E\n"})
/* loaded from: classes10.dex */
public final class n39 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ l39<Object> this$0;

    /* compiled from: GifSynthesisPreviewOperator.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ l39<Object> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(l39<Object> l39) {
            super(0);
            this.this$0 = l39;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "startPlay bitmap is null, curResourceIndex=" + this.this$0.n;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public n39(l39<Object> l39, Continuation<? super n39> continuation) {
        super(2, continuation);
        this.this$0 = l39;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new n39(this.this$0, continuation);
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:57)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:15)
        */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0044 A[Catch: all -> 0x00b8, TryCatch #1 {all -> 0x00b8, blocks: (B:7:0x001a, B:11:0x0032, B:15:0x0040, B:17:0x0044, B:19:0x004f, B:22:0x005e, B:24:0x0095, B:26:0x009b, B:28:0x009f, B:29:0x00a6, B:31:0x00ac, B:34:0x00ba, B:35:0x00de, B:23:0x007d), top: B:44:0x0008 }] */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x00f3 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
        // Method dump skipped, instructions count: 253
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.n39.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((n39) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
