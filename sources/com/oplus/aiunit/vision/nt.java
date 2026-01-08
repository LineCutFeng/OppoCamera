package com.oplus.aiunit.vision;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: ActivityLifecycle.kt */
/* loaded from: classes9.dex */
public final class nt implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a  reason: collision with root package name */
    public static final nt f7752a = new nt();
    public static final ArrayList b = new ArrayList();
    public static final CopyOnWriteArrayList c = new CopyOnWriteArrayList();
    public static int d;

    /* compiled from: ActivityLifecycle.kt */
    /* loaded from: classes9.dex */
    public interface a {
        void a(Activity activity);

        void b(Activity activity);

        void c(Activity activity);

        void d(Activity activity, Bundle bundle);

        void e(Activity activity);

        void f(Activity activity);

        void g();

        void h();
    }

    /* compiled from: ActivityLifecycle.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onActivityStarted, mActivityCount: " + nt.d;
        }
    }

    /* compiled from: ActivityLifecycle.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onActivityStopped, mActivityCount: " + nt.d;
        }
    }

    /* compiled from: ActivityLifecycle.kt */
    @DebugMetadata(c = "com.oplus.gallery.foundation.uikit.lifecycle.ActivityLifecycle$removeListener$1", f = "ActivityLifecycle.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nActivityLifecycle.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ActivityLifecycle.kt\ncom/oplus/gallery/foundation/uikit/lifecycle/ActivityLifecycle$removeListener$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,165:1\n1#2:166\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class d extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ a $listener;
        int label;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(a aVar, Continuation<? super d> continuation) {
            super(2, continuation);
            this.$listener = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.$listener, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                a aVar = this.$listener;
                if (aVar != null) {
                    nt.c.remove(aVar);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((d) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static void a(smb smb) {
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.i(Dispatchers.INSTANCE).getImmediate(), null, new pt(smb, null), 2, null);
    }

    public static List b() {
        return CollectionsKt.toList(b);
    }

    @JvmStatic
    public static final boolean c() {
        if (d > 0) {
            return true;
        }
        return false;
    }

    public static void d(a aVar) {
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.i(Dispatchers.INSTANCE).getImmediate(), null, new d(aVar, null), 2, null);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        kg8.e("ActivityLifecycle", "onActivityCreated", null);
        kg8.i("ActivityLifecycle", new ot(activity), 2);
        b.add(new WeakReference(activity));
        Iterator it = c.iterator();
        while (it.hasNext()) {
            ((a) it.next()).d(activity, bundle);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        kg8.e("ActivityLifecycle", "onActivityDestroyed", null);
        Iterator it = c.iterator();
        while (it.hasNext()) {
            ((a) it.next()).e(activity);
        }
        Iterator it2 = b.iterator();
        while (it2.hasNext()) {
            if (((WeakReference) it2.next()).get() == activity) {
                kg8.i("ActivityLifecycle", new rt(activity), 2);
                it2.remove();
                return;
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        kg8.e("ActivityLifecycle", "onActivityPaused", null);
        Iterator it = c.iterator();
        while (it.hasNext()) {
            ((a) it.next()).a(activity);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        kg8.e("ActivityLifecycle", "onActivityResumed", null);
        Iterator it = c.iterator();
        while (it.hasNext()) {
            ((a) it.next()).c(activity);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(bundle, "outState");
        kg8.e("ActivityLifecycle", "onActivitySaveInstanceState", null);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        boolean z = true;
        d++;
        kg8.i("ActivityLifecycle", b.INSTANCE, 2);
        if (d != 1) {
            z = false;
        }
        Iterator it = c.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            aVar.f(activity);
            if (z) {
                aVar.g();
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        boolean z;
        Intrinsics.checkNotNullParameter(activity, "activity");
        d--;
        kg8.i("ActivityLifecycle", c.INSTANCE, 2);
        if (d == 0) {
            z = true;
        } else {
            z = false;
        }
        Iterator it = c.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            aVar.b(activity);
            if (z) {
                aVar.h();
            }
        }
        if (z) {
            kg8.e("ActivityLifecycle", "onActivityStopped, onBackground", null);
        }
    }
}
