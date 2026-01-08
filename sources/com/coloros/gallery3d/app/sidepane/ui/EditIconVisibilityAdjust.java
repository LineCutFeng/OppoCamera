package com.coloros.gallery3d.app.sidepane.ui;

import android.app.Activity;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.coloros.gallery3d.app.sidepane.ui.SidePaneFragment;
import com.coui.appcompat.sidepane.COUISidePaneUtils;
import com.oplus.aiunit.vision.fma;
import com.oplus.aiunit.vision.hma;
import com.oplus.aiunit.vision.kg8;
import com.oplus.gallery.basebiz.sidepane.ISidePaneWithViewStateAdjust;
import com.oplus.gallery.basebiz.sidepane.SidePaneState;
import com.oplus.gallery.basebiz.sidepane.a;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EditIconVisibilityAdjust.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Lcom/coloros/gallery3d/app/sidepane/ui/EditIconVisibilityAdjust;", "Lcom/oplus/gallery/basebiz/sidepane/ISidePaneWithViewStateAdjust;", "Lcom/oplus/gallery/basebiz/sidepane/a;", "OppoGallery2_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes5.dex */
public final class EditIconVisibilityAdjust implements ISidePaneWithViewStateAdjust, a {

    /* renamed from: a  reason: collision with root package name */
    public final Activity f1289a;
    public final LifecycleOwner b;
    public final fma c;
    public final Function0<Boolean> d;
    public View e;

    public EditIconVisibilityAdjust(FragmentActivity fragmentActivity, BaseFragment baseFragment, fma fma, SidePaneFragment.a aVar) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "activity");
        Intrinsics.checkNotNullParameter(baseFragment, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(fma, "sidePaneAccessor");
        Intrinsics.checkNotNullParameter(aVar, "isSelectionMode");
        this.f1289a = fragmentActivity;
        this.b = baseFragment;
        this.c = fma;
        this.d = aVar;
        baseFragment.getLifecycle().addObserver(this);
        fma.b(this);
        fma.i(this);
    }

    @Override // com.oplus.aiunit.vision.kma
    public final void A0(SidePaneState sidePaneState) {
        Intrinsics.checkNotNullParameter(sidePaneState, "newState");
    }

    @Override // com.oplus.aiunit.vision.kma
    public final void H(SidePaneState sidePaneState) {
        float f;
        Intrinsics.checkNotNullParameter(sidePaneState, "newState");
        if (sidePaneState.isOpen()) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        COUISidePaneUtils.makeFirstEditIconAnim(f, this.e, this.f1289a);
    }

    public final void b() {
        int i;
        View view = this.e;
        if (view == null) {
            kg8.K("EditIconVisibilityAdjust", "refresh: No bind View,refresh fail!!!", null);
            return;
        }
        fma fma = this.c;
        if (!hma.k(fma) || !hma.i(fma) || this.d.invoke().booleanValue()) {
            i = 8;
        } else {
            i = 0;
        }
        view.setVisibility(i);
    }

    @Override // com.oplus.aiunit.vision.lma
    public final void e0(SidePaneState sidePaneState, SidePaneState sidePaneState2) {
        Intrinsics.checkNotNullParameter(sidePaneState, "newState");
        Intrinsics.checkNotNullParameter(sidePaneState2, "oldState");
        b();
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onDestroy(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
        this.b.getLifecycle().removeObserver(this);
        fma fma = this.c;
        fma.j(this);
        fma.g(this);
        this.e = null;
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onResume(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
        b();
    }

    @Override // com.oplus.gallery.basebiz.sidepane.ISidePaneWithViewStateAdjust
    public final void v(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.e = view;
        b();
    }

    @Override // com.oplus.aiunit.vision.kma
    public final void y1(SidePaneState sidePaneState, float f) {
        Intrinsics.checkNotNullParameter(sidePaneState, "newState");
        COUISidePaneUtils.makeFirstEditIconAnim(f, this.e, this.f1289a);
    }

    @Override // com.oplus.aiunit.vision.lma
    public final void g0(int i) {
    }
}
