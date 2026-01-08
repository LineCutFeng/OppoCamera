package com.oplus.aiunit.vision;

import android.view.View;
import com.oplus.gallery.albumsetpage.shortcutedit.utils.EditGroupType;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EditShortcutOpResult.kt */
/* loaded from: classes8.dex */
public final class m76 {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f7072a;
    public final AlbumViewData b;
    public final EditGroupType c;
    public final View d;

    public m76(boolean z, AlbumViewData albumViewData, EditGroupType editGroupType, View view) {
        this.f7072a = z;
        this.b = albumViewData;
        this.c = editGroupType;
        this.d = view;
    }

    public final boolean equals(Object obj) {
        m76 m76;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof m76) && this.f7072a == (m76 = (m76) obj).f7072a && Intrinsics.areEqual(this.b, m76.b) && this.c == m76.c && Intrinsics.areEqual(this.d, m76.d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2;
        int hashCode = Boolean.hashCode(this.f7072a) * 31;
        int i3 = 0;
        AlbumViewData albumViewData = this.b;
        if (albumViewData == null) {
            i = 0;
        } else {
            i = albumViewData.hashCode();
        }
        int i4 = (hashCode + i) * 31;
        EditGroupType editGroupType = this.c;
        if (editGroupType == null) {
            i2 = 0;
        } else {
            i2 = editGroupType.hashCode();
        }
        int i5 = (i4 + i2) * 31;
        View view = this.d;
        if (view != null) {
            i3 = view.hashCode();
        }
        return i5 + i3;
    }

    public final String toString() {
        return "EditShortcutOpResult(isSuccess=" + this.f7072a + ", viewData=" + this.b + ", type=" + this.c + ", itemView=" + this.d + ')';
    }
}
