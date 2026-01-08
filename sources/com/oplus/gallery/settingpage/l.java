package com.oplus.gallery.settingpage;

import android.content.Context;
import android.os.Bundle;
import com.coui.appcompat.preference.COUIPreference;
import com.oplus.aiunit.vision.bxh;
import com.oplus.aiunit.vision.tfj;
import com.oplus.gallery.settingpage.InformationShareWithFunctionDetailActivity;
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

/* compiled from: InformationShareWithFunctionDetailActivity.kt */
@DebugMetadata(c = "com.oplus.gallery.settingpage.InformationShareWithFunctionDetailActivity$InformationShareWithFunctionDetailFragment$setInformationShareWithFunctionDetailData$1", f = "InformationShareWithFunctionDetailActivity.kt", i = {}, l = {166}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class l extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $modelType;
    int label;
    final /* synthetic */ InformationShareWithFunctionDetailActivity.InformationShareWithFunctionDetailFragment this$0;

    /* compiled from: InformationShareWithFunctionDetailActivity.kt */
    @DebugMetadata(c = "com.oplus.gallery.settingpage.InformationShareWithFunctionDetailActivity$InformationShareWithFunctionDetailFragment$setInformationShareWithFunctionDetailData$1$1", f = "InformationShareWithFunctionDetailActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $summaryStr;
        int label;
        final /* synthetic */ InformationShareWithFunctionDetailActivity.InformationShareWithFunctionDetailFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(InformationShareWithFunctionDetailActivity.InformationShareWithFunctionDetailFragment informationShareWithFunctionDetailFragment, String str, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = informationShareWithFunctionDetailFragment;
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
                COUIPreference cOUIPreference = (COUIPreference) this.this$0.findPreference("pref_key_information_share_with_function_content");
                if (cOUIPreference != null) {
                    String str = this.$summaryStr;
                    cOUIPreference.setVisible(true);
                    cOUIPreference.setSummary(str);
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
    public l(InformationShareWithFunctionDetailActivity.InformationShareWithFunctionDetailFragment informationShareWithFunctionDetailFragment, int i, Continuation<? super l> continuation) {
        super(2, continuation);
        this.this$0 = informationShareWithFunctionDetailFragment;
        this.$modelType = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new l(this.this$0, this.$modelType, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Context context = this.this$0.getContext();
            int i2 = this.$modelType;
            Bundle arguments = this.this$0.getArguments();
            if (arguments != null) {
                str = arguments.getString("key_privacy_info_collect_item_id");
            } else {
                str = null;
            }
            String c = bxh.c(context, i2, str);
            MainCoroutineDispatcher i3 = tfj.i(Dispatchers.INSTANCE);
            a aVar = new a(this.this$0, c, null);
            this.label = 1;
            if (BuildersKt.withContext(i3, aVar, this) == coroutine_suspended) {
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
        return ((l) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
