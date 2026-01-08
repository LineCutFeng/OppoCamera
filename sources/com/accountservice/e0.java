package com.accountservice;

import android.content.Context;
import android.text.TextUtils;
import com.platform.usercenter.account.ams.interfaces.IAcTraceStorage;
import com.platform.usercenter.account.ams.trace.Chain;
import com.platform.usercenter.common.util.AcJsonUtils;
import com.platform.usercenter.common.util.AcLogUtil;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: AcIDTraceStorage.java */
/* loaded from: classes.dex */
public class e0 implements IAcTraceStorage {

    /* renamed from: a  reason: collision with root package name */
    public Context f426a;
    public j0 b;
    public j0 c;

    public e0(Context context) {
        boolean z;
        if (context != null) {
            this.f426a = context.getApplicationContext();
        }
        StringBuilder sb = new StringBuilder("init mContext not null=");
        if (this.f426a != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        AcLogUtil.d("AcIDTraceStorage", sb.toString());
    }

    public final synchronized void a() {
        boolean z;
        Context context;
        if (this.b == null && (context = this.f426a) != null) {
            this.b = k0.c("SP_CHAIN", context);
        }
        StringBuilder sb = new StringBuilder("checkChainSp mChainSp not null=");
        boolean z2 = true;
        if (this.b != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(" mContext not null=");
        if (this.f426a == null) {
            z2 = false;
        }
        sb.append(z2);
        AcLogUtil.d("AcIDTraceStorage", sb.toString());
    }

    public final synchronized void b() {
        boolean z;
        Context context;
        if (this.c == null && (context = this.f426a) != null) {
            this.c = k0.b("SP_CHAIN_UPLOAD_CONFIG", context);
        }
        StringBuilder sb = new StringBuilder("checkTimeSp mTimeSp not null=");
        boolean z2 = true;
        if (this.c != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(" mContext not null=");
        if (this.f426a == null) {
            z2 = false;
        }
        sb.append(z2);
        AcLogUtil.d("AcIDTraceStorage", sb.toString());
    }

    @Override // com.platform.usercenter.account.ams.interfaces.IAcTraceStorage
    public void clearTraceChain() {
        Context context;
        a();
        j0 j0Var = this.b;
        if (j0Var == null || (context = this.f426a) == null) {
            AcLogUtil.d("AcIDTraceStorage", "clearTraceChain mChainSp or mContext is null");
            return;
        }
        j0Var.a(context);
        AcLogUtil.d("AcIDTraceStorage", "clearTraceChain chain has clear");
    }

    @Override // com.platform.usercenter.account.ams.interfaces.IAcTraceStorage
    public List<Chain> getTraceChainAll() {
        Map<String, ?> map;
        Chain chain;
        a();
        ArrayList arrayList = new ArrayList();
        j0 j0Var = this.b;
        if (j0Var == null) {
            AcLogUtil.d("AcIDTraceStorage", "getTraceChainAll mChainSp is null");
            return arrayList;
        }
        try {
            map = j0Var.f430a.getAll();
        } catch (Throwable th) {
            AcLogUtil.e("AcSpUtils", "getAll error: " + th);
            map = null;
        }
        if (map == null) {
            AcLogUtil.d("AcIDTraceStorage", "getTraceChainAll storage cache is null");
            return arrayList;
        }
        for (Object obj : map.values()) {
            if ((obj instanceof String) && (chain = (Chain) AcJsonUtils.stringToClass((String) obj, Chain.class)) != null) {
                arrayList.add(chain);
            }
        }
        AcLogUtil.d("AcIDTraceStorage", "getTraceChainAll storage cache size = " + arrayList.size());
        return arrayList;
    }

    @Override // com.platform.usercenter.account.ams.interfaces.IAcTraceStorage
    public long getTraceConfig(String str, long j) {
        b();
        if (this.c == null || TextUtils.isEmpty(str)) {
            AcLogUtil.d("AcIDTraceStorage", "getTraceConfig mTimeSp or key is null");
            return j;
        }
        long longValue = ((Long) this.c.a(str, Long.valueOf(j))).longValue();
        AcLogUtil.d("AcIDTraceStorage", "getTraceConfig storage has cache,key=" + str + " value=" + longValue);
        return longValue;
    }

    @Override // com.platform.usercenter.account.ams.interfaces.IAcTraceStorage
    public void removeTraceChain(String str) {
        a();
        if (this.b == null || TextUtils.isEmpty(str)) {
            AcLogUtil.d("AcIDTraceStorage", "removeTraceChain mChainSp or traceId is null");
            return;
        }
        this.b.a(str);
        AcLogUtil.d("AcIDTraceStorage", "removeTraceChain chain has remove ,traceId" + str);
    }

    @Override // com.platform.usercenter.account.ams.interfaces.IAcTraceStorage
    public void removeTraceConfig(String str) {
        b();
        if (this.c == null || TextUtils.isEmpty(str)) {
            AcLogUtil.d("AcIDTraceStorage", "removeTraceConfig mTimeSp or key is null");
            return;
        }
        this.c.a(str);
        AcLogUtil.d("AcIDTraceStorage", "removeTraceConfig removed,key=" + str);
    }

    @Override // com.platform.usercenter.account.ams.interfaces.IAcTraceStorage
    public void saveTraceChain(Chain chain) {
        a();
        j0 j0Var = this.b;
        if (j0Var == null || chain == null) {
            AcLogUtil.d("AcIDTraceStorage", "saveTraceChain mChainSp or chain is null");
            return;
        }
        j0Var.b(chain.getTraceId(), chain.toString());
        AcLogUtil.d("AcIDTraceStorage", "saveTraceChain chain has save,traceId" + chain.getTraceId());
    }

    @Override // com.platform.usercenter.account.ams.interfaces.IAcTraceStorage
    public void saveTraceConfig(String str, long j) {
        b();
        if (this.c == null || TextUtils.isEmpty(str)) {
            AcLogUtil.d("AcIDTraceStorage", "saveTraceConfig mTimeSp or key is null");
            return;
        }
        this.c.b(str, Long.valueOf(j));
        AcLogUtil.d("AcIDTraceStorage", "saveTraceConfig saved,key=" + str + " value=" + j);
    }
}
