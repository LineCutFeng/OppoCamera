package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.details.PhotoInfo;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: PhotoInfoLoader.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.details.PhotoInfoLoader$requestStartLoadPhotoInfo$2", f = "PhotoInfoLoader.kt", i = {0, 1, 2}, l = {163, 170, 183}, m = "invokeSuspend", n = {"$this$launch", "$this$launch", "$this$launch"}, s = {"L$0", "L$0", "L$0"})
/* loaded from: classes7.dex */
public final class ivf extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ com.oplus.gallery.photo_page.viewmodel.details.a this$0;

    /* compiled from: PhotoInfoLoader.kt */
    /* loaded from: classes7.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ PhotoInfo $photoTag;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(PhotoInfo photoInfo) {
            super(0);
            this.$photoTag = photoInfo;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[loadPhotoInfoFromMediaItem] photoInfo = " + this.$photoTag;
        }
    }

    /* compiled from: PhotoInfoLoader.kt */
    /* loaded from: classes7.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ PhotoInfo $localDetailInfo;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(PhotoInfo photoInfo) {
            super(0);
            this.$localDetailInfo = photoInfo;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[loadPhotoInfoFromLocalDb] photoInfo = " + this.$localDetailInfo;
        }
    }

    /* compiled from: PhotoInfoLoader.kt */
    /* loaded from: classes7.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ PhotoInfo $networkDetailInfo;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(PhotoInfo photoInfo) {
            super(0);
            this.$networkDetailInfo = photoInfo;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[loadPhotoInfoFromNetwork] photoInfo = " + this.$networkDetailInfo;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ivf(com.oplus.gallery.photo_page.viewmodel.details.a aVar, Continuation<? super ivf> continuation) {
        super(2, continuation);
        this.this$0 = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ivf ivf = new ivf(this.this$0, continuation);
        ivf.L$0 = obj;
        return ivf;
    }

    /* JADX WARNING: Removed duplicated region for block: B:25:0x0078  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x00b0  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r8.label
            r2 = 2
            r3 = 1
            java.lang.String r4 = "PhotoInfoLoader"
            r5 = 3
            if (r1 == 0) goto L_0x0034
            if (r1 == r3) goto L_0x002c
            if (r1 == r2) goto L_0x0024
            if (r1 != r5) goto L_0x001c
            java.lang.Object r0 = r8.L$0
            kotlinx.coroutines.CoroutineScope r0 = (kotlinx.coroutines.CoroutineScope) r0
            kotlin.ResultKt.throwOnFailure(r9)
            goto L_0x00ac
        L_0x001c:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L_0x0024:
            java.lang.Object r1 = r8.L$0
            kotlinx.coroutines.CoroutineScope r1 = (kotlinx.coroutines.CoroutineScope) r1
            kotlin.ResultKt.throwOnFailure(r9)
            goto L_0x0074
        L_0x002c:
            java.lang.Object r1 = r8.L$0
            kotlinx.coroutines.CoroutineScope r1 = (kotlinx.coroutines.CoroutineScope) r1
            kotlin.ResultKt.throwOnFailure(r9)
            goto L_0x004e
        L_0x0034:
            kotlin.ResultKt.throwOnFailure(r9)
            java.lang.Object r9 = r8.L$0
            r1 = r9
            kotlinx.coroutines.CoroutineScope r1 = (kotlinx.coroutines.CoroutineScope) r1
            java.lang.String r9 = "PhotoInfoLoader.requestStartLoadPhotoInfo"
            com.oplus.aiunit.vision.qi8.d(r9)
            com.oplus.gallery.photo_page.viewmodel.details.a r9 = r8.this$0
            r8.L$0 = r1
            r8.label = r3
            java.lang.Object r9 = r9.e(r1, r8)
            if (r9 != r0) goto L_0x004e
            return r0
        L_0x004e:
            com.oplus.gallery.photo_page.viewmodel.details.a r6 = r8.this$0
            com.oplus.gallery.photo_page.viewmodel.details.PhotoInfo r9 = (com.oplus.gallery.photo_page.viewmodel.details.PhotoInfo) r9
            com.oplus.aiunit.vision.ivf$a r7 = new com.oplus.aiunit.vision.ivf$a
            r7.<init>(r9)
            com.oplus.aiunit.vision.kg8.c(r4, r5, r7)
            boolean r6 = com.oplus.gallery.photo_page.viewmodel.details.a.a(r6, r1, r9)
            if (r6 != 0) goto L_0x0066
            com.oplus.aiunit.vision.qi8.g()
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        L_0x0066:
            if (r9 == 0) goto L_0x00be
            com.oplus.gallery.photo_page.viewmodel.details.a r6 = r8.this$0
            r8.L$0 = r1
            r8.label = r2
            r6.getClass()
            if (r9 != r0) goto L_0x0074
            return r0
        L_0x0074:
            com.oplus.gallery.photo_page.viewmodel.details.PhotoInfo r9 = (com.oplus.gallery.photo_page.viewmodel.details.PhotoInfo) r9
            if (r9 == 0) goto L_0x00be
            com.oplus.gallery.photo_page.viewmodel.details.a r2 = r8.this$0
            com.oplus.aiunit.vision.ivf$b r6 = new com.oplus.aiunit.vision.ivf$b
            r6.<init>(r9)
            com.oplus.aiunit.vision.kg8.c(r4, r5, r6)
            boolean r2 = com.oplus.gallery.photo_page.viewmodel.details.a.a(r2, r1, r9)
            if (r2 != 0) goto L_0x008e
            com.oplus.aiunit.vision.qi8.g()
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        L_0x008e:
            com.oplus.gallery.photo_page.viewmodel.details.PhotoInfo$InfoCompleteness r2 = r9.d
            com.oplus.gallery.photo_page.viewmodel.details.PhotoInfo$InfoCompleteness r6 = com.oplus.gallery.photo_page.viewmodel.details.PhotoInfo.InfoCompleteness.COMPLETION
            if (r2 != r6) goto L_0x0095
            goto L_0x0096
        L_0x0095:
            r3 = 0
        L_0x0096:
            if (r3 == 0) goto L_0x009e
            com.oplus.aiunit.vision.qi8.g()
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        L_0x009e:
            com.oplus.gallery.photo_page.viewmodel.details.a r2 = r8.this$0
            r8.L$0 = r1
            r8.label = r5
            java.lang.Object r9 = r2.f(r9, r8)
            if (r9 != r0) goto L_0x00ab
            return r0
        L_0x00ab:
            r0 = r1
        L_0x00ac:
            com.oplus.gallery.photo_page.viewmodel.details.PhotoInfo r9 = (com.oplus.gallery.photo_page.viewmodel.details.PhotoInfo) r9
            if (r9 == 0) goto L_0x00be
            com.oplus.gallery.photo_page.viewmodel.details.a r8 = r8.this$0
            com.oplus.aiunit.vision.ivf$c r1 = new com.oplus.aiunit.vision.ivf$c
            r1.<init>(r9)
            com.oplus.aiunit.vision.kg8.c(r4, r5, r1)
            com.oplus.gallery.photo_page.viewmodel.details.a.a(r8, r0, r9)
            goto L_0x00c4
        L_0x00be:
            r8 = 0
            java.lang.String r9 = "[requestStartLoadPhotoInfo] loadPhotoInfo is null"
            com.oplus.aiunit.vision.kg8.K(r4, r9, r8)
        L_0x00c4:
            com.oplus.aiunit.vision.qi8.g()
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ivf.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ivf) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
