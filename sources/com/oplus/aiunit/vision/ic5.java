package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.addon.osense.LongBgTaskQuotaManager;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: DelayRecycleScanner.kt */
@DebugMetadata(c = "com.oplus.gallery.framework.abilities.mediadbsync.sync.DelayRecycleScanner$notifyScan$1", f = "DelayRecycleScanner.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nDelayRecycleScanner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DelayRecycleScanner.kt\ncom/oplus/gallery/framework/abilities/mediadbsync/sync/DelayRecycleScanner$notifyScan$1\n+ 2 Timing.kt\nkotlin/system/TimingKt\n*L\n1#1,374:1\n17#2,6:375\n*S KotlinDebug\n*F\n+ 1 DelayRecycleScanner.kt\ncom/oplus/gallery/framework/abilities/mediadbsync/sync/DelayRecycleScanner$notifyScan$1\n*L\n104#1:375,6\n*E\n"})
/* loaded from: classes9.dex */
public final class ic5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ hc5 this$0;

    /* compiled from: DelayRecycleScanner.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ long $cshotDecycleCostTime;
        final /* synthetic */ long $startTimeMs;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(long j, long j2) {
            super(0);
            this.$cshotDecycleCostTime = j;
            this.$startTimeMs = j2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[notifyScan] scan finish, cshotDecycle cost time: ");
            sb.append(this.$cshotDecycleCostTime);
            sb.append(", all cost time: ");
            long j = this.$startTimeMs;
            kg8 kg8 = kg8.f6299a;
            return wr3.a(j, sb);
        }
    }

    /* compiled from: DelayRecycleScanner.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[notifyScan] error: ";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ic5(hc5 hc5, Continuation<? super ic5> continuation) {
        super(2, continuation);
        this.this$0 = hc5;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ic5 ic5 = new ic5(this.this$0, continuation);
        ic5.L$0 = obj;
        return ic5;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Object obj3 = LongBgTaskQuotaManager.f13303a;
            Context context = zt4.f13129a;
            Context context2 = null;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            LongBgTaskQuotaManager.a(context, "DelayRecycleScanner.notifyScan");
            long currentTimeMillis = System.currentTimeMillis();
            hc5 hc5 = this.this$0;
            try {
                Result.Companion companion = Result.Companion;
                qi8.d("DelayRecycleScannernotifyScanDelayRecycle");
                hc5.b(hc5);
                long currentTimeMillis2 = System.currentTimeMillis();
                hc5.a(hc5);
                qi8.g();
                kg8.i("DelayRecycleScanner", new a(System.currentTimeMillis() - currentTimeMillis2, currentTimeMillis), 2);
                obj2 = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r8 = Result.m102exceptionOrNullimpl(obj2);
            if (r8 != null) {
                kg8.q("DelayRecycleScanner", r8, b.INSTANCE);
            }
            Object obj4 = LongBgTaskQuotaManager.f13303a;
            Context context3 = zt4.f13129a;
            if (context3 != null) {
                context2 = context3;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("context");
            }
            LongBgTaskQuotaManager.d(context2, "DelayRecycleScanner.notifyScan");
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ic5) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
