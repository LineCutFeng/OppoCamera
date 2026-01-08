package com.oplus.gallery.foundation.tracing;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kom;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.vnm;
import com.oplus.aiunit.vision.wmm;
import com.oplus.aiunit.vision.znm;
import com.oplus.gallery.foundation.tracing.serialization.JsonTrackAdapter;
import com.oplus.gallery.foundation.tracing.serialization.JsonTrackTemplateAdapter;
import com.oplus.gallery.foundation.tracing.track.Track;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: TrackLifecycleCallback.kt */
/* loaded from: classes9.dex */
public final class a implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a  reason: collision with root package name */
    public int f13986a;
    public final Gson d;
    public WeakReference<Activity> b = new WeakReference<>(null);
    public final WeakHashMap<Activity, WeakReference<FragmentManager.FragmentLifecycleCallbacks>> c = new WeakHashMap<>();
    public boolean e = true;

    /* compiled from: TrackLifecycleCallback.kt */
    /* renamed from: com.oplus.gallery.foundation.tracing.a$a  reason: collision with other inner class name */
    /* loaded from: classes9.dex */
    public static final class C0770a {
        public static final String a() {
            StringBuilder sb = new StringBuilder();
            String processName = Application.getProcessName();
            Intrinsics.checkNotNullExpressionValue(processName, "getProcessName(...)");
            sb.append(StringsKt__StringsJVMKt.replace$default(processName, ".", "_", false, 4, (Object) null));
            sb.append(".track");
            return sb.toString();
        }
    }

    /* compiled from: TrackLifecycleCallback.kt */
    @DebugMetadata(c = "com.oplus.gallery.foundation.tracing.TrackLifecycleCallback$onActivityResumed$1", f = "TrackLifecycleCallback.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes9.dex */
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                kom.f6412a.getClass();
                kom.d.f6397a.d();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: TrackLifecycleCallback.kt */
    @DebugMetadata(c = "com.oplus.gallery.foundation.tracing.TrackLifecycleCallback$onActivityStopped$1", f = "TrackLifecycleCallback.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes9.dex */
    public static final class c extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                kom.f6412a.getClass();
                kom.d.f6397a.c();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((c) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    static {
        new C0770a();
    }

    public a(Map<String, ? extends TypeToken<? extends znm<?>>> map) {
        Intrinsics.checkNotNullParameter(map, "classTypeMap");
        this.d = new GsonBuilder().registerTypeAdapter(Track.class, new JsonTrackAdapter()).registerTypeAdapter(znm.class, new JsonTrackTemplateAdapter(map)).create();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.f13986a++;
        if (activity instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) activity;
        } else {
            fragmentActivity = null;
        }
        if (fragmentActivity != null) {
            wmm wmm = new wmm();
            this.c.put(fragmentActivity, new WeakReference<>(wmm));
            fragmentActivity.getSupportFragmentManager().registerFragmentLifecycleCallbacks(wmm, true);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        FragmentManager.FragmentLifecycleCallbacks fragmentLifecycleCallbacks;
        Intrinsics.checkNotNullParameter(activity, "activity");
        int i = this.f13986a - 1;
        this.f13986a = i;
        if (i == 0) {
            kg8.b("TrackLifecycleCallback", 3, "storeTracks: is called");
            Job unused = BuildersKt__Builders_commonKt.launch$default(vnm.f11351a, null, null, new b(this, null), 3, null);
        }
        WeakReference<FragmentManager.FragmentLifecycleCallbacks> remove = this.c.remove(activity);
        if (!(remove == null || (fragmentLifecycleCallbacks = remove.get()) == null)) {
            ((FragmentActivity) activity).getSupportFragmentManager().unregisterFragmentLifecycleCallbacks(fragmentLifecycleCallbacks);
        }
        if (Intrinsics.areEqual(this.b.get(), activity)) {
            this.b = new WeakReference<>(null);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (this.b.get() == null || Intrinsics.areEqual(this.b.get(), activity)) {
            vnm vnm = vnm.f11351a;
            Job unused = BuildersKt__Builders_commonKt.launch$default(vnm, tfj.h(Dispatchers.INSTANCE), null, new b(null), 2, null);
            if (this.e) {
                this.e = false;
                kg8.b("TrackLifecycleCallback", 3, "restoreTracks: is called");
                Job unused2 = BuildersKt__Builders_commonKt.launch$default(vnm, null, null, new TrackLifecycleCallback$restoreTracks$1(this, null), 3, null);
            }
        }
        this.b = new WeakReference<>(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(bundle, "outState");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (Intrinsics.areEqual(this.b.get(), activity)) {
            vnm vnm = vnm.f11351a;
            Job unused = BuildersKt__Builders_commonKt.launch$default(vnm, tfj.h(Dispatchers.INSTANCE), null, new c(null), 2, null);
            kg8.b("TrackLifecycleCallback", 3, "storeTracks: is called");
            Job unused2 = BuildersKt__Builders_commonKt.launch$default(vnm, null, null, new b(this, null), 3, null);
        }
    }
}
