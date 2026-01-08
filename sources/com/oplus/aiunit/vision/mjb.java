package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.AssetManager;
import android.content.res.Resources;
import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.akb;
import com.oplus.aiunit.vision.ebi;
import com.oplus.aiunit.vision.ld5;
import com.oplus.aiunit.vision.tg2;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* compiled from: LabelLocalParser.java */
/* loaded from: classes8.dex */
public class mjb extends en {
    public static final /* synthetic */ int b = 0;

    /* renamed from: a  reason: collision with root package name */
    public final Object f7204a = new Object();

    public static String n(int i, int i2, long j, boolean z) {
        StringBuilder a2 = be8.a("loadDicFromDB,dicType=", i, ",cost :");
        kg8 kg8 = kg8.f6299a;
        a2.append(System.currentTimeMillis() - j);
        a2.append(",isOk=");
        a2.append(z);
        a2.append(",size=");
        a2.append(i2);
        return a2.toString();
    }

    @Override // com.oplus.aiunit.vision.en
    public final InputStream d(Context context) {
        InputStream inputStream;
        try {
            AssetManager assets = context.getAssets();
            inputStream = assets.open("label" + tt7.c + "label_diff.dic");
        } catch (IOException e) {
            String g = g();
            kg8.n(g, "getLabelListDiffInputStream exception:" + e);
            inputStream = null;
        }
        String g2 = g();
        kg8.d(g2, "getLabelListDiffInputStream is=" + inputStream);
        return inputStream;
    }

    @Override // com.oplus.aiunit.vision.en
    public String f(Context context, int i, String str) {
        try {
            String str2 = "common_image_label_" + i;
            Resources resources = context.getResources();
            int identifier = resources.getIdentifier(str2, "string", context.getPackageName());
            if (identifier > 0) {
                return resources.getString(identifier);
            }
        } catch (Resources.NotFoundException unused) {
        }
        return str;
    }

    @Override // com.oplus.aiunit.vision.en
    @NonNull
    public String g() {
        return "LDic_LabelLocalParser";
    }

    @Override // com.oplus.aiunit.vision.en
    public final void j(int i) {
        zhb.i = i;
    }

    public final boolean o(int i, Boolean bool) {
        String str;
        try {
            ld5.a aVar = new ld5.a();
            aVar.f6623a = 2;
            aVar.b = 8;
            if (bool.booleanValue()) {
                str = "1";
            } else {
                str = "0";
            }
            aVar.e.put("no-notify", str);
            aVar.f = "dic_type = " + i;
            int intValue = aVar.a().a().intValue();
            kg8.f(g(), null, new Function0(i, intValue) { // from class: com.oplus.aiunit.vision.bjb

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ int f2392a;
                public final /* synthetic */ int b;

                {
                    this.f2392a = r1;
                    this.b = r2;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return "deleteDicFromDB dicType=" + this.f2392a + " delCount=" + this.b;
                }
            });
            if (intValue > 0) {
                return true;
            }
            return false;
        } catch (Exception e) {
            kg8.q(g(), e, new Function0(i) { // from class: com.oplus.aiunit.vision.cjb

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ int f2813a;

                {
                    this.f2813a = r1;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return cic.a(new StringBuilder("deleteDicFromDB dicType="), this.f2813a, ", error:");
                }
            });
            return false;
        }
    }

    public final String p(Context context) {
        String[] list;
        StringBuilder sb = new StringBuilder("label");
        try {
            list = context.getAssets().list("label");
        } catch (Exception e) {
            String g = g();
            kg8.I(g, "getDefaultLabelListDic, Exception = " + e);
        }
        if (!(list == null || list.length == 0)) {
            String b2 = b(context, list);
            if (b2 != null) {
                sb.append(tt7.c);
                sb.append(b2);
                return sb.toString();
            }
            kg8.d(g(), "getDefaultLabelListDic  did not find any dic file");
            return sb.toString();
        }
        kg8.d(g(), "getDefaultLabelListDic, dictNames is null!");
        return sb.toString();
    }

    public String q(Context context) {
        return en.e(xxb.a(context));
    }

