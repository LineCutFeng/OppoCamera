package com.oplus.gallery.settingpage;

import androidx.preference.Preference;
import androidx.preference.SwitchPreference;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: FunctionManageActivity.kt */
@DebugMetadata(c = "com.oplus.gallery.settingpage.FunctionManageActivity$FunctionSettingFragment$setCloudFunctionEnable$1", f = "FunctionManageActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class c extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $enable;
    final /* synthetic */ Preference $preference;
    int label;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c(Preference preference, boolean z, Continuation<? super c> continuation) {
        super(2, continuation);
        this.$preference = preference;
        this.$enable = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new c(this.$preference, this.$enable, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        SwitchPreference switchPreference;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Preference preference = this.$preference;
            if (preference instanceof SwitchPreference) {
                switchPreference = (SwitchPreference) preference;
            } else {
                switchPreference = null;
            }
            if (switchPreference != null) {
                switchPreference.setChecked(this.$enable);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((c) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
