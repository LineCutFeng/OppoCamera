package com.oplus.gallery.photo_page.viewmodel.pagemanagement;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: PhotoPageManagementViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel$waitSeamlessTransitionFinish$1", f = "PhotoPageManagementViewModel.kt", i = {0, 0, 0}, l = {1802}, m = "invokeSuspend", n = {"$this$launch", "receiver", "isTimeOut"}, s = {"L$0", "L$1", "I$0"})
/* loaded from: classes8.dex */
public final class PhotoPageManagementViewModel$waitSeamlessTransitionFinish$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<Boolean, Unit> $onDone;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ PhotoPageManagementViewModel this$0;

    /* compiled from: PhotoPageManagementViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "waitSeamlessTransitionFinish: register";
        }
    }

    /* compiled from: PhotoPageManagementViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "waitSeamlessTransitionFinish:time out";
        }
    }

    /* compiled from: PhotoPageManagementViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "waitSeamlessTransitionFinish: unregister";
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public PhotoPageManagementViewModel$waitSeamlessTransitionFinish$1(PhotoPageManagementViewModel photoPageManagementViewModel, Function1<? super Boolean, Unit> function1, Continuation<? super PhotoPageManagementViewModel$waitSeamlessTransitionFinish$1> continuation) {
        super(2, continuation);
        this.this$0 = photoPageManagementViewModel;
        this.$onDone = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PhotoPageManagementViewModel$waitSeamlessTransitionFinish$1 photoPageManagementViewModel$waitSeamlessTransitionFinish$1 = new PhotoPageManagementViewModel$waitSeamlessTransitionFinish$1(this.this$0, this.$onDone, continuation);
        photoPageManagementViewModel$waitSeamlessTransitionFinish$1.L$0 = obj;
        return photoPageManagementViewModel$waitSeamlessTransitionFinish$1;
    }

    /* JADX WARNING: Removed duplicated region for block: B:27:0x00a5  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r10.label
            r2 = 0
            r3 = 3
            java.lang.String r4 = "PhotoPageManagementViewModel"
            r5 = 1
            if (r1 == 0) goto L_0x0028
            if (r1 != r5) goto L_0x0020
            int r0 = r10.I$0
            java.lang.Object r1 = r10.L$1
            com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel$waitSeamlessTransitionFinish$1$receiver$1 r1 = (com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel$waitSeamlessTransitionFinish$1$receiver$1) r1
            java.lang.Object r6 = r10.L$0
            kotlinx.coroutines.CoroutineScope r6 = (kotlinx.coroutines.CoroutineScope) r6
            kotlin.ResultKt.throwOnFailure(r11)     // Catch: all -> 0x001d
            goto L_0x0064
        L_0x001d:
            r11 = move-exception
            goto L_0x00a1
        L_0x0020:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L_0x0028:
            kotlin.ResultKt.throwOnFailure(r11)
            java.lang.Object r11 = r10.L$0
            kotlinx.coroutines.CoroutineScope r11 = (kotlinx.coroutines.CoroutineScope) r11
            com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel$waitSeamlessTransitionFinish$1$receiver$1 r1 = new com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel$waitSeamlessTransitionFinish$1$receiver$1
            r1.<init>(r11)
            com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel$waitSeamlessTransitionFinish$1$a r6 = com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel$waitSeamlessTransitionFinish$1.a.INSTANCE
            com.oplus.aiunit.vision.kg8.c(r4, r3, r6)
            com.oplus.aiunit.vision.nf2 r6 = com.oplus.aiunit.vision.nf2.f7573a
            com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel r7 = r10.this$0
            com.oplus.gallery.photo_page.viewmodel.PhotoViewModel r7 = r7.c
            android.content.Context r7 = r7.getContext()
            android.content.IntentFilter r8 = new android.content.IntentFilter
            java.lang.String r9 = "com.oplus.camera.action.SEAMLESS_TRANSITION_FINISH"
            r8.<init>(r9)
            r6.getClass()
            java.lang.String r6 = "oplus.permission.OPLUS_COMPONENT_SAFE"
            com.oplus.aiunit.vision.nf2.f(r7, r1, r8, r6)
            r10.L$0 = r11     // Catch: all -> 0x009f
            r10.L$1 = r1     // Catch: all -> 0x009f
            r10.I$0 = r2     // Catch: all -> 0x009f
            r10.label = r5     // Catch: all -> 0x009f
            r6 = 500(0x1f4, double:2.47E-321)
            java.lang.Object r11 = kotlinx.coroutines.DelayKt.delay(r6, r10)     // Catch: all -> 0x009f
            if (r11 != r0) goto L_0x0064
            return r0
        L_0x0064:
            com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel$waitSeamlessTransitionFinish$1$b r11 = com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel$waitSeamlessTransitionFinish$1.b.INSTANCE     // Catch: all -> 0x009c
            com.oplus.aiunit.vision.kg8.c(r4, r3, r11)     // Catch: all -> 0x009c
            kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit> r11 = r10.$onDone
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r5)
            r11.invoke(r0)
            com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel$waitSeamlessTransitionFinish$1$c r11 = com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel$waitSeamlessTransitionFinish$1.c.INSTANCE
            com.oplus.aiunit.vision.kg8.c(r4, r3, r11)
            com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel r10 = r10.this$0
            kotlin.Result$Companion r11 = kotlin.Result.Companion     // Catch: all -> 0x008f
            com.oplus.aiunit.vision.nf2 r11 = com.oplus.aiunit.vision.nf2.f7573a     // Catch: all -> 0x008f
            com.oplus.gallery.photo_page.viewmodel.PhotoViewModel r10 = r10.c     // Catch: all -> 0x008f
            android.content.Context r10 = r10.getContext()     // Catch: all -> 0x008f
            r11.getClass()     // Catch: all -> 0x008f
            com.oplus.aiunit.vision.nf2.i(r10, r1)     // Catch: all -> 0x008f
            kotlin.Unit r10 = kotlin.Unit.INSTANCE     // Catch: all -> 0x008f
            kotlin.Result.m99constructorimpl(r10)     // Catch: all -> 0x008f
            goto L_0x0099
        L_0x008f:
            r10 = move-exception
            kotlin.Result$Companion r11 = kotlin.Result.Companion
            java.lang.Object r10 = kotlin.ResultKt.createFailure(r10)
            kotlin.Result.m99constructorimpl(r10)
        L_0x0099:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        L_0x009c:
            r11 = move-exception
            r0 = r5
            goto L_0x00a1
        L_0x009f:
            r11 = move-exception
            r0 = r2
        L_0x00a1:
            kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit> r6 = r10.$onDone
            if (r0 == 0) goto L_0x00a6
            r2 = r5
        L_0x00a6:
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r2)
            r6.invoke(r0)
            com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel$waitSeamlessTransitionFinish$1$c r0 = com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel$waitSeamlessTransitionFinish$1.c.INSTANCE
            com.oplus.aiunit.vision.kg8.c(r4, r3, r0)
            com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel r10 = r10.this$0
            kotlin.Result$Companion r0 = kotlin.Result.Companion     // Catch: all -> 0x00ca
            com.oplus.aiunit.vision.nf2 r0 = com.oplus.aiunit.vision.nf2.f7573a     // Catch: all -> 0x00ca
            com.oplus.gallery.photo_page.viewmodel.PhotoViewModel r10 = r10.c     // Catch: all -> 0x00ca
            android.content.Context r10 = r10.getContext()     // Catch: all -> 0x00ca
            r0.getClass()     // Catch: all -> 0x00ca
            com.oplus.aiunit.vision.nf2.i(r10, r1)     // Catch: all -> 0x00ca
            kotlin.Unit r10 = kotlin.Unit.INSTANCE     // Catch: all -> 0x00ca
            kotlin.Result.m99constructorimpl(r10)     // Catch: all -> 0x00ca
            goto L_0x00d4
        L_0x00ca:
            r10 = move-exception
            kotlin.Result$Companion r0 = kotlin.Result.Companion
            java.lang.Object r10 = kotlin.ResultKt.createFailure(r10)
            kotlin.Result.m99constructorimpl(r10)
        L_0x00d4:
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel$waitSeamlessTransitionFinish$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PhotoPageManagementViewModel$waitSeamlessTransitionFinish$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
