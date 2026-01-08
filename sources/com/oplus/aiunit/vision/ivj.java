package com.oplus.aiunit.vision;

import android.content.Intent;
import android.net.Uri;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.util.ShareUtils;
import com.oplus.gallery.sharepage.sendbyapp.SendByAppsFragment;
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

/* compiled from: SendByAppsFragment.kt */
/* loaded from: classes10.dex */
public final class ivj extends Lambda implements Function3<Integer, Map<fue, ? extends Uri>, Boolean, Unit> {
    final /* synthetic */ FragmentActivity $localActivity;
    final /* synthetic */ SendByAppsFragment this$0;

    /* compiled from: SendByAppsFragment.kt */
    @DebugMetadata(c = "com.oplus.gallery.sharepage.sendbyapp.SendByAppsFragment$initShareConvertHelper$1$1", f = "SendByAppsFragment.kt", i = {}, l = {145}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Map<fue, Uri> $convertedMap;
        int label;
        final /* synthetic */ SendByAppsFragment this$0;

        /* compiled from: SendByAppsFragment.kt */
        @DebugMetadata(c = "com.oplus.gallery.sharepage.sendbyapp.SendByAppsFragment$initShareConvertHelper$1$1$1", f = "SendByAppsFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.oplus.aiunit.vision.ivj$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0258a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ SendByAppsFragment this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0258a(SendByAppsFragment sendByAppsFragment, Continuation<? super C0258a> continuation) {
                super(2, continuation);
                this.this$0 = sendByAppsFragment;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0258a(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.this$0.J2();
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C0258a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.util.Map<com.oplus.aiunit.vision.fue, ? extends android.net.Uri> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(SendByAppsFragment sendByAppsFragment, Map<fue, ? extends Uri> map, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = sendByAppsFragment;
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
                SendByAppsFragment sendByAppsFragment = this.this$0;
                Intent intent = sendByAppsFragment.G;
                lsj<fue> lsj = sendByAppsFragment.F;
                if (lsj != null) {
                    AtomicInteger atomicInteger = lsj.h;
                    set = lsj.h(false);
                } else {
                    set = null;
                }
                ShareUtils.o(intent, set, this.$convertedMap);
                MainCoroutineDispatcher i2 = tfj.i(Dispatchers.INSTANCE);
                C0258a aVar = new C0258a(this.this$0, null);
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
    public ivj(FragmentActivity fragmentActivity, SendByAppsFragment sendByAppsFragment) {
        super(3);
        this.$localActivity = fragmentActivity;
        this.this$0 = sendByAppsFragment;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(Integer num, Map<fue, ? extends Uri> map, Boolean bool) {
        invoke(num.intValue(), map, bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i, Map<fue, ? extends Uri> map, boolean z) {
        if (!((BaseActivity) this.$localActivity).isFinishing() && !((BaseActivity) this.$localActivity).isDestroyed()) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this.this$0), tfj.f(Dispatchers.INSTANCE), null, new a(this.this$0, map, null), 2, null);
        }
    }
}
