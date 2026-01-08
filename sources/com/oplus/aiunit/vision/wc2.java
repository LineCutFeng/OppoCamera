package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.ebi;
import com.oplus.aiunit.vision.ld5;
import com.oplus.breakpad.SceneCrashInfo;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;

/* compiled from: BreakpadMaster.kt */
/* loaded from: classes7.dex */
public final class wc2 extends Lambda implements Function1<String, List<? extends SceneCrashInfo>> {
    final /* synthetic */ long $cacheDuration;
    final /* synthetic */ String $scene;

    /* compiled from: BreakpadMaster.kt */
    @DebugMetadata(c = "com.oplus.breakpad.BreakpadMaster$getSceneCrashes$1$1", f = "BreakpadMaster.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes7.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $scene;
        final /* synthetic */ String $startTime;
        int label;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, String str2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$scene = str;
            this.$startTime = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.$scene, this.$startTime, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                zc2 zc2 = zc2.f12928a;
                String str = this.$scene;
                String str2 = this.$startTime;
                zc2.getClass();
                ld5.a aVar = new ld5.a();
                aVar.f6623a = 0;
                aVar.b = 22;
                aVar.f = "scene = ? and crash_time < ? ";
                aVar.g = new String[]{str, str2};
                aVar.a().a();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wc2(long j, String str) {
        super(1);
        this.$cacheDuration = j;
        this.$scene = str;
    }

    public final List<SceneCrashInfo> invoke(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        String valueOf = String.valueOf((System.currentTimeMillis() - this.$cacheDuration) / ((long) 1000));
        zc2 zc2 = zc2.f12928a;
        String str2 = this.$scene;
        zc2.getClass();
        ebi.a aVar = new ebi.a();
        aVar.f6623a = 0;
        aVar.b = 22;
        aVar.g = "scene = ? and crash_time >= ? ";
        aVar.h = new String[]{str2, valueOf};
        aVar.m = new fy6();
        List<SceneCrashInfo> list = (List) aVar.b().a();
        Job unused = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(JobKt.Job$default((Job) null, 1, (Object) null)), null, null, new a(this.$scene, valueOf, null), 3, null);
        return list;
    }
}
