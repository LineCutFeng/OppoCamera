package com.oplus.aiunit.vision;

import com.oplus.gallery.albumsetpage.shortcutedit.bean.EditOpType;
import com.oplus.gallery.albumsetpage.shortcutedit.bean.EditShortcutAlbumViewData;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EditShortcutUserOperationRecord.kt */
/* loaded from: classes8.dex */
public final class v76 {

    /* renamed from: a  reason: collision with root package name */
    public int f11123a;
    public final EditShortcutAlbumViewData b;
    public final EditOpType c;

    public v76(int i, EditShortcutAlbumViewData editShortcutAlbumViewData, EditOpType editOpType) {
        Intrinsics.checkNotNullParameter(editShortcutAlbumViewData, "data");
        Intrinsics.checkNotNullParameter(editOpType, "opType");
        this.f11123a = i;
        this.b = editShortcutAlbumViewData;
        this.c = editOpType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v76)) {
            return false;
        }
        v76 v76 = (v76) obj;
        if (this.f11123a == v76.f11123a && Intrinsics.areEqual(this.b, v76.b) && this.c == v76.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.b.hashCode();
        return this.c.hashCode() + ((hashCode + (Integer.hashCode(this.f11123a) * 31)) * 31);
    }

    public final String toString() {
        return "EditShortcutUserOperationRecord(dataIndex=" + this.f11123a + ", data=" + this.b + ", opType=" + this.c + ')';
    }
}
