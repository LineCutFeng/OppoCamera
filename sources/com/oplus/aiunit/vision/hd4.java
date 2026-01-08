package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.RectF;
import androidx.lifecycle.LifecycleCoroutineScope;
import com.oplus.gallery.collagepage.viewmodel.CollageViewModel;
import com.oplus.vfxsdk.common.Animator;
import com.oplus.vfxsdk.naive.coe.engine.BaseRenderer;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: CollagePopoutDisturbanceAnimation.kt */
/* loaded from: classes8.dex */
public final class hd4 {

    /* renamed from: a  reason: collision with root package name */
    public final CoroutineScope f5024a;
    public final si2 b;
    public final Function0<Unit> c;
    public final Function0<Unit> d;
    public final AtomicReference<Boolean> e;
    public final AtomicReference<Boolean> f;
    public final AtomicReference<a> g = new AtomicReference<>(a.UNLOADED);
    public final Object h = new Object();
    public CollageViewModel.d i = new CollageViewModel.d(new RectF(), 0.0f);

    /* compiled from: CollagePopoutDisturbanceAnimation.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    /* loaded from: classes8.dex */
    public static final class a extends Enum<a> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a UNLOADED = new a("UNLOADED", 0);
        public static final a LOADING = new a("LOADING", 1);
        public static final a LOADED = new a("LOADED", 2);

        private static final /* synthetic */ a[] $values() {
            return new a[]{UNLOADED, LOADING, LOADED};
        }

        static {
            a[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private a(String str, int i) {
        }

        public static EnumEntries<a> getEntries() {
            return $ENTRIES;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }
    }

    /* compiled from: CollagePopoutDisturbanceAnimation.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ hd4 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(hd4 hd4) {
            super(0);
            this.this$0 = hd4;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[startDisturbanceAnimation] engineState:" + this.this$0.g + ", currentAnimating:" + this.this$0.f + ", expectAnimating:" + this.this$0.e;
        }
    }

    /* compiled from: CollagePopoutDisturbanceAnimation.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<Unit> {
        final /* synthetic */ si2 $this_apply;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(si2 si2) {
            super(0);
            this.$this_apply = si2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            this.$this_apply.j("animator2", Animator.AnimMode.LOOP);
            this.$this_apply.i("animator2");
        }
    }

    /* compiled from: CollagePopoutDisturbanceAnimation.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ hd4 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(hd4 hd4) {
            super(0);
            this.this$0 = hd4;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[stopDisturbanceAnimationInternal]  engineState:" + this.this$0.g + ", currentAnimating:" + this.this$0.f + ", expectAnimating:" + this.this$0.e;
        }
    }

    /* compiled from: CollagePopoutDisturbanceAnimation.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<Unit> {
        final /* synthetic */ si2 $this_apply;
        final /* synthetic */ hd4 this$0;

