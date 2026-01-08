package com.oplus.aiunit.vision;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ShortcutViewData.kt */
/* loaded from: classes8.dex */
public final class v5h extends pg0 {
    public final Map<Integer, z5h> b;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public v5h(int i, int i2, int i3, Map<Integer, z5h> map) {
        super(i, i2, i3);
        Intrinsics.checkNotNullParameter(map, "pickedItemMap");
        this.b = map;
    }

    @Override // com.oplus.aiunit.vision.pg0, com.oplus.aiunit.vision.uln
    public final boolean needUpdateUI(uln uln) {
        boolean z;
        if (!(uln instanceof v5h)) {
            return true;
        }
        if (this == uln) {
            return false;
        }
        v5h v5h = (v5h) uln;
        if (!Intrinsics.areEqual(getId(), v5h.getId()) || getPosition() != v5h.getPosition() || this.f8489a != v5h.f8489a) {
            return true;
        }
        Map<Integer, z5h> map = v5h.b;
        Map<Integer, z5h> map2 = this.b;
        Intrinsics.checkNotNullParameter(map2, "currentMap");
        Intrinsics.checkNotNullParameter(map, "otherMap");
        if (Intrinsics.areEqual(map2.get(1), map.get(1)) || Intrinsics.areEqual(map2.get(2), map.get(2)) || Intrinsics.areEqual(map2.get(3), map.get(3)) || Intrinsics.areEqual(map2.get(4), map.get(4)) || Intrinsics.areEqual(map2.get(5), map.get(5))) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            return true;
        }
        return false;
    }
}
