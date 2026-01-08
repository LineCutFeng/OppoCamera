package com.oplus.aiunit.vision;

import com.oplus.gallery.albumsetpage.shortcutedit.utils.EditGroupType;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EditListOperation.kt */
/* loaded from: classes8.dex */
public final class o26 {

    /* renamed from: a  reason: collision with root package name */
    public final Function2<EditGroupType, Function1<? super CopyOnWriteArrayList<AlbumViewData>, Unit>, Unit> f7874a;
    public final Function2<EditGroupType, Function1<? super CopyOnWriteArrayList<AlbumViewData>, Boolean>, Boolean> b;
    public final Function2<EditGroupType, Function1<? super CopyOnWriteArrayList<AlbumViewData>, ? extends AlbumViewData>, AlbumViewData> c;

    public o26(a56 a56, b56 b56, c56 c56) {
        Intrinsics.checkNotNullParameter(a56, "withoutResult");
        Intrinsics.checkNotNullParameter(b56, "withBooleanResult");
        Intrinsics.checkNotNullParameter(c56, "withAlbumViewDataResult");
        this.f7874a = a56;
        this.b = b56;
        this.c = c56;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o26)) {
            return false;
        }
        o26 o26 = (o26) obj;
        if (Intrinsics.areEqual(this.f7874a, o26.f7874a) && Intrinsics.areEqual(this.b, o26.b) && Intrinsics.areEqual(this.c, o26.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.b.hashCode();
        return this.c.hashCode() + ((hashCode + (this.f7874a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "EditListOperation(withoutResult=" + this.f7874a + ", withBooleanResult=" + this.b + ", withAlbumViewDataResult=" + this.c + ')';
    }
}
