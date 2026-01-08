package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import android.util.Pair;
import com.google.android.material.internal.ViewUtils;
import com.oplus.aiunit.vision.ev0;
import com.oplus.dmp.sdk.aiask.AIAskManager;
import com.oplus.gallery.framework.datatmp.R$bool;
import com.videoeditor.requestconverter.utils.VideoUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: LocationCompletion.kt */
@SourceDebugExtension({"SMAP\nLocationCompletion.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LocationCompletion.kt\ncom/oplus/gallery/framework/abilities/search/completion/LocationCompletion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,452:1\n1549#2:453\n1620#2,3:454\n1549#2:457\n1620#2,3:458\n37#3,2:461\n37#3,2:463\n13309#4,2:465\n*S KotlinDebug\n*F\n+ 1 LocationCompletion.kt\ncom/oplus/gallery/framework/abilities/search/completion/LocationCompletion\n*L\n62#1:453\n62#1:454,3\n64#1:457\n64#1:458,3\n233#1:461,2\n236#1:463,2\n388#1:465,2\n*E\n"})
/* loaded from: classes9.dex */
public final class eyb extends eo1 {
    public static final ArrayList f = new ArrayList();
    public final Context c;
    public final qfb d;
    public final Lazy e = LazyKt.lazy(new a(this));

