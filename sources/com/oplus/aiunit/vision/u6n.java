package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.ebi;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: UploadProxy.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.cloudsync.UploadProxy$postUpdate$1", f = "UploadProxy.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class u6n extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ t6n this$0;

    /* compiled from: UploadProxy.kt */
    /* loaded from: classes7.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isUploading;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z) {
            super(0);
            this.$isUploading = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "postUpdate: isUploading=" + this.$isUploading;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public u6n(t6n t6n, Continuation<? super u6n> continuation) {
        super(2, continuation);
        this.this$0 = t6n;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new u6n(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            qlc qlc = this.this$0.d;
            if (qlc == null) {
                return Unit.INSTANCE;
            }
            int z = qlc.z();
            this.this$0.getClass();
            ebi.a aVar = new ebi.a();
            aVar.f6623a = 0;
            aVar.b = 2;
            aVar.f = new String[]{"_file_upload_status"};
            aVar.g = "_id = ?";
            aVar.h = new String[]{String.valueOf(z)};
            aVar.m = new q6n();
            Object a2 = aVar.b().a();
            Intrinsics.checkNotNullExpressionValue(a2, "exec(...)");
            boolean booleanValue = ((Boolean) a2).booleanValue();
            kg8.c("UploadProxy", 3, new a(booleanValue));
            this.this$0.c.postValue(Boxing.boxBoolean(booleanValue));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((u6n) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
