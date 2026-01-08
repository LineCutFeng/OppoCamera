package com.oplus.gallery.framework.abilities.ocloudsync.account;

import android.app.Activity;
import com.oplus.aiunit.vision.hok;
import com.oplus.aiunit.vision.kg8;
import com.oplus.gallery.framework.abilities.ocloudsync.account.acverify.AcVerifyEnvironment;
import com.platform.usercenter.sdk.verifysystembasic.AcVerifyAgent;
import com.platform.usercenter.sdk.verifysystembasic.data.AcOperateType;
import com.platform.usercenter.sdk.verifysystembasic.data.AcVerifyResultData;
import com.platform.usercenter.sdk.verifysystembasic.data.VerifyParam;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: AccountManager.kt */
@DebugMetadata(c = "com.oplus.gallery.framework.abilities.ocloudsync.account.AccountManager$reqAcVerifyForResult$1", f = "AccountManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nAccountManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AccountManager.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/account/AccountManager$reqAcVerifyForResult$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,844:1\n1#2:845\n*E\n"})
/* loaded from: classes9.dex */
public final class i extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Activity $activity;
    final /* synthetic */ Function1<Integer, Unit> $callback;
    int label;

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public i(Activity activity, Function1<? super Integer, Unit> function1, Continuation<? super i> continuation) {
        super(2, continuation);
        this.$activity = activity;
        this.$callback = function1;
    }

    public static final void invokeSuspend$lambda$1(Function1 function1, AcVerifyResultData acVerifyResultData) {
        kg8.b("AccountManager", 3, "reqAcVerifyForResult : result = " + acVerifyResultData);
        if (acVerifyResultData != null) {
            function1.invoke(Integer.valueOf(acVerifyResultData.getCode()));
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new i(this.$activity, this.$callback, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            String a2 = AccountManager.f14172a.c().a();
            AcVerifyEnvironment.EnvironmentParams environmentParams = AcVerifyEnvironment.f14179a;
            AcVerifyEnvironment.EnvironmentParams environmentParams2 = AcVerifyEnvironment.f14179a;
            AcVerifyAgent.startVerifyForResult(this.$activity, new VerifyParam.Builder().userToken(a2).appId(environmentParams2.getAppId()).bizk(environmentParams2.getAppKey()).bizs(environmentParams2.getAppSecretKey()).businessId(environmentParams2.getBusinessId()).operateType(AcOperateType.VERIFY_TYPE).create(), new hok(this.$callback, 2));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((i) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
