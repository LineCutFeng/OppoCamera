package com.oplus.aiunit.vision;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AlbumGroupInfo.kt */
/* loaded from: classes8.dex */
public final class uf0 extends tf0<Map<Integer, z5h>> {
    public int c;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public uf0(LinkedHashMap linkedHashMap, int i, int i2) {
        super(i, linkedHashMap);
        Intrinsics.checkNotNullParameter(linkedHashMap, "itemMap");
        this.c = i2;
    }

    @Override // com.oplus.aiunit.vision.tf0
    public final boolean equals(Object obj) {
        if (!(obj instanceof uf0)) {
            return false;
        }
        if (this == obj || this.f10319a == ((uf0) obj).f10319a) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.tf0
    public final int hashCode() {
        return (super.hashCode() * 31) + this.c;
    }
}
