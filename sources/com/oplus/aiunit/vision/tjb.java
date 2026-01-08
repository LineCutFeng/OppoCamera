package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.util.Pair;
import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.regex.Pattern;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;

/* compiled from: LabelSearchEngine.java */
/* loaded from: classes8.dex */
public final class tjb {
    public static final char[] f = {' ', FileHighlighter.PARAMS_DIVIDER, 12288, 65292};
    public static final HashMap<Integer, String> g = new HashMap<>();
    public static volatile tjb h;
    public bw8<akb> d;

    /* renamed from: a  reason: collision with root package name */
    public final HashSet f10374a = new HashSet();
    public boolean e = false;
    public final mjb b = new mjb();
    public final vhb c = new vhb();

    /* compiled from: LabelSearchEngine.java */
    /* loaded from: classes8.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public HashMap<String, List<String>> f10375a = null;
        public ArrayList b = null;
        public ArrayList c = null;
        public ArrayList d = null;
    }

    /* compiled from: LabelSearchEngine.java */
    /* loaded from: classes8.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public final ArrayList f10376a = new ArrayList();
        public boolean b = false;
        public String c;
    }

    public static void a(a aVar, akb akb, HashSet hashSet) {
        Set<Integer> set = akb.d;
        if (!set.isEmpty()) {
            for (Integer num : set) {
                if (hashSet.contains(num)) {
                    int intValue = num.intValue();
                    if (aVar.c == null) {
                        aVar.c = new ArrayList();
                    }
                    aVar.c.add(Integer.valueOf(intValue));
                }
            }
        }
    }

    public static b c(akb akb) {
        b bVar = new b();
        String str = akb.f;
        ArrayList arrayList = new ArrayList();
        boolean equals = "-1".equals(str);
        HashMap<Integer, String> hashMap = g;
        String str2 = akb.c;
        if (!equals) {
            ArrayList b2 = ew7.b(str);
            if (b2 != null && !b2.isEmpty()) {
                arrayList.add(b2);
                Iterator it = b2.iterator();
                while (it.hasNext()) {
                    Integer num = (Integer) it.next();
                    if (!hashMap.containsKey(num)) {
                        hashMap.put(num, str2);
                    }
                }
            }
        } else {
            int i = akb.f1964a;
            arrayList.add(Arrays.asList(Integer.valueOf(i)));
            hashMap.put(Integer.valueOf(i), str2);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        bVar.f10376a.addAll(d(arrayList));
        bVar.c = str2;
        return bVar;
    }

    public static ArrayList d(ArrayList arrayList) {
        int i;
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        int i2 = 1;
        int i3 = 1;
        while (it.hasNext()) {
            i3 *= ((List) it.next()).size();
        }
        String[] strArr = new String[i3];
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            List<Integer> list = (List) it2.next();
            i2 *= list.size();
            int i4 = i3 / i2;
            int size = i3 / (list.size() * i4);
            int i5 = 0;
            int i6 = 0;
            for (Integer num : list) {
                for (int i7 = 0; i7 < size; i7++) {
                    if (i5 == list.size()) {
                        i5 = 0;
                    }
                    int i8 = 0;
                    while (i8 < i4) {
                        String valueOf = String.valueOf(list.get(i5));
                        if (strArr[i6] == null) {
                            strArr[i6] = valueOf;
                            i = i2;
                        } else {
                            i = i2;
                            strArr[i6] = sd5.a(new StringBuilder(), strArr[i6], FileHighlighter.PARAMS_DIVIDER, valueOf);
                        }
                        i6++;
                        i8++;
                        i2 = i;
                    }
                    i5++;
                }
            }
        }
        for (String str : Arrays.asList(strArr)) {
            ArrayList b2 = ew7.b(str);
            if (b2 != null) {
                arrayList2.add(b2);
            }
        }
        return arrayList2;
    }

    public static tjb f() {
        if (h == null) {
            synchronized (tjb.class) {
                if (h == null) {
                    h = new tjb();
                }
            }
        }
        return h;
    }

    public static Pair n(String str) {
        boolean z;
        boolean z2;
        nca nca = new nca(str);
        try {
            nca.a();
            synchronized (nca) {
                try {
                    nca.f7535a.close();
                } catch (IOException e) {
                    kg8.o("IKSegmenter", "close", e);
                }
            }
            ArrayList arrayList = nca.e;
            if (arrayList != null && !arrayList.isEmpty()) {
                ArrayList arrayList2 = nca.e;
                synchronized (nca) {
                    z = nca.b.j;
                }
                if (!z) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                return new Pair(arrayList2, Boolean.valueOf(z2));
            }
            return null;
        } catch (IOException e2) {
            kg8.o("LabelSearchEngine", "splitByDictionary IOException is " + e2, null);
            return null;
        }
    }

    public static int o(String str) {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            kg8.I("LabelSearchEngine", "tryParseInt string : " + str);
            return -1;
        }
    }

    public final b b(List<String> list, boolean z) {
        akb akb;
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        boolean z2 = true;
        b bVar = null;
        boolean z3 = true;
        for (String str : list) {
            bw8<akb> bw8 = this.d;
            if (bw8 != null) {
                akb = bw8.a(str);
            } else {
                akb = null;
            }
            if (akb != null) {
                if (bVar == null) {
                    bVar = new b();
                }
                sb.append(akb.c + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR);
                String str2 = akb.f;
                boolean equals = "-1".equals(str2);
                HashMap<Integer, String> hashMap = g;
                if (!equals) {
                    ArrayList b2 = ew7.b(str2);
                    if (b2 != null && !b2.isEmpty()) {
                        arrayList.add(b2);
                        Iterator it = b2.iterator();
                        while (it.hasNext()) {
                            Integer num = (Integer) it.next();
                            if (!hashMap.containsKey(num)) {
                                hashMap.put(num, str);
                            }
                        }
                    }
                } else {
                    int i = akb.f1964a;
                    if (i != -1) {
                        arrayList.add(Arrays.asList(Integer.valueOf(i)));
                        hashMap.put(Integer.valueOf(i), str);
                    }
                }
            }
            z3 = false;
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        if (bVar != null) {
            bVar.f10376a.addAll(d(arrayList));
            if (z && z3) {
                z2 = false;
            }
            bVar.b = z2;
            bVar.c = sb.toString().trim();
        }
        return bVar;
    }

    public final synchronized void e() {
        boolean z;
        if (this.d != null && this.e) {
            this.e = false;
            this.f10374a.clear();
            Collection<akb> values = this.d.b.values();
            Intrinsics.checkNotNullExpressionValue(values, "<get-values>(...)");
            if (!values.isEmpty()) {
                for (akb akb : values) {
                    int i = akb.f1964a;
                    Iterator<akb> it = values.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z = false;
                            break;
                        }
                        akb next = it.next();
                        if (next.f1964a != i && next.e.contains(Integer.valueOf(i))) {
                            z = true;
                            break;
                        }
                    }
                    if (!z) {
                        this.f10374a.add(Integer.valueOf(i));
                    }
                }
            }
        }
    }

    public final synchronized int g(String str) {
        akb a2;
        bw8<akb> bw8 = this.d;
        int i = -1;
        if (bw8 == null || (a2 = bw8.a(str)) == null) {
            return -1;
        }
        try {
            i = Integer.parseInt((String) ew7.a(a2.f, FileHighlighter.PARAMS_DIVIDER).get(0));
        } catch (NumberFormatException e) {
            kg8.o("LabelSearchEngine", "getLabelSynonymId failed ", e);
        }
        return i;
    }

    public final synchronized void h(Context context, boolean z) {
        qi8.d("LabelSearchEngine.internalLoadDictionary");
        long currentTimeMillis = System.currentTimeMillis();
        Pattern pattern = xij.f12138a;
        SharedPreferences sharedPreferences = context.getSharedPreferences("pref_search", 0);
        if (sharedPreferences.getBoolean("is_local_parse_prior", false) || !uhb.h(context)) {
            if (sharedPreferences.getBoolean("has_cloud_sync", false)) {
                uhb.c();
            }
            l(this.b.s(context));
            zhb.j(false);
        } else {
            i(context, sharedPreferences, z);
        }
        kg8.F("LabelSearchEngine", "internalLoadDictionary end, cost time is " + (System.currentTimeMillis() - currentTimeMillis));
        qi8.g();
    }

    public final void i(Context context, SharedPreferences sharedPreferences, boolean z) {
        boolean z2;
        int i;
        int i2 = sharedPreferences.getInt("backup_local_label_state", -1);
        if (i2 == 0) {
            try {
                uhb.d(11);
            } catch (Exception e) {
                mq1.b("deleteLocalBackupLabelDB, Exception = ", e, "LabelCloudHelper", null);
            }
            kg8.F("LabelCloudHelper", "deleteLocalBackupLabelDB, count is 0");
        }
        bw8<akb> s = this.b.s(context);
        bw8<akb> n = this.c.n(context);
        kg8.f("LabelSearchEngine", null, new Function0(i2, n) { // from class: com.oplus.aiunit.vision.sjb

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ int f9955a;
            public final /* synthetic */ bw8 b;

