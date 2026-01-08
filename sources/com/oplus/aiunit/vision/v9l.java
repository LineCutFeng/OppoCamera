package com.oplus.aiunit.vision;

import androidx.room.Embedded;
import androidx.room.Relation;
import com.oplus.gallery.photoeditor.editingvvm.sticker.data.StickerItem;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: QueryTuple.kt */
/* loaded from: classes10.dex */
public final class v9l {
    @Embedded

    /* renamed from: a  reason: collision with root package name */
    public final o9l f11158a;
    @Relation(entityColumn = "category_id", parentColumn = "category_id")
    public final List<StickerItem> b;

    public v9l(o9l o9l, ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(o9l, "category");
        Intrinsics.checkNotNullParameter(arrayList, "stickerList");
        this.f11158a = o9l;
        this.b = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v9l)) {
            return false;
        }
        v9l v9l = (v9l) obj;
        if (Intrinsics.areEqual(this.f11158a, v9l.f11158a) && Intrinsics.areEqual(this.b, v9l.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f11158a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StickerCategoryWithItem(category=");
        sb.append(this.f11158a);
        sb.append(", stickerList=");
        return irl.a(sb, this.b, ')');
    }
}
