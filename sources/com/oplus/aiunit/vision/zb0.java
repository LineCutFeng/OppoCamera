package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.preference.PreferenceManager;
import androidx.webkit.ProxyConfig;
import com.oplus.aiunit.vision.ebi;
import com.oplus.aiunit.vision.ld5;
import com.oplus.aiunit.vision.tg2;
import com.oplus.aiunit.vision.zb0;
import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.oplus.gallery.standard_lib.file.utils.a;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Pattern;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserFactory;

/* compiled from: AlbumAllowListConfig.java */
/* loaded from: classes8.dex */
public final class zb0 extends rk {
    public static final String[] F = {"bucket_id", "media_type", "folder_path", "album_type", "set_order", "fix_show", "merge_flag"};
    public static final Object G = new Object();
    public static final String H = ".SortMergePath/".toLowerCase();
    public static final Pattern I = Pattern.compile("/storage/emulated/\\d+/");
    public static volatile zb0 J;
    public final Context C;
    public Handler D;
    public int z;
    public final HashMap<String, ArrayList<Integer>> j = new HashMap<>();
    public final HashMap<Integer, String> k = new HashMap<>();
    public final HashMap l = new HashMap();
    public final HashMap m = new HashMap();
    public final HashSet n = new HashSet();
    public final HashSet o = new HashSet();
    public final HashSet p = new HashSet();
    public final HashSet q = new HashSet();
    public final HashSet r = new HashSet();
    public final HashSet s = new HashSet();
    public final HashSet t = new HashSet();
    public ArrayList u = new ArrayList();
    public ArrayList v = new ArrayList();
    public final HashSet w = new HashSet();
    public final HashSet x = new HashSet();
    public boolean y = false;
    public ArrayList A = new ArrayList();
    public a[] B = null;
    public boolean E = true;

