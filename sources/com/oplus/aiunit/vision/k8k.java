package com.oplus.aiunit.vision;

import android.content.Intent;
import android.os.Bundle;
import androidx.core.app.ActivityOptionsCompat;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.oplus.aiunit.vision.a7l;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.menuoperation.track.TrackCallerEntry;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;

/* compiled from: ShareOperation.kt */
@SourceDebugExtension({"SMAP\nShareOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShareOperation.kt\ncom/oplus/gallery/business_lib/menuoperation/item/ShareOperation\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,178:1\n1#2:179\n*E\n"})
/* loaded from: classes8.dex */
public final class k8k extends gxc<Unit> {
    public Bundle j;
    public Intent k;
    public Function1<? super Integer, Unit> l;
    public WeakReference<BaseActivity> i = new WeakReference<>(null);
    public final j8k m = new j8k(this);

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public k8k(HashMap hashMap, Function2 function2) {
        super(true, hashMap, function2, null);
        Intrinsics.checkNotNullParameter(hashMap, "paramMap");
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final Map<String, String> c() {
        return null;
    }

    @Override // com.oplus.aiunit.vision.fy2
    public final void cancel() {
        kg8.b("ShareOperation", 3, "cancel, unRegister");
        fh2.b.c(this);
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final Pair<String, String> e() {
        return this.g;
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final String f() {
        return "share";
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final boolean h() {
        WeakReference<BaseActivity> weakReference;
        Unit unit;
        Bundle bundle;
        Intent intent;
        Lifecycle lifecycle;
        Map<String, Object> map = this.b;
        Object obj = map.get("activity");
        Function1<? super Integer, Unit> function1 = null;
        if (obj instanceof WeakReference) {
            weakReference = (WeakReference) obj;
        } else {
            weakReference = null;
        }
        if (weakReference != null) {
            this.i = weakReference;
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            gxc.m(this, "result_error_no_data", null, iu.a("ShareOperation", "onCheckAndPrepare, activity = null", null, "failed_param_no_context", "activity = null"), false, 10);
            return false;
        }
        Object obj2 = map.get("bundle");
        if (obj2 instanceof Bundle) {
            bundle = (Bundle) obj2;
        } else {
            bundle = null;
        }
        if (bundle == null) {
            gxc.m(this, "result_error_no_data", null, iu.a("ShareOperation", "onCheckAndPrepare, support = null", null, "failed_param_no_data", "support = null"), false, 10);
            return false;
        }
        this.j = bundle;
        Object obj3 = map.get(Constants.MessagerConstants.INTENT_KEY);
        if (obj3 instanceof Intent) {
            intent = (Intent) obj3;
        } else {
            intent = null;
        }
        if (intent == null) {
            gxc.m(this, "result_error_no_data", null, iu.a("ShareOperation", "onCheckAndPrepare, intent = null", null, "failed_param_no_data", "intent = null"), false, 10);
            return false;
        }
        this.k = intent;
        Object obj4 = map.get("share_selection_updated_callback");
        if (TypeIntrinsics.isFunctionOfArity(obj4, 1)) {
            function1 = (Function1) obj4;
        }
        this.l = function1;
        BaseActivity baseActivity = this.i.get();
        if (!(baseActivity == null || (lifecycle = baseActivity.getLifecycle()) == null)) {
            lifecycle.addObserver(this.m);
        }
        return true;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.gxc
    public final Unit j() {
        TrackCallerEntry trackCallerEntry;
        String str;
        Unit unit;
        Object obj = this.b.get("track_caller_entry");
        if (obj instanceof TrackCallerEntry) {
            trackCallerEntry = (TrackCallerEntry) obj;
        } else {
            trackCallerEntry = null;
        }
        BaseActivity baseActivity = this.i.get();
        if (baseActivity != null) {
            if (yt4.a(baseActivity)) {
                kg8.l("ShareOperation", 3, "onRun, activity is invalid, return", null);
            } else {
                Lazy lazy = l7k.f6653a;
                if (!l7k.e(this.j, null, 14)) {
                    Bundle bundle = this.j;
                    if (bundle != null) {
                        bundle.putParcelable(Constants.MessagerConstants.INTENT_KEY, this.k);
                        bundle.putParcelable("track_caller_entry", trackCallerEntry);
                        fh2.b.b(0, this);
                        new a7l.a((Object) baseActivity, bundle, new pkh("router://main/gallery_share_inner_activity"), (Integer) 19, ActivityOptionsCompat.makeSceneTransitionAnimation(baseActivity, new androidx.core.util.Pair[0]).toBundle(), false, false, (Function1) null, 480).a();
                    }
                    str = "ShareOperation";
                    gxc.m(this, null, null, null, false, 15);
                    unit = Unit.INSTANCE;
                }
            }
            return Unit.INSTANCE;
        }
        str = "ShareOperation";
        unit = null;
        if (unit == null) {
            gxc.m(this, "result_error_no_data", null, iu.a(str, "onRun, currentActivityRef.get() = null", null, "failed_param_no_context", "onRun, currentActivityRef.get() = null"), false, 10);
        }
        return Unit.INSTANCE;
    }

    public final void n(LifecycleOwner lifecycleOwner, String str) {
        kg8.b("ShareOperation", 3, "processActivityDestroy source " + lifecycleOwner + ", entrance " + str);
        fh2.b.c(this);
        this.l = null;
        this.i = new WeakReference<>(null);
        lifecycleOwner.getLifecycle().removeObserver(this.m);
    }

    @ogl(supportSticky = false, threadType = 1)
    public final void shareExit(y6k y6k) {
        boolean z;
        boolean z2;
        Function1<? super Integer, Unit> function1;
        Intrinsics.checkNotNullParameter(y6k, NotificationCompat.CATEGORY_EVENT);
        kg8.b("ShareOperation", 3, "receive shareExit, unRegister");
        fh2.b.c(this);
        BaseActivity baseActivity = this.i.get();
        if (baseActivity == null || !baseActivity.isFinishing()) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            if (baseActivity == null || !baseActivity.isDestroyed()) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (!z2) {
                int i = y6k.f12432a;
                if (i == 0) {
                    Function1<? super Integer, Unit> function12 = this.l;
                    if (function12 != null) {
                        function12.invoke(0);
                    }
                } else if (i == 1 && (function1 = this.l) != null) {
                    function1.invoke(1);
                }
                if (baseActivity != null) {
                    n(baseActivity, "shareExit");
                }
            }
        }
    }
}
