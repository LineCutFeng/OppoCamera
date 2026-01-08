package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.core.AIConnector;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class pgo extends AIConnector {
    public static final kj5 i = new kj5();
    public static pgo j;
    public int g;
    public boolean h;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pgo(Context context) {
        super(context, new hho(context), "ClipClient");
        Intrinsics.checkNotNullParameter(context, "context");
        String tag = getTAG();
        mzb.b(tag, "open :" + this);
    }

    public static final LinkedHashMap c(pgo pgo, String str) {
        pgo.getClass();
        if (str == null || str.length() == 0) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator<String> keys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(keys, "keys(...)");
            while (keys.hasNext()) {
                String next = keys.next();
                Intrinsics.checkNotNull(next);
                String string = jSONObject.getString(next);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                linkedHashMap.put(next, string);
            }
            return linkedHashMap;
        } catch (Exception e) {
            String tag = pgo.getTAG();
            mzb.a(tag, "failed:" + e.getMessage());
            return null;
        }
    }

    public final synchronized boolean d() {
        if (this.h) {
            mzb.c(getTAG(), "client is destroy, cant acquire, please use new");
            return false;
        }
        if (this.g == 0) {
            mzb.b(getTAG(), "client start");
            start();
        }
        this.g++;
        return true;
    }

    public final synchronized void e() {
        int i2 = this.g - 1;
        this.g = i2;
        if (i2 <= 0) {
            this.g = 0;
            this.h = true;
            stopAndClear();
            mzb.b(getTAG(), "destroy " + this);
        }
    }
}
