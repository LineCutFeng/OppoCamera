package com.oplus.aiunit.vision;

import android.content.Context;
import com.google.gson.Gson;
import com.oplus.aiunit.vision.rhe;
import com.oplus.appability.impl.AppAbilityBrokerImpl;
import com.oplus.channel.client.utils.Constants;
import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import com.oplus.gallery.framework.abilities.download.IDownloadAbility;
import com.oplus.gallery.framework.abilities.download.ProcessResultCode;
import java.lang.reflect.Type;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: WatermarkDownloadAbilityImpl.kt */
@SourceDebugExtension({"SMAP\nWatermarkDownloadAbilityImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatermarkDownloadAbilityImpl.kt\ncom/oplus/gallery/framework/abilities/watermarkmaster/WatermarkDownloadAbilityImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,354:1\n766#2:355\n857#2,2:356\n1#3:358\n*S KotlinDebug\n*F\n+ 1 WatermarkDownloadAbilityImpl.kt\ncom/oplus/gallery/framework/abilities/watermarkmaster/WatermarkDownloadAbilityImpl\n*L\n172#1:355\n172#1:356,2\n*E\n"})
/* loaded from: classes9.dex */
public final class ypn extends fl implements ika {
    public static String j;
    public static Integer k;
    public final Context b;
    public String d;
    public yla g;
    public h7a h;
    public m7a i;
    public final ypn c = this;
    public final ArrayList<m3j> e = new ArrayList<>();
    public final xzi f = new xzi();

