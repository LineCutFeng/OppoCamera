package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class tye implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f10579a;
    public final /* synthetic */ Function0 b;

    public /* synthetic */ tye(int i, Function0 function0) {
        this.f10579a = i;
        this.b = function0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f10579a;
        Function0 function0 = this.b;
        switch (i) {
            case 0:
                Intrinsics.checkNotNullParameter(function0, "$callback");
                function0.invoke();
                return;
            default:
                Intrinsics.checkNotNullParameter(function0, "$block");
                function0.invoke();
                return;
        }
    }
}
