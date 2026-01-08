package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.pay.opensdk.eum.PaySdkEnum;
import com.oplus.pay.opensdk.model.PreOrderParameters;
import com.oplus.pay.opensdk.utils.Resource;
import java.util.ArrayList;

/* compiled from: CheckChain.java */
/* loaded from: classes11.dex */
public final class ga3 implements b6a {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f4493a = new ArrayList();
    public int b = 0;

    @Override // com.oplus.aiunit.vision.b6a
    public final void a(Context context, PreOrderParameters preOrderParameters, Resource resource, ga3 ga3) {
        int i = this.b;
        ArrayList arrayList = this.f4493a;
        if (i != arrayList.size() && resource.getCode() == PaySdkEnum.CheckSuccess.getCode()) {
            this.b++;
            ((b6a) arrayList.get(this.b)).a(context, preOrderParameters, resource, ga3);
        }
    }

    public final void b(b6a b6a) {
        this.f4493a.add(b6a);
    }
}