    public final tt7 r(Context context, tt7 tt7, String str) {
        boolean z;
        tt7 tt72 = new tt7(str);
        if (!tt72.e()) {
            if (!tt72.w()) {
                kg8.K(g(), "getUpdateLabelListFile, failed to mkdir!", null);
                return null;
            }
            try {
                pv7.A(tt7.o(), str);
                z = true;
            } catch (Exception unused) {
                kg8.K(g(), "getUpdateLabelListFile, failed to unZipFolder!", null);
                z = false;
            }
            if (!z) {
                if (!tt72.d()) {
                    kg8.K(g(), "getUpdateLabelListFile, failed to delete labelDirFile!", null);
                }
                return null;
            }
        }
        if (!tt72.p()) {
            String g = g();
            kg8.K(g, "getUpdateLabelListFile, dict directory don't exist, labelDirPath is " + str, null);
            return null;
        }
        String[] list = tt72.b.list();
        if (list == null || list.length == 0) {
            kg8.e(g(), "getUpdateLabelListFile, dictNames is null!", null);
            return null;
        }
        String b2 = b(context, list);
        if (b2 != null) {
            return new tt7(str, b2);
        }
        kg8.e(g(), "getUpdateLabelListFile, not find cloud dict!", null);
        return null;
    }

    public bw8<akb> s(@NonNull Context context) {
        String str;
        boolean z;
        k71.f().getClass();
        int e = k71.e(context, "label_list_default_version");
        SharedPreferences f = r8j.f(context, "pref_component");
        boolean z2 = !(this instanceof y87);
        String str2 = "sysDicVersion";
        if (z2) {
            str = str2;
        } else {
            str = "engDicVersion";
        }
        int i = f.getInt(str, -1);
        bw8<akb> bw8 = new bw8<>();
        qi8.d(g() + ":load");
        if (z2) {
            gi5 a2 = gi5.a();
            a2.getClass();
            a2.f4593a = new fi5(0);
            zhb.c.clear();
            zhb.e.clear();
            String e2 = en.e(xxb.a(context));
            boolean z3 = !e2.equals(f.getString("sysLang", null));
            z = w(context, e, i, bw8, z3);
            if (z && z3) {
                f.edit().putString("sysLang", e2).apply();
            }
        } else {
            z = w(context, e, i, bw8, false);
        }
        if (z && e != i) {
            SharedPreferences.Editor edit = f.edit();
            if (!z2) {
                str2 = "engDicVersion";
            }
            edit.putInt(str2, e).apply();
        }
        qi8.g();
        return bw8;
    }

    public final InputStream t(Context context) {
        kg8.d(g(), "loadDefaultLabelList");
        try {
            return context.getAssets().open(p(context));
        } catch (IOException e) {
            String g = this.g();
            kg8.n(g, "loadDefaultLabelList exception:" + e);
            return null;
        }
    }

    public final InputStream u(Context context) {
        kg8.d(g(), "loadDefaultRelationshipList");
        try {
            AssetManager assets = context.getAssets();
            return assets.open("label" + tt7.c + "label_relationship_map.dic");
        } catch (IOException e) {
            String g = this.g();
            kg8.n(g, "loadDefaultLabelList exception:" + e);
            return null;
        }
    }

