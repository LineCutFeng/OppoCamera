package com.oplus.aiunit.vision;

import android.content.Context;
import com.android.providers.downloads.Downloads;
import com.oplus.aiunit.vision.nt5;
import com.oplus.aiunit.vision.o5n;
import com.oplus.backup.sdk.common.utils.ModuleType;
import com.oplus.gallery.framework.abilities.watermark.conifg.RestrictWatermarkResourceType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.Typography;

/* compiled from: RestrictWatermarkResourcesLoadingTemplate.kt */
@SourceDebugExtension({"SMAP\nRestrictWatermarkResourcesLoadingTemplate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RestrictWatermarkResourcesLoadingTemplate.kt\ncom/oplus/gallery/framework/abilities/watermarkmaster/net/RestrictWatermarkResourcesLoadingTemplate\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 5 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,608:1\n1855#2:609\n1856#2:611\n1855#2,2:616\n1855#2,2:618\n1855#2:620\n1747#2,3:621\n1856#2:624\n1855#2,2:625\n1855#2,2:627\n1#3:610\n215#4,2:612\n215#4,2:629\n37#5,2:614\n*S KotlinDebug\n*F\n+ 1 RestrictWatermarkResourcesLoadingTemplate.kt\ncom/oplus/gallery/framework/abilities/watermarkmaster/net/RestrictWatermarkResourcesLoadingTemplate\n*L\n142#1:609\n142#1:611\n289#1:616,2\n393#1:618,2\n407#1:620\n409#1:621,3\n407#1:624\n436#1:625,2\n505#1:627,2\n265#1:612,2\n519#1:629,2\n282#1:614,2\n*E\n"})
/* loaded from: classes9.dex */
public final class k3j extends rn {
    public final Context c;
    public final yla d;
    public final List<m3j> e;
    public final tt7 f;
    public final boolean g;
    public final String h;
    public final String i;
    public ArrayList<tt7> j;
    public w4i n;
    public final xzi k = new xzi();
    public Map<String, ArrayList<f3j>> l = new LinkedHashMap();
    public final LinkedHashMap m = new LinkedHashMap();
    public final ArrayList o = new ArrayList();
    public final Lazy p = LazyKt.lazy(new i3j(this));

