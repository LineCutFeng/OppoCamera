package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.List;

/* compiled from: LiftAndShiftEffect.kt */
/* loaded from: classes9.dex */
public final class vmb {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ rqb f11328a = new rqb();

    public final ArrayList a() {
        rqb rqb = this.f11328a;
        rqb.getClass();
        ArrayList arrayList = new ArrayList();
        for (Number number : rqb.f) {
            int intValue = number.intValue();
            List<prb> list = rqb.e;
            if (list != null) {
                arrayList.add(list.get(intValue));
            }
        }
        return arrayList;
    }
}