    public final boolean v(int i, bw8<akb> bw8) {
        long currentTimeMillis;
        String str;
        Function0 function0;
        boolean z;
        int i2;
        try {
            currentTimeMillis = System.currentTimeMillis();
            boolean z2 = false;
            try {
                ebi.a aVar = new ebi.a();
                aVar.f6623a = 2;
                aVar.b = 8;
                aVar.f = (String[]) akb.h.clone();
                aVar.g = "dic_type = " + i;
                aVar.m = new akb.a();
                List<akb> list = (List) new ebi(aVar).a();
                if (list == null || list.isEmpty()) {
                    i2 = -1;
                    z = false;
                } else {
                    for (akb akb : list) {
                        a(akb, bw8, true);
                    }
                    i2 = list.size();
                    z = true;
                }
                str = g();
                function0 = new Function0(i, i2, currentTimeMillis, z) { // from class: com.oplus.aiunit.vision.kjb

                    /* renamed from: a  reason: collision with root package name */
                    public final /* synthetic */ int f6349a;
                    public final /* synthetic */ long b;
                    public final /* synthetic */ boolean c;
                    public final /* synthetic */ int d;

                    {
                        this.f6349a = r1;
                        this.b = r3;
                        this.c = r5;
                        this.d = r2;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        boolean z3 = this.c;
                        return mjb.n(this.f6349a, this.d, this.b, z3);
                    }
                };
                z2 = z;
            } catch (Exception e) {
                kg8.q(g(), e, new Function0(i, e) { // from class: com.oplus.aiunit.vision.ljb

                    /* renamed from: a  reason: collision with root package name */
                    public final /* synthetic */ int f6797a;
                    public final /* synthetic */ Exception b;

                    {
                        this.f6797a = r1;
                        this.b = r2;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return "loadDicFromDB,dicType=" + this.f6797a + ", Exception " + this.b;
                    }
                });
                str = g();
                function0 = new Function0(i, currentTimeMillis) { // from class: com.oplus.aiunit.vision.vib

                    /* renamed from: a  reason: collision with root package name */
                    public final /* synthetic */ int f11275a;
                    public final /* synthetic */ long b;

                    {
                        this.f11275a = r1;
                        this.b = r2;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return mjb.n(this.f11275a, -1, this.b, false);
                    }
                };
            }
            kg8.f(str, null, function0);
            return z2;
        } catch (Throwable th) {
            kg8.f(g(), null, new Function0(i, currentTimeMillis) { // from class: com.oplus.aiunit.vision.vib

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ int f11275a;
                public final /* synthetic */ long b;

                {
                    this.f11275a = r1;
                    this.b = r2;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return mjb.n(this.f11275a, -1, this.b, false);
                }
            });
            throw th;
        }
    }

    /* JADX INFO: finally extract failed */
    /* JADX WARNING: Code restructure failed: missing block: B:82:0x021f, code lost:
        if (r3 == false) goto L_0x022e;
     */
    /* JADX WARNING: Removed duplicated region for block: B:107:0x0280  */
    /* JADX WARNING: Removed duplicated region for block: B:111:0x0286  */
    /* JADX WARNING: Removed duplicated region for block: B:123:0x02c7  */
    /* JADX WARNING: Removed duplicated region for block: B:125:0x02cc  */
    /* JADX WARNING: Removed duplicated region for block: B:133:0x02ee  */
    /* JADX WARNING: Removed duplicated region for block: B:134:0x02f4  */
    /* JADX WARNING: Removed duplicated region for block: B:136:0x02f7  */
    /* JADX WARNING: Removed duplicated region for block: B:137:0x02fd  */
    /* JADX WARNING: Removed duplicated region for block: B:139:0x0300 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x00f2  */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x01f5  */
    /* JADX WARNING: Removed duplicated region for block: B:89:0x0238  */
    /* JADX WARNING: Removed duplicated region for block: B:90:0x023b  */
    /* JADX WARNING: Removed duplicated region for block: B:97:0x025e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean w(@androidx.annotation.NonNull android.content.Context r26, int r27, int r28, com.oplus.aiunit.vision.bw8<com.oplus.aiunit.vision.akb> r29, boolean r30) {
        /*
        // Method dump skipped, instructions count: 805
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.mjb.w(android.content.Context, int, int, com.oplus.aiunit.vision.bw8, boolean):boolean");
    }

    public final FileInputStream x(Context context, SharedPreferences sharedPreferences, int i, boolean z) {
        kg8.f(g(), null, new ejb());
        SharedPreferences.Editor edit = sharedPreferences.edit();
        String string = sharedPreferences.getString("label_list_md5", null);
        String str = context.getFilesDir() + "/components/label/current";
        String str2 = context.getFilesDir() + "/components/label/current/dict";
        tt7 tt7 = new tt7(str, "label_list.dics");
        if (mhc.l(tt7, string)) {
            if (z) {
                edit.putBoolean("has_label_list_version_degrade", false);
            }
            edit.putLong("label_list_init_failed_time", 0);
            edit.apply();
            try {
                tt7 r = r(context, tt7, str2);
                if (r != null) {
                    return new FileInputStream(r.b);
                }
                kg8.N(g(), null, new fjb(0));
                return null;
            } catch (FileNotFoundException e) {
                kg8.o(g(), "loadUpdatedComponents exception:" + e, null);
            }
        } else {
            kg8.f(g(), null, new gjb(0));
            if (z || !(!(this instanceof y87))) {
                kg8.f(g(), null, new Function0(z) { // from class: com.oplus.aiunit.vision.hjb

                    /* renamed from: a  reason: collision with root package name */
                    public final /* synthetic */ boolean f5105a;