        /* compiled from: CollagePopoutDisturbanceAnimation.kt */
        @DebugMetadata(c = "com.oplus.gallery.collagepage.ui.popout.animation.CollagePopoutDisturbanceAnimation$stopDisturbanceAnimationInternal$2$1$1", f = "CollagePopoutDisturbanceAnimation.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes8.dex */
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ hd4 this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(hd4 hd4, Continuation<? super a> continuation) {
                super(2, continuation);
                this.this$0 = hd4;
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
                    this.this$0.d.invoke();
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(si2 si2, hd4 hd4) {
            super(0);
            this.$this_apply = si2;
            this.this$0 = hd4;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            si2 si2 = this.$this_apply;
            si2.e().stopEngine();
            si2.i = false;
            Job unused = BuildersKt__Builders_commonKt.launch$default(this.this$0.f5024a, Dispatchers.getMain().getImmediate(), null, new a(this.this$0, null), 2, null);
        }
    }

    /* compiled from: CollagePopoutDisturbanceAnimation.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ String $cause;
        final /* synthetic */ Boolean $currentAnimating;
        final /* synthetic */ Boolean $expectAnimating;
        final /* synthetic */ hd4 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(Boolean bool, Boolean bool2, hd4 hd4, String str) {
            super(0);
            this.$expectAnimating = bool;
            this.$currentAnimating = bool2;
            this.this$0 = hd4;
            this.$cause = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updateAnimation] expectAnimating=" + this.$expectAnimating + ", currentAnimating=" + this.$currentAnimating + ", engineState=" + this.this$0.g + ",cause " + this.$cause;
        }
    }

    public hd4(Context context, LifecycleCoroutineScope lifecycleCoroutineScope, si2 si2, xc4 xc4, yc4 yc4) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lifecycleCoroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(si2, "disturbanceEngine");
        Intrinsics.checkNotNullParameter(xc4, "onAnimationStarted");
        Intrinsics.checkNotNullParameter(yc4, "onAnimationStoped");
        this.f5024a = lifecycleCoroutineScope;
        this.b = si2;
        this.c = xc4;
        this.d = yc4;
        Boolean bool = Boolean.FALSE;
        this.e = new AtomicReference<>(bool);
        this.f = new AtomicReference<>(bool);
    }

    public final void a() {
        kg8.c("CollagePopoutDisturbanceAnimation", 3, new b(this));
        if (this.f.compareAndSet(Boolean.FALSE, Boolean.TRUE)) {
            si2 si2 = this.b;
            si2.k();
            d(si2);
            si2.e().startEngine();
            si2.i = true;
            BaseRenderer baseRenderer = (BaseRenderer) CollectionsKt.getOrNull(si2.e, 0);
            if (baseRenderer != null) {
                baseRenderer.setParameter(0, "u_density", Float.valueOf(si2.c.getResources().getDisplayMetrics().density));
            }
            si2.e().setFPS(30);
            si2.j("animator1", Animator.AnimMode.ONCE);
            si2.i("animator1");
            this.c.invoke();
            c cVar = new c(si2);
            Intrinsics.checkNotNullParameter("animator1", "key");
            Intrinsics.checkNotNullParameter(cVar, "cb");
            Animator d2 = si2.d("animator1");
            if (d2 != null) {
                d2.setAnimEndListener(cVar);
            }
        }
    }

    public final void b() {
        kg8.c("CollagePopoutDisturbanceAnimation", 3, new d(this));
        if (this.f.compareAndSet(Boolean.TRUE, Boolean.FALSE)) {
            si2 si2 = this.b;
            if (!si2.i) {
                si2.e().startEngine();
                si2.i = true;
            }
            si2.k();
            si2.j("animator3", Animator.AnimMode.ONCE);
            si2.i("animator3");
            e eVar = new e(si2, this);
            Intrinsics.checkNotNullParameter("animator3", "key");
            Intrinsics.checkNotNullParameter(eVar, "cb");
            Animator d2 = si2.d("animator3");
            if (d2 != null) {
                d2.setAnimEndListener(eVar);
            }
        }
    }

    public final void c(String str) {
        synchronized (this.h) {
            Boolean bool = this.e.get();
            Boolean bool2 = this.f.get();
            if (!Intrinsics.areEqual(bool, bool2)) {
                kg8.c("CollagePopoutDisturbanceAnimation", 3, new f(bool, bool2, this, str));
                if (this.g.get() == a.LOADED) {
                    Intrinsics.checkNotNull(bool);
                    if (bool.booleanValue()) {
                        a();
                    } else {
                        b();
                    }
                }
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void d(si2 si2) {
        CollageViewModel.d dVar = this.i;
        RectF rectF = dVar.f13866a;
        float min = (Math.min(rectF.width(), rectF.height()) * dVar.b) / 2.0f;
        BaseRenderer baseRenderer = (BaseRenderer) CollectionsKt.getOrNull(si2.e, 0);
        if (baseRenderer != null) {
            baseRenderer.setParameter(0, "uFrameCenter", Float.valueOf(rectF.centerX()), Float.valueOf(rectF.centerY()));
            baseRenderer.setParameter(0, "uFrameSize", Float.valueOf(rectF.width()), Float.valueOf(rectF.height()));
            baseRenderer.setParameter(0, "uFrameCorner", Float.valueOf(min));
            baseRenderer.flush();
        }
    }

    public final String toString() {
        return "CollagePopoutDisturbanceAnimation@" + hashCode() + "(engineState=" + this.g.get() + ", currentAnimating=" + this.f.get() + ", expectAnimating=" + this.e.get() + ')';
    }
}
