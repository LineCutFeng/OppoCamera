package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.ld5;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: TaskDispatcher.java */
/* loaded from: classes9.dex */
public final class gtl extends mz1<String> {
    public gtl(ArrayList arrayList) {
        super(arrayList, 999);
    }

    @Override // com.oplus.aiunit.vision.mz1
    public final List<String> b(List<? extends String> list) {
        String[] strArr = new String[list.size()];
        list.toArray(strArr);
        ld5.a aVar = new ld5.a();
        aVar.f6623a = 0;
        aVar.b = 0;
        aVar.e.put("no-notify", "1");
        aVar.f = m65.G(list.size(), "_data");
        aVar.g = strArr;
        int intValue = aVar.a().a().intValue();
        if (bi8.f2380a) {
            hx2.b("deleteDirtyDataWhenQuickPublic, batch deleteCount=", intValue, "TaskDispatcher");
        }
        return Collections.emptyList();
    }
}
