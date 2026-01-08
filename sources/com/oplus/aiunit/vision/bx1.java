package com.oplus.aiunit.vision;

import androidx.lifecycle.Observer;
import com.oplus.gallery.business_lib.timeline.view.TimelineView;
import com.oplus.gallery.business_lib.timeline.viewmodel.e;
import com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class bx1 implements Observer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ BaseTimeNodeFragment f2567a;

    public /* synthetic */ bx1(BaseTimeNodeFragment baseTimeNodeFragment) {
        this.f2567a = baseTimeNodeFragment;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        boolean z;
        boolean booleanValue = ((Boolean) obj).booleanValue();
        int i = BaseTimeNodeFragment.R0;
        BaseTimeNodeFragment baseTimeNodeFragment = this.f2567a;
        Intrinsics.checkNotNullParameter(baseTimeNodeFragment, "this$0");
        TimelineView P3 = baseTimeNodeFragment.P3();
        if (baseTimeNodeFragment.a4()) {
            z = baseTimeNodeFragment.f3();
        } else {
            z = false;
        }
        P3.setRevertLayoutDirection(z);
        e eVar = baseTimeNodeFragment.Q3().p;
        if (eVar != null) {
            eVar.a(new fvk(booleanValue));
        }
        if (baseTimeNodeFragment.a4() && baseTimeNodeFragment.M0 && baseTimeNodeFragment.H0 != booleanValue) {
            baseTimeNodeFragment.P3().n.c(xfm.INSTANCE);
            TimelineView P32 = baseTimeNodeFragment.P3();
            P32.getClass();
            P32.n.c(new yfm(P32));
        }
        baseTimeNodeFragment.H0 = booleanValue;
    }
}
