package com.oplus.aiunit.vision;

import android.content.Context;
import com.allawn.cryptography.entity.CertUpgradeCycleEnum;
import java.util.List;
import java.util.Map;

/* compiled from: CryptoInitParameters.java */
/* loaded from: classes.dex */
public final class c05 {

    /* renamed from: a  reason: collision with root package name */
    public final Context f2607a;
    public final String b;
    public final Map<String, String> c;
    public final List<dfj> d;
    public final CertUpgradeCycleEnum e;

    /* compiled from: CryptoInitParameters.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public final Context f2608a;
        public String b = null;
        public Map<String, String> c = null;
        public List<dfj> d = null;
        public final CertUpgradeCycleEnum e = CertUpgradeCycleEnum.TWO_WEEKS;

        public a(Context context) {
            this.f2608a = context;
        }
    }

    public c05(a aVar) {
        this.f2607a = aVar.f2608a;
        this.b = aVar.b;
        this.c = aVar.c;
        this.d = aVar.d;
        this.e = aVar.e;
    }
}
