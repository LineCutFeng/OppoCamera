package com.oplus.gallery.foundation.archv2.section;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import com.oplus.aiunit.vision.ala;
import com.oplus.aiunit.vision.bla;
import com.oplus.aiunit.vision.dla;
import com.oplus.aiunit.vision.oja;
import com.oplus.aiunit.vision.pv0;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Section.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u000e\u0010\u0004\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/foundation/archv2/section/Section;", "", "Landroidx/lifecycle/LifecycleOwner;", "Lcom/oplus/aiunit/vision/ala;", "sectionBus", "<init>", "(Lcom/oplus/aiunit/vision/ala;)V", "libarchv2_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public abstract class Section implements oja, bla, pv0, LifecycleOwner {

    /* renamed from: a  reason: collision with root package name */
    public dla<Class<? extends Section>, Section> f13955a;
    public Lifecycle b;

    public Section(ala<?, ?> ala) {
        Intrinsics.checkNotNullParameter(ala, "sectionBus");
    }

    @Override // com.oplus.aiunit.vision.wna
    public final boolean D(int i) {
        return false;
    }

    @Override // com.oplus.aiunit.vision.bla
    public final void R(LifecycleRegistry lifecycleRegistry) {
        Intrinsics.checkNotNullParameter(lifecycleRegistry, "lifecycle");
        this.b = lifecycleRegistry;
    }

    @Override // com.oplus.aiunit.vision.wna
    public final boolean T(int i, int i2) {
        return false;
    }

    @Override // com.oplus.aiunit.vision.wna
    public final boolean Z(int i) {
        return false;
    }

    @Override // com.oplus.aiunit.vision.wna
    public void a(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "config");
        Intrinsics.checkNotNullParameter(bVar, "config");
        Intrinsics.checkNotNullParameter(bVar, "config");
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        Lifecycle lifecycle = this.b;
        if (lifecycle != null) {
            return lifecycle;
        }
        Intrinsics.throwUninitializedPropertyAccessException("lifecycle2");
        return null;
    }

    @Override // com.oplus.aiunit.vision.wna
    public boolean o(boolean z) {
        return false;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.oplus.aiunit.vision.dla<java.lang.Class<? extends com.oplus.gallery.foundation.archv2.section.Section>, com.oplus.gallery.foundation.archv2.section.Section> */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.oplus.aiunit.vision.oja
    public final void recycle() {
        dla<Class<? extends Section>, Section> dla = this.f13955a;
        if (dla != 0) {
            dla.d(getClass(), this);
        }
    }

    @Override // com.oplus.aiunit.vision.wna
    public final boolean y(int i) {
        return false;
    }

    public void c0() {
    }

    public void d0() {
    }

    @Override // com.oplus.aiunit.vision.tca
    public void onCreate() {
    }

    @Override // com.oplus.aiunit.vision.tca
    public void onDestroy() {
    }

    @Override // com.oplus.aiunit.vision.tca
    public void onPause() {
    }

    @Override // com.oplus.aiunit.vision.tca
    public void onResume() {
    }

    @Override // com.oplus.aiunit.vision.tca
    public void onStart() {
    }

    @Override // com.oplus.aiunit.vision.tca
    public void onStop() {
    }

    @Override // com.oplus.aiunit.vision.wna
    public void onWindowFocusChanged(boolean z) {
    }
}
