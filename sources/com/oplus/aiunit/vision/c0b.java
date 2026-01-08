package com.oplus.aiunit.vision;

import com.oplus.gallery.basebiz.R$plurals;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes11.dex */
public final /* synthetic */ class c0b implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2609a;
    public final /* synthetic */ e0b b;

    public /* synthetic */ c0b(int i, e0b e0b) {
        this.f2609a = i;
        this.b = e0b;
    }

    @Override // java.lang.Runnable
    public final void run() {
        e0b e0b = this.b;
        Intrinsics.checkNotNullParameter(e0b, "this$0");
        int i = this.f2609a;
        if (i > 0) {
            kim.d(e0b.f3495a.getResources().getQuantityString(R$plurals.common_trim_unsupported_some, i, Integer.valueOf(i)));
        }
    }
}
