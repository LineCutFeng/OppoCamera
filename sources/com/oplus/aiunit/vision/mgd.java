package com.oplus.aiunit.vision;

import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.channel.client.utils.Constants;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class mgd {

    /* renamed from: a  reason: collision with root package name */
    public final kgb f7176a;
    public vvl b;
    public boolean c;
    public final j2c d;

    public mgd(kgb kgb) {
        Intrinsics.checkNotNullParameter(kgb, "client");
        this.f7176a = kgb;
        j2c j2c = new j2c(this);
        this.d = j2c;
        synchronized (kgb) {
            Intrinsics.checkNotNullParameter(j2c, Constants.METHOD_CALLBACK);
            iho iho = kgb.f6301a;
            iho.getClass();
            Intrinsics.checkNotNullParameter(j2c, Constants.METHOD_CALLBACK);
            ((pm7) iho.b.getValue()).add(j2c);
        }
    }

    public static List a(mgd mgd, List list, boolean z, int i) {
        vvl vvl;
        synchronized (mgd) {
            Intrinsics.checkNotNullParameter(list, "list");
            Intrinsics.checkNotNullParameter("", "promptLanguage");
            if (mgd.i()) {
                mzb.c("TextEmbeddingClientWrapper", "embeddingTextList: client wrapper is destroy, please use new");
                vvl vvl2 = mgd.b;
                if (vvl2 != null) {
                    vvl2.onError(-2000, "embeddingTextList: text client wrapper is destroy");
                }
                return null;
            }
            acb a2 = mgd.f7176a.a(list, z, i);
            ErrorCode errorCode = a2.f1864a;
            if (!(errorCode == ErrorCode.kErrorNone || (vvl = mgd.b) == null)) {
                vvl.onError(errorCode.value(), a2.b);
            }
            return (List) a2.c;
        }
    }

    public final synchronized Map b(int i) {
        vvl vvl;
        if (i()) {
            mzb.c("TextEmbeddingClientWrapper", "getThresholdConfig :client wrapper is destroy, please use new");
            vvl vvl2 = this.b;
            if (vvl2 != null) {
                vvl2.onError(-2000, "getThresholdConfig: text client wrapper is destroy");
            }
            return null;
        }
        acb d = this.f7176a.d(i);
        ErrorCode errorCode = d.f1864a;
        if (!(errorCode == ErrorCode.kErrorNone || (vvl = this.b) == null)) {
            vvl.onError(errorCode.value(), d.b);
        }
        return (Map) d.c;
    }

    public final synchronized void c() {
        if (!this.c) {
            mzb.b("TextEmbeddingClientWrapper", "destroy:" + this);
            kgb kgb = this.f7176a;
            j2c j2c = this.d;
            synchronized (kgb) {
                Intrinsics.checkNotNullParameter(j2c, Constants.METHOD_CALLBACK);
                iho iho = kgb.f6301a;
                iho.getClass();
                Intrinsics.checkNotNullParameter(j2c, Constants.METHOD_CALLBACK);
                ((pm7) iho.b.getValue()).remove(j2c);
            }
            this.f7176a.i();
            this.c = true;
        }
    }

    public final synchronized Float d() {
        vvl vvl;
        if (i()) {
            mzb.c("TextEmbeddingClientWrapper", "getMaxCompareThreshold: client wrapper is destroy, please use new");
            vvl vvl2 = this.b;
            if (vvl2 != null) {
                vvl2.onError(-2000, "getMaxCompareThreshold: text client wrapper is destroy");
            }
            return null;
        }
        acb c = this.f7176a.c();
        ErrorCode errorCode = c.f1864a;
        if (!(errorCode == ErrorCode.kErrorNone || (vvl = this.b) == null)) {
            vvl.onError(errorCode.value(), c.b);
        }
        return (Float) c.c;
    }

    public final synchronized Float e() {
        vvl vvl;
        if (i()) {
            mzb.c("TextEmbeddingClientWrapper", "getMinCompareThreshold: client wrapper is destroy, please use new");
            vvl vvl2 = this.b;
            if (vvl2 != null) {
                vvl2.onError(-2000, "getMinCompareThreshold: text client wrapper is destroy");
            }
            return null;
        }
        acb e = this.f7176a.e();
        ErrorCode errorCode = e.f1864a;
        if (!(errorCode == ErrorCode.kErrorNone || (vvl = this.b) == null)) {
            vvl.onError(errorCode.value(), e.b);
        }
        return (Float) e.c;
    }

    public final synchronized String f() {
        vvl vvl;
        if (i()) {
            mzb.c("TextEmbeddingClientWrapper", "getModelVersion: client wrapper is destroy, please use new");
            vvl vvl2 = this.b;
            if (vvl2 != null) {
                vvl2.onError(-2000, "getModelVersion: text client wrapper is destroy");
            }
            return null;
        }
        acb f = this.f7176a.f();
        ErrorCode errorCode = f.f1864a;
        if (!(errorCode == ErrorCode.kErrorNone || (vvl = this.b) == null)) {
            vvl.onError(errorCode.value(), f.b);
        }
        return (String) f.c;
    }

    public final synchronized Float g() {
        vvl vvl;
        if (i()) {
            mzb.c("TextEmbeddingClientWrapper", "getRecommendThreshold :client wrapper is destroy, please use new");
            vvl vvl2 = this.b;
            if (vvl2 != null) {
                vvl2.onError(-2000, "getRecommendThreshold: text client wrapper is destroy");
            }
            return null;
        }
        acb g = this.f7176a.g();
        ErrorCode errorCode = g.f1864a;
        if (!(errorCode == ErrorCode.kErrorNone || (vvl = this.b) == null)) {
            vvl.onError(errorCode.value(), g.b);
        }
        return (Float) g.c;
    }

    public final synchronized Integer h() {
        vvl vvl;
        if (i()) {
            mzb.c("TextEmbeddingClientWrapper", "getVectorSize: client wrapper is destroy, please use new");
            vvl vvl2 = this.b;
            if (vvl2 != null) {
                vvl2.onError(-2000, "getVectorSize: text client wrapper is destroy");
            }
            return null;
        }
        acb h = this.f7176a.h();
        ErrorCode errorCode = h.f1864a;
        if (!(errorCode == ErrorCode.kErrorNone || (vvl = this.b) == null)) {
            vvl.onError(errorCode.value(), h.b);
        }
        return (Integer) h.c;
    }

    public final synchronized boolean i() {
        return this.c;
    }
}
