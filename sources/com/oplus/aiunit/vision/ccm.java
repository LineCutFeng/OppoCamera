package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.pbd;
import java.util.Comparator;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class ccm implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        pbd.a aVar = (pbd.a) obj;
        pbd.a aVar2 = (pbd.a) obj2;
        if (aVar == aVar2) {
            return 0;
        }
        if (aVar2 == null) {
            return -1;
        }
        if (aVar == null) {
            return 1;
        }
        return Integer.compare(aVar2.f8419a, aVar.f8419a);
    }
}
