package com.allawn.cryptography.entity;

import android.content.Context;
import com.allawn.cryptography.exception.InvalidArgumentException;
import java.security.cert.X509Certificate;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class CertParameters {

    /* renamed from: a  reason: collision with root package name */
    public final Context f473a;
    public final TrustCAListEnum b;
    public final X509Certificate c;

    /* loaded from: classes.dex */
    public enum TrustCAListEnum {
        OPLUS_LIST,
        THIRD_PARTY_LIST,
        SYSTEM_LIST
    }

    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public Context f474a = null;
        public final TrustCAListEnum b = TrustCAListEnum.OPLUS_LIST;
        public X509Certificate c = null;

        public final CertParameters a() {
            CertParameters certParameters = new CertParameters(this);
            if (certParameters.c != null) {
                return certParameters;
            }
            throw new InvalidArgumentException("The endCertificate has not been set, please set the endCertificate");
        }

        public final void b(X509Certificate x509Certificate) {
            if (new Object[]{x509Certificate}[0] != null) {
                this.c = x509Certificate;
                return;
            }
            throw new InvalidArgumentException("The setting parameter cannot be null");
        }
    }

    public CertParameters(a aVar) {
        this.f473a = aVar.f474a;
        this.b = aVar.b;
        this.c = aVar.c;
        HashMap hashMap = new HashMap();
        hashMap.put("CN", null);
        hashMap.put("O", null);
        hashMap.put("L", null);
        hashMap.put("ST", null);
        hashMap.put("C", null);
        hashMap.put("OU", null);
        HashMap hashMap2 = new HashMap();
        hashMap2.put("CN", null);
        hashMap2.put("O", null);
        hashMap2.put("L", null);
        hashMap2.put("ST", null);
        hashMap2.put("C", null);
        hashMap2.put("OU", null);
    }
}