    /* compiled from: LocationCompletion.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<Boolean> {
        final /* synthetic */ eyb this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(eyb eyb) {
            super(0);
            this.this$0 = eyb;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(qxi.e(R$bool.search_filter_country_and_province, this.this$0.c));
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public eyb(Context context, qfb qfb) {
        super(context, qfb);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(qfb, "keywordCacheManager");
        this.c = context;
        this.d = qfb;
    }

    public static boolean e(String str, boolean z, String[] strArr) {
        boolean z2;
        String str2 = strArr[0];
        if (str2 == null || str2.length() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            return false;
        }
        if (z) {
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
            String lowerCase = str2.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (!(StringsKt__StringsKt.contains$default(lowerCase, str, false, 2, (Object) null))) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0012 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x0013  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String j(java.lang.String r8, java.lang.String[] r9) {
        /*
            r0 = 0
            r1 = 1
            if (r9 == 0) goto L_0x000f
            int r2 = r9.length
            if (r2 != 0) goto L_0x0009
            r2 = r1
            goto L_0x000a
        L_0x0009:
            r2 = r0
        L_0x000a:
            if (r2 == 0) goto L_0x000d
            goto L_0x000f
        L_0x000d:
            r2 = r0
            goto L_0x0010
        L_0x000f:
            r2 = r1
        L_0x0010:
            if (r2 == 0) goto L_0x0013
            return r8
        L_0x0013:
            int r2 = r9.length
            r3 = r0
        L_0x0015:
            if (r3 >= r2) goto L_0x0077
            r4 = r9[r3]
            boolean r5 = android.text.TextUtils.isEmpty(r4)
            if (r5 != 0) goto L_0x0074
            java.lang.CharSequence r5 = kotlin.text.StringsKt.trim(r4)
            java.lang.String r5 = r5.toString()
            int r5 = r5.length()
            if (r5 != 0) goto L_0x002f
            r5 = r1
            goto L_0x0030
        L_0x002f:
            r5 = r0
        L_0x0030:
            if (r5 == 0) goto L_0x0033
            goto L_0x0074
        L_0x0033:
            java.util.Locale r5 = java.util.Locale.getDefault()
            java.lang.String r6 = "getDefault(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r6)
            java.lang.String r4 = r4.toLowerCase(r5)
            java.lang.String r5 = "toLowerCase(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r5)
            java.lang.String r4 = java.util.regex.Pattern.quote(r4)
            java.util.regex.Pattern r4 = java.util.regex.Pattern.compile(r4)
            java.util.Locale r7 = java.util.Locale.getDefault()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r6)
            java.lang.String r8 = r8.toLowerCase(r7)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r5)
            java.util.regex.Matcher r8 = r4.matcher(r8)
            java.lang.String r4 = ""
            java.lang.String r8 = r8.replaceAll(r4)
            java.lang.String r4 = "replaceAll(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r4)
            java.lang.CharSequence r8 = kotlin.text.StringsKt.trim(r8)
            java.lang.String r8 = r8.toString()
        L_0x0074:
            int r3 = r3 + 1
            goto L_0x0015
        L_0x0077:
            java.lang.CharSequence r8 = kotlin.text.StringsKt.trim(r8)
            java.lang.String r8 = r8.toString()
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.eyb.j(java.lang.String, java.lang.String[]):java.lang.String");
    }

    @Override // com.oplus.aiunit.vision.eo1, com.oplus.aiunit.vision.f7a
    public final List a(Bundle bundle, String str) {
        Intrinsics.checkNotNullParameter(str, AIAskManager.KEY_QUERY);
        return c(str);
    }

    @Override // com.oplus.aiunit.vision.f7a
    public final int b() {
        return 3;
    }

    @Override // com.oplus.aiunit.vision.f7a
    public final ArrayList c(String str) {
        boolean z;
        int i;
        Integer num;
        Intrinsics.checkNotNullParameter(str, AIAskManager.KEY_QUERY);
        ArrayList<njk> f2 = f(d(str), str);
        StringBuilder a2 = yxh.a("[queryComplete] query:", str, ", completeLocations:");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(f2, 10));
        for (njk njk : f2) {
            arrayList.add(njk.f7622a);
        }
        a2.append(arrayList);
        kg8.e("Search.LocationCompletion", a2.toString(), null);
        ArrayList arrayList2 = f;
        arrayList2.clear();
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(f2, 10));
        for (njk njk2 : f2) {
            String str2 = njk2.f7622a;
            List<Pair<Integer, String>> list = njk2.b;
            List<Pair<Integer, String>> list2 = list;
            if (list2 == null || list2.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            if (!z && (num = (Integer) list.get(0).first) != null) {
                int intValue = num.intValue();
                if (intValue == 1) {
                    i = 512;
                } else if (intValue == 2) {
                    i = ViewUtils.EDGE_TO_EDGE_FLAGS;
                } else if (intValue == 3) {
                    i = 1024;
                } else if (intValue == 4) {
                    i = VideoUtils.VIDEO_RESOLUTION_1280;
                } else if (intValue == 6) {
                    i = 1792;
                }
                arrayList3.add(new y9i(str2, i, njk2.f7622a, str));
            }
            i = 1536;
            arrayList3.add(new y9i(str2, i, njk2.f7622a, str));
        }
        arrayList2.addAll(arrayList3);
        return arrayList3;
    }

    public final ArrayList f(wij wij, String str) {
        boolean z;
        boolean z2;
        ArrayList arrayList;
        ArrayList arrayList2;
        Intrinsics.checkNotNullParameter(wij, "classifier");
        Intrinsics.checkNotNullParameter(str, AIAskManager.KEY_QUERY);
        qi8.d("Location.complete");
        long currentTimeMillis = System.currentTimeMillis();
        long currentTimeMillis2 = System.currentTimeMillis();
        List<String[]> list = this.b.c;
        boolean z3 = false;
        boolean z4 = true;
        if (list == null || list.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            kg8.e("Search.LocationCompletion", "[queryAllAddressIfNeed], address cache is null, now update location cache!", null);
            this.d.d(false);
        }
        List<String[]> list2 = this.b.f;
        if (list2 == null || list2.isEmpty()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            this.d.f();
        }
        StringBuilder sb = new StringBuilder("[queryAllAddressIfNeed] costTime:");
        kg8 kg8 = kg8.f6299a;
        xn.c(currentTimeMillis2, sb, "Search.LocationCompletion", null);
        Pattern pattern = xxb.f12312a;
        Intrinsics.checkNotNullParameter(str, "str");
        Pattern pattern2 = xxb.f12312a;
        if (pattern2.matcher(str).find()) {
            arrayList = g(wij, str, this.b.d, this.b.c);
        } else {
            arrayList = h(wij, str, this.b.d, this.b.c);
        }
        ev0.j.getClass();
        ev0.b bVar = ev0.l;
        if (bVar != null && bVar.l()) {
            z3 = true;
        }
        if (z3) {
            if (bi8.f2380a) {
                z4 = ((Boolean) ci8.M2.getValue()).booleanValue();
            }
            if (z4) {
                Intrinsics.checkNotNullParameter(str, "str");
                if (pattern2.matcher(str).find()) {
                    arrayList2 = g(wij, str, this.b.e, this.b.f);
                } else {
                    arrayList2 = h(wij, str, this.b.e, this.b.f);
                }
                arrayList.addAll(arrayList2);
                kg8.e("Search.LocationCompletion", "[complete] costTime:" + (System.currentTimeMillis() - currentTimeMillis), null);
                qi8.g();
                return arrayList;
            }
        }
        xn.c(currentTimeMillis, new StringBuilder("[complete] costTime:"), "Search.LocationCompletion", null);
        return arrayList;
    }

    /* JADX WARNING: Removed duplicated region for block: B:57:0x01ba  */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x01ee  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.ArrayList g(com.oplus.aiunit.vision.wij r23, java.lang.String r24, java.util.Set r25, java.util.List r26) {
        /*
        // Method dump skipped, instructions count: 701
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.eyb.g(com.oplus.aiunit.vision.wij, java.lang.String, java.util.Set, java.util.List):java.util.ArrayList");
    }

    public final ArrayList h(wij wij, String str, Set set, List list) {
        boolean z;
        boolean z2;
        if (set != null) {
            Iterator it = set.iterator();
            z = false;
            while (it.hasNext()) {
                if (wij.b((String) it.next(), str)) {
                    z = true;
                }
            }
        } else {
            z = false;
        }
        if (list == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        long currentTimeMillis = System.currentTimeMillis();
        Iterator it2 = list.iterator();
        boolean z3 = false;
        while (it2.hasNext()) {
            String[] strArr = (String[]) it2.next();
            if (e(str, z, strArr)) {
                StringBuffer stringBuffer = new StringBuffer();
                ArrayList arrayList2 = new ArrayList();
                int i = i();
                int length = strArr.length;
                while (true) {
                    if (i >= length) {
                        break;
                    }
                    String str2 = strArr[i];
                    if (str2 != null) {
                        if (StringsKt.trim((CharSequence) str2).toString().length() == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            continue;
                        } else {
                            Locale locale = Locale.getDefault();
                            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
                            String lowerCase = str2.toLowerCase(locale);
                            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                            z3 = wij.b(lowerCase, str);
                            if (z3) {
                                if (stringBuffer.indexOf(str2) < 0) {
                                    stringBuffer.append(strArr[i] + ' ');
                                    arrayList2.add(new Pair(Integer.valueOf(i), strArr[i]));
                                }
                            }
                        }
                    }
                    i++;
                }
                if (z3) {
                    njk njk = new njk();
                    njk.b = arrayList2;
                    String stringBuffer2 = stringBuffer.toString();
                    Intrinsics.checkNotNullExpressionValue(stringBuffer2, "toString(...)");
                    njk.f7622a = StringsKt.trim((CharSequence) stringBuffer2).toString();
                    if (!arrayList.contains(njk)) {
                        arrayList.add(njk);
                    }
                }
            }
        }
        StringBuilder sb = new StringBuilder("[completionLocationExp] foreach albumSet costTime:");
        kg8 kg8 = kg8.f6299a;
        xn.c(currentTimeMillis, sb, "Search.LocationCompletion", null);
        return arrayList;
    }

    public final int i() {
        if (((Boolean) this.e.getValue()).booleanValue()) {
            return 3;
        }
        return 1;
    }
}
