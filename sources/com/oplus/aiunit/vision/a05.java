package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.core.util.Pools;
import com.allawn.cryptography.exception.BizDataNotFoundException;
import com.allawn.cryptography.exception.InvalidArgumentException;
import com.allawn.cryptography.exception.SceneNotFoundException;
import java.security.KeyStoreException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: CryptoCore.java */
/* loaded from: classes.dex */
public final class a05 {
    public final Context c;
    public final String d;
    public final HashMap e;
    public final HashSet f;
    public final HashSet g;
    public final HashMap h;
    public final g05 i;
    public final y52 j;
    public final int k;
    public Future m;

    /* renamed from: a  reason: collision with root package name */
    public final Pools.SynchronizedPool f1738a = new Pools.SynchronizedPool(5);
    public final Object b = new Object();
    public final Object l = new Object();

    /* JADX WARNING: Removed duplicated region for block: B:26:0x0067 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0063 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public a05(com.oplus.aiunit.vision.c05 r9) {
        /*
            r8 = this;
            r8.<init>()
            androidx.core.util.Pools$SynchronizedPool r0 = new androidx.core.util.Pools$SynchronizedPool
            r1 = 5
            r0.<init>(r1)
            r8.f1738a = r0
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            r8.b = r0
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            r8.l = r0
            r0 = 0
            r8.m = r0
            android.content.Context r1 = r9.f2607a
            r8.c = r1
            java.lang.String r1 = r9.b
            r8.d = r1
            java.util.concurrent.atomic.AtomicLong r1 = com.oplus.aiunit.vision.qfj.f8975a
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            java.util.Map<java.lang.String, java.lang.String> r2 = r9.c
            if (r2 != 0) goto L_0x0030
            goto L_0x0083
        L_0x0030:
            r2.remove(r0)
            java.util.Set r3 = r2.keySet()
            java.util.Iterator r3 = r3.iterator()
        L_0x003b:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x0083
            java.lang.Object r4 = r3.next()
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r5 = r2.get(r4)
            java.lang.String r5 = (java.lang.String) r5
            if (r5 == 0) goto L_0x0060
            java.util.regex.Pattern r6 = com.oplus.aiunit.vision.qfj.b
            java.util.regex.Matcher r6 = r6.matcher(r5)
            boolean r7 = r6.find()
            if (r7 == 0) goto L_0x0060
            java.lang.String r6 = r6.group()
            goto L_0x0061
        L_0x0060:
            r6 = r0
        L_0x0061:
            if (r6 == 0) goto L_0x0067
            r1.put(r4, r6)
            goto L_0x003b
        L_0x0067:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "organizeBizMap domain name is not compliant, biz = "
            r6.<init>(r7)
            r6.append(r4)
            java.lang.String r4 = ", domain name = "
            r6.append(r4)
            r6.append(r5)
            java.lang.String r4 = r6.toString()
            java.lang.String r5 = "SceneUtil"
            com.oplus.aiunit.vision.a0c.a(r5, r4)
            goto L_0x003b
        L_0x0083:
            r8.e = r1
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            java.util.List<com.oplus.aiunit.vision.dfj> r1 = r9.d
            if (r1 != 0) goto L_0x008f
            goto L_0x00a7
        L_0x008f:
            java.util.Iterator r1 = r1.iterator()
        L_0x0093:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x00a7
            java.lang.Object r2 = r1.next()
            com.oplus.aiunit.vision.dfj r2 = (com.oplus.aiunit.vision.dfj) r2
            if (r2 == 0) goto L_0x0093
            java.lang.String r3 = r2.f3249a
            r0.put(r3, r2)
            goto L_0x0093
        L_0x00a7:
            r8.h = r0
            com.oplus.aiunit.vision.g05 r0 = new com.oplus.aiunit.vision.g05
            r0.<init>()
            r8.i = r0
            com.oplus.aiunit.vision.y52 r0 = new com.oplus.aiunit.vision.y52
            java.util.HashMap r1 = r8.e
            java.util.Set r1 = r1.keySet()
            r0.<init>(r1)
            r8.j = r0
            r0 = 60
            r8.k = r0
            java.util.HashMap r0 = r8.e
            r0.keySet()
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            r8.f = r0
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            r8.g = r0
            com.oplus.aiunit.vision.uri r0 = new com.oplus.aiunit.vision.uri
            r1 = 1
            com.allawn.cryptography.entity.CertUpgradeCycleEnum r9 = r9.e
            r0.<init>(r1, r8, r9)
            java.util.concurrent.Future r9 = com.oplus.aiunit.vision.t0m.c(r0)
            r8.m = r9
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.a05.<init>(com.oplus.aiunit.vision.c05):void");
    }

    public final mzj a(String str, Map<String, bhd> map) {
        lzj lzj;
        mzj mzj = (mzj) this.f1738a.acquire();
        if (mzj == null) {
            mzj = new mzj(this, this.k);
        }
        mzj.h = false;
        Handler handler = mzj.f;
        if (!(handler == null || (lzj = mzj.g) == null)) {
            handler.removeCallbacks(lzj);
        }
        if (mzj.f == null) {
            mzj.f = new Handler(Looper.getMainLooper());
        }
        if (mzj.g == null) {
            mzj.g = new lzj(mzj, 0);
        }
        mzj.f.postDelayed(mzj.g, ((long) mzj.j) * 1000);
        if (map != null) {
            mzj.i.putAll(map);
        }
        mzj.c = str;
        return mzj;
    }

    public final synchronized boolean b(String str) {
        boolean z;
        if (this.j.c(str).b()) {
            l93 l93 = new l93(this.c);
            l93.f6665a.f7065a = str;
            l93.b = (String) this.e.get(str);
            Future c = t0m.c(new uz4(this, l93, str));
            try {
                c.get(15, TimeUnit.SECONDS);
            } catch (InterruptedException | ExecutionException | TimeoutException e) {
                c.cancel(true);
                a0c.b("CryptoCore", "checkBizCert error. " + e);
            }
            if (!this.j.c(str).b()) {
                z = true;
            } else {
                z = false;
            }
            a0c.a("CryptoCore", "checkBizCert download " + str + " certificate " + z);
            if (z) {
                t0m.c(new hyi(1, this, str));
            }
            return z;
        }
        a0c.a("CryptoCore", "checkBizCert already have " + str + " certificate.");
        return true;
    }

    public final void c(String str) {
        if (str == null) {
            throw new BizDataNotFoundException("please specify the correct biz name but not null.");
        } else if (!this.e.containsKey(str) && !f(str)) {
            throw new BizDataNotFoundException("please use the correct biz name but not ".concat(str));
        }
    }

    @NonNull
    public final dfj d(@NonNull String str) {
        dfj dfj = (dfj) this.h.get(str);
        if (dfj != null) {
            return dfj;
        }
        throw new SceneNotFoundException(str);
    }

    public final ffj e(String str, String str2) {
        ffj b;
        synchronized (this.b) {
            b = this.i.f4355a.b(str, str2);
        }
        return b;
    }

    public final boolean f(String str) {
        return this.g.contains(str);
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(16:138|30|(1:32)|33|(1:35)|36|(3:118|38|(11:40|41|114|42|(2:122|46)|(1:52)|130|53|56|(3:58|(1:60)|1cf)(1:69)|(3:139|71|144)(1:143)))|43|44|(0)|(2:50|52)|130|53|56|(0)(0)|(0)(0)) */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x018f, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x0190, code lost:
        com.oplus.aiunit.vision.a0c.b("CryptoCore", "registerPublicKey upload " + r13 + " public key error. " + r0);
        r11 = false;
     */
    /* JADX WARNING: Removed duplicated region for block: B:122:0x0161 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:139:0x0202 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:143:0x00c1 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x01b0  */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x01e3  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void g(java.util.HashSet r18, boolean r19) {
        /*
        // Method dump skipped, instructions count: 731
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.a05.g(java.util.HashSet, boolean):void");
    }

    public final void h(String str, ffj ffj) {
        synchronized (this.b) {
            g05 g05 = this.i;
            g05.f4355a.a(str, ffj);
            g05.b.postDelayed(new f05(0, g05, str, ffj), ffj.c);
        }
        dfj dfj = (dfj) this.h.get(ffj.f4115a);
        if (dfj != null && dfj.f) {
            t0m.c(new Runnable(str, dfj, ffj) { // from class: com.oplus.aiunit.vision.tz4
                public final /* synthetic */ String b;
                public final /* synthetic */ dfj c;
                public final /* synthetic */ ffj d;

                {
                    this.b = r2;
                    this.c = r3;
                    this.d = r4;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    String str2 = this.b;
                    dfj dfj2 = this.c;
                    ffj ffj2 = this.d;
                    a05 a05 = a05.this;
                    a05.getClass();
                    try {
                        JSONObject jSONObject = new JSONObject();
                        if (qfj.e(jSONObject, ffj2, (String) a05.e.get(str2), a05.d) && qfj.d(jSONObject, str2, dfj2.c, a05.j, a05.f(str2))) {
                            qfj.g(a05.c, str2, dfj2.f3249a, jSONObject.toString());
                        }
                    } catch (KeyStoreException | JSONException e) {
                        a0c.d("CryptoCore", "localSaveSceneData " + str2 + " sceneData save error. " + e);
                    }
                }
            });
        }
    }

    public final HashSet i(Set set) {
        y52 y52 = this.j;
        HashSet hashSet = new HashSet();
        Iterator it = set.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            String str = (String) it.next();
            if (Thread.currentThread().isInterrupted()) {
                a0c.a("CryptoCore", "upgradeAllCert current thread is interrupted before upgrade " + str + " certificate.");
                break;
            }
            HashMap hashMap = this.e;
            try {
                String str2 = (String) hashMap.get(str);
                if (str2 != null) {
                    l93 l93 = new l93(this.c);
                    m6n m6n = l93.f6665a;
                    l93.b = str2;
                    m6n.f7065a = str;
                    m6n.b = y52.c(str).e;
                    n6n n6n = new n6n();
                    int b = l93.b(n6n);
                    if (Thread.currentThread().isInterrupted()) {
                        a0c.a("CryptoCore", "upgradeAllCert current thread is interrupted while upgrading " + str + " certificate.");
                        break;
                    } else if (b != -1 && str2.equals(hashMap.get(str))) {
                        if (b == 200) {
                            y52.c(str).a(n6n);
                        }
                        hashSet.add(str);
                    }
                }
            } catch (BizDataNotFoundException | InvalidArgumentException | JSONException e) {
                a0c.b("CryptoCore", "upgradeAllCert download " + str + " certificate error. " + e);
            }
        }
        return hashSet;
    }

    public final void j(Set<String> set) {
        if (!i(set).isEmpty()) {
            try {
                o9n.j(this.c, set, this.j, System.currentTimeMillis());
            } catch (KeyStoreException e) {
                a0c.d("CryptoCore", "upgradeAllCertAndSave failed to store the downloaded certificate record locally. " + e);
            }
        }
    }

    public final void k() {
        if (this.m != null) {
            synchronized (this.l) {
                Future future = this.m;
                if (future != null && !future.isCancelled()) {
                    try {
                        this.m.get(3, TimeUnit.SECONDS);
                    } catch (InterruptedException | ExecutionException | TimeoutException unused) {
                        this.m.cancel(true);
                        this.m = null;
                        a0c.b("CryptoCore", "waitInitCryptoResource CryptoCore init interrupt.");
                    }
                }
            }
        }
    }
}
