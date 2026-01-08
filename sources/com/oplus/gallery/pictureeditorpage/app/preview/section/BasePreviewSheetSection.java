package com.oplus.gallery.pictureeditorpage.app.preview.section;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.oplus.aiunit.vision.g4j;
import com.oplus.aiunit.vision.zd6;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: IPreviewSheetSection.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/pictureeditorpage/app/preview/section/BasePreviewSheetSection;", "Lcom/oplus/gallery/pictureeditorpage/app/preview/section/IPreviewSheetSection;", "pictureeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public class BasePreviewSheetSection implements IPreviewSheetSection {

    /* renamed from: a  reason: collision with root package name */
    public final LifecycleOwner f15312a;

    public BasePreviewSheetSection(BaseActivity baseActivity) {
        Intrinsics.checkNotNullParameter(baseActivity, "lifecycleOwner");
        this.f15312a = baseActivity;
    }

    public <T extends zd6> void a(Class<T> cls) {
        Intrinsics.checkNotNullParameter(cls, "nextState");
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return this.f15312a.getLifecycle();
    }

    public void b() {
    }

    public void c() {
    }

    public void d() {
    }

    public void f() {
    }

    public void g() {
    }

    public void h() {
    }

    public void j() {
    }

    public void e(g4j g4j) {
    }

    public void i(g4j g4j) {
    }
}
