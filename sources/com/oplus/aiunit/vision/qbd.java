package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MenuVM.kt */
/* loaded from: classes10.dex */
public final class qbd {

    /* renamed from: a  reason: collision with root package name */
    public final List<List<sl6>> f8903a;

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.util.List<? extends java.util.List<? extends com.oplus.aiunit.vision.sl6>> */
    /* JADX WARN: Multi-variable type inference failed */
    public qbd(List<? extends List<? extends sl6>> list) {
        Intrinsics.checkNotNullParameter(list, "menuList");
        this.f8903a = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof qbd) && Intrinsics.areEqual(this.f8903a, ((qbd) obj).f8903a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f8903a.hashCode();
    }

    public final String toString() {
        return irl.a(new StringBuilder("MultiMenuListViewData(menuList="), this.f8903a, ')');
    }
}
