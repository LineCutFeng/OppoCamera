package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import android.util.ArraySet;
import com.oplus.aiunit.vision.r65;
import com.oplus.dmp.sdk.aiask.AIAskManager;
import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: DateTimeCompletion.kt */
@SourceDebugExtension({"SMAP\nDateTimeCompletion.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DateTimeCompletion.kt\ncom/oplus/gallery/framework/abilities/search/completion/DateTimeCompletion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,118:1\n1549#2:119\n1620#2,3:120\n1549#2:123\n1620#2,3:124\n731#2,9:127\n37#3,2:136\n*S KotlinDebug\n*F\n+ 1 DateTimeCompletion.kt\ncom/oplus/gallery/framework/abilities/search/completion/DateTimeCompletion\n*L\n44#1:119\n44#1:120,3\n45#1:123\n45#1:124,3\n84#1:127,9\n84#1:136,2\n*E\n"})
/* loaded from: classes9.dex */
public final class p65 extends eo1 {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public p65(Context context, qfb qfb) {
        super(context, qfb);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(qfb, "keywordCacheManager");
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x0038 A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x0063 A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static int f(com.oplus.aiunit.vision.mjk r1) {
        /*
            com.oplus.aiunit.vision.r65$b r0 = r1.d
            if (r0 == 0) goto L_0x0068
            java.lang.String r0 = r0.c
            if (r0 == 0) goto L_0x0068
            java.lang.String r1 = r1.f7208a
            if (r1 == 0) goto L_0x0065
            int r0 = r1.hashCode()
            switch(r0) {
                case -1231304277: goto L_0x005a;
                case 1219: goto L_0x004e;
                case 1236: goto L_0x0043;
                case 1247: goto L_0x003a;
                case 1256: goto L_0x002f;
                case 44501: goto L_0x0026;
                case 36866177: goto L_0x001d;
                case 37461988: goto L_0x0014;
                default: goto L_0x0013;
            }
        L_0x0013:
            goto L_0x0065
        L_0x0014:
            java.lang.String r0 = "%m-%d"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L_0x0063
            goto L_0x0065
        L_0x001d:
            java.lang.String r0 = "%Y-%m"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L_0x0038
            goto L_0x0065
        L_0x0026:
            java.lang.String r0 = "-%m"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L_0x0038
            goto L_0x0065
        L_0x002f:
            java.lang.String r0 = "%m"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L_0x0038
            goto L_0x0065
        L_0x0038:
            r1 = 2
            goto L_0x0069
        L_0x003a:
            java.lang.String r0 = "%d"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L_0x0063
            goto L_0x0065
        L_0x0043:
            java.lang.String r0 = "%Y"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L_0x004c
            goto L_0x0065
        L_0x004c:
            r1 = 1
            goto L_0x0069
        L_0x004e:
            java.lang.String r0 = "%H"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L_0x0057
            goto L_0x0065
        L_0x0057:
            r1 = 9
            goto L_0x0069
        L_0x005a:
            java.lang.String r0 = "%Y-%m-%d"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L_0x0063
            goto L_0x0065
        L_0x0063:
            r1 = 3
            goto L_0x0069
        L_0x0065:
            r1 = 15
            goto L_0x0069
        L_0x0068:
            r1 = 5
        L_0x0069:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.p65.f(com.oplus.aiunit.vision.mjk):int");
    }

    @Override // com.oplus.aiunit.vision.eo1, com.oplus.aiunit.vision.f7a
    public final List a(Bundle bundle, String str) {
        Intrinsics.checkNotNullParameter(str, AIAskManager.KEY_QUERY);
        return c(str);
    }

    @Override // com.oplus.aiunit.vision.f7a
    public final int b() {
        return 1;
    }

    @Override // com.oplus.aiunit.vision.f7a
    public final ArrayList c(String str) {
        String obj;
        String str2;
        String obj2;
        String str3;
        String obj3;
        String str4;
        Long l;
        Long l2;
        String str5;
        List list;
        boolean z;
        Intrinsics.checkNotNullParameter(str, AIAskManager.KEY_QUERY);
        List<mjk> e = e(str);
        StringBuilder a2 = yxh.a("[queryComplete] query:", str, ", completeDateTimes:");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(e, 10));
        ArrayList arrayList2 = (ArrayList) e;
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList.add(((mjk) it.next()).c);
        }
        a2.append(arrayList);
        kg8.e("Search.DateTimeCompletion", a2.toString(), null);
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(e, 10));
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            mjk mjk = (mjk) it2.next();
            String str6 = mjk.c;
            int f = f(mjk);
            int f2 = f(mjk);
            String str7 = "";
            if (f2 == 1) {
                String str8 = mjk.b;
                if (!(str8 == null || (obj = StringsKt.trim((CharSequence) str8).toString()) == null || (str2 = StringsKt__StringsJVMKt.replace$default(obj, "'", str7, false, 4, (Object) null)) == null)) {
                    str7 = StringsKt__StringsJVMKt.replace$default(str2, "-", str7, false, 4, (Object) null);
                    arrayList3.add(new y9i(str6, f, str7, str));
                }
                str7 = null;
                arrayList3.add(new y9i(str6, f, str7, str));
            } else if (f2 != 2) {
                if (f2 == 3) {
                    String str9 = mjk.b;
                    if (!(str9 == null || (obj3 = StringsKt.trim((CharSequence) str9).toString()) == null || (str4 = StringsKt__StringsJVMKt.replace$default(obj3, "'", str7, false, 4, (Object) null)) == null)) {
                        str7 = StringsKt__StringsJVMKt.replace$default(str4, "-", str7, false, 4, (Object) null);
                    }
                    str7 = null;
                } else if (f2 == 5) {
                    StringBuilder sb = new StringBuilder();
                    r65.b bVar = mjk.d;
                    if (bVar != null) {
                        l = Long.valueOf(bVar.f9297a);
                    } else {
                        l = null;
                    }
                    sb.append(l);
                    sb.append(FileHighlighter.PARAMS_DIVIDER);
                    r65.b bVar2 = mjk.d;
                    if (bVar2 != null) {
                        l2 = Long.valueOf(bVar2.b);
                    } else {
                        l2 = null;
                    }
                    sb.append(l2);
                    str7 = sb.toString();
                } else if (f2 != 9) {
                    str7 = mjk.c;
                } else {
                    r65.b bVar3 = mjk.d;
                    if (bVar3 != null) {
                        str5 = bVar3.c;
                    } else {
                        str5 = null;
                    }
                    if (str5 == null) {
                        str5 = str7;
                    }
                    List b = yj3.b(",", StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(StringsKt.trim((CharSequence) str5).toString(), "'", str7, false, 4, (Object) null), "-", str7, false, 4, (Object) null), 0);
                    if (!b.isEmpty()) {
                        ListIterator listIterator = b.listIterator(b.size());
                        while (listIterator.hasPrevious()) {
                            if (((String) listIterator.previous()).length() == 0) {
                                z = true;
                                continue;
                            } else {
                                z = false;
                                continue;
                            }
                            if (!z) {
                                list = CollectionsKt.take(b, listIterator.nextIndex() + 1);
                                break;
                            }
                        }
                    }
                    list = CollectionsKt.emptyList();
                    String[] strArr = (String[]) list.toArray(new String[0]);
                    if (strArr.length >= 2) {
                        str7 = StringsKt.trim((CharSequence) strArr[1]).toString() + FileHighlighter.PARAMS_DIVIDER + StringsKt.trim((CharSequence) ((String) ArraysKt.last(strArr))).toString();
                    }
                }
                arrayList3.add(new y9i(str6, f, str7, str));
            } else {
                String str10 = mjk.b;
                if (!(str10 == null || (obj2 = StringsKt.trim((CharSequence) str10).toString()) == null || (str3 = StringsKt__StringsJVMKt.replace$default(obj2, "'", str7, false, 4, (Object) null)) == null)) {
                    str7 = StringsKt__StringsJVMKt.replace$default(str3, "-", str7, false, 4, (Object) null);
                    arrayList3.add(new y9i(str6, f, str7, str));
                }
                str7 = null;
                arrayList3.add(new y9i(str6, f, str7, str));
            }
        }
        return arrayList3;
    }

    public final List<mjk> e(String str) {
        boolean z;
        boolean z2;
        boolean z3;
        ArrayList b;
        Intrinsics.checkNotNullParameter(str, AIAskManager.KEY_QUERY);
        qi8.d("DateTime.complete");
        long currentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        int i = 0;
        boolean z4 = true;
        if (str.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            wij d = d(str);
            r65 r65 = d.d;
            r65.getClass();
            ArraySet arraySet = new ArraySet();
            if (xxb.f(zt4.f13129a)) {
                va3 va3 = r65.f;
                va3.getClass();
                ArrayList arrayList2 = new ArrayList();
                r65.a[] aVarArr = va3.V;
                for (r65.a aVar : aVarArr) {
                    if (aVar.a(str)) {
                        arrayList2.add(aVar.f9296a);
                    }
                }
                r65.a[] aVarArr2 = va3.T;
                for (r65.a aVar2 : aVarArr2) {
                    if (aVar2 == va3.m) {
                        if (aVar2.a(str)) {
                            arrayList2.add(aVar2.f9296a);
                        }
                    } else if (aVar2.b(str)) {
                        arrayList2.add(aVar2.f9296a);
                    }
                }
                r65.a[] aVarArr3 = va3.R;
                for (r65.a aVar3 : aVarArr3) {
                    if (aVar3.a(str)) {
                        arrayList2.add(aVar3.f9296a);
                    }
                }
                int a2 = va3.f11162a.a(str);
                if (a2 < 0) {
                    try {
                        a2 = Integer.parseInt(str);
                    } catch (NumberFormatException unused) {
                        a2 = 0;
                    }
                }
                if (a2 > 0) {
                    if (a2 < 1 || a2 > 12) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (z2) {
                        List<Integer> list = va3.b.b;
                        if (list != null) {
                            for (Integer num : list) {
                                if (num.intValue() == a2) {
                                    break;
                                }
                            }
                        }
                        z4 = false;
                        if (z4) {
                            qa3.a(wdo.a(str), va3.d.b[0], arrayList2);
                        }
                    } else {
                        if (a2 < 1970 || a2 > 2099) {
                            z3 = false;
                        } else {
                            z3 = true;
                        }
                        if (!z3) {
                            if (a2 < 19 || a2 > 209) {
                                z4 = false;
                            }
                            if (z4 && (b = va3.b.b(a2)) != null) {
                                Iterator it = b.iterator();
                                while (it.hasNext()) {
                                    StringBuilder sb = new StringBuilder();
                                    sb.append((Integer) it.next());
                                    qa3.a(sb, va3.e.b[0], arrayList2);
                                }
                            }
                        } else if (va3.b.a(a2)) {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(a2);
                            qa3.a(sb2, va3.e.b[0], arrayList2);
                        }
                    }
                }
                arraySet.addAll(arrayList2);
                if (arraySet.isEmpty() && xxb.k(zt4.f13129a)) {
                    arraySet.addAll(r65.e.c(str));
                }
            } else {
                ArrayList c = r65.e.c(str);
                if (c.isEmpty()) {
                    if (xxb.i(zt4.f13129a)) {
                        r65.c.getClass();
                        c = new ArrayList();
                        r65.a[] aVarArr4 = xa1.R;
                        int length = aVarArr4.length;
                        while (i < length) {
                            r65.a aVar4 = aVarArr4[i];
                            if (aVar4.d(str)) {
                                c.add(aVar4.f9296a);
                            }
                            i++;
                        }
                        kg8.e("AttachDateTimeInd", "completeDateTime, keywordList is " + c, null);
                    } else {
                        Context context = zt4.f13129a;
                        Intrinsics.checkNotNullParameter(context, "context");
                        String locale = xxb.a(context).toString();
                        Intrinsics.checkNotNullExpressionValue(locale, "toString(...)");
                        if (StringsKt.startsWith(locale, "ru", true)) {
                            r65.f9295a.getClass();
                            c = new ArrayList();
                            r65.a[] aVarArr5 = za1.R;
                            int length2 = aVarArr5.length;
                            while (i < length2) {
                                r65.a aVar5 = aVarArr5[i];
                                if (aVar5.d(str)) {
                                    c.add(aVar5.f9296a);
                                }
                                i++;
                            }
                            kg8.e("AttachDateTimeRu", "completeDateTime, keywordList is " + c, null);
                        }
                    }
                }
                if (c.size() > 0) {
                    arraySet.addAll(c);
                }
            }
            if (arraySet.isEmpty()) {
                arraySet.add(str);
            }
            Intrinsics.checkNotNullExpressionValue(arraySet, "completeDateTimeFromSelector(...)");
            Iterator it2 = arraySet.iterator();
            while (it2.hasNext()) {
                mjk d2 = d.d((String) it2.next());
                if (d2 != null) {
                    arrayList.add(d2);
                }
            }
        }
        StringBuilder sb3 = new StringBuilder("[complete] costTime:");
        kg8 kg8 = kg8.f6299a;
        sb3.append(System.currentTimeMillis() - currentTimeMillis);
        kg8.e("Search.DateTimeCompletion", sb3.toString(), null);
        qi8.g();
        return arrayList;
    }
}