                    {
                        this.f5105a = r1;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return "verify return null,isDegrade=" + this.f5105a;
                    }
                });
                return null;
            }
            if (!tt7.d()) {
                kg8.o(g(), "loadUpdatedLabelList, failed to delete labelListFile!", null);
            }
            tt7 tt72 = new tt7(context.getFilesDir() + "/components/label/backup", "label_list.dics");
            if (mhc.l(tt72, string)) {
                try {
                    pv7.f(tt72, new tt7(str, "label_list.dics"));
                } catch (IOException e2) {
                    kg8.o(g(), "loadUpdatedComponents exception:" + e2, null);
                }
            } else {
                if (!tt72.d()) {
                    kg8.q(g(), null, new ijb(0));
                }
                int i2 = i - 1;
                kg8.f(g(), null, new Function0(i2) { // from class: com.oplus.aiunit.vision.jjb

                    /* renamed from: a  reason: collision with root package name */
                    public final /* synthetic */ int f5924a;

                    {
                        this.f5924a = r1;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return "verify backup label list MD5 failed, we need degrade label list version to " + this.f5924a;
                    }
                });
                edit.putInt("label_list_version", i2);
                edit.putInt("rejected_label_list_version", 0);
                edit.putBoolean("has_label_list_version_degrade", true);
                edit.apply();
            }
            long j = sharedPreferences.getLong("label_list_init_failed_time", 0);
            long currentTimeMillis = System.currentTimeMillis();
            if (j == 0) {
                edit.putLong("label_list_init_failed_time", currentTimeMillis);
                edit.apply();
            } else if (currentTimeMillis - j > 1296000000) {
                kg8.e(g(), "clearData", null);
                ld5.a aVar = new ld5.a();
                aVar.f6623a = 1;
                aVar.b = 0;
                j35.b.b(new ld5(aVar));
                zn4.a(context);
            }
        }
        return null;
    }

    public final boolean y(int i, List<akb> list, Boolean bool) {
        String str;
        int size = list.size();
        ContentValues[] contentValuesArr = new ContentValues[size];
        for (int i2 = 0; i2 < size; i2++) {
            try {
                contentValuesArr[i2] = akb.b(i, list.get(i2));
            } catch (Exception e) {
                kg8.q(g(), e, new Function0(i) { // from class: com.oplus.aiunit.vision.ajb

                    /* renamed from: a  reason: collision with root package name */
                    public final /* synthetic */ int f1953a;

                    {
                        this.f1953a = r1;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return "batchInsert , error:,dicType=" + this.f1953a;
                    }
                });
                return false;
            }
        }
        long currentTimeMillis = System.currentTimeMillis();
        tg2.a aVar = new tg2.a();
        aVar.f6623a = 2;
        aVar.b = 8;
        if (bool.booleanValue()) {
            str = "1";
        } else {
            str = "0";
        }
        aVar.e.put("no-notify", str);
        aVar.f = new s7a(contentValuesArr) { // from class: com.oplus.aiunit.vision.yib

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ ContentValues[] f12565a;

            {
                this.f12565a = r1;
            }

            @Override // com.oplus.aiunit.vision.s7a
            public final Object convert(Object obj) {
                Void r1 = (Void) obj;
                return this.f12565a;
            }
        };
        int intValue = new tg2(aVar).a().intValue();
        kg8.f(g(), null, new Function0(intValue, contentValuesArr, currentTimeMillis, i) { // from class: com.oplus.aiunit.vision.zib

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ int f13014a;
            public final /* synthetic */ ContentValues[] b;
            public final /* synthetic */ long c;
            public final /* synthetic */ int d;

            {
                this.f13014a = r1;
                this.b = r2;
                this.c = r3;
                this.d = r5;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                StringBuilder sb = new StringBuilder("writeToDB count:");
                sb.append(this.f13014a);
                sb.append("==");
                sb.append(this.b.length);
                sb.append(",cost=");
                kg8 kg8 = kg8.f6299a;
                mu7.b(System.currentTimeMillis(), this.c, sb, ",dicType=");
                sb.append(this.d);
                return sb.toString();
            }
        });
        if (intValue == size) {
            return true;
        }
        return false;
    }
}
