package com.oplus.gallery.collagepage.viewmodel.details.bounds;

import com.oplus.aiunit.vision.irl;
import com.oplus.gallery.collagepage.viewmodel.details.bounds.CollageDetailsMenuBoundsViewModel;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CollageDetailsMenuBoundsViewModel.kt */
/* loaded from: classes8.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    public final List<CollageDetailsMenuBoundsViewModel.b> f13879a;

    public b(List<CollageDetailsMenuBoundsViewModel.b> list) {
        Intrinsics.checkNotNullParameter(list, "boundsEditList");
        this.f13879a = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof b) && Intrinsics.areEqual(this.f13879a, ((b) obj).f13879a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f13879a.hashCode();
    }

    public final String toString() {
        return irl.a(new StringBuilder("BoundsEditData(boundsEditList="), this.f13879a, ')');
    }
}