    /* compiled from: RestrictWatermarkResourcesLoadingTemplate.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[load] clear redundant resources";
        }
    }

    /* compiled from: RestrictWatermarkResourcesLoadingTemplate.kt */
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
            return "[load] failed! error=" + this.$it;
        }
    }

    /* compiled from: RestrictWatermarkResourcesLoadingTemplate.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ c5i $this_apply;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(c5i c5i) {
            super(0);
            this.$this_apply = c5i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[load] result=" + this.$this_apply;
        }
    }

    public k3j(Context context, yla yla, ArrayList arrayList, tt7 tt7, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(arrayList, "metadataList");
        Intrinsics.checkNotNullParameter(tt7, "directoryFile");
        this.c = context;
        this.d = yla;
        this.e = arrayList;
        this.f = tt7;
        this.g = z;
        this.h = "RestrictWatermarkResourcesLoadingTemplate_" + arrayList.hashCode();
        this.i = String.valueOf(arrayList.hashCode());
    }

    public static void i(ftn ftn, RestrictWatermarkResourceType restrictWatermarkResourceType) {
        boolean z;
        String str;
        String str2;
        List list;
        String str3;
        String str4;
        String str5 = ftn.e;
        if (str5 != null && d61.c(str5)) {
            String str6 = ftn.d;
            if (str6 == null || StringsKt.isBlank(str6)) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                str6 = mhc.d(str5);
            }
            if (str6 != null) {
                RestrictWatermarkResourceType restrictWatermarkResourceType2 = RestrictWatermarkResourceType.JSON;
                String str7 = "";
                String str8 = ftn.c;
                if (restrictWatermarkResourceType == restrictWatermarkResourceType2) {
                    n2j n2j = n2j.f7416a;
                    String str9 = ftn.f;
                    if (str8 == null) {
                        str4 = str7;
                    } else {
                        str4 = str8;
                    }
                    p2j p2j = new p2j(str9, str4, str6, str5, 1, 798);
                    n2j.getClass();
                    Intrinsics.checkNotNullParameter(p2j, Downloads.Impl.COLUMN_APP_DATA);
                    String str10 = p2j.f8324a;
                    if (str10 != null) {
                        if (!n2j.e(str10).isEmpty()) {
                            n2j.g("style_id == \"" + str10 + Typography.quote, p2j);
                        } else {
                            n2j.b(p2j);
                        }
                    }
                }
                h2j h2j = h2j.f4894a;
                String str11 = ftn.f4279a;
                if (str8 != null && (list = StringsKt__StringsKt.split$default(str8, new String[]{"/"}, false, 0, 6, (Object) null)) != null && (str3 = (String) CollectionsKt.lastOrNull((List<? extends Object>) list)) != null) {
                    str = str3;
                } else if (str11 == null) {
                    str = str7;
                } else {
                    str = str11;
                }
                int value = restrictWatermarkResourceType.getValue();
                if (str8 == null) {
                    str2 = str7;
                } else {
                    str2 = str8;
                }
                String str12 = ftn.f;
                if (str12 != null) {
                    str7 = str12;
                }
                h2j.d(new f3j(value, 0, ModuleType.TYPE_SYSTEM_SETTING, str11, str, str2, str6, str5, str7, null), false);
                if (str11 != null) {
                    etn.f3845a.getClass();
                    etn.a(str11);
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.rn
    public final void a() {
        g(sn.INSTANCE);
        w4i w4i = this.n;
        if (w4i != null) {
            w4i.a();
        }
    }

    @Override // com.oplus.aiunit.vision.rn
    public final String b() {
        return this.i;
    }

    @Override // com.oplus.aiunit.vision.rn
    public final String c() {
        throw null;
    }

    /* JADX WARNING: Removed duplicated region for block: B:102:0x0296  */
    /* JADX WARNING: Removed duplicated region for block: B:103:0x02a2  */
    /* JADX WARNING: Removed duplicated region for block: B:106:0x02ae  */
    /* JADX WARNING: Removed duplicated region for block: B:110:0x02c5  */
    /* JADX WARNING: Removed duplicated region for block: B:133:0x0340  */
    /* JADX WARNING: Removed duplicated region for block: B:142:0x036d  */
    /* JADX WARNING: Removed duplicated region for block: B:176:0x017e A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:180:0x00d7 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:184:0x0174 A[SYNTHETIC] */
    @Override // com.oplus.aiunit.vision.rn
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.c5i d() {
        /*
        // Method dump skipped, instructions count: 1010
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.k3j.d():com.oplus.aiunit.vision.c5i");
    }

    public final void h() {
        for (m3j m3j : this.e) {
            String h = m3j.h();
            if (h != null) {
                k2j.f6135a.getClass();
                l3j b2 = k2j.b(h);
                if (b2 != null) {
                    xzi xzi = this.k;
                    xzi.A(xzi, b2, null, xzi.w(m3j) ? 1 : 0, 2);
                }
            }
        }
    }

    public final ArrayList j(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            f3j f3j = (f3j) it.next();
            String str = (String) CollectionsKt.last((List<? extends Object>) StringsKt__StringsKt.split$default(f3j.d, new String[]{"/"}, false, 0, 6, (Object) null));
            tt7 tt7 = new tt7(this.f, str);
            boolean areEqual = Intrinsics.areEqual(CollectionsKt.last((List<? extends Object>) StringsKt__StringsKt.split$default(str, new String[]{"."}, false, 0, 6, (Object) null)), "zip");
            arrayList2.add(new nt5(this.c, new nt5.a(tt7, String.valueOf(f3j.hashCode()), f3j.d), true, new mxi(this, this.l, f3j, this.m), new g3j(f3j, this, tt7, str, areEqual), new b4j(f3j, this, tt7, str, areEqual) { // from class: com.oplus.aiunit.vision.h3j

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ boolean f4904a;
                public final /* synthetic */ tt7 b;
                public final /* synthetic */ f3j c;
                public final /* synthetic */ String d;
                public final /* synthetic */ k3j e;

                {
                    this.f4904a = r5;
                    this.b = r3;
                    this.c = r1;
                    this.d = r4;
                    this.e = r2;
                }

                @Override // com.oplus.aiunit.vision.b4j
                public final void a(c5i c5i) {
                    String str2 = this.d;
                    tt7 tt72 = this.b;
                    Intrinsics.checkNotNullParameter(tt72, "$file");
                    f3j f3j2 = this.c;
                    Intrinsics.checkNotNullParameter(f3j2, "$entity");
                    Intrinsics.checkNotNullParameter(str2, "$fileName");
                    k3j k3j = this.e;
                    Intrinsics.checkNotNullParameter(k3j, "this$0");
                    Intrinsics.checkNotNullParameter(c5i, "result");
                    if (c5i.b && !this.f4904a) {
                        if (Intrinsics.areEqual(mhc.a(tt72), f3j2.e)) {
                            String f = tt72.f();
                            Intrinsics.checkNotNullExpressionValue(f, "getAbsolutePath(...)");
                            k3j.k(f3j.a(f3j2, null, str2, null, f, 477));
                        } else if (tt72.e()) {
                            tt72.d();
                        }
                    }
                }
            }, lda.b("RestrictWatermarkResourcesLoadingTemplate_", str)));
            if (areEqual) {
                o5n.a aVar = new o5n.a(tt7);
                String str2 = f3j.e;
                if (StringsKt.isBlank(str2)) {
                    str2 = null;
                }
                arrayList2.add(new o5n(aVar, this.h, new j3j(this, tt7, f3j), str2, 8));
            }
        }
        return arrayList2;
    }

    public final void k(f3j f3j) {
        boolean z;
        boolean z2;
        String str;
        h2j.f4894a.d(f3j, false);
        String str2 = f3j.f;
        boolean z3 = true;
        if (str2.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            String str3 = f3j.g;
            if (str3.length() == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2 && d61.c(str2)) {
                int value = RestrictWatermarkResourceType.JSON.getValue();
                xzi xzi = this.k;
                int i = f3j.c;
                if (i == value) {
                    n2j n2j = n2j.f7416a;
                    p2j p2j = (p2j) CollectionsKt.firstOrNull((List<? extends Object>) n2j.e(str3));
                    if (p2j != null) {
                        p2j a2 = p2j.a(p2j, null, null, str2, 0, 1919);
                        n2j.h(n2j, a2);
                        this.o.add(str3);
                        ArrayList<f3j> p = xzi.p(xzi, a2);
                        if ((!p.isEmpty()) && (str = a2.f8324a) != null) {
                            this.l.put(str, p);
                        }
                    }
                } else if (i == RestrictWatermarkResourceType.POPUP_IMAGE.getValue()) {
                    b2j b2j = b2j.f2196a;
                    b2j.getClass();
                    v1j b2 = b2j.b(str3);
                    if (b2 != null) {
                        b2j.d(b2j, v1j.a(b2, str2, 0, 1019));
                    }
                } else {
                    if (!(i == RestrictWatermarkResourceType.TRANS_FILE.getValue() || i == RestrictWatermarkResourceType.GREETING_TRANS_FILE.getValue())) {
                        z3 = false;
                    }
                    if (z3) {
                        l(f3j);
                        return;
                    }
                    int value2 = RestrictWatermarkResourceType.BUTTON_BACKGROUND_IMAGE.getValue();
                    int i2 = f3j.h;
                    if (i == value2) {
                        Integer valueOf = Integer.valueOf(i2);
                        r2j.f9255a.getClass();
                        szi c2 = r2j.c(valueOf, str3);
                        if (c2 != null) {
                            r2j.f(szi.a(c2, str2, null, null, 32735));
                        }
                    } else if (i == RestrictWatermarkResourceType.BUTTON_SIDE_IMAGE.getValue()) {
                        Integer valueOf2 = Integer.valueOf(i2);
                        r2j.f9255a.getClass();
                        szi c3 = r2j.c(valueOf2, str3);
                        if (c3 != null) {
                            r2j.f(szi.a(c3, null, str2, null, 32511));
                        }
                    } else if (i == RestrictWatermarkResourceType.BUTTON_FONT.getValue()) {
                        r2j.f9255a.getClass();
                        for (szi szi : r2j.a(str3)) {
                            r2j r2j = r2j.f9255a;
                            szi a3 = szi.a(szi, null, null, str2, 28671);
                            r2j.getClass();
                            r2j.f(a3);
                        }
                    } else if (i == RestrictWatermarkResourceType.CORNER_IMAGE.getValue()) {
                        x1j x1j = x1j.f11936a;
                        x1j.getClass();
                        tzi b3 = x1j.b(str3);
                        if (b3 != null) {
                            x1j.d(x1j, tzi.a(b3, str2, 0, 59));
                        }
                    } else if (i == RestrictWatermarkResourceType.ICON_IMAGE.getValue()) {
                        xzi.getClass();
                        xzi.y(f3j);
                    } else if (i == RestrictWatermarkResourceType.BACKGROUND_IMAGE.getValue()) {
                        xzi.getClass();
                        xzi.y(f3j);
                    }
                }
            }
        }
    }

    public final void l(f3j f3j) {
        String str;
        String str2;
        String str3;
        HashMap a2 = g1b.a(f3j.f);
        ArrayList arrayList = new ArrayList();
        Iterator it = a2.entrySet().iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            str = "";
            str2 = f3j.f3952a;
            if (!hasNext) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            t2j t2j = t2j.f10193a;
            String str4 = (String) entry.getKey();
            String str5 = (String) entry.getValue();
            t2j.getClass();
            Intrinsics.checkNotNullParameter(f3j, "resourceEntry");
            Intrinsics.checkNotNullParameter(str4, "resourceLangCode");
            Intrinsics.checkNotNullParameter(str5, "resourceLangTextList");
            if (str2 != null) {
                str = str2;
            }
            arrayList.add(new p3j(str, str4, str5));
        }
        if (!arrayList.isEmpty()) {
            t2j t2j2 = t2j.f10193a;
            if (str2 == null) {
                str3 = str;
            } else {
                str3 = str2;
            }
            if (!t2j2.d(str3).isEmpty()) {
                if (str2 != null) {
                    str = str2;
                }
                t2j.b(str);
            }
            t2j.a((p3j[]) arrayList.toArray(new p3j[0]));
        }
    }
}
