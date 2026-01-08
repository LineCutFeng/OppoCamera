package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: WatermarkOperationRecord.kt */
@DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.watermark.WatermarkOperationRecord$loadBitmap$1", f = "WatermarkOperationRecord.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nWatermarkOperationRecord.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatermarkOperationRecord.kt\ncom/oplus/gallery/pictureeditorpage/app/watermark/WatermarkOperationRecord$loadBitmap$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,285:1\n1#2:286\n*E\n"})
/* loaded from: classes10.dex */
public final class fwn extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ j5m $thumbnailInfo;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ ewn this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fwn(ewn ewn, j5m j5m, Continuation<? super fwn> continuation) {
        super(2, continuation);
        this.this$0 = ewn;
        this.$thumbnailInfo = j5m;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        fwn fwn = new fwn(this.this$0, this.$thumbnailInfo, continuation);
        fwn.L$0 = obj;
        return fwn;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v4, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r3v10, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r3v16, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r3v17, resolved type: T */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v12, types: [T, android.graphics.Bitmap] */
    /* JADX WARN: Type inference failed for: r3v15, types: [T, android.graphics.Bitmap] */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0087 A[Catch: all -> 0x009c, TryCatch #0 {all -> 0x009c, blocks: (B:5:0x0016, B:7:0x0022, B:8:0x002b, B:10:0x003f, B:11:0x0041, B:13:0x004b, B:15:0x0052, B:17:0x0057, B:19:0x005f, B:24:0x006b, B:27:0x0087, B:29:0x008d, B:30:0x0090, B:31:0x0095), top: B:41:0x0016 }] */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x00ad  */
    /* JADX WARNING: Unknown variable types count: 1 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.String r0 = "WatermarkOperationRecord"
            java.lang.String r1 = "[loadBitmap] update current bitmap, thumbnail info is:"
            kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r7.label
            if (r2 != 0) goto L_0x00b5
            kotlin.ResultKt.throwOnFailure(r8)
            java.lang.Object r8 = r7.L$0
            kotlinx.coroutines.CoroutineScope r8 = (kotlinx.coroutines.CoroutineScope) r8
            com.oplus.aiunit.vision.ewn r8 = r7.this$0
            com.oplus.aiunit.vision.j5m r7 = r7.$thumbnailInfo
            kotlin.Result$Companion r2 = kotlin.Result.Companion     // Catch: all -> 0x009c
            kotlin.jvm.internal.Ref$ObjectRef r2 = new kotlin.jvm.internal.Ref$ObjectRef     // Catch: all -> 0x009c
            r2.<init>()     // Catch: all -> 0x009c
            boolean r3 = r8.f3876a     // Catch: all -> 0x009c
            r4 = 0
            if (r3 != 0) goto L_0x002b
            java.lang.String r3 = r7.d     // Catch: all -> 0x009c
            android.graphics.Bitmap r3 = android.graphics.BitmapFactory.decodeFile(r3)     // Catch: all -> 0x009c
            r2.element = r3     // Catch: all -> 0x009c
            goto L_0x0041
        L_0x002b:
            int r3 = r7.f5761a     // Catch: all -> 0x009c
            int r5 = r7.b     // Catch: all -> 0x009c
            android.graphics.Bitmap$Config r6 = android.graphics.Bitmap.Config.ARGB_8888     // Catch: all -> 0x009c
            android.graphics.Bitmap r3 = android.graphics.Bitmap.createBitmap(r3, r5, r6)     // Catch: all -> 0x009c
            r2.element = r3     // Catch: all -> 0x009c
            java.lang.String r5 = r7.d     // Catch: all -> 0x009c
            boolean r3 = com.oplus.decoder.Image.readBitmapFromStream(r3, r5)     // Catch: all -> 0x009c
            if (r3 != 0) goto L_0x0041
            r2.element = r4     // Catch: all -> 0x009c
        L_0x0041:
            T r3 = r2.element     // Catch: all -> 0x009c
            android.graphics.Bitmap r3 = (android.graphics.Bitmap) r3     // Catch: all -> 0x009c
            android.graphics.Bitmap r3 = com.oplus.aiunit.vision.w85.l(r3)     // Catch: all -> 0x009c
            if (r3 == 0) goto L_0x0056
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)     // Catch: all -> 0x009c
            android.graphics.ColorSpace r5 = r7.c     // Catch: all -> 0x009c
            if (r5 == 0) goto L_0x0057
            r3.setColorSpace(r5)     // Catch: all -> 0x009c
            goto L_0x0057
        L_0x0056:
            r3 = r4
        L_0x0057:
            r2.element = r3     // Catch: all -> 0x009c
            com.oplus.aiunit.vision.tyn r3 = r8.a()     // Catch: all -> 0x009c
            if (r3 == 0) goto L_0x0084
            com.oplus.aiunit.vision.j5m r5 = r3.f10584a     // Catch: all -> 0x009c
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r7)     // Catch: all -> 0x009c
            if (r5 == 0) goto L_0x0068
            goto L_0x0069
        L_0x0068:
            r3 = r4
        L_0x0069:
            if (r3 == 0) goto L_0x0084
            T r3 = r2.element     // Catch: all -> 0x009c
            android.graphics.Bitmap r3 = (android.graphics.Bitmap) r3     // Catch: all -> 0x009c
            r8.e(r3)     // Catch: all -> 0x009c
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: all -> 0x009c
            r8.<init>(r1)     // Catch: all -> 0x009c
            r8.append(r7)     // Catch: all -> 0x009c
            java.lang.String r7 = r8.toString()     // Catch: all -> 0x009c
            com.oplus.aiunit.vision.kg8.e(r0, r7, r4)     // Catch: all -> 0x009c
            kotlin.Unit r7 = kotlin.Unit.INSTANCE     // Catch: all -> 0x009c
            goto L_0x0085
        L_0x0084:
            r7 = r4
        L_0x0085:
            if (r7 != 0) goto L_0x0095
            T r7 = r2.element     // Catch: all -> 0x009c
            android.graphics.Bitmap r7 = (android.graphics.Bitmap) r7     // Catch: all -> 0x009c
            if (r7 == 0) goto L_0x0090
            r7.recycle()     // Catch: all -> 0x009c
        L_0x0090:
            java.lang.String r7 = "[loadBitmap] currentBitmap is changed"
            com.oplus.aiunit.vision.kg8.e(r0, r7, r4)     // Catch: all -> 0x009c
        L_0x0095:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE     // Catch: all -> 0x009c
            java.lang.Object r7 = kotlin.Result.m99constructorimpl(r7)     // Catch: all -> 0x009c
            goto L_0x00a7
        L_0x009c:
            r7 = move-exception
            kotlin.Result$Companion r8 = kotlin.Result.Companion
            java.lang.Object r7 = kotlin.ResultKt.createFailure(r7)
            java.lang.Object r7 = kotlin.Result.m99constructorimpl(r7)
        L_0x00a7:
            java.lang.Throwable r7 = kotlin.Result.m102exceptionOrNullimpl(r7)
            if (r7 == 0) goto L_0x00b2
            java.lang.String r8 = "[loadBitmap] load fail"
            com.oplus.aiunit.vision.kg8.o(r0, r8, r7)
        L_0x00b2:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        L_0x00b5:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.fwn.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((fwn) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
