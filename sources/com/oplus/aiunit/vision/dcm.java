package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.pbd;
import com.oua.classifier.postprocess.c;
import java.util.Comparator;
import java.util.Map;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class dcm implements Comparator {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3198a;

    public /* synthetic */ dcm(int i) {
        this.f3198a = i;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f3198a) {
            case 0:
                pbd.b bVar = (pbd.b) obj;
                pbd.b bVar2 = (pbd.b) obj2;
                if (bVar == bVar2) {
                    return 0;
                }
                if (bVar2 == null) {
                    return -1;
                }
                if (bVar == null) {
                    return 1;
                }
                return Long.compare(bVar.d, bVar2.d);
            default:
                return c.a((Map.Entry) obj, (Map.Entry) obj2);
        }
    }
}
