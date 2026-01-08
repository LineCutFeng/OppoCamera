package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.qyc;

/* compiled from: Asset.kt */
/* loaded from: classes8.dex */
public interface ks extends b71 {

    /* compiled from: Asset.kt */
    /* loaded from: classes8.dex */
    public static final class a {
        public static qyc a(ks ksVar) {
            qyc metadata;
            b71 f = ksVar.f();
            if (f == null || (metadata = f.getMetadata()) == null) {
                return qyc.a.f9213a;
            }
            return metadata;
        }
    }

    b71 f();
}
