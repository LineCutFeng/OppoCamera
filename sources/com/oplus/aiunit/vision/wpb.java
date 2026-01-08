package com.oplus.aiunit.vision;

import android.graphics.Point;
import android.graphics.Rect;
import com.oplus.gallery.foundation.codec.CompressQuality;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: LnSDrawableDataCodec.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.liftandshift.LnSDrawableDataCodec$lnSDrawableToByteArray$2$1$1", f = "LnSDrawableDataCodec.kt", i = {}, l = {80}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nLnSDrawableDataCodec.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LnSDrawableDataCodec.kt\ncom/oplus/gallery/photo_page/viewmodel/liftandshift/LnSDrawableDataCodec$lnSDrawableToByteArray$2$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,302:1\n1855#2,2:303\n1855#2,2:305\n*S KotlinDebug\n*F\n+ 1 LnSDrawableDataCodec.kt\ncom/oplus/gallery/photo_page/viewmodel/liftandshift/LnSDrawableDataCodec$lnSDrawableToByteArray$2$1$1\n*L\n73#1:303,2\n79#1:305,2\n*E\n"})
/* loaded from: classes8.dex */
public final class wpb extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ tpb $drawable;
    final /* synthetic */ ArrayList<byte[]> $lnsBitmapDrawableByteArrList;
    final /* synthetic */ ArrayList<Integer> $lnsBitmapDrawableByteCountList;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ upb this$0;

    /* compiled from: LnSDrawableDataCodec.kt */
    @DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.liftandshift.LnSDrawableDataCodec$lnSDrawableToByteArray$2$1$1$1$1", f = "LnSDrawableDataCodec.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends byte[], ? extends Integer>>, Object> {
        final /* synthetic */ zob $bmpDrawable;
        int label;
        final /* synthetic */ upb this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(upb upb, zob zob, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = upb;
            this.$bmpDrawable = zob;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.this$0, this.$bmpDrawable, continuation);
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<? extends byte[], ? extends Integer>> continuation) {
            return invoke(coroutineScope, (Continuation<? super Pair<byte[], Integer>>) continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                upb upb = this.this$0;
                zob zob = this.$bmpDrawable;
                upb.getClass();
                DataOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    byteArrayOutputStream = new DataOutputStream(byteArrayOutputStream);
                    Rect rect = zob.b;
                    List<Point> list = zob.d;
                    byteArrayOutputStream.writeInt(rect.left);
                    byteArrayOutputStream.writeInt(rect.top);
                    byteArrayOutputStream.writeInt(rect.right);
                    byteArrayOutputStream.writeInt(rect.bottom);
                    byteArrayOutputStream.writeInt(zob.c);
                    byteArrayOutputStream.writeInt(list.size());
                    upb.c(byteArrayOutputStream, list);
                    byteArrayOutputStream.write(k77.b(zob.f13077a, CompressQuality.LOSSLESS));
                    th = null;
                    return new Pair(byteArrayOutputStream.toByteArray(), Integer.valueOf(byteArrayOutputStream.size()));
                } finally {
                    try {
                        throw th;
                    } finally {
                    }
                }
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<byte[], Integer>> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wpb(tpb tpb, upb upb, ArrayList<byte[]> arrayList, ArrayList<Integer> arrayList2, Continuation<? super wpb> continuation) {
        super(2, continuation);
        this.$drawable = tpb;
        this.this$0 = upb;
        this.$lnsBitmapDrawableByteArrList = arrayList;
        this.$lnsBitmapDrawableByteCountList = arrayList2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        wpb wpb = new wpb(this.$drawable, this.this$0, this.$lnsBitmapDrawableByteArrList, this.$lnsBitmapDrawableByteCountList, continuation);
        wpb.L$0 = obj;
        return wpb;
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x006c  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x009e  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r11.label
            r2 = 1
            if (r1 == 0) goto L_0x0023
            if (r1 != r2) goto L_0x001b
            java.lang.Object r1 = r11.L$2
            java.util.Iterator r1 = (java.util.Iterator) r1
            java.lang.Object r3 = r11.L$1
            java.util.ArrayList r3 = (java.util.ArrayList) r3
            java.lang.Object r4 = r11.L$0
            java.util.ArrayList r4 = (java.util.ArrayList) r4
            kotlin.ResultKt.throwOnFailure(r12)
            goto L_0x0081
        L_0x001b:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L_0x0023:
            kotlin.ResultKt.throwOnFailure(r12)
            java.lang.Object r12 = r11.L$0
            kotlinx.coroutines.CoroutineScope r12 = (kotlinx.coroutines.CoroutineScope) r12
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            com.oplus.aiunit.vision.tpb r3 = r11.$drawable
            java.util.List<com.oplus.aiunit.vision.zob> r3 = r3.c
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            com.oplus.aiunit.vision.upb r9 = r11.this$0
            java.util.Iterator r10 = r3.iterator()
        L_0x003b:
            boolean r3 = r10.hasNext()
            if (r3 == 0) goto L_0x005d
            java.lang.Object r3 = r10.next()
            com.oplus.aiunit.vision.zob r3 = (com.oplus.aiunit.vision.zob) r3
            kotlinx.coroutines.CoroutineDispatcher r4 = kotlinx.coroutines.Dispatchers.getIO()
            r5 = 0
            com.oplus.aiunit.vision.wpb$a r6 = new com.oplus.aiunit.vision.wpb$a
            r7 = 0
            r6.<init>(r9, r3, r7)
            r7 = 2
            r8 = 0
            r3 = r12
            kotlinx.coroutines.Deferred r3 = kotlinx.coroutines.BuildersKt.async$default(r3, r4, r5, r6, r7, r8)
            r1.add(r3)
            goto L_0x003b
        L_0x005d:
            java.util.ArrayList<byte[]> r12 = r11.$lnsBitmapDrawableByteArrList
            java.util.ArrayList<java.lang.Integer> r3 = r11.$lnsBitmapDrawableByteCountList
            java.util.Iterator r1 = r1.iterator()
            r4 = r12
        L_0x0066:
            boolean r12 = r1.hasNext()
            if (r12 == 0) goto L_0x009e
            java.lang.Object r12 = r1.next()
            kotlinx.coroutines.Deferred r12 = (kotlinx.coroutines.Deferred) r12
            r11.L$0 = r4
            r11.L$1 = r3
            r11.L$2 = r1
            r11.label = r2
            java.lang.Object r12 = r12.await(r11)
            if (r12 != r0) goto L_0x0081
            return r0
        L_0x0081:
            kotlin.Pair r12 = (kotlin.Pair) r12
            java.lang.Object r5 = r12.getFirst()
            byte[] r5 = (byte[]) r5
            java.lang.Object r12 = r12.getSecond()
            java.lang.Number r12 = (java.lang.Number) r12
            int r12 = r12.intValue()
            r4.add(r5)
            java.lang.Integer r12 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r12)
            r3.add(r12)
            goto L_0x0066
        L_0x009e:
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.wpb.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((wpb) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
