package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.bcm;
import com.oplus.aiunit.vision.pbd;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function2;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class ecm implements Function2 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ bcm.b f3637a;
    public final /* synthetic */ qwb b;
    public final /* synthetic */ List c;

    public /* synthetic */ ecm(bcm.b bVar, qwb qwb, List list) {
        this.f3637a = bVar;
        this.b = qwb;
        this.c = list;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        boolean z;
        bcm.b bVar = this.f3637a;
        qwb qwb = this.b;
        List list = this.c;
        bVar.getClass();
        double doubleValue = ((Double) obj2).doubleValue();
        double[] dArr = {((Double) obj).doubleValue(), doubleValue};
        qwb.Y = dArr[0];
        qwb.Z = doubleValue;
        synchronized (bVar.b) {
            if (bVar.d != null) {
                z = false;
                for (int i = 0; i < bVar.d.size(); i++) {
                    if (bVar.d.get(i).c == qwb.q()) {
                        z = qwb.equals(list.get(0));
                    }
                }
            } else {
                z = false;
            }
            if (ai8.e(dArr) && (bVar.d.isEmpty() || z)) {
                ArrayList arrayList = new ArrayList();
                pbd.b bVar2 = new pbd.b(((double) ((int) (dArr[1] * 1000000.0d))) / 1000000.0d, ((double) ((int) (dArr[0] * 1000000.0d))) / 1000000.0d);
                bVar2.d = qwb.q();
                arrayList.add(bVar2);
                bVar.g(arrayList);
                if (bVar.d.isEmpty()) {
                    bVar.c();
                    bVar.b(5);
                    iyb.b().c(bVar);
                }
            }
        }
        return null;
    }
}
