package com.oplus.aiunit.vision;

import android.provider.Settings;
import android.view.View;
import com.coloros.gallery3d.app.manager.AppModule;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: AppModule.kt */
@DebugMetadata(c = "com.coloros.gallery3d.app.manager.AppModule$onCPUIdle$17$3", f = "AppModule.kt", i = {}, l = {484}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class t41 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ AppModule this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public t41(AppModule appModule, Continuation<? super t41> continuation) {
        super(2, continuation);
        this.this$0 = appModule;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new t41(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (DelayKt.delay(3000, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        this.this$0.getClass();
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new i41(CollectionsKt.listOf((Object[]) new e5a[]{new bu2(new apb()), new bu2(new fm9()), new bu2(new ks9()), new bu2(new ooj()), new bu2(new tl9()), new bu2(new dam()), new bu2(new xp7())}), null), 2, null);
        gol gol = gol.g;
        gol.getClass();
        if (Settings.Secure.getInt(zt4.f13129a.getContentResolver(), "pc_connect_support", -1) == 1) {
            gol.f = new fol(gol);
            int i2 = Settings.Secure.getInt(zt4.f13129a.getContentResolver(), "pc_connect_state", -1);
            sum.a("init, connectState = ", i2, "SynergyHelper", null);
            if (i2 == 1 || i2 == 2) {
                gol.b();
            }
            et4.a(zt4.f13129a, Settings.Secure.getUriFor("pc_connect_state"), true, gol.f);
        } else {
            kg8.e("SynergyHelper", "init, not support pc connect", null);
        }
        synchronized (mol.f7264a) {
            if (!ps7.p() || !csd.b(23)) {
                kg8.e("SynergyTouchHelper", "init, not support tablet connect", null);
            } else {
                mol.c = mol.a();
                kg8.e("SynergyTouchHelper", "init, isConnect = " + mol.c, null);
                mol.b();
            }
        }
        v8n.f11143a.getClass();
        Job unused2 = BuildersKt__Builders_commonKt.launch$default(vnm.f11351a, null, null, new w8n(null), 3, null);
        if (!bq4.e("intelligent_editing_recommend_tracked", false, 6)) {
            ynm.c(kom.b, "2006003001", "2006003", null, false, new u5b(bq4.e("intelligent_editing_recommendation", false, 6)), 12);
        }
        ConcurrentHashMap<Integer, ArrayBlockingQueue<View>> concurrentHashMap = elh.f3746a;
        kg8.c("PreInflateViewHelper", 3, alh.INSTANCE);
        elh.f3746a.clear();
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((t41) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