            {
                this.f9955a = r1;
                this.b = r2;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return "loadCloudDictionaryAndUpdateDb, backupState is " + this.f9955a + ",cloudTrie=" + this.b;
            }
        });
        try {
            Cursor cursor = (Cursor) j35.b.c(uhb.g(11, m65.l()));
            if (cursor == null || !cursor.moveToNext()) {
                i = 0;
            } else {
                i = cursor.getInt(0);
            }
            if (i > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (cursor != null) {
                cursor.close();
            }
        } catch (Exception e2) {
            mq1.b("hasDataInBackupCloudDB, Exception = ", e2, "LabelCloudHelper", null);
            z2 = false;
        }
        y41 y41 = y41.f12395a;
        if (z2) {
            l(s);
            zhb.j(false);
            if (n == null) {
                return;
            }
            if (z) {
                kg8.F("LabelCloudHelper", "updateBackupDBInBackground");
                BuildersKt.launch(y41, Dispatchers.getIO(), CoroutineStart.DEFAULT, new Function2(context) { // from class: com.oplus.aiunit.vision.phb

                    /* renamed from: a  reason: collision with root package name */
                    public final /* synthetic */ Context f8507a;

                    {
                        this.f8507a = r1;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Continuation continuation = (Continuation) obj2;
                        if (!CoroutineScopeKt.isActive((CoroutineScope) obj)) {
                            return null;
                        }
                        uhb.j(this.f8507a);
                        return null;
                    }
                });
                return;
            }
            uhb.j(context);
        } else if (!sharedPreferences.getBoolean("has_cloud_sync", false)) {
            if (n != null) {
                if (z) {
                    kg8.F("LabelCloudHelper", "fillBackupDBInBackground");
                    BuildersKt.launch(y41, Dispatchers.getIO(), CoroutineStart.DEFAULT, new Function2(context) { // from class: com.oplus.aiunit.vision.qhb

                        /* renamed from: a  reason: collision with root package name */
                        public final /* synthetic */ Context f8993a;

                        {
                            this.f8993a = r1;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Continuation continuation = (Continuation) obj2;
                            if (!CoroutineScopeKt.isActive((CoroutineScope) obj)) {
                                return null;
                            }
                            uhb.e(this.f8993a);
                            return null;
                        }
                    });
                } else {
                    uhb.e(context);
                }
            }
            l(s);
            zhb.j(false);
        } else if (n != null) {
            l(n);
            zhb.j(true);
        } else {
            uhb.c();
            l(s);
            zhb.j(false);
        }
    }

    public final synchronized void j(Context context, boolean z) {
        if (context == null) {
            kg8.o("LabelSearchEngine", "loadDictionary context is null", null);
        } else if (z || !zhb.g) {
            h(context, true);
            boolean g2 = xxb.g(context);
            ArrayList arrayList = zhb.f13002a;
            kg8.d("LabelDictionary", "setDefaultEnglish, isEnUs = " + g2);
            zhb.m = g2;
        } else {
            kg8.e("LabelSearchEngine", "loadDictionary, dic has loaded, return", null);
        }
    }

    public final synchronized void k(Context context) {
        if (zhb.h()) {
            kg8.e("LabelSearchEngine", "loadEnglishDictionary, english dic is not loaded, start loading", null);
            Pattern pattern = xij.f12138a;
            if (context.getSharedPreferences("pref_search", 0).getBoolean("is_local_parse_prior", false) || !uhb.h(context)) {
                new y87().s(context);
                zhb.k(false);
            } else {
                new s87().n(context);
                zhb.k(true);
            }
        }
        boolean g2 = xxb.g(context);
        kg8.d("LabelDictionary", "setDefaultEnglish, isEnUs = " + g2);
        zhb.m = g2;
    }

    public final synchronized void l(bw8<akb> bw8) {
        this.e = true;
        this.d = bw8;
    }

    /* JADX WARNING: Removed duplicated region for block: B:133:0x0250  */
    /* JADX WARNING: Removed duplicated region for block: B:143:0x0276  */
    /* JADX WARNING: Removed duplicated region for block: B:145:0x0279 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x008c A[Catch: all -> 0x0283, TryCatch #0 {, blocks: (B:4:0x0005, B:5:0x001c, B:7:0x0022, B:8:0x0032, B:10:0x0037, B:14:0x0042, B:16:0x0049, B:19:0x0055, B:21:0x005d, B:22:0x0068, B:24:0x006e, B:28:0x0085, B:30:0x008c, B:32:0x0092, B:33:0x0097, B:37:0x00a1, B:39:0x00b1, B:45:0x00c0, B:46:0x00ca, B:47:0x00cc, B:50:0x00d3, B:52:0x00d7, B:54:0x00e0, B:56:0x00e6, B:57:0x00ea, B:59:0x00f0, B:61:0x00f6, B:62:0x00fa, B:64:0x0100, B:66:0x0114, B:67:0x0118, B:69:0x011e, B:70:0x0124, B:72:0x012a, B:73:0x0138, B:75:0x013e, B:76:0x014c, B:78:0x0152, B:80:0x016e, B:85:0x017d, B:92:0x018c, B:93:0x0190, B:95:0x01a1, B:97:0x01b0, B:99:0x01b8, B:101:0x01c2, B:102:0x01c9, B:104:0x01d3, B:106:0x01e2, B:108:0x01e8, B:110:0x01ed, B:112:0x01f4, B:114:0x01fa, B:116:0x0209, B:119:0x0219, B:121:0x0221, B:122:0x0225, B:124:0x022b, B:126:0x0237, B:128:0x023b, B:129:0x0242, B:137:0x0259, B:138:0x025f, B:141:0x026a, B:146:0x027b), top: B:153:0x0005 }] */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x0097 A[Catch: all -> 0x0283, TRY_LEAVE, TryCatch #0 {, blocks: (B:4:0x0005, B:5:0x001c, B:7:0x0022, B:8:0x0032, B:10:0x0037, B:14:0x0042, B:16:0x0049, B:19:0x0055, B:21:0x005d, B:22:0x0068, B:24:0x006e, B:28:0x0085, B:30:0x008c, B:32:0x0092, B:33:0x0097, B:37:0x00a1, B:39:0x00b1, B:45:0x00c0, B:46:0x00ca, B:47:0x00cc, B:50:0x00d3, B:52:0x00d7, B:54:0x00e0, B:56:0x00e6, B:57:0x00ea, B:59:0x00f0, B:61:0x00f6, B:62:0x00fa, B:64:0x0100, B:66:0x0114, B:67:0x0118, B:69:0x011e, B:70:0x0124, B:72:0x012a, B:73:0x0138, B:75:0x013e, B:76:0x014c, B:78:0x0152, B:80:0x016e, B:85:0x017d, B:92:0x018c, B:93:0x0190, B:95:0x01a1, B:97:0x01b0, B:99:0x01b8, B:101:0x01c2, B:102:0x01c9, B:104:0x01d3, B:106:0x01e2, B:108:0x01e8, B:110:0x01ed, B:112:0x01f4, B:114:0x01fa, B:116:0x0209, B:119:0x0219, B:121:0x0221, B:122:0x0225, B:124:0x022b, B:126:0x0237, B:128:0x023b, B:129:0x0242, B:137:0x0259, B:138:0x025f, B:141:0x026a, B:146:0x027b), top: B:153:0x0005 }] */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x011e A[Catch: all -> 0x0283, TryCatch #0 {, blocks: (B:4:0x0005, B:5:0x001c, B:7:0x0022, B:8:0x0032, B:10:0x0037, B:14:0x0042, B:16:0x0049, B:19:0x0055, B:21:0x005d, B:22:0x0068, B:24:0x006e, B:28:0x0085, B:30:0x008c, B:32:0x0092, B:33:0x0097, B:37:0x00a1, B:39:0x00b1, B:45:0x00c0, B:46:0x00ca, B:47:0x00cc, B:50:0x00d3, B:52:0x00d7, B:54:0x00e0, B:56:0x00e6, B:57:0x00ea, B:59:0x00f0, B:61:0x00f6, B:62:0x00fa, B:64:0x0100, B:66:0x0114, B:67:0x0118, B:69:0x011e, B:70:0x0124, B:72:0x012a, B:73:0x0138, B:75:0x013e, B:76:0x014c, B:78:0x0152, B:80:0x016e, B:85:0x017d, B:92:0x018c, B:93:0x0190, B:95:0x01a1, B:97:0x01b0, B:99:0x01b8, B:101:0x01c2, B:102:0x01c9, B:104:0x01d3, B:106:0x01e2, B:108:0x01e8, B:110:0x01ed, B:112:0x01f4, B:114:0x01fa, B:116:0x0209, B:119:0x0219, B:121:0x0221, B:122:0x0225, B:124:0x022b, B:126:0x0237, B:128:0x023b, B:129:0x0242, B:137:0x0259, B:138:0x025f, B:141:0x026a, B:146:0x027b), top: B:153:0x0005 }] */
    /* JADX WARNING: Removed duplicated region for block: B:91:0x018a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized com.oplus.aiunit.vision.tjb.a m(java.lang.String r20, java.util.HashMap<java.lang.Integer, java.util.HashSet<java.lang.Integer>> r21) {
        /*
        // Method dump skipped, instructions count: 646
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.tjb.m(java.lang.String, java.util.HashMap):com.oplus.aiunit.vision.tjb$a");
    }
}
