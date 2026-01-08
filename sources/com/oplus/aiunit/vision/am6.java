package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.widget.RelativeLayout;
import java.util.List;
import java.util.function.Consumer;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class am6 implements Consumer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ fm6 f1986a;
    public final /* synthetic */ int b;
    public final /* synthetic */ RelativeLayout.LayoutParams c;

    public /* synthetic */ am6(int i, RelativeLayout.LayoutParams layoutParams, fm6 fm6) {
        this.f1986a = fm6;
        this.b = i;
        this.c = layoutParams;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        Animator animator = (Animator) obj;
        fm6 fm6 = this.f1986a;
        int C0 = fm6.C0();
        if (this.b != C0) {
            fm6.K0();
            boolean z = fm6.g0;
            RelativeLayout.LayoutParams layoutParams = this.c;
            if (z) {
                layoutParams.topMargin = C0;
            } else {
                layoutParams.setMarginStart(C0);
            }
            fm6.a0.requestLayout();
        }
        List<T> list = fm6.O.c;
        int size = list.size() - 1;
        if (!list.isEmpty() && !((sl6) list.get(size)).isEnable()) {
            list.remove(size);
            fm6.O.notifyItemRemoved(size);
        }
    }
}
