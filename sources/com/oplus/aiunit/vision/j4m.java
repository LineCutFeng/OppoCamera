package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.thumblinesection.PhotoCoordinateLayoutInfoManager;
import com.oplus.gallery.photo_page.ui.section.thumblinesection.ThumbLineAdapter;
import com.oplus.gallery.photo_page.ui.section.thumblinesection.ThumbLineLayoutManager;
import com.oplus.gallery.photo_page.widget.recyclerview.ThumbLineRecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ThumbLineUI.kt */
/* loaded from: classes9.dex */
public final class j4m {

    /* renamed from: a  reason: collision with root package name */
    public final ThumbLineRecyclerView f5749a;
    public final ThumbLineAdapter b;
    public final ThumbLineLayoutManager c;
    public final PhotoCoordinateLayoutInfoManager d;

    public j4m(ThumbLineRecyclerView thumbLineRecyclerView, ThumbLineAdapter thumbLineAdapter, ThumbLineLayoutManager thumbLineLayoutManager, PhotoCoordinateLayoutInfoManager photoCoordinateLayoutInfoManager) {
        Intrinsics.checkNotNullParameter(thumbLineRecyclerView, "view");
        Intrinsics.checkNotNullParameter(thumbLineAdapter, "adapter");
        Intrinsics.checkNotNullParameter(thumbLineLayoutManager, "layoutManager");
        Intrinsics.checkNotNullParameter(photoCoordinateLayoutInfoManager, "layoutInfoManager");
        this.f5749a = thumbLineRecyclerView;
        this.b = thumbLineAdapter;
        this.c = thumbLineLayoutManager;
        this.d = photoCoordinateLayoutInfoManager;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j4m)) {
            return false;
        }
        j4m j4m = (j4m) obj;
        if (Intrinsics.areEqual(this.f5749a, j4m.f5749a) && Intrinsics.areEqual(this.b, j4m.b) && Intrinsics.areEqual(this.c, j4m.c) && Intrinsics.areEqual(this.d, j4m.d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.b.hashCode();
        int hashCode2 = this.c.hashCode();
        return this.d.hashCode() + ((hashCode2 + ((hashCode + (this.f5749a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "ThumbLineUI(view=" + this.f5749a + ", adapter=" + this.b + ", layoutManager=" + this.c + ", layoutInfoManager=" + this.d + ')';
    }
}
