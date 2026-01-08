package com.oplus.gallery.settingpage;

import com.coui.appcompat.preference.COUIJumpPreference;
import com.oplus.aiunit.vision.bxh;
import com.oplus.aiunit.vision.tfj;
import com.oplus.gallery.settingpage.InformationContentDetailActivity;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* compiled from: InformationContentDetailActivity.kt */
@DebugMetadata(c = "com.oplus.gallery.settingpage.InformationContentDetailActivity$CollectInformationContentDetailFragment$setInformationContentDetailVisible$1$1", f = "InformationContentDetailActivity.kt", i = {}, l = {101}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class e extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $keyId;
    int label;
    final /* synthetic */ InformationContentDetailActivity.CollectInformationContentDetailFragment this$0;

    /* compiled from: InformationContentDetailActivity.kt */
    @DebugMetadata(c = "com.oplus.gallery.settingpage.InformationContentDetailActivity$CollectInformationContentDetailFragment$setInformationContentDetailVisible$1$1$1", f = "InformationContentDetailActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $summaryStr;
        int label;
        final /* synthetic */ InformationContentDetailActivity.CollectInformationContentDetailFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(InformationContentDetailActivity.CollectInformationContentDetailFragment collectInformationContentDetailFragment, String str, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = collectInformationContentDetailFragment;
            this.$summaryStr = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.this$0, this.$summaryStr, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                COUIJumpPreference cOUIJumpPreference = (COUIJumpPreference) this.this$0.findPreference("pref_key_information_share_with_function");
                if (cOUIJumpPreference != null) {
                    cOUIJumpPreference.setSummary(this.$summaryStr);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public e(InformationContentDetailActivity.CollectInformationContentDetailFragment collectInformationContentDetailFragment, String str, Continuation<? super e> continuation) {
        super(2, continuation);
        this.this$0 = collectInformationContentDetailFragment;
        this.$keyId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new e(this.this$0, this.$keyId, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            String c = bxh.c(this.this$0.getContext(), this.this$0.g, this.$keyId);
            MainCoroutineDispatcher i2 = tfj.i(Dispatchers.INSTANCE);
            a aVar = new a(this.this$0, c, null);
            this.label = 1;
            if (BuildersKt.withContext(i2, aVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((e) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
