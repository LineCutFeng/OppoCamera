package com.oplus.gallery.photo_page.viewmodel.dataloading;

import com.oplus.aiunit.vision.irl;
import com.oplus.aiunit.vision.u8b;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: DiffedPhotoViewDataSet.kt */
@SourceDebugExtension({"SMAP\nDiffedPhotoViewDataSet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DiffedPhotoViewDataSet.kt\ncom/oplus/gallery/photo_page/viewmodel/dataloading/PhotoDiffResult\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,190:1\n1855#2,2:191\n*S KotlinDebug\n*F\n+ 1 DiffedPhotoViewDataSet.kt\ncom/oplus/gallery/photo_page/viewmodel/dataloading/PhotoDiffResult\n*L\n154#1:191,2\n*E\n"})
/* loaded from: classes7.dex */
public final class d2 {

    /* renamed from: a  reason: collision with root package name */
    public final long f14581a;
    public final long b;
    public final List<i> c;

    /* JADX DEBUG: Multi-variable search result rejected for r6v0, resolved type: java.util.List<? extends com.oplus.gallery.photo_page.viewmodel.dataloading.i> */
    /* JADX WARN: Multi-variable type inference failed */
    public d2(long j, long j2, List<? extends i> list) {
        Intrinsics.checkNotNullParameter(list, "diffEvents");
        this.f14581a = j;
        this.b = j2;
        this.c = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d2)) {
            return false;
        }
        d2 d2Var = (d2) obj;
        if (this.f14581a == d2Var.f14581a && this.b == d2Var.b && Intrinsics.areEqual(this.c, d2Var.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() + u8b.a(this.b, Long.hashCode(this.f14581a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PhotoDiffResult(oldVersion=");
        sb.append(this.f14581a);
        sb.append(", newVersion=");
        sb.append(this.b);
        sb.append(", diffEvents=");
        return irl.a(sb, this.c, ')');
    }
}
