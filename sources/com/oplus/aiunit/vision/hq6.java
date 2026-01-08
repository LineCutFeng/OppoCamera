package com.oplus.aiunit.vision;

import android.view.View;
import android.view.ViewParent;
import com.oplus.aiunit.vision.vrf;
import kotlin.jvm.functions.Function1;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class hq6 implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        View view;
        ViewParent viewParent = (ViewParent) obj;
        vrf.l.getClass();
        if (viewParent instanceof View) {
            view = (View) viewParent;
        } else {
            view = null;
        }
        return vrf.b.b(view);
    }
}
