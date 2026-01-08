package com.oplus.gallery.foundation.ui.systembar;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.ColorInt;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.OnLifecycleEvent;
import com.oplus.aiunit.vision.hma;
import com.oplus.aiunit.vision.obe;
import com.oplus.aiunit.vision.una;
import com.oplus.gallery.foundation.ui.UILog;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Typography;

/* compiled from: ActivitySystemBarController.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\tB\u0007¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\u0005\u001a\u00020\u0004H\u0007J\b\u0010\u0006\u001a\u00020\u0004H\u0007¨\u0006\n"}, d2 = {"Lcom/oplus/gallery/foundation/ui/systembar/ActivitySystemBarController;", "Lcom/oplus/gallery/foundation/ui/systembar/a;", "Landroidx/lifecycle/LifecycleObserver;", "Lcom/oplus/aiunit/vision/una;", "", "onResume", "onDestroy", "<init>", "()V", com.baidu.mapauto.auth.net.a.b, "libui_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nActivitySystemBarController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ActivitySystemBarController.kt\ncom/oplus/gallery/foundation/ui/systembar/ActivitySystemBarController\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,153:1\n1855#2,2:154\n*S KotlinDebug\n*F\n+ 1 ActivitySystemBarController.kt\ncom/oplus/gallery/foundation/ui/systembar/ActivitySystemBarController\n*L\n121#1:154,2\n*E\n"})
/* loaded from: classes9.dex */
public final class ActivitySystemBarController implements a, LifecycleObserver, una {
    public AppCompatActivity b;
    public a c;
    public boolean f;

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SystemBarController f14016a = new SystemBarController(null);
    public final Lazy d = LazyKt.lazy(new b(this));
    public final ArrayList<obe> e = new ArrayList<>();

    /* compiled from: ActivitySystemBarController.kt */
    /* loaded from: classes9.dex */
    public interface a {
        hma i();
    }

    /* compiled from: ActivitySystemBarController.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ ActivitySystemBarController this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(ActivitySystemBarController activitySystemBarController) {
            super(0);
            this.this$0 = activitySystemBarController;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            AppCompatActivity appCompatActivity = this.this$0.b;
            if (appCompatActivity == null) {
                Intrinsics.throwUninitializedPropertyAccessException("innerActivity");
                appCompatActivity = null;
            }
            return appCompatActivity.getClass().getSimpleName();
        }
    }

    @Override // com.oplus.aiunit.vision.bna
    public final int B(boolean z) {
        return this.f14016a.B(z);
    }

    @Override // com.oplus.aiunit.vision.una
    public final void N0() {
        this.f14016a.N0();
    }

    @Override // com.oplus.aiunit.vision.zda
    public final int O0(boolean z) {
        return this.f14016a.O0(z);
    }

    @Override // com.oplus.aiunit.vision.una
    public final boolean W() {
        return this.f14016a.W();
    }

    public final void b(WindowInsetsCompat windowInsetsCompat) {
        UILog.b("ActivitySystemBarController", "dispatchWindowInsetsUpdate. <" + c() + Typography.greater);
        a aVar = this.c;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("innerSystemBarStyleGetter");
            aVar = null;
        }
        aVar.i().o(windowInsetsCompat);
        for (obe obe : this.e) {
            obe.Y0(windowInsetsCompat);
        }
    }

    public final String c() {
        Object value = this.d.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (String) value;
    }

    public final ViewGroup d() {
        AppCompatActivity appCompatActivity = this.b;
        if (appCompatActivity == null) {
            Intrinsics.throwUninitializedPropertyAccessException("innerActivity");
            appCompatActivity = null;
        }
        View findViewById = appCompatActivity.findViewById(16908290);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
        return (ViewGroup) findViewById;
    }

    public final int e(boolean z) {
        return this.f14016a.b(z);
    }

    @Override // com.oplus.aiunit.vision.zda
    public final int i1(boolean z) {
        return this.f14016a.i1(z);
    }

    @Override // com.oplus.aiunit.vision.zda
    public final int k1(boolean z) {
        return this.f14016a.k1(z);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        AppCompatActivity appCompatActivity = null;
        this.f14016a.f14020a = null;
        this.e.clear();
        AppCompatActivity appCompatActivity2 = this.b;
        if (appCompatActivity2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("innerActivity");
        } else {
            appCompatActivity = appCompatActivity2;
        }
        appCompatActivity.getLifecycle().removeObserver(this);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        WindowInsetsCompat rootWindowInsets = ViewCompat.getRootWindowInsets(d());
        if (rootWindowInsets != null) {
            b(rootWindowInsets);
        }
    }

    @Override // com.oplus.aiunit.vision.bna
    public final void q(boolean z) {
        this.f14016a.q(z);
    }

    @Override // com.oplus.aiunit.vision.bna
    public final void t() {
        this.f14016a.t();
    }

    @Override // com.oplus.aiunit.vision.zda
    public final void y(@ColorInt int i) {
        this.f14016a.y(i);
    }
}
