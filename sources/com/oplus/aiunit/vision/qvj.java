package com.oplus.aiunit.vision;

import android.content.Intent;
import android.net.Uri;
import androidx.lifecycle.LifecycleOwnerKt;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.util.ShareUtils;
import com.oplus.gallery.sharepage.sendbynearby.SendByNearbyShare;
import com.oplus.tbl.exoplayer2.extractor.ts.TsExtractor;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* compiled from: SendByNearbyShare.kt */
/* loaded from: classes10.dex */
public final class qvj extends Lambda implements Function3<Integer, Map<fue, ? extends Uri>, Boolean, Unit> {
    final /* synthetic */ BaseActivity $activity;
    final /* synthetic */ SendByNearbyShare this$0;

    /* compiled from: SendByNearbyShare.kt */
    @DebugMetadata(c = "com.oplus.gallery.sharepage.sendbynearby.SendByNearbyShare$initNearbySharing$3$1", f = "SendByNearbyShare.kt", i = {}, l = {TsExtractor.TS_STREAM_TYPE_E_AC3}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Map<fue, Uri> $convertedMap;
        int label;
        final /* synthetic */ SendByNearbyShare this$0;

        /* compiled from: SendByNearbyShare.kt */
        @DebugMetadata(c = "com.oplus.gallery.sharepage.sendbynearby.SendByNearbyShare$initNearbySharing$3$1$1", f = "SendByNearbyShare.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.oplus.aiunit.vision.qvj$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0419a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ SendByNearbyShare this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0419a(SendByNearbyShare sendByNearbyShare, Continuation<? super C0419a> continuation) {
                super(2, continuation);
                this.this$0 = sendByNearbyShare;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0419a(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    SendByNearbyShare.a(this.this$0);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C0419a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.util.Map<com.oplus.aiunit.vision.fue, ? extends android.net.Uri> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(SendByNearbyShare sendByNearbyShare, Map<fue, ? extends Uri> map, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = sendByNearbyShare;
            this.$convertedMap = map;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.this$0, this.$convertedMap, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Set<fue> set;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SendByNearbyShare sendByNearbyShare = this.this$0;
                Intent intent = sendByNearbyShare.e;
                lsj<fue> lsj = sendByNearbyShare.d;
                if (lsj != null) {
                    AtomicInteger atomicInteger = lsj.h;
                    set = lsj.h(false);
                } else {
                    set = null;
                }
                ShareUtils.o(intent, set, this.$convertedMap);
                MainCoroutineDispatcher i2 = tfj.i(Dispatchers.INSTANCE);
                C0419a aVar = new C0419a(this.this$0, null);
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
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qvj(BaseActivity baseActivity, SendByNearbyShare sendByNearbyShare) {
        super(3);
        this.$activity = baseActivity;
        this.this$0 = sendByNearbyShare;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(Integer num, Map<fue, ? extends Uri> map, Boolean bool) {
        invoke(num.intValue(), map, bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i, Map<fue, ? extends Uri> map, boolean z) {
        if (!this.$activity.isFinishing() && !this.$activity.isDestroyed()) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this.$activity), tfj.f(Dispatchers.INSTANCE), null, new a(this.this$0, map, null), 2, null);
        }
    }
}
