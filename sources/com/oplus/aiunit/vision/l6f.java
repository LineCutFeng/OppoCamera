package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.widget.PhotoAnimatedReplacementView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class l6f implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f6645a;
    public final /* synthetic */ Function0 b;

    public /* synthetic */ l6f(int i, Function0 function0) {
        this.f6645a = i;
        this.b = function0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f6645a;
        Function0 function0 = this.b;
        switch (i) {
            case 0:
                PhotoAnimatedReplacementView.a aVar = PhotoAnimatedReplacementView.i;
                Intrinsics.checkNotNullParameter(function0, "$action");
                function0.invoke();
                return;
            default:
                Intrinsics.checkNotNullParameter(function0, "$action");
                function0.invoke();
                return;
        }
    }
}
