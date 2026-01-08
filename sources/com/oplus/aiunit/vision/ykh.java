package com.oplus.aiunit.vision;

import com.oplus.aiuint.open.bestface.plugin.GroupPhotoFeature;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: IGroupPhotoAbility.kt */
/* loaded from: classes9.dex */
public final class ykh {

    /* renamed from: a  reason: collision with root package name */
    public final List<GroupPhotoFeature> f12589a;
    public final Long b;

    public ykh(List<GroupPhotoFeature> list, Long l) {
        Intrinsics.checkNotNullParameter(list, "resultList");
        this.f12589a = list;
        this.b = l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ykh)) {
            return false;
        }
        ykh ykh = (ykh) obj;
        if (Intrinsics.areEqual(this.f12589a, ykh.f12589a) && Intrinsics.areEqual(this.b, ykh.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int hashCode = this.f12589a.hashCode() * 31;
        Long l = this.b;
        if (l == null) {
            i = 0;
        } else {
            i = l.hashCode();
        }
        return hashCode + i;
    }

    public final String toString() {
        return "PreHandleFaceInfo(resultList=" + this.f12589a + ", costTime=" + this.b + ')';
    }
}
