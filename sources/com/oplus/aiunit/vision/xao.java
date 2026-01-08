package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import com.heytap.msp.push.mode.BaseMode;

/* loaded from: classes6.dex */
public final class xao extends wco {
    @Override // com.oplus.aiunit.vision.hdo
    public final BaseMode a(Context context, int i, Intent intent) {
        if (4105 == i) {
            try {
                mco mco = new mco();
                mco.f7125a = Integer.parseInt(x16.e(intent.getStringExtra("command")));
                mco.c = Integer.parseInt(x16.e(intent.getStringExtra("code")));
                mco.b = x16.e(intent.getStringExtra("content"));
                x16.e(intent.getStringExtra("appKey"));
                x16.e(intent.getStringExtra("appSecret"));
                mco.d = x16.e(intent.getStringExtra("appPackage"));
                x7i.a("OnHandleIntent-message:" + mco.toString());
                return mco;
            } catch (Exception e) {
                x7i.a("OnHandleIntent--" + e.getMessage());
            }
        }
        return null;
    }
}
