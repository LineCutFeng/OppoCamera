package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.core.utils.AILog;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class kgb {
    public static final x16 d = new x16();
    public static kgb e;

    /* renamed from: a  reason: collision with root package name */
    public final iho f6301a;
    public int b;
    public boolean c;

    public kgb(Context context, iho iho) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(iho, "client");
        this.f6301a = iho;
        mzb.b("TextEmbeddingClient", "open :" + this);
    }

    public final synchronized acb a(List list, boolean z, int i) {
        acb acb;
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter("", "promptLanguage");
        iho iho = this.f6301a;
        iho.getClass();
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter("", "promptLanguage");
        pm7 pm7 = (pm7) iho.b.getValue();
        pm7.getClass();
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter("", "promptLanguage");
        String tag = pm7.getTAG();
        AILog.i(tag, "embeddingTextList2WithResult: data = " + list.size());
        acb = new acb();
        acb.c = (List) pm7.runAction(new jho(pm7, z, i, list, acb));
        return acb;
    }

    public final synchronized boolean b() {
        if (this.c) {
            mzb.c("TextEmbeddingClient", "client is destroy, cant acquire, please use new");
            return false;
        }
        if (this.b == 0) {
            ((pm7) this.f6301a.b.getValue()).start();
        }
        this.b++;
        return true;
    }

    public final synchronized acb c() {
        acb acb;
        pm7 pm7 = (pm7) this.f6301a.b.getValue();
        pm7.getClass();
        acb = new acb();
        acb.c = (Float) pm7.runAction(new lho(pm7, acb));
        return acb;
    }

    public final synchronized acb d(int i) {
        acb acb;
        acb acb2;
        iho iho = this.f6301a;
        acb c = ((pm7) iho.b.getValue()).c(i);
        Object obj = c.c;
        if (obj != null) {
            acb = new acb(c.f1864a, c.b, obj);
        } else {
            pm7 pm7 = (pm7) iho.b.getValue();
            pm7.getClass();
            acb acb3 = new acb();
            Float f = (Float) pm7.runAction(new ki2(pm7, acb3));
            acb3.c = f;
            HashMap hashMap = null;
            if (f != null) {
                acb2 = new acb();
                ErrorCode errorCode = acb3.f1864a;
                Intrinsics.checkNotNullParameter(errorCode, "<set-?>");
                acb2.f1864a = errorCode;
                acb2.b = acb3.b;
                Float f2 = (Float) acb3.c;
                if (f2 != null) {
                    float floatValue = f2.floatValue();
                    hashMap = new HashMap();
                    hashMap.put("key_embedding_weight", Float.valueOf(1.0f));
                    hashMap.put("key_sparse_weight", Float.valueOf(0.0f));
                    hashMap.put("key_final_threshold", Float.valueOf(floatValue));
                }
                acb2.c = hashMap;
            } else {
                acb2 = new acb(acb3.f1864a, acb3.b, null);
            }
            acb = acb2;
        }
        return acb;
    }

    public final synchronized acb e() {
        acb acb;
        pm7 pm7 = (pm7) this.f6301a.b.getValue();
        pm7.getClass();
        acb = new acb();
        acb.c = (Float) pm7.runAction(new c(pm7, acb));
        return acb;
    }

    public final synchronized acb f() {
        acb acb;
        pm7 pm7 = (pm7) this.f6301a.b.getValue();
        pm7.getClass();
        acb = new acb();
        acb.c = (String) pm7.runAction(new xi1(pm7, acb));
        return acb;
    }

    public final synchronized acb g() {
        acb acb;
        pm7 pm7 = (pm7) this.f6301a.b.getValue();
        pm7.getClass();
        acb = new acb();
        acb.c = (Float) pm7.runAction(new ki2(pm7, acb));
        return acb;
    }

    public final synchronized acb h() {
        acb acb;
        pm7 pm7 = (pm7) this.f6301a.b.getValue();
        pm7.getClass();
        acb = new acb();
        acb.c = (Integer) pm7.runAction(new o06(pm7, acb));
        return acb;
    }

    public final synchronized void i() {
        int i = this.b - 1;
        this.b = i;
        if (i <= 0) {
            this.b = 0;
            this.c = true;
            ((pm7) this.f6301a.b.getValue()).stopAndClear();
            mzb.b("TextEmbeddingClient", "destroy " + this);
        }
    }
}
