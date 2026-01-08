package com.oplus.aiunit.vision;

import android.net.Uri;
import com.oplus.gallery.basebiz.R$string;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: PhotoMenuLnSActionRule.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.menucontrol.menuactionrules.PhotoMenuLnSActionRule$doCopyAction$1", f = "PhotoMenuLnSActionRule.kt", i = {}, l = {115}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class obg extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Uri $fileUri;
    final /* synthetic */ Function0<Unit> $onDone;
    int label;
    final /* synthetic */ lbg this$0;

    /* compiled from: PhotoMenuLnSActionRule.kt */
    @DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.menucontrol.menuactionrules.PhotoMenuLnSActionRule$doCopyAction$1$1", f = "PhotoMenuLnSActionRule.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $isCopySuccess;
        final /* synthetic */ Function0<Unit> $onDone;
        int label;
        final /* synthetic */ lbg this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z, lbg lbg, Function0<Unit> function0, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$isCopySuccess = z;
            this.this$0 = lbg;
            this.$onDone = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.$isCopySuccess, this.this$0, this.$onDone, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.$isCopySuccess) {
                    kim.g(R$string.basebiz_LnS_toast_copy_success);
                } else {
                    this.this$0.r();
                }
                this.$onDone.invoke();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public obg(lbg lbg, Uri uri, Function0<Unit> function0, Continuation<? super obg> continuation) {
        super(2, continuation);
        this.this$0 = lbg;
        this.$fileUri = uri;
        this.$onDone = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new obg(this.this$0, this.$fileUri, this.$onDone, continuation);
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x008e A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r8.label
            r2 = 1
            if (r1 == 0) goto L_0x0018
            if (r1 != r2) goto L_0x0010
            kotlin.ResultKt.throwOnFailure(r9)
            goto L_0x008f
        L_0x0010:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L_0x0018:
            kotlin.ResultKt.throwOnFailure(r9)
            com.oplus.aiunit.vision.lbg r9 = r8.this$0
            android.net.Uri r1 = r8.$fileUri
            java.lang.String r3 = "PhotoMenuLnSActionRule"
            com.oplus.gallery.photo_page.viewmodel.PhotoViewModel r9 = r9.c
            r4 = 0
            r5 = 2
            kotlin.Result$Companion r6 = kotlin.Result.Companion     // Catch: all -> 0x005a
            if (r1 != 0) goto L_0x0030
            com.oplus.aiunit.vision.mbg r9 = com.oplus.aiunit.vision.mbg.INSTANCE     // Catch: all -> 0x005a
            com.oplus.aiunit.vision.kg8.u(r3, r4, r9, r5)     // Catch: all -> 0x005a
            r9 = 0
            goto L_0x0077
        L_0x0030:
            android.content.Context r6 = r9.getContext()     // Catch: all -> 0x005a
            android.content.ContentResolver r6 = r6.getContentResolver()     // Catch: all -> 0x005a
            java.lang.String r7 = "Image"
            android.content.ClipData r1 = android.content.ClipData.newUri(r6, r7, r1)     // Catch: all -> 0x005a
            android.content.Context r9 = r9.getContext()     // Catch: all -> 0x005a
            java.lang.String r6 = "clipboard"
            java.lang.Object r9 = r9.getSystemService(r6)     // Catch: all -> 0x005a
            java.lang.String r6 = "null cannot be cast to non-null type android.content.ClipboardManager"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r9, r6)     // Catch: all -> 0x005a
            android.content.ClipboardManager r9 = (android.content.ClipboardManager) r9     // Catch: all -> 0x005a
            r9.setPrimaryClip(r1)     // Catch: all -> 0x005a
            kotlin.Unit r9 = kotlin.Unit.INSTANCE     // Catch: all -> 0x005a
            java.lang.Object r9 = kotlin.Result.m99constructorimpl(r9)     // Catch: all -> 0x005a
            goto L_0x0065
        L_0x005a:
            r9 = move-exception
            kotlin.Result$Companion r1 = kotlin.Result.Companion
            java.lang.Object r9 = kotlin.ResultKt.createFailure(r9)
            java.lang.Object r9 = kotlin.Result.m99constructorimpl(r9)
        L_0x0065:
            java.lang.Throwable r1 = kotlin.Result.m102exceptionOrNullimpl(r9)
            if (r1 == 0) goto L_0x0073
            com.oplus.aiunit.vision.nbg r6 = new com.oplus.aiunit.vision.nbg
            r6.<init>(r1)
            com.oplus.aiunit.vision.kg8.u(r3, r4, r6, r5)
        L_0x0073:
            boolean r9 = kotlin.Result.m106isSuccessimpl(r9)
        L_0x0077:
            kotlinx.coroutines.Dispatchers r1 = kotlinx.coroutines.Dispatchers.INSTANCE
            kotlinx.coroutines.MainCoroutineDispatcher r1 = com.oplus.aiunit.vision.tfj.i(r1)
            com.oplus.aiunit.vision.obg$a r3 = new com.oplus.aiunit.vision.obg$a
            com.oplus.aiunit.vision.lbg r5 = r8.this$0
            kotlin.jvm.functions.Function0<kotlin.Unit> r6 = r8.$onDone
            r3.<init>(r9, r5, r6, r4)
            r8.label = r2
            java.lang.Object r8 = kotlinx.coroutines.BuildersKt.withContext(r1, r3, r8)
            if (r8 != r0) goto L_0x008f
            return r0
        L_0x008f:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.obg.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((obg) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
