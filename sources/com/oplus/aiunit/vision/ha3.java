package com.oplus.aiunit.vision;

import android.content.Context;
import android.text.TextUtils;
import com.oplus.pay.opensdk.eum.PaySdkEnum;
import com.oplus.pay.opensdk.model.PreOrderParameters;
import com.oplus.pay.opensdk.utils.Resource;

/* compiled from: CheckInstall.java */
/* loaded from: classes11.dex */
public final class ha3 implements b6a {

    /* renamed from: a  reason: collision with root package name */
    public final String f4986a = null;

    @Override // com.oplus.aiunit.vision.b6a
    public final void a(Context context, PreOrderParameters preOrderParameters, Resource resource, ga3 ga3) {
        boolean z;
        String str = this.f4986a;
        if (TextUtils.isEmpty(str)) {
            if (gve.b(context, eve.d) || gve.b(context, eve.c) || gve.b(context, eve.e)) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                resource.updateStatus(PaySdkEnum.CheckInstall);
            }
        } else if (!gve.b(context, str)) {
            resource.updateStatus(PaySdkEnum.CheckInstall);
        }
        ga3.a(context, preOrderParameters, resource, ga3);
    }
}
