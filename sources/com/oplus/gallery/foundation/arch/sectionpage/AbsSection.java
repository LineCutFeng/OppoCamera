package com.oplus.gallery.foundation.arch.sectionpage;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.view.View;
import androidx.annotation.WorkerThread;
import androidx.core.app.NotificationCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.oplus.aiunit.vision.cla;
import com.oplus.aiunit.vision.zka;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Section.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b&\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u00032\u00020\u00042\u00020\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/foundation/arch/sectionpage/AbsSection;", "PageArch", "PageViewModel", "Lcom/oplus/aiunit/vision/zka;", "Landroidx/lifecycle/LifecycleEventObserver;", "Landroidx/lifecycle/LifecycleOwner;", "libarch_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public abstract class AbsSection<PageArch, PageViewModel> implements zka, LifecycleEventObserver, LifecycleOwner {

    /* renamed from: a  reason: collision with root package name */
    public final cla<PageArch, PageViewModel> f13946a;
    public final Lifecycle b;

    public AbsSection(cla<PageArch, PageViewModel> cla) {
        Intrinsics.checkNotNullParameter(cla, "sectionPage");
        this.f13946a = cla;
        this.b = cla.d();
    }

    @Override // com.oplus.aiunit.vision.zka
    public final void A(Configuration configuration) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        G(configuration);
    }

    public final Context B() {
        return this.f13946a.P();
    }

    public final cla<PageArch, PageViewModel> C() {
        return this.f13946a;
    }

    public final PageViewModel D() {
        return this.f13946a.B0();
    }

    public void E(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "config");
    }

    public boolean F(boolean z) {
        return false;
    }

    public void G(Configuration configuration) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
    }

    public boolean K() {
        return false;
    }

    public boolean L(int i) {
        return false;
    }

    public void N(String str) {
        Intrinsics.checkNotNullParameter(str, "reason");
    }

    public void S(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    public void V(WindowInsetsCompat windowInsetsCompat) {
        Intrinsics.checkNotNullParameter(windowInsetsCompat, "windowInsets");
    }

    @Override // com.oplus.aiunit.vision.zka
    public final void b() {
        M();
    }

    @Override // com.oplus.aiunit.vision.zka
    public final void c() {
        R();
    }

    @Override // com.oplus.aiunit.vision.zka
    public final void d(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "config");
        E(bVar);
    }

    @Override // com.oplus.aiunit.vision.zka
    public final void e() {
        Q();
    }

    @Override // com.oplus.aiunit.vision.zka
    public final boolean f() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.zka
    public final boolean g() {
        return false;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.zka
    public final void h(boolean z) {
        U(z);
    }

    @Override // com.oplus.aiunit.vision.zka
    public final void i(WindowInsetsCompat windowInsetsCompat) {
        Intrinsics.checkNotNullParameter(windowInsetsCompat, "windowInsets");
        V(windowInsetsCompat);
    }

    @Override // com.oplus.aiunit.vision.zka
    public final void j(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        S(view);
    }

    @Override // com.oplus.aiunit.vision.zka
    public final void k() {
        J();
    }

    @Override // com.oplus.aiunit.vision.zka
    public final void l() {
        P();
    }

    @Override // com.oplus.aiunit.vision.zka
    public final boolean m(boolean z) {
        return F(z);
    }

    @Override // com.oplus.aiunit.vision.zka
    public final void n() {
        I();
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "source");
        Intrinsics.checkNotNullParameter(event, NotificationCompat.CATEGORY_EVENT);
    }

    @Override // com.oplus.aiunit.vision.zka
    public final void s() {
        T();
    }

    @Override // com.oplus.aiunit.vision.zka
    public final void t() {
        H();
    }

    @Override // com.oplus.aiunit.vision.zka
    public final boolean u() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.zka
    public final void w(String str) {
        Intrinsics.checkNotNullParameter(str, "reason");
        N(str);
    }

    @Override // com.oplus.aiunit.vision.zka
    public final boolean x(int i) {
        return L(i);
    }

    @Override // com.oplus.aiunit.vision.zka
    public final void y(int i, int i2, Intent intent) {
        O(i, i2, intent);
    }

    @Override // com.oplus.aiunit.vision.zka
    public final boolean z() {
        return K();
    }

    public void H() {
    }

    public void I() {
    }

    @WorkerThread
    public void J() {
    }

    public void M() {
    }

    public void P() {
    }

    public void Q() {
    }

    public void R() {
    }

    public void T() {
    }

    public void U(boolean z) {
    }

    public void O(int i, int i2, Intent intent) {
    }
}
