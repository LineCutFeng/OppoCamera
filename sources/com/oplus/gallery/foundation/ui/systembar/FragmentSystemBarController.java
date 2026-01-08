package com.oplus.gallery.foundation.ui.systembar;

import android.view.View;
import androidx.annotation.ColorInt;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.OnLifecycleEvent;
import com.oplus.aiunit.vision.n58;
import com.oplus.aiunit.vision.obe;
import com.oplus.aiunit.vision.una;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: FragmentSystemBarController.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\tB\u0007¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\u0005\u001a\u00020\u0004H\u0007J\b\u0010\u0006\u001a\u00020\u0004H\u0007¨\u0006\n"}, d2 = {"Lcom/oplus/gallery/foundation/ui/systembar/FragmentSystemBarController;", "Lcom/oplus/gallery/foundation/ui/systembar/b;", "Landroidx/lifecycle/LifecycleObserver;", "Lcom/oplus/aiunit/vision/una;", "", "onResume", "onDestroy", "<init>", "()V", com.baidu.mapauto.auth.net.a.b, "libui_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nFragmentSystemBarController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FragmentSystemBarController.kt\ncom/oplus/gallery/foundation/ui/systembar/FragmentSystemBarController\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,212:1\n1855#2,2:213\n*S KotlinDebug\n*F\n+ 1 FragmentSystemBarController.kt\ncom/oplus/gallery/foundation/ui/systembar/FragmentSystemBarController\n*L\n139#1:213,2\n*E\n"})
/* loaded from: classes9.dex */
public final class FragmentSystemBarController implements b, LifecycleObserver, una {
    public Fragment b;
    public a c;
    public MockNavigationBar f;
    public boolean g;

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SystemBarController f14017a = new SystemBarController(null);
    public final Lazy d = LazyKt.lazy(new b(this));
    public final ArrayList<obe> e = new ArrayList<>();

    /* compiled from: FragmentSystemBarController.kt */
    /* loaded from: classes9.dex */
    public interface a {
        n58 i();
    }

    /* compiled from: FragmentSystemBarController.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ FragmentSystemBarController this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(FragmentSystemBarController fragmentSystemBarController) {
            super(0);
            this.this$0 = fragmentSystemBarController;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            Fragment fragment = this.this$0.b;
            String simpleName = fragment != null ? fragment.getClass().getSimpleName() : null;
            return simpleName == null ? "" : simpleName;
        }
    }

    @Override // com.oplus.aiunit.vision.bna
    public final int B(boolean z) {
        return this.f14017a.B(z);
    }

    @Override // com.oplus.gallery.foundation.ui.systembar.b
    public final void I0(int i, int i2, int i3, int i4) {
        View view;
        Fragment fragment = this.b;
        if (fragment != null && (view = fragment.getView()) != null) {
            if (view.getLeft() != i || view.getTop() != i2 || view.getRight() != i3 || view.getBottom() != i4) {
                view.setPadding(i, i2, i3, i4);
                MockNavigationBar mockNavigationBar = this.f;
                if (mockNavigationBar != null) {
                    int i5 = MockNavigationBar.d;
                    mockNavigationBar.a(ViewCompat.getRootWindowInsets(mockNavigationBar));
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.una
    public final void N0() {
        this.f14017a.N0();
    }

    @Override // com.oplus.aiunit.vision.zda
    public final int O0(boolean z) {
        return this.f14017a.O0(z);
    }

    @Override // com.oplus.aiunit.vision.una
    public final boolean W() {
        return this.f14017a.W();
    }

    public final void b(WindowInsetsCompat windowInsetsCompat) {
        n58 i;
        a aVar = this.c;
        if (!(aVar == null || (i = aVar.i()) == null)) {
            Intrinsics.checkNotNullParameter(windowInsetsCompat, "windowInsets");
            i.b(windowInsetsCompat, i.f7440a.isResumed());
        }
        for (obe obe : this.e) {
            obe.Y0(windowInsetsCompat);
        }
    }

    public final String c() {
        return (String) this.d.getValue();
    }

    public final int d(boolean z) {
        return this.f14017a.b(z);
    }

    @Override // com.oplus.aiunit.vision.zda
    public final int i1(boolean z) {
        return this.f14017a.i1(z);
    }

    @Override // com.oplus.aiunit.vision.zda
    public final int k1(boolean z) {
        return this.f14017a.k1(z);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        View view;
        this.f14017a.f14020a = null;
        this.e.clear();
        Fragment fragment = this.b;
        if (fragment != null && (view = fragment.getView()) != null) {
            ViewCompat.setOnApplyWindowInsetsListener(view, null);
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        View view;
        WindowInsetsCompat rootWindowInsets;
        Fragment fragment = this.b;
        if (fragment != null && (view = fragment.getView()) != null && (rootWindowInsets = ViewCompat.getRootWindowInsets(view.getRootView())) != null) {
            b(rootWindowInsets);
        }
    }

    @Override // com.oplus.aiunit.vision.bna
    public final void q(boolean z) {
        this.f14017a.q(z);
    }

    @Override // com.oplus.aiunit.vision.bna
    public final void t() {
        this.f14017a.t();
    }

    @Override // com.oplus.aiunit.vision.zda
    public final void y(@ColorInt int i) {
        this.f14017a.y(i);
    }
}