    /* compiled from: AlbumAllowListConfig.java */
    /* loaded from: classes8.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public String f12915a;
        public int b;
        public int c = 0;
        public int d = -1;
        public int e = 0;
        public String f;

        @NonNull
        public final String toString() {
            StringBuilder sb = new StringBuilder("WhiteListEntry{mData='");
            sb.append(this.f12915a);
            sb.append("', mMediaType=");
            sb.append(this.b);
            sb.append(", mAlbumType=");
            sb.append(this.c);
            sb.append(", mOrder=");
            sb.append(this.d);
            sb.append(", mFixShow=");
            sb.append(this.e);
            sb.append(", mMergeFlag='");
            return vdo.a(sb, this.f, "'}");
        }
    }

    public zb0(Context context) {
        super("album-whitelist", "default_white_bucket_lists_config.xml", "whitelist_version");
        new HashSet();
        this.C = context.getApplicationContext();
        HandlerThread handlerThread = new HandlerThread("white_list_worker", 10);
        handlerThread.start();
        Looper looper = handlerThread.getLooper();
        if (looper != null) {
            this.D = new Handler(looper);
            e();
            s();
            return;
        }
        throw new NullPointerException("initThreadAndHandler, looper is null !");
    }

    public static ArrayList A(XmlPullParser xmlPullParser) {
        ArrayList arrayList = new ArrayList();
        int next = xmlPullParser.next();
        boolean z = false;
        while (next != 1) {
            if (2 != next) {
                if (z && 3 == next && "tagblock".equalsIgnoreCase(xmlPullParser.getName())) {
                    break;
                }
            } else {
                String name = xmlPullParser.getName();
                if ("tagblock".equalsIgnoreCase(name) && "black_bucket_lists_config".equalsIgnoreCase(xmlPullParser.getAttributeValue(null, "name"))) {
                    z = true;
                } else if (z && "seturl".equalsIgnoreCase(name)) {
                    String nextText = xmlPullParser.nextText();
                    if (!TextUtils.isEmpty(nextText)) {
                        arrayList.add(nextText);
                    }
                }
            }
            next = xmlPullParser.next();
        }
        return arrayList;
    }

    public static int B(String str) {
        if (str != null) {
            try {
                return Integer.parseInt(str);
            } catch (NumberFormatException unused) {
                kg8.F("AlbumAllowListConfig", "parserInt, xml wrong!");
            }
        }
        return -99;
    }

    public static Cursor C() {
        ebi.a aVar = new ebi.a();
        aVar.f6623a = 2;
        aVar.b = 1;
        aVar.f = F;
        aVar.g = "is_force = 1";
        aVar.k = "set_order ASC";
        aVar.m = new e93();
        return (Cursor) j35.b.c(new ebi(aVar));
    }

    public static zb0 q() {
        if (J == null) {
            synchronized (zb0.class) {
                if (J == null) {
                    J = new zb0(zt4.f13129a);
                }
            }
        }
        return J;
    }

    public static void t() {
        Throwable th;
        Cursor cursor;
        Exception e;
        String[] strArr = {"bucket_id"};
        HashSet hashSet = new HashSet();
        Cursor cursor2 = null;
        try {
            try {
                ebi.a aVar = new ebi.a();
                aVar.f6623a = 2;
                aVar.b = 2;
                aVar.f = strArr;
                aVar.m = new e93();
                cursor = (Cursor) new ebi(aVar).a();
                if (cursor != null) {
                    try {
                        if (cursor.getCount() > 0) {
                            int columnIndex = cursor.getColumnIndex("bucket_id");
                            while (cursor.moveToNext()) {
                                hashSet.add(Integer.valueOf(cursor.getInt(columnIndex)));
                            }
                        }
                    } catch (Exception e2) {
                        e = e2;
                        cursor2 = cursor;
                        kg8.K("AlbumAllowListConfig", "loadBlackList Exception: ", e);
                        yfa.a(cursor2);
                        synchronized (G) {
                        }
                        return;
                    } catch (Throwable th2) {
                        th = th2;
                        yfa.a(cursor);
                        synchronized (G) {
                        }
                        throw th;
                    }
                }
                yfa.a(cursor);
                synchronized (G) {
                }
            } catch (Exception e3) {
                e = e3;
            }
        } catch (Throwable th3) {
            th = th3;
            cursor = cursor2;
        }
    }

    public static void v(Cursor cursor, String[] strArr, Set set, Set set2, Set set3, Set set4) {
        String string = cursor.getString(2);
        int i = cursor.getInt(1);
        for (String str : strArr) {
            if (string.startsWith(str)) {
                set.add(string.substring(str.length()).toLowerCase());
            }
        }
        if (string != null && string.endsWith(ProxyConfig.MATCH_ALL_SCHEMES)) {
            for (String str2 : strArr) {
                if (string.startsWith(str2)) {
                    String lowerCase = string.substring(str2.length(), string.lastIndexOf("/")).toLowerCase();
                    set4.add(lowerCase);
                    if (i == 1) {
                        set2.add(lowerCase);
                    } else if (i == 2) {
                        set3.add(lowerCase);
                    }
                }
            }
        }
    }

    public static void w(Cursor cursor, ArrayList arrayList, ArrayList arrayList2) {
        int i = cursor.getInt(0);
        int i2 = cursor.getInt(3);
        int i3 = cursor.getInt(4);
        int i4 = cursor.getInt(5);
        String string = cursor.getString(2);
        if (i2 == 0) {
            if (i4 != 0) {
                arrayList2.add(Integer.valueOf(i));
            }
            if (i3 < 5 && i3 > -1) {
                arrayList.add(Integer.valueOf(i));
                return;
            }
            return;
        }
        if (i4 != 0) {
            arrayList2.add(Integer.valueOf(com.oplus.gallery.standard_lib.file.utils.a.e("/" + string)));
        }
        if (i3 > -1 && i4 != 0) {
            arrayList.add(Integer.valueOf(com.oplus.gallery.standard_lib.file.utils.a.e("/" + string)));
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:23:0x00e3, code lost:
        if (new com.oplus.aiunit.vision.h6n(r8).a().intValue() == 0) goto L_0x00f0;
     */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0097 A[Catch: all -> 0x0162, TRY_LEAVE, TryCatch #0 {, blocks: (B:4:0x0004, B:16:0x0085, B:17:0x0091, B:19:0x0097, B:22:0x00aa, B:24:0x00e6, B:28:0x00f3, B:29:0x010a, B:31:0x0110, B:32:0x0152, B:37:0x015e, B:38:0x0161), top: B:41:0x0004, inners: #3 }] */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x0110 A[Catch: all -> 0x0162, TryCatch #0 {, blocks: (B:4:0x0004, B:16:0x0085, B:17:0x0091, B:19:0x0097, B:22:0x00aa, B:24:0x00e6, B:28:0x00f3, B:29:0x010a, B:31:0x0110, B:32:0x0152, B:37:0x015e, B:38:0x0161), top: B:41:0x0004, inners: #3 }] */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x00f3 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x0091 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void D(java.util.Set<java.lang.Integer> r13, int r14) {
        /*
        // Method dump skipped, instructions count: 357
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.zb0.D(java.util.Set, int):void");
    }

    public final void E() {
        synchronized (G) {
            this.x.removeAll(this.v);
            this.w.addAll(this.v);
            kg8.e("AlbumAllowListConfig", "updateUnableDeleteToUserSet, mUserSetToShowBucketIds:" + this.w, null);
            kg8.e("AlbumAllowListConfig", "updateUnableDeleteToUserSet, mUserSetToHideBucketIds:" + this.x, null);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x0032  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0039  */
    /* JADX WARNING: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void F(java.util.HashSet r5, java.lang.Runnable r6) {
        /*
            r4 = this;
            java.lang.Object r0 = com.oplus.aiunit.vision.zb0.G
            monitor-enter(r0)
            java.util.HashSet r1 = r4.x     // Catch: all -> 0x0046
            r1.retainAll(r5)     // Catch: all -> 0x0046
            java.util.HashSet r1 = r4.w     // Catch: all -> 0x0046
            r1.retainAll(r5)     // Catch: all -> 0x0046
            r6.run()     // Catch: all -> 0x0046
            monitor-exit(r0)     // Catch: all -> 0x0046
            com.oplus.aiunit.vision.p0d r6 = com.oplus.aiunit.vision.p0d.c
            boolean r0 = r6.b
            r1 = 0
            if (r0 == 0) goto L_0x002f
            android.content.Context r0 = com.oplus.aiunit.vision.zt4.f13129a
            java.lang.String r2 = "pref_db_migrate_type"
            r3 = -1
            int r0 = com.oplus.aiunit.vision.r0d.a(r0, r2, r3)
            r2 = 4
            r0 = r0 & r2
            r2 = 1
            if (r0 != 0) goto L_0x0029
            r0 = r2
            goto L_0x002a
        L_0x0029:
            r0 = r1
        L_0x002a:
            if (r0 == 0) goto L_0x002f
            r6.b = r1
            goto L_0x0030
        L_0x002f:
            r2 = r1
        L_0x0030:
            if (r2 == 0) goto L_0x0035
            r4.s()
        L_0x0035:
            boolean r6 = r4.E
            if (r6 == 0) goto L_0x0045
            android.os.Handler r6 = r4.D
            com.oplus.aiunit.vision.yb0 r0 = new com.oplus.aiunit.vision.yb0
            r0.<init>(r4, r5, r1)
            r6.post(r0)
            r4.E = r1
        L_0x0045:
            return
        L_0x0046:
            r4 = move-exception
            monitor-exit(r0)     // Catch: all -> 0x0046
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.zb0.F(java.util.HashSet, java.lang.Runnable):void");
    }

    @Override // com.oplus.aiunit.vision.rk
    public final String c() {
        return "AlbumAllowListConfig";
    }

    @Override // com.oplus.aiunit.vision.rk
    public final void d() {
        super.d();
        int i = 0;
        PreferenceManager.getDefaultSharedPreferences(this.C).getInt("root_path_prefix", 0);
        String[] a2 = OplusEnvironment.a();
        StringBuilder sb = new StringBuilder();
        for (String str : a2) {
            sb.append(str);
        }
        String sb2 = sb.toString();
        if (!TextUtils.isEmpty(sb2)) {
            i = sb2.toLowerCase().hashCode();
        }
        this.z = i;
    }

    @Override // com.oplus.aiunit.vision.rk
    public final boolean f() {
        if (!x(a()) || !y(a())) {
            return false;
        }
        return true;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:69:0x0119 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:92:0x0144 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARNING: Unknown variable types count: 1 */
    @Override // com.oplus.aiunit.vision.rk
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean g() {
        /*
        // Method dump skipped, instructions count: 337
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.zb0.g():boolean");
    }

    @Override // com.oplus.aiunit.vision.rk
    public final boolean h() {
        if (!x(b()) || !y(b())) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.rk
    public final boolean m() {
        String[] a2 = OplusEnvironment.a();
        if (a2.length > 0) {
            ld5.a aVar = new ld5.a();
            aVar.f6623a = 2;
            aVar.b = 2;
            aVar.e.put("no-notify", "1");
            aVar.f = "is_force = 1";
            j35.b.b(new ld5(aVar));
            for (String str : a2) {
                ArrayList arrayList = this.A;
                try {
                    tg2.a aVar2 = new tg2.a();
                    aVar2.f6623a = 2;
                    aVar2.e.put("no-notify", "1");
                    aVar2.b = 2;
                    aVar2.f = new s7a(arrayList, str) { // from class: com.oplus.aiunit.vision.wb0
                        public final /* synthetic */ List b;
                        public final /* synthetic */ String c;

                        {
                            this.b = r2;
                            this.c = r3;
                        }

                        @Override // com.oplus.aiunit.vision.s7a
                        public final Object convert(Object obj) {
                            ContentValues contentValues;
                            Void r9 = (Void) obj;
                            zb0.this.getClass();
                            List list = this.b;
                            int size = list.size();
                            ContentValues[] contentValuesArr = new ContentValues[size];
                            for (int i = 0; i < size; i++) {
                                String str2 = (String) list.get(i);
                                if (TextUtils.isEmpty(str2)) {
                                    contentValues = null;
                                } else {
                                    ContentValues contentValues2 = new ContentValues();
                                    String a3 = vdo.a(new StringBuilder(), this.c, str2);
                                    contentValues2.put("bucket_id", Long.valueOf((long) a.e(a3)));
                                    contentValues2.put("is_force", (Integer) 1);
                                    contentValues2.put("folder_path", a3);
                                    contentValues2.put(GalleryOpenProvider.COLUMN_ITEM_MODIFIED, Long.valueOf(System.currentTimeMillis()));
                                    contentValues = contentValues2;
                                }
                                contentValuesArr[i] = contentValues;
                            }
                            return contentValuesArr;
                        }
                    };
                    new tg2(aVar2).a();
                } catch (Exception e) {
                    r6o.a("insert error.", e, "AlbumAllowListConfig", null);
                }
            }
            u7n.b(null, 2, 2);
        }
        String[] a3 = OplusEnvironment.a();
        if (a3.length > 0) {
            ld5.a aVar3 = new ld5.a();
            aVar3.f6623a = 2;
            aVar3.b = 1;
            aVar3.e.put("no-notify", "1");
            aVar3.f = "is_force = 1";
            j35.b.b(new ld5(aVar3));
            for (String str2 : a3) {
                a[] aVarArr = this.B;
                try {
                    tg2.a aVar4 = new tg2.a();
                    aVar4.f6623a = 2;
                    aVar4.e.put("no-notify", "1");
                    aVar4.b = 1;
                    aVar4.f = new s7a(aVarArr, str2) { // from class: com.oplus.aiunit.vision.vb0
                        public final /* synthetic */ zb0.a[] b;
                        public final /* synthetic */ String c;

                        {
                            this.b = r2;
                            this.c = r3;
                        }

                        @Override // com.oplus.aiunit.vision.s7a
                        public final Object convert(Object obj) {
                            ContentValues contentValues;
                            String str3;
                            Void r10 = (Void) obj;
                            zb0.this.getClass();
                            zb0.a[] aVarArr2 = this.b;
                            int length = aVarArr2.length;
                            ContentValues[] contentValuesArr = new ContentValues[length];
                            for (int i = 0; i < length; i++) {
                                zb0.a aVar5 = aVarArr2[i];
                                if (aVar5 == null || aVar5.f12915a == null) {
                                    contentValues = null;
                                } else {
                                    contentValues = new ContentValues();
                                    if (aVar5.c == 0) {
                                        str3 = this.c + aVar5.f12915a;
                                    } else {
                                        str3 = aVar5.f12915a;
                                    }
                                    contentValues.put("bucket_id", Long.valueOf((long) a.e(str3)));
                                    contentValues.put("is_force", (Integer) 1);
                                    contentValues.put("folder_path", str3);
                                    contentValues.put("media_type", Integer.valueOf(aVar5.b));
                                    contentValues.put("album_type", Integer.valueOf(aVar5.c));
                                    contentValues.put("set_order", Integer.valueOf(aVar5.d));
                                    contentValues.put("fix_show", Integer.valueOf(aVar5.e));
                                    contentValues.put("merge_flag", aVar5.f);
                                }
                                contentValuesArr[i] = contentValues;
                            }
                            return contentValuesArr;
                        }
                    };
                    new tg2(aVar4).a();
                } catch (Exception e2) {
                    r6o.a("insert, error:", e2, "AlbumAllowListConfig", null);
                }
            }
            u7n.b(null, 1, 2);
        }
        int i = this.z;
        SharedPreferences.Editor edit = PreferenceManager.getDefaultSharedPreferences(this.C).edit();
        edit.putInt("root_path_prefix", i);
        edit.apply();
        return true;
    }

    public final void o(HashSet hashSet) {
        synchronized (G) {
            this.x.addAll(hashSet);
            this.w.removeAll(hashSet);
        }
        this.D.post(new bg8(3, this, hashSet));
    }

    public final void p(Set<Integer> set) {
        synchronized (G) {
            this.w.addAll(set);
            this.x.removeAll(set);
        }
        this.D.post(new cg8(1, this, set));
    }

    @NonNull
    public final List<Integer> r(Integer num) {
        ArrayList<Integer> arrayList;
        String str = this.k.get(num);
        if (str != null) {
            arrayList = this.j.get(str);
        } else {
            arrayList = null;
        }
        if (arrayList == null) {
            return Collections.emptyList();
        }
        return new ArrayList(arrayList);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: SSATransform
        jadx.core.utils.exceptions.JadxRuntimeException: Not initialized variable reg: 1, insn: 0x007a: MOVE  (r0 I:??[OBJECT, ARRAY]) = (r1 I:??[OBJECT, ARRAY]), block:B:28:0x007a
        	at jadx.core.dex.visitors.ssa.SSATransform.renameVarsInBlock(SSATransform.java:171)
        	at jadx.core.dex.visitors.ssa.SSATransform.renameVariables(SSATransform.java:143)
        	at jadx.core.dex.visitors.ssa.SSATransform.process(SSATransform.java:60)
        	at jadx.core.dex.visitors.ssa.SSATransform.visit(SSATransform.java:41)
        */
    public final void s() {
        /*
            r7 = this;
            r0 = 0
            com.oplus.aiunit.vision.ebi$a r1 = new com.oplus.aiunit.vision.ebi$a     // Catch: Exception -> 0x0067, all -> 0x0065
            r1.<init>()     // Catch: Exception -> 0x0067, all -> 0x0065
            r2 = 0
            r1.f6623a = r2     // Catch: Exception -> 0x0067, all -> 0x0065
            r3 = 16
            r1.b = r3     // Catch: Exception -> 0x0067, all -> 0x0065
            r3 = 2
            java.lang.String[] r3 = new java.lang.String[r3]     // Catch: Exception -> 0x0067, all -> 0x0065
            java.lang.String r4 = "bucket_id"
            r3[r2] = r4     // Catch: Exception -> 0x0067, all -> 0x0065
            java.lang.String r4 = "attribute"
            r5 = 1
            r3[r5] = r4     // Catch: Exception -> 0x0067, all -> 0x0065
            r1.f = r3     // Catch: Exception -> 0x0067, all -> 0x0065
            com.oplus.aiunit.vision.e93 r3 = new com.oplus.aiunit.vision.e93     // Catch: Exception -> 0x0067, all -> 0x0065
            r3.<init>()     // Catch: Exception -> 0x0067, all -> 0x0065
            r1.m = r3     // Catch: Exception -> 0x0067, all -> 0x0065
            com.oplus.aiunit.vision.ebi r3 = new com.oplus.aiunit.vision.ebi     // Catch: Exception -> 0x0067, all -> 0x0065
            r3.<init>(r1)     // Catch: Exception -> 0x0067, all -> 0x0065
            com.oplus.aiunit.vision.j35 r1 = com.oplus.aiunit.vision.j35.b     // Catch: Exception -> 0x0067, all -> 0x0065
            java.lang.Object r1 = r1.c(r3)     // Catch: Exception -> 0x0067, all -> 0x0065
            android.database.Cursor r1 = (android.database.Cursor) r1     // Catch: Exception -> 0x0067, all -> 0x0065
            if (r1 == 0) goto L_0x0072
            int r0 = r1.getCount()     // Catch: Exception -> 0x0063, all -> 0x0079
            if (r0 <= 0) goto L_0x0072
            java.lang.Object r0 = com.oplus.aiunit.vision.zb0.G     // Catch: Exception -> 0x0063, all -> 0x0079
            monitor-enter(r0)     // Catch: Exception -> 0x0063, all -> 0x0079
        L_0x003a:
            boolean r3 = r1.moveToNext()     // Catch: all -> 0x0060
            if (r3 == 0) goto L_0x005e
            int r3 = r1.getInt(r2)     // Catch: all -> 0x0060
            int r4 = r1.getInt(r5)     // Catch: all -> 0x0060
            if (r4 != r5) goto L_0x0054
            java.util.HashSet r4 = r7.w     // Catch: all -> 0x0060
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch: all -> 0x0060
            r4.add(r3)     // Catch: all -> 0x0060
            goto L_0x003a
        L_0x0054:
            java.util.HashSet r4 = r7.x     // Catch: all -> 0x0060
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch: all -> 0x0060
            r4.add(r3)     // Catch: all -> 0x0060
            goto L_0x003a
        L_0x005e:
            monitor-exit(r0)     // Catch: all -> 0x0060
            goto L_0x0072
        L_0x0060:
            r2 = move-exception
            monitor-exit(r0)     // Catch: all -> 0x0060
            throw r2     // Catch: Exception -> 0x0063, all -> 0x0079
        L_0x0063:
            r0 = move-exception
            goto L_0x006b
        L_0x0065:
            r7 = move-exception
            goto L_0x007b
        L_0x0067:
            r1 = move-exception
            r6 = r1
            r1 = r0
            r0 = r6
        L_0x006b:
            java.lang.String r2 = "AlbumAllowListConfig"
            java.lang.String r3 = "initializeUserSet, Exception: "
            com.oplus.aiunit.vision.kg8.K(r2, r3, r0)     // Catch: all -> 0x0079
        L_0x0072:
            com.oplus.aiunit.vision.yfa.a(r1)
            r7.E()
            return
        L_0x0079:
            r7 = move-exception
            r0 = r1
        L_0x007b:
            com.oplus.aiunit.vision.yfa.a(r0)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.zb0.s():void");
    }

    public final void u(Cursor cursor, String[] strArr) {
        String str;
        String string = cursor.getString(6);
        if (string != null) {
            int i = 0;
            int i2 = cursor.getInt(0);
            odc odc = new odc(2);
            HashMap<String, ArrayList<Integer>> hashMap = this.j;
            ArrayList<Integer> computeIfAbsent = hashMap.computeIfAbsent(string, odc);
            computeIfAbsent.add(Integer.valueOf(i2));
            hashMap.put(string, computeIfAbsent);
            this.k.put(Integer.valueOf(i2), string);
            String string2 = cursor.getString(2);
            if (!TextUtils.isEmpty(string2) && !string2.toLowerCase().contains(H)) {
                int length = strArr.length;
                while (true) {
                    if (i >= length) {
                        str = null;
                        break;
                    }
                    String str2 = strArr[i];
                    if (string2.startsWith(str2)) {
                        str = string2.substring(str2.length());
                        break;
                    }
                    i++;
                }
                if (!TextUtils.isEmpty(str)) {
                    ((Set) this.l.computeIfAbsent(string, new pdc(2))).add(str);
                    this.m.put(str.toLowerCase(), string);
                }
            }
        }
    }

    public final boolean x(InputStream inputStream) {
        try {
            try {
                XmlPullParser newPullParser = XmlPullParserFactory.newInstance().newPullParser();
                newPullParser.setInput(inputStream, null);
                this.A = A(newPullParser);
                kg8.e("AlbumAllowListConfig", "parseBlackList, mBlackList=\n" + this.A, null);
                yfa.a(inputStream);
                return true;
            } catch (Exception e) {
                kg8.o("AlbumAllowListConfig", "parseBlackList, error: ", e);
                yfa.a(inputStream);
                return false;
            }
        } catch (Throwable th) {
            yfa.a(inputStream);
            throw th;
        }
    }

    public final boolean y(InputStream inputStream) {
        boolean z = false;
        try {
            XmlPullParser newPullParser = XmlPullParserFactory.newInstance().newPullParser();
            newPullParser.setInput(inputStream, null);
            this.B = z(newPullParser);
            kg8.d("AlbumAllowListConfig", "parseWhiteList, mWhiteList=\n" + Arrays.toString(this.B));
            a[] aVarArr = this.B;
            if (aVarArr != null) {
                if (aVarArr.length > 0) {
                    z = true;
                }
            }
            return z;
        } catch (Exception e) {
            kg8.o("AlbumAllowListConfig", "parseWhiteList, error: ", e);
            return false;
        } finally {
            yfa.a(inputStream);
        }
    }

    public final a[] z(XmlPullParser xmlPullParser) {
        a aVar;
        ArrayList arrayList = new ArrayList();
        int next = xmlPullParser.next();
        boolean z = false;
        while (next != 1) {
            if (2 != next) {
                if (3 == next && z && "tagblock".equals(xmlPullParser.getName())) {
                    break;
                }
            } else {
                String name = xmlPullParser.getName();
                if ("tagblock".equals(name)) {
                    if ("white_bucket_lists_config".equalsIgnoreCase(xmlPullParser.getAttributeValue(null, "name"))) {
                        this.y = "0".equals(xmlPullParser.getAttributeValue(null, "mediatypeswitch"));
                        z = true;
                    }
                } else if (z && "whiteset".equalsIgnoreCase(name)) {
                    int B = B(xmlPullParser.getAttributeValue(null, "albumType"));
                    int B2 = B(xmlPullParser.getAttributeValue(null, "mediaType"));
                    int B3 = B(xmlPullParser.getAttributeValue(null, "order"));
                    int B4 = B(xmlPullParser.getAttributeValue(null, "fixShow"));
                    if (B2 == -99) {
                        B2 = 3;
                    }
                    int i = B2 & 3;
                    a aVar2 = new a();
                    if (B == -99) {
                        B = 0;
                    }
                    aVar2.c = B;
                    aVar2.b = i;
                    if (B3 == -99) {
                        B3 = -1;
                    }
                    aVar2.d = B3;
                    if (B4 == -99) {
                        B4 = 0;
                    }
                    aVar2.e = B4;
                    int i2 = 0;
                    while (true) {
                        int next2 = xmlPullParser.next();
                        if (3 != next2 || !"whiteset".equalsIgnoreCase(xmlPullParser.getName())) {
                            if (2 == next2 && "seturl".equals(xmlPullParser.getName())) {
                                i2++;
                                if (i2 == 2) {
                                    if (!arrayList.isEmpty()) {
                                        aVar = (a) arrayList.get(arrayList.size() - 1);
                                    } else {
                                        aVar = null;
                                    }
                                    if (aVar != null) {
                                        String str = aVar.f12915a;
                                        aVar2.f = str;
                                        aVar.f = str;
                                    }
                                }
                                String nextText = xmlPullParser.nextText();
                                if (nextText != null) {
                                    a aVar3 = new a();
                                    aVar3.c = aVar2.c;
                                    aVar3.b = aVar2.b;
                                    aVar3.d = aVar2.d;
                                    aVar3.e = aVar2.e;
                                    aVar3.f = aVar2.f;
                                    aVar3.f12915a = nextText;
                                    arrayList.add(aVar3);
                                }
                            }
                        }
                    }
                }
            }
            next = xmlPullParser.next();
        }
        SharedPreferences.Editor edit = PreferenceManager.getDefaultSharedPreferences(this.C).edit();
        edit.putBoolean("media_type_switch", !this.y);
        edit.apply();
        return (a[]) arrayList.toArray(new a[0]);
    }
}
