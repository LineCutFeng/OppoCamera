package com.oplus.aiunit.vision;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.oplus.aiunit.vision.a7l;
import com.oplus.aiunit.vision.gxc;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: EditMultipleVideoOperation.kt */
@DebugMetadata(c = "com.oplus.gallery.business_lib.menuoperation.item.EditMultipleVideoOperation$downloadIfNeed$2$1$1$1$onFinished$1", f = "EditMultipleVideoOperation.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class r26 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $errCode;
    final /* synthetic */ String $errMsg;
    final /* synthetic */ boolean $success;
    final /* synthetic */ Fragment $this_apply;
    int label;
    final /* synthetic */ v26 this$0;

    /* compiled from: EditMultipleVideoOperation.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ int $errCode;
        final /* synthetic */ String $errMsg;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i, String str) {
            super(0);
            this.$errCode = i;
            this.$errMsg = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "downloadIfNeed, download fail, errCode is " + this.$errCode + ", errMsg is " + this.$errMsg;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public r26(boolean z, v26 v26, Fragment fragment, int i, String str, Continuation<? super r26> continuation) {
        super(2, continuation);
        this.$success = z;
        this.this$0 = v26;
        this.$this_apply = fragment;
        this.$errCode = i;
        this.$errMsg = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new r26(this.$success, this.this$0, this.$this_apply, this.$errCode, this.$errMsg, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.$success) {
                v26 v26 = this.this$0;
                Fragment fragment = this.$this_apply;
                Intrinsics.checkNotNullExpressionValue(fragment, "$this_apply");
                if (v26.j.isEmpty()) {
                    gxc.m(v26, "result_error_no_data", null, new gxc.c("failed_param_no_data", null), false, 10);
                    kg8.s("EditMultipleVideoOperation", 3, null, t26.INSTANCE, 4);
                } else {
                    new a7l.a((Object) fragment, (Bundle) null, new pkh("router://videoeditor/video_editor_intro_activity"), (Integer) 26, (Bundle) null, false, false, (Function1) new u26(v26), 114).a();
                }
            } else {
                kg8.H("EditMultipleVideoOperation", 3, new a(this.$errCode, this.$errMsg));
                gxc.m(this.this$0, "result_failed", null, null, true, 6);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((r26) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
