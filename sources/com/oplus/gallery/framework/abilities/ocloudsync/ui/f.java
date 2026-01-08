package com.oplus.gallery.framework.abilities.ocloudsync.ui;

import com.coui.appcompat.preference.COUISwitchPreference;
import com.oplus.aiunit.vision.au3;
import com.oplus.gallery.framework.abilities.ocloudsync.ui.CloudSettingsActivity;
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

/* compiled from: CloudSettingsActivity.kt */
@DebugMetadata(c = "com.oplus.gallery.framework.abilities.ocloudsync.ui.CloudSettingsActivity$CloudSettingFragment$refreshMobileDataAllowItem$1", f = "CloudSettingsActivity.kt", i = {}, l = {591}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class f extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $albumSyncOpened;
    int label;
    final /* synthetic */ CloudSettingsActivity.CloudSettingFragment this$0;

    /* compiled from: CloudSettingsActivity.kt */
    @DebugMetadata(c = "com.oplus.gallery.framework.abilities.ocloudsync.ui.CloudSettingsActivity$CloudSettingFragment$refreshMobileDataAllowItem$1$1$1", f = "CloudSettingsActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes9.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $albumSyncOpened;
        int label;
        final /* synthetic */ CloudSettingsActivity.CloudSettingFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(CloudSettingsActivity.CloudSettingFragment cloudSettingFragment, boolean z, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = cloudSettingFragment;
            this.$albumSyncOpened = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.this$0, this.$albumSyncOpened, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                COUISwitchPreference cOUISwitchPreference = this.this$0.o;
                if (cOUISwitchPreference != null) {
                    cOUISwitchPreference.setEnabled(this.$albumSyncOpened);
                }
                COUISwitchPreference cOUISwitchPreference2 = this.this$0.o;
                if (cOUISwitchPreference2 != null) {
                    if (!this.$albumSyncOpened || !au3.d().a()) {
                        z = false;
                    } else {
                        z = true;
                    }
                    cOUISwitchPreference2.setChecked(z);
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
    public f(CloudSettingsActivity.CloudSettingFragment cloudSettingFragment, boolean z, Continuation<? super f> continuation) {
        super(2, continuation);
        this.this$0 = cloudSettingFragment;
        this.$albumSyncOpened = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new f(this.this$0, this.$albumSyncOpened, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.this$0.getContext() != null) {
                CloudSettingsActivity.CloudSettingFragment cloudSettingFragment = this.this$0;
                boolean z = this.$albumSyncOpened;
                MainCoroutineDispatcher main = Dispatchers.getMain();
                a aVar = new a(cloudSettingFragment, z, null);
                this.label = 1;
                if (BuildersKt.withContext(main, aVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((f) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
