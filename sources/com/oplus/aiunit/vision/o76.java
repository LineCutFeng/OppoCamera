package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EditShortcutReloadAllInfo.kt */
/* loaded from: classes8.dex */
public final class o76<Data, ViewData> extends bu1<Data, ViewData> {
    public List<? extends ViewData> i = null;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public o76(bu1 bu1) {
        super(bu1.f2521a, bu1.b, bu1.c, bu1.d, bu1.e, bu1.f);
        Intrinsics.checkNotNullParameter(bu1, "baseReloadAllInfo");
    }

    @Override // com.oplus.aiunit.vision.bu1
    public final String toString() {
        Integer num;
        StringBuilder sb = new StringBuilder("EditShortcutReloadAllInfo(super=");
        sb.append(super.toString());
        sb.append(", resultViewDataList.size=");
        List<? extends ViewData> list = this.i;
        if (list != null) {
            num = Integer.valueOf(list.size());
        } else {
            num = null;
        }
        return wr3.b(sb, num, ')');
    }
}
