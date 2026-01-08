package com.oplus.aiunit.vision;

import com.oplus.gallery.olivesdk.view.OliveView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class hn9 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5144a;
    public final /* synthetic */ Function0 b;

    public /* synthetic */ hn9(int i, Function0 function0) {
        this.f5144a = i;
        this.b = function0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f5144a;
        Function0 function0 = this.b;
        switch (i) {
            case 0:
                Intrinsics.checkNotNullParameter(function0, "$tmp0");
                function0.invoke();
                return;
            default:
                int i2 = OliveView.j;
                Intrinsics.checkNotNullParameter(function0, "$tmp0");
                function0.invoke();
                return;
        }
    }
}
