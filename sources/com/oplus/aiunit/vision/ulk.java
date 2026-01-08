package com.oplus.aiunit.vision;

import android.view.View;
import com.coloros.gallery3d.app.sidepane.ui.SidePaneFragment;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class ulk implements View.OnLayoutChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f10859a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ulk(Object obj, int i) {
        this.f10859a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        int i9 = this.f10859a;
        Object obj = this.b;
        switch (i9) {
            case 0:
                SidePaneFragment sidePaneFragment = (SidePaneFragment) obj;
                int i10 = SidePaneFragment.X0;
                Intrinsics.checkNotNullParameter(sidePaneFragment, "this$0");
                sidePaneFragment.C4();
                return;
            default:
                Function1 function1 = (Function1) obj;
                Intrinsics.checkNotNullParameter(function1, "$onViewHeightChanged");
                int i11 = i8 - i6;
                if (view.getHeight() != i11 && i11 != 0) {
                    function1.invoke(Integer.valueOf(view.getHeight() - i11));
                    return;
                }
                return;
        }
    }
}
