package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.oplus.pay.opensdk.eum.PaySdkEnum;
import com.oplus.pay.opensdk.model.PreOrderParameters;
import com.oplus.pay.opensdk.utils.Resource;

/* compiled from: CheckIntent.java */
/* loaded from: classes11.dex */
public final class ia3 implements b6a {

    /* renamed from: a  reason: collision with root package name */
    public final String f5408a;
    public final String b = null;

    public ia3(String str) {
        this.f5408a = str;
    }

    @Override // com.oplus.aiunit.vision.b6a
    public final void a(Context context, PreOrderParameters preOrderParameters, Resource resource, ga3 ga3) {
        Intent intent = new Intent(this.f5408a);
        String str = this.b;
        if (!TextUtils.isEmpty(str)) {
            intent.setPackage(str);
        } else {
            intent.setPackage(gve.a(context));
        }
        Bundle bundle = new Bundle();
        if (!TextUtils.isEmpty(preOrderParameters.mAutoOrderChannel)) {
            intent.putExtra("single_auto_channel", preOrderParameters.mAutoOrderChannel);
        }
        intent.putExtra("jump_plugin_id", "1001");
        bundle.putString("payParams", preOrderParameters.convert());
        dve.b("CheckIntent::" + preOrderParameters.convert());
        bundle.putFloat("charge_lower_limit", 0.01f);
        intent.putExtras(bundle);
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        resource.setData(intent);
        if (intent.resolveActivity(context.getPackageManager()) == null) {
            resource.updateStatus(PaySdkEnum.CheckMBA);
        }
        ga3.a(context, preOrderParameters, resource, ga3);
    }
}
