package com.oplus.gallery.framework.abilities.basecloudability.sync;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.skh;
import com.oplus.aiunit.vision.u4c;
import com.oplus.aiunit.vision.y41;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: BaseConditionManager.kt */
@Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/oplus/gallery/framework/abilities/basecloudability/sync/BaseConditionManager$receiver$1", "Landroid/content/BroadcastReceiver;", "basecloudability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class BaseConditionManager$receiver$1 extends BroadcastReceiver {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ BaseConditionManager f14073a;

    /* compiled from: BaseConditionManager.kt */
    @DebugMetadata(c = "com.oplus.gallery.framework.abilities.basecloudability.sync.BaseConditionManager$receiver$1$onReceive$1", f = "BaseConditionManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes9.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ BaseConditionManager this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(BaseConditionManager baseConditionManager, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = baseConditionManager;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.this$0.i();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public BaseConditionManager$receiver$1(BaseConditionManager baseConditionManager) {
        this.f14073a = baseConditionManager;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String str;
        boolean z;
        if (intent != null) {
            str = intent.getAction();
        } else {
            str = null;
        }
        if (str != null) {
            int hashCode = str.hashCode();
            boolean z2 = true;
            if (hashCode != 1779291251) {
                if (hashCode == 2061051457 && str.equals("oplus.intent.action.camerastate")) {
                    kg8.b("BaseConditionManager", 3, "onReceive ACTION_CAMERA_STATE");
                    BaseConditionManager baseConditionManager = this.f14073a;
                    String[] strArr = BaseConditionManager.u;
                    baseConditionManager.j(true);
                }
            } else if (str.equals("android.os.action.POWER_SAVE_MODE_CHANGED")) {
                PowerManager b = skh.b();
                if (b != null) {
                    z = b.isPowerSaveMode();
                } else {
                    z = false;
                }
                u4c.a("onReceive ACTION_POWER_SAVE_MODE_CHANGED powerSaveModel:", z, "BaseConditionManager", 3);
                if (z == this.f14073a.g) {
                    z2 = false;
                }
                this.f14073a.g = z;
                if (z2) {
                    Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new a(this.f14073a, null), 2, null);
                }
            }
        }
    }
}
