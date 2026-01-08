package com.oplus.aiunit.vision;

import android.os.Bundle;
import com.oplus.gallery.albumsetpage.shortcutedit.utils.EditGroupType;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EditShortcutComplexSetModelParam.kt */
/* loaded from: classes8.dex */
public final class v56 {

    /* renamed from: a  reason: collision with root package name */
    public final Bundle f11103a;
    public final String b;
    public final String c;
    public final boolean d;
    public final List<EditGroupType> e;
    public final Function1<EditGroupType, wmc> f;
    public final Function1<EditGroupType, Boolean> g;

    public v56() {
        throw null;
    }

    public v56(Bundle bundle, boolean z, List list, j56 j56, k56 k56) {
        Intrinsics.checkNotNullParameter("EditShortcutAlbumSetViewModel", "modelName");
        Intrinsics.checkNotNullParameter("", "modelType");
        Intrinsics.checkNotNullParameter(list, "dataSortList");
        Intrinsics.checkNotNullParameter(j56, "titleGetter");
        Intrinsics.checkNotNullParameter(k56, "isTypeFolded");
        this.f11103a = bundle;
        this.b = "EditShortcutAlbumSetViewModel";
        this.c = "";
        this.d = z;
        this.e = list;
        this.f = j56;
        this.g = k56;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v56)) {
            return false;
        }
        v56 v56 = (v56) obj;
        if (Intrinsics.areEqual(this.f11103a, v56.f11103a) && Intrinsics.areEqual(this.b, v56.b) && Intrinsics.areEqual(this.c, v56.c) && this.d == v56.d && Intrinsics.areEqual(this.e, v56.e) && Intrinsics.areEqual(this.f, v56.f) && Intrinsics.areEqual(this.g, v56.g)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        Bundle bundle = this.f11103a;
        if (bundle == null) {
            i = 0;
        } else {
            i = bundle.hashCode();
        }
        int a2 = ra3.a(this.e, rd5.a(this.d, nl.b(this.c, nl.b(this.b, i * 31, 31), 31), 31), 31);
        return this.g.hashCode() + ((this.f.hashCode() + a2) * 31);
    }

    public final String toString() {
        return "EditShortcutComplexSetModelParam(bundle=" + this.f11103a + ", modelName=" + this.b + ", modelType=" + this.c + ", isPositiveOrder=" + this.d + ", dataSortList=" + this.e + ", titleGetter=" + this.f + ", isTypeFolded=" + this.g + ')';
    }
}
