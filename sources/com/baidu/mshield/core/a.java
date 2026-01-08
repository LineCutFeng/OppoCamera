package com.baidu.mshield.core;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.mshield.ac.F;
import com.baidu.mshield.b.a.g;
import com.baidu.mshield.utility.c;
import com.baidu.mshield.x0.EngineImpl;
import com.baidu.sec.privacy.b.b;
import java.util.HashMap;
import java.util.Timer;
import java.util.TimerTask;

/* compiled from: MethodImpl.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static final HashMap<String, String> f966a = new HashMap<>();
    public static volatile boolean b;

    /* compiled from: MethodImpl.java */
    /* renamed from: com.baidu.mshield.core.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0037a extends TimerTask {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ com.baidu.mshield.a f967a;

        public C0037a(com.baidu.mshield.a aVar) {
            this.f967a = aVar;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            this.f967a.a("4.2.6", this.f967a.a("4.2.6") - 1);
        }
    }

    public static void a(Context context, String str, String str2, HashMap<String, String> hashMap, int... iArr) {
        try {
            b(context);
            c.b(context);
            g.a(hashMap);
            EngineImpl.getInstance(context).setSecurityVerifyInfo(str, str2, hashMap);
            EngineImpl.getInstance(context).gpol();
            c(context);
            if (hashMap != null) {
                HashMap<String, String> hashMap2 = f966a;
                synchronized (hashMap2) {
                    hashMap2.putAll(hashMap);
                }
            }
        } catch (Throwable th) {
            com.baidu.mshield.utility.a.a(th);
        }
    }

    public static String b(Context context) {
        try {
            com.baidu.mshield.sharedpreferences.a a2 = com.baidu.mshield.sharedpreferences.a.a(context);
            String e = a2.e();
            if (!TextUtils.isEmpty(e)) {
                return e;
            }
            String v = a2.v();
            if (!TextUtils.isEmpty(v)) {
                return v;
            }
            String b2 = c.b(context);
            if (TextUtils.isEmpty(b2)) {
                return "74FFB5E615AA72E0B057EE43E3D5A23A8BA34AAC1672FC9B56A7106C57BA03";
            }
            String[] split = b2.split("\\|");
            if (split != null && split.length == 2 && !TextUtils.isEmpty(split[0]) && !TextUtils.isEmpty(split[1])) {
                byte[] re = F.getInstance().re(split[1].getBytes(), split[0].getBytes());
                if (re == null) {
                    return "74FFB5E615AA72E0B057EE43E3D5A23A8BA34AAC1672FC9B56A7106C57BA03";
                }
                String str = split[0] + com.baidu.mshield.utility.a.a(re);
                a2.m(str);
                return str;
            }
            return b2;
        } catch (Throwable th) {
            com.baidu.mshield.utility.a.a(th);
            return "74FFB5E615AA72E0B057EE43E3D5A23A8BA34AAC1672FC9B56A7106C57BA03";
        }
    }

    public static void c(Context context) {
        try {
            com.baidu.mshield.b.c.a.b("canRunPlugin=" + a(context));
            if (a(context)) {
                d(context);
            }
        } catch (Throwable th) {
            com.baidu.mshield.utility.a.a(th);
        }
    }

    public static void d(Context context) {
        com.baidu.mshield.a aVar = new com.baidu.mshield.a(context);
        aVar.a("4.2.6", aVar.a("4.2.6") + 1);
        EngineImpl.getInstance(context).init(0, true);
        new Timer().schedule(new C0037a(aVar), 30000);
    }

    public static void a(boolean z) {
        b = z;
    }

    public static boolean a() {
        return b;
    }

    public static boolean a(Context context) {
        try {
            com.baidu.mshield.a aVar = new com.baidu.mshield.a(context);
            if (aVar.a()) {
                if (aVar.a("4.2.6") < aVar.b()) {
                    return true;
                }
                EngineImpl.getInstance(context).sendWMCrashLog(5);
            }
            return false;
        } catch (Throwable th) {
            com.baidu.mshield.utility.a.a(th);
            return true;
        }
    }

    public static void b(boolean z) {
        try {
            b.a(z);
        } catch (Throwable th) {
            com.baidu.mshield.utility.a.a(th);
        }
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:13:0x0002 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: android.content.Context */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARNING: Code restructure failed: missing block: B:0:?, code lost:
        r1 = r1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String a(android.content.Context r1, java.lang.String r2, int r3, java.lang.String r4) {
        /*
            if (r3 == 0) goto L_0x0022
            boolean r0 = a(r1)     // Catch: all -> 0x001e
            if (r0 == 0) goto L_0x0022
            boolean r0 = android.text.TextUtils.isEmpty(r4)     // Catch: all -> 0x001e
            if (r0 == 0) goto L_0x0016
            com.baidu.mshield.x0.EngineImpl r4 = com.baidu.mshield.x0.EngineImpl.getInstance(r1)     // Catch: all -> 0x001e
            r4.ice(r2, r3)     // Catch: all -> 0x001e
            goto L_0x0022
        L_0x0016:
            com.baidu.mshield.x0.EngineImpl r0 = com.baidu.mshield.x0.EngineImpl.getInstance(r1)     // Catch: all -> 0x001e
            r0.ice(r2, r3, r4)     // Catch: all -> 0x001e
            goto L_0x0022
        L_0x001e:
            r2 = move-exception
            com.baidu.mshield.utility.a.a(r2)
        L_0x0022:
            java.lang.String r1 = b(r1)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.mshield.core.a.a(android.content.Context, java.lang.String, int, java.lang.String):java.lang.String");
    }

    public static void a(Context context, HashMap<String, String> hashMap) {
        if (hashMap != null) {
            try {
                if (hashMap.size() != 0) {
                    synchronized (f966a) {
                        for (String str : hashMap.keySet()) {
                            f966a.put(str, hashMap.get(str));
                        }
                        g.b(hashMap);
                        EngineImpl.getInstance(context).ud(hashMap);
                    }
                }
            } catch (Throwable th) {
                com.baidu.mshield.utility.a.a(th);
            }
        }
    }

    public static String a(String str) {
        try {
            HashMap<String, String> hashMap = f966a;
            if (hashMap.size() <= 0) {
                return "";
            }
            synchronized (hashMap) {
                if (!hashMap.containsKey(str)) {
                    return "";
                }
                return hashMap.get(str);
            }
        } catch (Throwable th) {
            com.baidu.mshield.utility.a.a(th);
            return "";
        }
    }
}
