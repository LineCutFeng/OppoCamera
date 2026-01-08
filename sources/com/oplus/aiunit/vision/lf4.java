package com.oplus.aiunit.vision;

import android.net.Uri;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: CollagePopoutViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.collagepage.viewmodel.popout.CollagePopoutViewModel$popoutForLivePhoto$4", f = "CollagePopoutViewModel.kt", i = {1}, l = {617, 634}, m = "invokeSuspend", n = {"livePhotoInput"}, s = {"L$0"})
@SourceDebugExtension({"SMAP\nCollagePopoutViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CollagePopoutViewModel.kt\ncom/oplus/gallery/collagepage/viewmodel/popout/CollagePopoutViewModel$popoutForLivePhoto$4\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1077:1\n1#2:1078\n*E\n"})
/* loaded from: classes8.dex */
public final class lf4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $assetSlot;
    final /* synthetic */ int $layoutSlot;
    final /* synthetic */ long $startTime;
    final /* synthetic */ Uri $uri;
    Object L$0;
    int label;
    final /* synthetic */ ae4 this$0;

    /* compiled from: CollagePopoutViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "popoutForLivePhoto: isCancelled, no need to continue.";
        }
    }

    /* compiled from: CollagePopoutViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ long $startTime;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(long j) {
            super(0);
            this.$startTime = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return gg8.a(System.currentTimeMillis(), this.$startTime, new StringBuilder("[popoutForLivePhoto] livephoto matting cost time = "));
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lf4(ae4 ae4, int i, Uri uri, int i2, long j, Continuation<? super lf4> continuation) {
        super(2, continuation);
        this.this$0 = ae4;
        this.$layoutSlot = i;
        this.$uri = uri;
        this.$assetSlot = i2;
        this.$startTime = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new lf4(this.this$0, this.$layoutSlot, this.$uri, this.$assetSlot, this.$startTime, continuation);
    }

    /* JADX WARNING: Removed duplicated region for block: B:34:0x00ce  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x00d1  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
        // Method dump skipped, instructions count: 315
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.lf4.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((lf4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
