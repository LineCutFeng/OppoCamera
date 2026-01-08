package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.thumblinesection.ThumbLineLayoutManager;
import kotlin.Function;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ThumbLineContract.kt */
/* loaded from: classes9.dex */
public final /* synthetic */ class e3m implements ThumbLineLayoutManager.d, FunctionAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ r1m f3530a;

    public e3m(r1m r1m) {
        this.f3530a = r1m;
    }

    @Override // com.oplus.gallery.photo_page.ui.section.thumblinesection.ThumbLineLayoutManager.d
    public final void a(int i) {
        r1m r1m = this.f3530a;
        if (r1m.c.c.d && !r1m.z() && !r1m.n) {
            kg8.i("ThumbLineContract", new g3m(i), 2);
            r1m.n = true;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ThumbLineLayoutManager.d) || !(obj instanceof FunctionAdapter)) {
            return false;
        }
        return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
    }

    @Override // kotlin.jvm.internal.FunctionAdapter
    public final Function<?> getFunctionDelegate() {
        return new FunctionReferenceImpl(1, this.f3530a, r1m.class, "onThumbLineNestScroll", "onThumbLineNestScroll(I)I", 0);
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }
}
