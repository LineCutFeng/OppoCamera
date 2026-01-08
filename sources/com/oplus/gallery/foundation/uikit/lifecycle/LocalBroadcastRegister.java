package com.oplus.gallery.foundation.uikit.lifecycle;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleKt;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.PausingDispatcherKt;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kj1;
import com.oplus.backup.sdk.common.utils.Constants;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* compiled from: LocalBroadcastRegister.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Lcom/oplus/gallery/foundation/uikit/lifecycle/LocalBroadcastRegister;", "Landroidx/lifecycle/LifecycleEventObserver;", "Landroid/content/BroadcastReceiver;", "libuikit_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class LocalBroadcastRegister extends BroadcastReceiver implements LifecycleEventObserver {

    /* renamed from: a  reason: collision with root package name */
    public final Context f14053a;
    public final Lifecycle b;
    public final Lifecycle.State c;
    public final IntentFilter d;
    public final Map<String, Function1<Intent, Unit>> e;

    /* compiled from: LocalBroadcastRegister.kt */
    @DebugMetadata(c = "com.oplus.gallery.foundation.uikit.lifecycle.LocalBroadcastRegister$onReceive$1", f = "LocalBroadcastRegister.kt", i = {}, l = {52}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes9.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Intent $intent;
        int label;
        final /* synthetic */ LocalBroadcastRegister this$0;

        /* compiled from: LocalBroadcastRegister.kt */
        @DebugMetadata(c = "com.oplus.gallery.foundation.uikit.lifecycle.LocalBroadcastRegister$onReceive$1$1", f = "LocalBroadcastRegister.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.oplus.gallery.foundation.uikit.lifecycle.LocalBroadcastRegister$a$a  reason: collision with other inner class name */
        /* loaded from: classes9.dex */
        public static final class C0778a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Intent $intent;
            int label;
            final /* synthetic */ LocalBroadcastRegister this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0778a(LocalBroadcastRegister localBroadcastRegister, Intent intent, Continuation<? super C0778a> continuation) {
                super(2, continuation);
                this.this$0 = localBroadcastRegister;
                this.$intent = intent;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0778a(this.this$0, this.$intent, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    StringBuilder b = kj1.b(obj, "onReceive: ");
                    b.append(this.this$0.b.getCurrentState());
                    b.append(", ");
                    b.append(this.this$0.c);
                    b.append(", ");
                    b.append(this.$intent);
                    kg8.e("LocalBroadcastRegister", b.toString(), null);
                    Function1<Intent, Unit> function1 = this.this$0.e.get(this.$intent.getAction());
                    if (function1 != null) {
                        function1.invoke(this.$intent);
                    }
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C0778a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(LocalBroadcastRegister localBroadcastRegister, Intent intent, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = localBroadcastRegister;
            this.$intent = intent;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.this$0, this.$intent, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                LocalBroadcastRegister localBroadcastRegister = this.this$0;
                Lifecycle lifecycle = localBroadcastRegister.b;
                Lifecycle.State state = localBroadcastRegister.c;
                C0778a aVar = new C0778a(localBroadcastRegister, this.$intent, null);
                this.label = 1;
                if (PausingDispatcherKt.whenStateAtLeast(lifecycle, state, aVar, this) == coroutine_suspended) {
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

    public LocalBroadcastRegister() {
        throw null;
    }

    public LocalBroadcastRegister(Context context, Lifecycle lifecycle, Lifecycle.State state, IntentFilter intentFilter, LinkedHashMap linkedHashMap) {
        this.f14053a = context;
        this.b = lifecycle;
        this.c = state;
        this.d = intentFilter;
        this.e = linkedHashMap;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, Constants.MessagerConstants.INTENT_KEY);
        Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleKt.getCoroutineScope(this.b), null, null, new a(this, intent, null), 3, null);
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "source");
        Intrinsics.checkNotNullParameter(event, NotificationCompat.CATEGORY_EVENT);
        Lifecycle.Event event2 = Lifecycle.Event.ON_CREATE;
        Context context = this.f14053a;
        if (event == event2) {
            kg8.e("LocalBroadcastRegister", "onStateChanged: current event: " + event + ", register receiver", null);
            LocalBroadcastManager.getInstance(context).registerReceiver(this, this.d);
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            kg8.e("LocalBroadcastRegister", "onStateChanged: current event: " + event + ", unregister receiver", null);
            LocalBroadcastManager.getInstance(context).unregisterReceiver(this);
            this.b.removeObserver(this);
        }
    }
}
