package com.oplus.aiunit.vision;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.Observer;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.explorepage.view.ExplorerCardLayout;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ExplorerCardLiveBinding.kt */
/* loaded from: classes8.dex */
public final class mf7 {

    /* renamed from: a  reason: collision with root package name */
    public final ExplorerCardLayout f7159a;
    public final Function1<ViewGroup, View> c;
    public final Function0<Integer> d;
    public final Class<? extends b8a<View, ac0>> b = of7.class;
    public final obd e = new obd();

    public mf7(ExplorerCardLayout explorerCardLayout, Function1 function1, Function0 function0) {
        Intrinsics.checkNotNullParameter(explorerCardLayout, "view");
        Intrinsics.checkNotNullParameter(of7.class, "bindingClass");
        Intrinsics.checkNotNullParameter(function1, "childInflate");
        Intrinsics.checkNotNullParameter(function0, "rightTitleCondition");
        this.f7159a = explorerCardLayout;
        this.c = function1;
        this.d = function0;
    }

    public final void a(BaseFragment baseFragment, nf7 nf7) {
        Intrinsics.checkNotNullParameter(baseFragment, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(nf7, "data");
        obd obd = this.e;
        obd.c();
        obd.a(nf7.f7575a, new Observer() { // from class: com.oplus.aiunit.vision.lf7
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                int i;
                Integer num = (Integer) obj;
                mf7 mf7 = mf7.this;
                Intrinsics.checkNotNullParameter(mf7, "this$0");
                kg8.b("ExplorerCardLiveBinding", 3, ((Object) mf7.f7159a.getTvLeftTitle().getText()) + ", count: " + num);
                Intrinsics.checkNotNull(num);
                int i2 = 0;
                if (num.intValue() > 0) {
                    i = 0;
                } else {
                    i = 8;
                }
                ExplorerCardLayout explorerCardLayout = mf7.f7159a;
                explorerCardLayout.setVisibility(i);
                TextView tvRightTitle = explorerCardLayout.getTvRightTitle();
                if (num.intValue() <= mf7.d.invoke().intValue()) {
                    i2 = 8;
                }
                tvRightTitle.setVisibility(i2);
            }
        });
        obd.a(nf7.b, new vo3(this, 1));
        obd.b(baseFragment);
    }
}
