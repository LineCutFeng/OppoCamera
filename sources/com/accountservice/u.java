package com.accountservice;

import android.content.Context;
import com.oplus.aiunit.vision.xr4;
import com.platform.usercenter.account.ams.apis.beans.AcApiResponse;
import com.platform.usercenter.common.util.AcLogUtil;
import org.json.JSONObject;

/* compiled from: AcFailControlStrategy.java */
/* loaded from: classes.dex */
public class u extends t {
    public int b;
    public long c;

    public u(JSONObject jSONObject, Context context) {
        super(context);
        try {
            this.b = jSONObject.getInt("errorCount");
            this.c = jSONObject.getLong("errorFreq");
        } catch (Exception e) {
            AcLogUtil.e("AcFailControlStrategy", "parse config failed! " + e);
            this.b = 10;
            this.c = 60000;
        }
        AcLogUtil.i("AcFailControlStrategy", "init maxFailCount: " + this.b + ", controlFeq: " + this.c);
    }

    @Override // com.accountservice.y
    public String a() {
        return "STRATEGY_ERROR";
    }

    @Override // com.accountservice.y
    public boolean b(String str) {
        int intValue = ((Integer) k0.a(this.f445a).a(v.a(str), 0)).intValue();
        long longValue = ((Long) k0.a(this.f445a).a(v.b(str), 0L)).longValue();
        long currentTimeMillis = System.currentTimeMillis() - longValue;
        StringBuilder b = xr4.b("isInterrupted invoke, apiName: ", str, ", failCount: ", intValue, ", firstFailTime: ");
        b.append(longValue);
        b.append(", duration: ");
        b.append(currentTimeMillis);
        AcLogUtil.i("AcFailControlStrategy", b.toString());
        if (currentTimeMillis < 0) {
            k0.a(this.f445a).a(v.a(str));
            k0.a(this.f445a).a(v.b(str));
            return false;
        } else if (longValue > 0 && currentTimeMillis > this.c) {
            k0.a(this.f445a).a(v.a(str));
            k0.a(this.f445a).a(v.b(str));
            return false;
        } else if (intValue >= this.b) {
            return true;
        } else {
            return false;
        }
    }

    @Override // com.accountservice.y
    public void a(String str) {
    }

    @Override // com.accountservice.y
    public void a(String str, AcApiResponse<?> acApiResponse) {
        if (!acApiResponse.isSuccess()) {
            int intValue = ((Integer) k0.a(this.f445a).a(v.a(str), 0)).intValue() + 1;
            k0.a(this.f445a).b(v.a(str), Integer.valueOf(intValue));
            AcLogUtil.i("AcFailControlStrategy", "updateCount apiName: " + str + ", count: " + intValue);
            if (((Long) k0.a(this.f445a).a(v.b(str), 0L)).longValue() == 0) {
                long currentTimeMillis = System.currentTimeMillis();
                k0.a(this.f445a).b(v.b(str), Long.valueOf(currentTimeMillis));
                AcLogUtil.i("AcFailControlStrategy", "updateTime apiName: " + str + ", time: " + currentTimeMillis);
            }
        }
    }
}
