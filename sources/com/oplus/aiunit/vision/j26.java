package com.oplus.aiunit.vision;

import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class j26 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ x6k f5723a;
    public final /* synthetic */ int b;

    public /* synthetic */ j26(x6k x6k, int i) {
        this.f5723a = x6k;
        this.b = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        x6k x6k = this.f5723a;
        Intrinsics.checkNotNullParameter(x6k, "$this_apply");
        if (!e8k.g()) {
            int i = x6k.g;
            int i2 = this.b;
            if (i == 2) {
                Function1<Integer, Unit> function1 = x6k.c;
                if (function1 != null) {
                    function1.invoke(Integer.valueOf(i2));
                    return;
                }
                return;
            }
            Function1<Integer, Unit> function12 = x6k.d;
            if (function12 != null) {
                function12.invoke(Integer.valueOf(i2));
            }
        }
    }
}
