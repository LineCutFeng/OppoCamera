package com.oplus.gallery.settingpage;

import android.content.Context;
import com.coui.appcompat.preference.COUISwitchPreference;
import com.oplus.aiunit.vision.aca;
import com.oplus.gallery.settingpage.SettingsHdrImageActivity;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: SettingsHdrImageActivity.kt */
@DebugMetadata(c = "com.oplus.gallery.settingpage.SettingsHdrImageActivity$ProXDRFragment$initHdrImagePreference$1$2$onPreferenceChanged$1$1", f = "SettingsHdrImageActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class z extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ COUISwitchPreference $this_apply;
    final /* synthetic */ boolean $value;
    int label;
    final /* synthetic */ SettingsHdrImageActivity.ProXDRFragment this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public z(SettingsHdrImageActivity.ProXDRFragment proXDRFragment, COUISwitchPreference cOUISwitchPreference, boolean z, Continuation<? super z> continuation) {
        super(2, continuation);
        this.this$0 = proXDRFragment;
        this.$this_apply = cOUISwitchPreference;
        this.$value = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new z(this.this$0, this.$this_apply, this.$value, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        aca.a J0;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            aca aca = this.this$0.k;
            if (!(aca == null || (J0 = aca.J0()) == null)) {
                Context context = this.$this_apply.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                J0.C2(context, this.$value);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((z) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
