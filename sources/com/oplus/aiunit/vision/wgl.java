package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.business_lib.onetouchshare.OneTouchShareController;
import com.oplus.interconnect.share.sdk.Share;
import com.oplus.interconnect.share.sdk.ShareAgent;
import com.oplus.interconnect.share.sdk.ShareEventCallback;
import com.oplus.interconnect.share.sdk.data.RejectReason;
import com.oplus.interconnect.share.sdk.data.ShareEvent;
import com.oplus.interconnect.share.sdk.data.TaskResult;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.BiConsumer;
import java.util.function.Function;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SuperSharingAbilityImpl.kt */
/* loaded from: classes9.dex */
public final class wgl extends fl implements nna {
    public final Share c;
    public ShareAgent d;
    public u9a g;
    public final wgl b = this;
    public final AtomicReference<CompletableFuture<TaskResult>> e = new AtomicReference<>(null);
    public final Object f = new Object();
    public final ArrayList h = new ArrayList();
    public final c i = new c(this);

    /* compiled from: SuperSharingAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ wgl this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(wgl wgl) {
            super(0);
            this.this$0 = wgl;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[close]" + this.this$0.hashCode();
        }
    }

    /* compiled from: SuperSharingAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function2<TaskResult, Throwable, Unit> {
        public static final b INSTANCE = new b();

        public b() {
            super(2);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(TaskResult taskResult, Throwable th) {
            invoke(taskResult, th);
            return Unit.INSTANCE;
        }

        public final void invoke(TaskResult taskResult, Throwable th) {
            if (th == null) {
                kg8.b("SuperSharingAbility", 3, "[off] unregister share off: " + taskResult);
                return;
            }
            kg8.G(3, "SuperSharingAbility", "[off] unregister share error: " + th);
        }
    }

    /* compiled from: SuperSharingAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class c implements ShareEventCallback {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ wgl f11688a;

        public c(wgl wgl) {
            this.f11688a = wgl;
        }

        @Override // com.oplus.interconnect.share.sdk.ShareEventCallback
        public final void onAgentFound(ShareAgent shareAgent) {
            Intrinsics.checkNotNullParameter(shareAgent, "agent");
            kg8.b("SuperSharingAbility", 3, "[onAgentFound] agent: " + shareAgent);
            wgl wgl = this.f11688a;
            wgl.d = shareAgent;
            u9a u9a = wgl.g;
            boolean z = false;
            if (u9a != null && u9a.l()) {
                z = true;
            }
            if (z) {
                u9a u9a2 = wgl.g;
                if (u9a2 != null) {
                    u9a2.onAgentFound(shareAgent);
                    return;
                }
                return;
            }
            shareAgent.rejectShare(RejectReason.CONDITION_LIMIT);
            kg8.b("SuperSharingAbility", 3, "[onAgentFound] Transmit prepare fail");
        }
    }

    public wgl(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = Share.Companion.create(context);
    }

    @Override // com.oplus.aiunit.vision.nna
    public final void C(OneTouchShareController.d dVar) {
        if (dVar != null) {
            kg8.b("SuperSharingAbility", 3, "[registerShareEvent] shareType = " + dVar.f13597a + " , count = " + dVar.b + " ,scene = " + dVar.c + ", callback = " + dVar);
            int i = dVar.f13597a;
            if (i == 0 || i == 1) {
                synchronized (this.f) {
                    CompletableFuture<TaskResult> completableFuture = this.e.get();
                    if (completableFuture == null || completableFuture.isDone()) {
                        CompletableFuture<TaskResult> exceptionally = this.c.on(ShareEvent.TAP_SHARE, this.i).thenApplyAsync((Function<? super TaskResult, ? extends U>) new ze0(new xgl(this), 1)).exceptionally((Function<Throwable, ? extends U>) new af0(this, 1));
                        this.e.set(exceptionally);
                        Intrinsics.checkNotNull(exceptionally);
                    } else {
                        kg8.b("SuperSharingAbility", 3, "[on] registration is already in progress.");
                    }
                }
                if (!this.h.contains(dVar)) {
                    kg8.b("SuperSharingAbility", 3, "[registerShareEvent] Callback not in callback list, register NFC event");
                    this.h.add(dVar);
                    this.g = dVar;
                } else {
                    kg8.b("SuperSharingAbility", 3, "[registerShareEvent] Skip register NFC event");
                }
            } else {
                kg8.G(3, "SuperSharingAbility", "[registerShareEvent] Invalid share type");
            }
            kg8.b("SuperSharingAbility", 3, "[registerShareEvent] callback list size = " + this.h.size());
        }
    }

    @Override // com.oplus.aiunit.vision.fl, com.oplus.aiunit.vision.m3a
    public final void G0(z1a z1a, a2a a2a) {
        Intrinsics.checkNotNullParameter(z1a, "abilityBus");
        Intrinsics.checkNotNullParameter(a2a, "abilityConfig");
        super.G0(z1a, a2a);
        kg8.b("SuperSharingAbility", 3, "[onLoad]");
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        kg8.c("SuperSharingAbility", 3, new a(this));
        if (this.h.isEmpty()) {
            kg8.b("SuperSharingAbility", 3, "[close] close super sharing ability.");
            this.g = null;
            u6();
        }
    }

    @Override // com.oplus.aiunit.vision.nna
    public final void e(OneTouchShareController.d dVar) {
        kg8.b("SuperSharingAbility", 3, "[unRegisterShareEvent] callback: " + dVar);
        ArrayList arrayList = this.h;
        if (arrayList.contains(dVar)) {
            arrayList.remove(dVar);
            kg8.b("SuperSharingAbility", 3, "[unRegisterShareEvent] remove callback: " + dVar);
            u9a u9a = (u9a) CollectionsKt.lastOrNull((List<? extends Object>) arrayList);
            if (u9a != null) {
                kg8.b("SuperSharingAbility", 3, "[unRegisterShareEvent] get last callback to register NFC event");
                this.g = u9a;
            }
        }
        if (arrayList.isEmpty()) {
            this.g = null;
            u6();
        }
        kg8.b("SuperSharingAbility", 3, "[unRegisterShareEvent] callback list size= " + arrayList.size());
    }

    @Override // com.oplus.aiunit.vision.m3a
    public final AutoCloseable n0() {
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.fl, com.oplus.aiunit.vision.m3a
    public final void onTrimMemory(int i) {
        super.onTrimMemory(i);
        kg8.b("SuperSharingAbility", 3, "[onTrimMemory]");
    }

    @Override // com.oplus.aiunit.vision.fl, com.oplus.aiunit.vision.m3a
    public final void s(z1a z1a, a2a a2a) {
        Intrinsics.checkNotNullParameter(z1a, "abilityBus");
        Intrinsics.checkNotNullParameter(a2a, "abilityConfig");
        super.s(z1a, a2a);
        kg8.b("SuperSharingAbility", 3, "[onUnload]");
        if (this.h.isEmpty()) {
            this.g = null;
            u6();
        }
    }

    @Override // com.oplus.aiunit.vision.nna
    public final void u() {
        kg8.b("SuperSharingAbility", 3, "[unRegisterAllShareEvent] Clear callbacks && Unregister Share event");
        this.h.clear();
        this.g = null;
        u6();
    }

    @Override // com.oplus.aiunit.vision.nna
    public final CompletableFuture<TaskResult> u6() {
        CompletableFuture<TaskResult> whenComplete = this.c.off(ShareEvent.TAP_SHARE).whenComplete((BiConsumer<? super TaskResult, ? super Throwable>) new sbe(1, b.INSTANCE));
        Intrinsics.checkNotNullExpressionValue(whenComplete, "whenComplete(...)");
        return whenComplete;
    }
}
