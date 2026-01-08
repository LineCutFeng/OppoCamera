package com.oplus.aiunit.vision;

import android.view.View;
import android.view.ViewStub;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ViewStubExpand.kt */
/* loaded from: classes8.dex */
public final class umn<T extends View> {

    /* renamed from: a  reason: collision with root package name */
    public final ViewStub f10887a;
    public T b;

    public umn(ViewStub viewStub) {
        Intrinsics.checkNotNullParameter(viewStub, "viewStub");
        this.f10887a = viewStub;
    }

    public final T a() {
        kg8.e("ViewStubExpand", "requireView: " + Thread.currentThread().getStackTrace()[3], null);
        if (this.b == null) {
            T t = (T) this.f10887a.inflate();
            Intrinsics.checkNotNull(t, "null cannot be cast to non-null type T of com.oplus.gallery.basebiz.widget.ViewStubExpand");
            this.b = t;
        }
        T t2 = this.b;
        Intrinsics.checkNotNull(t2);
        return t2;
    }
}
