package com.accountservice;

import android.content.Context;
import com.oplus.aiunit.vision.xr4;
import com.platform.usercenter.account.ams.apis.beans.AcApiResponse;
import com.platform.usercenter.common.util.AcLogUtil;
import org.json.JSONObject;

/* compiled from: AcSuccessControlStrategy.java */
/* loaded from: classes.dex */
public class x extends t {
    public int b;
    public long c;

    public x(JSONObject jSONObject, Context context) {
        super(context);
        try {
            this.b = jSONObject.getInt("successCount");
            this.c = jSONObject.getLong("successFreq");
        } catch (Exception e) {
            AcLogUtil.e("AcSuccessControlStrategy", "parse config failed! " + e);
            this.b = 2;
            this.c = 60000;
        }
        AcLogUtil.i("AcSuccessControlStrategy", "init maxSuccessCount: " + this.b + ", controlFeq: " + this.c);
    }

    @Override // com.accountservice.y
    public String a() {
        return "STRATEGY_SUCCESS";
    }

    @Override // com.accountservice.y
    public boolean b(String str) {
        int intValue = ((Integer) k0.b(this.f445a).a(v.c(str), 0)).intValue();
        long longValue = ((Long) k0.b(this.f445a).a(v.d(str), 0L)).longValue();
        long currentTimeMillis = System.currentTimeMillis() - longValue;
        StringBuilder b = xr4.b("isInterrupted invoke, apiName: ", str, ", successCount: ", intValue, ", firstSuccessTime: ");
        b.append(longValue);
        b.append(", duration: ");
        b.append(currentTimeMillis);
        AcLogUtil.i("AcSuccessControlStrategy", b.toString());
        if (currentTimeMillis < 0) {
            k0.b(this.f445a).a(v.c(str));
            k0.b(this.f445a).a(v.d(str));
            return false;
        } else if (longValue > 0 && currentTimeMillis > this.c) {
            k0.b(this.f445a).a(v.c(str));
            k0.b(this.f445a).a(v.d(str));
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
        if (acApiResponse.isSuccess()) {
            int intValue = ((Integer) k0.b(this.f445a).a(v.c(str), 0)).intValue() + 1;
            k0.b(this.f445a).b(v.c(str), Integer.valueOf(intValue));
            AcLogUtil.i("AcSuccessControlStrategy", "updateCount apiName: " + str + ", count: " + intValue);
            if (((Long) k0.b(this.f445a).a(v.d(str), 0L)).longValue() == 0) {
                long currentTimeMillis = System.currentTimeMillis();
                k0.b(this.f445a).b(v.d(str), Long.valueOf(currentTimeMillis));
                AcLogUtil.i("AcSuccessControlStrategy", "updateTime apiName: " + str + ", time: " + currentTimeMillis);
            }
        }
    }
}