    /* compiled from: WatermarkDownloadAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "ability close";
        }
    }

    /* compiled from: WatermarkDownloadAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Throwable th) {
            super(0);
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getSeriesPopupShowDate] error: " + this.$it;
        }
    }

    public ypn(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = context;
    }

    public static ArrayList Y0(List list) {
        boolean z;
        Date date;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            String e = ((m3j) obj).e();
            Date date2 = new Date();
            boolean z2 = true;
            if (e == null || e.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                Date parse = new SimpleDateFormat("yyyy-MM-dd").parse(e);
                if (parse != null) {
                    date = cj0.b(parse);
                } else {
                    date = null;
                }
                z2 = date2.before(date);
            }
            if (z2) {
                arrayList.add(obj);
            }
        }
        return (ArrayList) CollectionsKt___CollectionsKt.toCollection(arrayList, new ArrayList());
    }

    @Override // com.oplus.aiunit.vision.ika
    public final void C8(boolean z, sa3 sa3) {
        hhd hhd;
        String str;
        boolean z2;
        Intrinsics.checkNotNullParameter(sa3, Constants.METHOD_CALLBACK);
        kg8.c("WatermarkDownloadAbilityImpl", 3, zpn.INSTANCE);
        ihd c = ihd.c();
        String str2 = j;
        ReentrantReadWriteLock reentrantReadWriteLock = c.d;
        if (str2 == null || str2.isEmpty()) {
            hhd = null;
        } else {
            try {
                reentrantReadWriteLock.writeLock().lock();
                hhd = (hhd) c.c.get(str2);
                if (hhd == null) {
                    hhd = (hhd) c.f5500a.get(str2);
                }
            } finally {
                reentrantReadWriteLock.writeLock().unlock();
            }
        }
        if (hhd != null) {
            kg8.c("WatermarkDownloadAbilityImpl", 3, aqn.INSTANCE);
            sa3.invoke((sa3) Boolean.FALSE, (Boolean) new c5i(ProcessResultCode.FAIL_DOWNLOAD_NO_FINISH));
            return;
        }
        Integer num = k;
        if (num != null) {
            int intValue = num.intValue();
            jt5.f6040a.getClass();
            if (jt5.c(intValue) != null) {
                kg8.c("WatermarkDownloadAbilityImpl", 3, bqn.INSTANCE);
                sa3.invoke((sa3) Boolean.FALSE, (Boolean) new c5i(ProcessResultCode.FAIL_DOWNLOAD_NO_FINISH));
                return;
            }
        }
        h7a h7a = this.h;
        if (h7a != null) {
            str = h7a.R6("region", null);
        } else {
            str = null;
        }
        this.d = str;
        kg8.c("WatermarkDownloadAbilityImpl", 3, new cqn(this));
        boolean z3 = rhe.f9484a;
        rhe.a.f9485a.getClass();
        x51 a2 = y51.a(rhe.b());
        if (a2 == null) {
            kg8.s("WatermarkDownloadAbilityImpl", 3, null, eqn.INSTANCE, 4);
            sa3.invoke((sa3) Boolean.FALSE, (Boolean) new c5i(ProcessResultCode.FAIL));
            return;
        }
        String str3 = this.d;
        Context context = this.b;
        y2j y2j = new y2j(context, a2, str3, z);
        boolean z4 = false;
        String str4 = y2j.d;
        if (str4 != null) {
            if (str4.length() == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                z4 = true;
            }
        }
        if (z4) {
            kg8.s("WatermarkDownloadAbilityImpl", 3, null, dqn.INSTANCE, 4);
            sa3.invoke((sa3) Boolean.FALSE, (Boolean) new c5i(ProcessResultCode.FAIL));
            return;
        }
        xpn xpn = new xpn(new fqn(this, sa3));
        did.f3289a.getClass();
        j = did.b(context, xpn, y2j);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x002c, code lost:
        if (r3.k == 1) goto L_0x0030;
     */
    @Override // com.oplus.aiunit.vision.ika
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.l3j D1() {
        /*
            r6 = this;
            com.oplus.aiunit.vision.xzi r6 = r6.f
            r6.getClass()
            java.util.Set r0 = com.oplus.aiunit.vision.xzi.n()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r0 = r0.iterator()
        L_0x0012:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x0036
            java.lang.Object r2 = r0.next()
            r3 = r2
            com.oplus.aiunit.vision.l3j r3 = (com.oplus.aiunit.vision.l3j) r3
            java.lang.String r4 = r3.d
            java.lang.String r5 = r3.e
            boolean r4 = com.oplus.aiunit.vision.xzi.v(r6, r4, r5)
            if (r4 == 0) goto L_0x002f
            int r3 = r3.k
            r4 = 1
            if (r3 != r4) goto L_0x002f
            goto L_0x0030
        L_0x002f:
            r4 = 0
        L_0x0030:
            if (r4 == 0) goto L_0x0012
            r1.add(r2)
            goto L_0x0012
        L_0x0036:
            java.util.Iterator r6 = r1.iterator()
            boolean r0 = r6.hasNext()
            if (r0 != 0) goto L_0x0042
            r6 = 0
            goto L_0x006b
        L_0x0042:
            java.lang.Object r0 = r6.next()
            boolean r1 = r6.hasNext()
            if (r1 != 0) goto L_0x004e
        L_0x004c:
            r6 = r0
            goto L_0x006b
        L_0x004e:
            r1 = r0
            com.oplus.aiunit.vision.l3j r1 = (com.oplus.aiunit.vision.l3j) r1
            java.lang.String r1 = r1.d
        L_0x0053:
            java.lang.Object r2 = r6.next()
            r3 = r2
            com.oplus.aiunit.vision.l3j r3 = (com.oplus.aiunit.vision.l3j) r3
            java.lang.String r3 = r3.d
            int r4 = r1.compareTo(r3)
            if (r4 >= 0) goto L_0x0064
            r0 = r2
            r1 = r3
        L_0x0064:
            boolean r2 = r6.hasNext()
            if (r2 != 0) goto L_0x0053
            goto L_0x004c
        L_0x006b:
            com.oplus.aiunit.vision.l3j r6 = (com.oplus.aiunit.vision.l3j) r6
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ypn.D1():com.oplus.aiunit.vision.l3j");
    }

    @Override // com.oplus.aiunit.vision.fl, com.oplus.aiunit.vision.m3a
    public final void G0(z1a z1a, a2a a2a) {
        Intrinsics.checkNotNullParameter(z1a, "abilityBus");
        Intrinsics.checkNotNullParameter(a2a, "abilityConfig");
        super.G0(z1a, a2a);
        AppAbilityBrokerImpl appAbilityBrokerImpl = (AppAbilityBrokerImpl) z1a;
        this.g = (yla) appAbilityBrokerImpl.c(yla.class);
        this.h = (h7a) appAbilityBrokerImpl.c(h7a.class);
        this.i = (m7a) appAbilityBrokerImpl.c(m7a.class);
    }

    @Override // com.oplus.aiunit.vision.ika
    public final long S7(String str) {
        String str2;
        boolean z;
        Long l;
        long j2;
        Intrinsics.checkNotNullParameter(str, "seriesId");
        m7a m7a = this.i;
        if (m7a != null) {
            str2 = m7a.R6("restrict_watermark_popup_show_date", null);
        } else {
            str2 = null;
        }
        if (str2 == null || str2.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return -1;
        }
        try {
            Result.Companion companion = Result.Companion;
            String str3 = (String) ((HashMap) new Gson().fromJson(str2, (Type) HashMap.class)).get(str);
            if (str3 != null) {
                Intrinsics.checkNotNull(str3);
                j2 = Long.parseLong(str3);
            } else {
                j2 = -1;
            }
            l = Result.m99constructorimpl(Long.valueOf(j2));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            l = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r7 = Result.m102exceptionOrNullimpl(l);
        if (r7 != null) {
            kg8.s("WatermarkDownloadAbilityImpl", 3, null, new b(r7), 4);
        }
        if (Result.m105isFailureimpl(l)) {
            l = -1L;
        }
        return ((Number) l).longValue();
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        kg8.c("WatermarkDownloadAbilityImpl", 3, a.INSTANCE);
    }

    @Override // com.oplus.aiunit.vision.ika
    public final ArrayList e2() {
        List<l3j> m = this.f.m();
        ArrayList arrayList = new ArrayList();
        for (l3j l3j : m) {
            b2j b2j = b2j.f2196a;
            String str = l3j.g;
            b2j.getClass();
            v1j b2 = b2j.b(str);
            if (!(b2 == null || b2.i == 1)) {
                arrayList.add(b2);
            }
        }
        return arrayList;
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x0030 A[SYNTHETIC] */
    @Override // com.oplus.aiunit.vision.ika
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.tzi f5() {
        /*
            r3 = this;
            com.oplus.aiunit.vision.xzi r3 = r3.f
            java.util.List r3 = r3.m()
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.Iterator r3 = r3.iterator()
        L_0x000c:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L_0x002f
            java.lang.Object r0 = r3.next()
            com.oplus.aiunit.vision.l3j r0 = (com.oplus.aiunit.vision.l3j) r0
            com.oplus.aiunit.vision.x1j r1 = com.oplus.aiunit.vision.x1j.f11936a
            java.lang.String r0 = r0.h
            r1.getClass()
            com.oplus.aiunit.vision.tzi r0 = com.oplus.aiunit.vision.x1j.b(r0)
            if (r0 == 0) goto L_0x002b
            int r1 = r0.e
            r2 = 1
            if (r1 != r2) goto L_0x002b
            goto L_0x002c
        L_0x002b:
            r2 = 0
        L_0x002c:
            if (r2 != 0) goto L_0x000c
            goto L_0x0030
        L_0x002f:
            r0 = 0
        L_0x0030:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ypn.f5():com.oplus.aiunit.vision.tzi");
    }

    @Override // com.oplus.aiunit.vision.ika
    public final List<l3j> h7() {
        return this.f.m();
    }

    @Override // com.oplus.aiunit.vision.m3a
    public final AutoCloseable n0() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.ika
    public final void o2(boolean z, nqn nqn) {
        Intrinsics.checkNotNullParameter(nqn, "listener");
        kg8.c("WatermarkDownloadAbilityImpl", 3, iqn.INSTANCE);
        Integer num = k;
        if (num != null) {
            int intValue = num.intValue();
            jt5.f6040a.getClass();
            if (jt5.c(intValue) != null) {
                kg8.c("WatermarkDownloadAbilityImpl", 3, jqn.INSTANCE);
                nqn.c(new c5i(ProcessResultCode.FAIL));
                return;
            }
        }
        jt5 jt5 = jt5.f6040a;
        synchronized (jt5) {
            if (jt5.c.isEmpty()) {
                jt5.d.isEmpty();
            }
        }
        IDownloadAbility.Priority priority = IDownloadAbility.Priority.BACKGROUND;
        Context context = this.b;
        yla yla = this.g;
        ArrayList<m3j> arrayList = this.e;
        tt7 tt7 = new tt7(OplusEnvironment.c(), "watermark_master");
        if (!tt7.e() && !tt7.x()) {
            kg8.s("IRestrictWatermarkDownloadAbility", 3, null, new hka(tt7), 4);
        }
        tt7 tt72 = new tt7(tt7.b, "materia");
        if (!tt72.e() && !tt72.x()) {
            kg8.s("WatermarkDownloadAbilityImpl", 3, null, new kqn(tt72), 4);
        }
        k = jt5.a(priority, nqn, new k3j(context, yla, arrayList, tt72, z), true);
    }

    @Override // com.oplus.aiunit.vision.fl, com.oplus.aiunit.vision.m3a
    public final void s(z1a z1a, a2a a2a) {
        Intrinsics.checkNotNullParameter(z1a, "abilityBus");
        Intrinsics.checkNotNullParameter(a2a, "abilityConfig");
        super.s(z1a, a2a);
        yla yla = this.g;
        if (yla != null) {
            yla.close();
        }
        this.g = null;
        h7a h7a = this.h;
        if (h7a != null) {
            h7a.close();
        }
        this.h = null;
        m7a m7a = this.i;
        if (m7a != null) {
            m7a.close();
        }
        this.i = null;
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x0024 A[Catch: JsonIOException -> 0x001f, TryCatch #0 {JsonIOException -> 0x001f, blocks: (B:7:0x0016, B:15:0x0024, B:16:0x002a, B:17:0x0037, B:19:0x0045), top: B:22:0x0016 }] */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x002a A[Catch: JsonIOException -> 0x001f, TryCatch #0 {JsonIOException -> 0x001f, blocks: (B:7:0x0016, B:15:0x0024, B:16:0x002a, B:17:0x0037, B:19:0x0045), top: B:22:0x0016 }] */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0045 A[Catch: JsonIOException -> 0x001f, TRY_LEAVE, TryCatch #0 {JsonIOException -> 0x001f, blocks: (B:7:0x0016, B:15:0x0024, B:16:0x002a, B:17:0x0037, B:19:0x0045), top: B:22:0x0016 }] */
    /* JADX WARNING: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    @Override // com.oplus.aiunit.vision.ika
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void w6(long r6, java.lang.String r8) {
        /*
            r5 = this;
            java.lang.String r0 = "seriesId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            com.oplus.aiunit.vision.m7a r0 = r5.i
            java.lang.String r1 = "restrict_watermark_popup_show_date"
            r2 = 0
            if (r0 == 0) goto L_0x0013
            java.lang.String r0 = r0.R6(r1, r2)
            goto L_0x0014
        L_0x0013:
            r0 = r2
        L_0x0014:
            if (r0 == 0) goto L_0x0021
            int r3 = r0.length()     // Catch: JsonIOException -> 0x001f
            if (r3 != 0) goto L_0x001d
            goto L_0x0021
        L_0x001d:
            r3 = 0
            goto L_0x0022
        L_0x001f:
            r5 = move-exception
            goto L_0x0052
        L_0x0021:
            r3 = 1
        L_0x0022:
            if (r3 == 0) goto L_0x002a
            java.util.HashMap r0 = new java.util.HashMap     // Catch: JsonIOException -> 0x001f
            r0.<init>()     // Catch: JsonIOException -> 0x001f
            goto L_0x0037
        L_0x002a:
            com.google.gson.Gson r3 = new com.google.gson.Gson     // Catch: JsonIOException -> 0x001f
            r3.<init>()     // Catch: JsonIOException -> 0x001f
            java.lang.Class<java.util.HashMap> r4 = java.util.HashMap.class
            java.lang.Object r0 = r3.fromJson(r0, r4)     // Catch: JsonIOException -> 0x001f
            java.util.HashMap r0 = (java.util.HashMap) r0     // Catch: JsonIOException -> 0x001f
        L_0x0037:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)     // Catch: JsonIOException -> 0x001f
            java.lang.String r6 = java.lang.String.valueOf(r6)     // Catch: JsonIOException -> 0x001f
            r0.put(r8, r6)     // Catch: JsonIOException -> 0x001f
            com.oplus.aiunit.vision.m7a r5 = r5.i     // Catch: JsonIOException -> 0x001f
            if (r5 == 0) goto L_0x005e
            com.google.gson.Gson r6 = new com.google.gson.Gson     // Catch: JsonIOException -> 0x001f
            r6.<init>()     // Catch: JsonIOException -> 0x001f
            java.lang.String r6 = r6.toJson(r0)     // Catch: JsonIOException -> 0x001f
            r5.d0(r1, r6)     // Catch: JsonIOException -> 0x001f
            goto L_0x005e
        L_0x0052:
            com.oplus.aiunit.vision.mqn r6 = new com.oplus.aiunit.vision.mqn
            r6.<init>(r5)
            r5 = 4
            java.lang.String r7 = "WatermarkDownloadAbilityImpl"
            r8 = 3
            com.oplus.aiunit.vision.kg8.s(r7, r8, r2, r6, r5)
        L_0x005e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ypn.w6(long, java.lang.String):void");
    }
}
