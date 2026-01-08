package com.oplus.aiunit.vision;

import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.business_lib.viewmodel.base.BaseDiffUpdateEventCallback;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AlbumSetAllViewModel.kt */
/* loaded from: classes8.dex */
public final class x2n {

    /* renamed from: a  reason: collision with root package name */
    public final int f11948a;
    public final List<AlbumViewData> b;
    public final po1<BaseDiffUpdateEventCallback> c;

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: java.util.List<? extends com.oplus.gallery.basebiz.uikit.AlbumViewData> */
    /* JADX WARN: Multi-variable type inference failed */
    public x2n(int i, List<? extends AlbumViewData> list, po1<BaseDiffUpdateEventCallback> po1) {
        Intrinsics.checkNotNullParameter(list, "activeViewDataList");
        this.f11948a = i;
        this.b = list;
        this.c = po1;
    }

    public final boolean equals(Object obj) {
        x2n x2n;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof x2n) && this.f11948a == (x2n = (x2n) obj).f11948a && Intrinsics.areEqual(this.b, x2n.b) && Intrinsics.areEqual(this.c, x2n.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int a2 = ra3.a(this.b, Integer.hashCode(this.f11948a) * 31, 31);
        po1<BaseDiffUpdateEventCallback> po1 = this.c;
        if (po1 == null) {
            i = 0;
        } else {
            i = po1.hashCode();
        }
        return a2 + i;
    }

    public final String toString() {
        return "UIDataInfo(totalSize=" + this.f11948a + ", activeViewDataList=" + this.b + ", differ=" + this.c + ')';
    }
}
