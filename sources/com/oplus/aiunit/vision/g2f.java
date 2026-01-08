package com.oplus.aiunit.vision;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* compiled from: PersonPetGroupScanner.kt */
@SourceDebugExtension({"SMAP\nPersonPetGroupScanner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PersonPetGroupScanner.kt\ncom/oplus/gallery/framework/abilities/scan/personpet/PersonPetGroupScanner\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,443:1\n1855#2,2:444\n1855#2,2:449\n1855#2,2:451\n1855#2,2:453\n1477#2:456\n1502#2,3:457\n1505#2,3:467\n1864#2,3:472\n1855#2,2:476\n1855#2,2:478\n1855#2,2:480\n1855#2,2:482\n1855#2,2:484\n1855#2,2:487\n215#3,2:446\n215#3:455\n574#3:470\n216#3:475\n215#3:486\n216#3:489\n1#4:448\n1#4:471\n372#5,7:460\n*S KotlinDebug\n*F\n+ 1 PersonPetGroupScanner.kt\ncom/oplus/gallery/framework/abilities/scan/personpet/PersonPetGroupScanner\n*L\n93#1:444,2\n151#1:449,2\n166#1:451,2\n183#1:453,2\n237#1:456\n237#1:457,3\n237#1:467,3\n238#1:472,3\n269#1:476,2\n277#1:478,2\n300#1:480,2\n351#1:482,2\n374#1:484,2\n417#1:487,2\n126#1:446,2\n228#1:455\n238#1:470\n228#1:475\n414#1:486\n414#1:489\n238#1:471\n237#1:460,7\n*E\n"})
/* loaded from: classes9.dex */
public final class g2f extends vm8 {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f4397a = new ArrayList();
    public final ArrayList b = new ArrayList();
    public final ArrayList c = new ArrayList();

    /* compiled from: PersonPetGroupScanner.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ int $triggerType;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i) {
            super(0);
            this.$triggerType = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onScan, start person pet group scan triggerType = " + this.$triggerType;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public g2f(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static s1f b(ArrayList arrayList) {
        boolean z;
        String str;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        s1f s1f = new s1f();
        boolean z2 = false;
        p2f p2f = (p2f) arrayList.get(0);
        s1f.b = p2f.f8322a;
        s1f.c = p2f.c;
        s1f.d = Long.valueOf(System.currentTimeMillis());
        s1f.e = 1;
        String str2 = "";
        s1f.f = str2;
        s1f.n = p2f.j;
        s1f.o = p2f.k;
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            p2f p2f2 = (p2f) it.next();
            String str3 = p2f2.d;
            if (Intrinsics.areEqual(str3, "person")) {
                sb.append(p2f2.b);
                sb.append(",");
            } else if (Intrinsics.areEqual(str3, "pet")) {
                sb2.append(p2f2.b);
                sb2.append(",");
            }
            Integer num = p2f2.e;
            if (num != null) {
                i = num.intValue();
            } else {
                i = 0;
            }
            Integer num2 = s1f.p;
            int i8 = Integer.MAX_VALUE;
            if (num2 != null) {
                i2 = num2.intValue();
            } else {
                i2 = Integer.MAX_VALUE;
            }
            s1f.p = Integer.valueOf(Math.min(i, i2));
            Integer num3 = p2f2.f;
            if (num3 != null) {
                i3 = num3.intValue();
            } else {
                i3 = 0;
            }
            Integer num4 = s1f.q;
            if (num4 != null) {
                i8 = num4.intValue();
            }
            s1f.q = Integer.valueOf(Math.min(i3, i8));
            Integer num5 = p2f2.g;
            if (num5 != null) {
                i4 = num5.intValue();
            } else {
                i4 = 0;
            }
            Integer num6 = s1f.r;
            if (num6 != null) {
                i5 = num6.intValue();
            } else {
                i5 = 0;
            }
            s1f.r = Integer.valueOf(Math.max(i4, i5));
            Integer num7 = p2f2.h;
            if (num7 != null) {
                i6 = num7.intValue();
            } else {
                i6 = 0;
            }
            Integer num8 = s1f.s;
            if (num8 != null) {
                i7 = num8.intValue();
            } else {
                i7 = 0;
            }
            s1f.s = Integer.valueOf(Math.max(i6, i7));
        }
        if (sb.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            str = sb.deleteCharAt(StringsKt.getLastIndex(sb)).toString();
        } else {
            str = str2;
        }
        s1f.h = str;
        if (sb2.length() > 0) {
            z2 = true;
        }
        if (z2) {
            str2 = sb2.deleteCharAt(StringsKt.getLastIndex(sb2)).toString();
        }
        s1f.i = str2;
        s1f.j = Float.valueOf(t1f.a(arrayList));
        Boolean bool = Boolean.FALSE;
        s1f.k = bool;
        s1f.l = bool;
        return s1f;
    }

    public final Map<String, List<s1f>> a(List<s1f> list) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (s1f s1f : list) {
            String str = s1f.h;
            String str2 = s1f.i;
            if (str == null) {
                str = "";
            }
            if (str2 == null) {
                str2 = "";
            }
            String b = k03.b("person:", str, " pet:", str2);
            List list2 = (List) linkedHashMap.get(b);
            if (list2 != null) {
                list2.add(s1f);
            } else {
                ArrayList arrayList = new ArrayList();
                arrayList.add(s1f);
                List list3 = (List) linkedHashMap.put(b, arrayList);
            }
        }
        return linkedHashMap;
    }

    public final void c(List<s1f> list, List<s1f> list2) {
        float f;
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(list);
        if (list2 != null) {
            arrayList.addAll(list2);
        }
        Iterator it = arrayList.iterator();
        s1f s1f = null;
        float f2 = 0.0f;
        float f3 = 0.0f;
        s1f s1f2 = null;
        s1f s1f3 = null;
        s1f s1f4 = null;
        while (it.hasNext()) {
            s1f s1f5 = (s1f) it.next();
            Float f4 = s1f5.j;
            if (f4 != null) {
                f = f4.floatValue();
            } else {
                f = 0.0f;
            }
            Integer num = s1f5.c;
            if (num != null && num.intValue() == 1) {
                if (f2 < f) {
                    s1f3 = s1f5;
                    f2 = f;
                }
            } else if (num != null && num.intValue() == 3 && f3 < f) {
                s1f2 = s1f5;
                f3 = f;
            }
            if (Intrinsics.areEqual(s1f5.k, Boolean.TRUE)) {
                s1f4 = s1f5;
            }
        }
        if (s1f2 != null) {
            s1f = s1f2;
        }
        if (s1f3 == null) {
            s1f3 = s1f;
        }
        if (!Intrinsics.areEqual(s1f3, s1f4)) {
            if (s1f4 != null) {
                s1f4.k = Boolean.FALSE;
                this.b.add(s1f4);
            }
            if (s1f3 != null) {
                s1f3.k = Boolean.TRUE;
            }
        }
    }

    @Override // com.oplus.aiunit.vision.vm8
    public final int getScanType() {
        return 8388608;
    }

    @Override // com.oplus.aiunit.vision.vm8
    public final String getSceneName() {
        return "PersonPetGroupScanner";
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:99:0x0329 */
    /* JADX DEBUG: Multi-variable search result rejected for r18v0, resolved type: java.lang.String */
    /* JADX DEBUG: Multi-variable search result rejected for r18v5, resolved type: java.lang.String */
    /* JADX DEBUG: Multi-variable search result rejected for r18v20, resolved type: java.lang.String */
    /* JADX DEBUG: Multi-variable search result rejected for r18v22, resolved type: java.lang.String */
    /* JADX DEBUG: Multi-variable search result rejected for r18v23, resolved type: java.lang.String */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r18v4 */
    /* JADX WARNING: Can't wrap try/catch for region: R(42:2|(3:328|3|321)|(4:5|317|6|(37:8|9|59|305|60|304|(4:62|309|63|(29:65|66|67|107|(1:112)(1:111)|113|(5:116|(2:117|(2:119|(1:346)(2:345|123))(2:344|124))|(3:338|126|342)(1:341)|340|114)|339|127|(6:130|(1:132)(1:133)|134|(5:351|136|(1:138)|139|353)(8:349|140|(1:143)|144|(1:146)(1:147)|(1:149)(1:150)|151|354)|352|128)|350|152|(1:155)|156|(2:157|(3:159|(12:161|(1:163)|164|(4:167|(2:169|362)(1:363)|170|165)|361|171|(9:174|(1:176)|177|(1:179)(4:180|(2:183|181)|365|184)|185|(2:188|186)|366|189|172)|364|190|(3:192|(1:197)(1:196)|(2:199|(2:202|(2:204|358)(3:205|(2:206|(2:208|(1:370)(2:369|212))(2:368|213))|(2:215|360)(1:359)))(1:357)))|200|(0)(0))(2:216|356)|217)(1:355))|218|(4:221|(1:377)(10:374|223|(3:225|(1:227)(1:228)|(7:230|232|(3:234|(1:236)(1:237)|(4:239|241|(1:243)(1:244)|(3:375|246|379)(1:378)))|240|241|(0)(0)|(0)(0)))|231|232|(0)|240|241|(0)(0)|(0)(0))|376|219)|373|247|(5:250|(2:253|251)|381|254|248)|380|255|(1:257)(6:258|(2:261|259)|313|262|265|(1:267)(1:268))|269|(1:271)(6:272|(2:275|273)|311|276|279|(1:281)(1:282))|283|(1:285)(6:286|(2:289|287)|324|290|293|(1:295))|296|297)(12:68|69|302|70|71|298|72|(8:75|332|76|(1:78)(1:79)|80|(2:82|337)(2:83|336)|84|73)|335|85|86|87))(1:97)|98|103|(1:105)(1:106)|107|(1:109)|112|113|(1:114)|339|127|(1:128)|350|152|(1:155)|156|(3:157|(0)(0)|217)|218|(1:219)|373|247|(1:248)|380|255|(0)(0)|269|(0)(0)|283|(0)(0)|296|297)(20:10|11|300|12|330|13|14|319|15|16|315|17|18|307|19|(7:22|326|23|24|322|25|20)|334|30|31|32))(1:49)|50|55|(1:57)(1:58)|59|305|60|304|(0)(0)|98|103|(0)(0)|107|(0)|112|113|(1:114)|339|127|(1:128)|350|152|(0)|156|(3:157|(0)(0)|217)|218|(1:219)|373|247|(1:248)|380|255|(0)(0)|269|(0)(0)|283|(0)(0)|296|297|(1:(0))) */
    /* JADX WARNING: Code restructure failed: missing block: B:100:0x032b, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:101:0x032c, code lost:
        r21 = r21;
        r22 = r2;
        r18 = r10;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:102:0x0332, code lost:
        r1 = kotlin.Result.Companion;
        r0 = kotlin.Result.m99constructorimpl(kotlin.ResultKt.createFailure(r0));
        r18 = r18;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:99:0x0329, code lost:
        r0 = th;
     */
    /* JADX WARNING: Removed duplicated region for block: B:105:0x0342  */
    /* JADX WARNING: Removed duplicated region for block: B:106:0x0350  */
    /* JADX WARNING: Removed duplicated region for block: B:109:0x035a  */
    /* JADX WARNING: Removed duplicated region for block: B:116:0x038b  */
    /* JADX WARNING: Removed duplicated region for block: B:130:0x03cf  */
    /* JADX WARNING: Removed duplicated region for block: B:154:0x0416 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:159:0x0445  */
    /* JADX WARNING: Removed duplicated region for block: B:202:0x05b4  */
    /* JADX WARNING: Removed duplicated region for block: B:221:0x0617  */
    /* JADX WARNING: Removed duplicated region for block: B:234:0x065b  */
    /* JADX WARNING: Removed duplicated region for block: B:243:0x0678  */
    /* JADX WARNING: Removed duplicated region for block: B:244:0x067a  */
    /* JADX WARNING: Removed duplicated region for block: B:250:0x0698  */
    /* JADX WARNING: Removed duplicated region for block: B:257:0x06e3  */
    /* JADX WARNING: Removed duplicated region for block: B:258:0x06eb  */
    /* JADX WARNING: Removed duplicated region for block: B:271:0x077b  */
    /* JADX WARNING: Removed duplicated region for block: B:272:0x0782  */
    /* JADX WARNING: Removed duplicated region for block: B:285:0x0817  */
    /* JADX WARNING: Removed duplicated region for block: B:286:0x081e  */
    /* JADX WARNING: Removed duplicated region for block: B:355:0x0602 A[EDGE_INSN: B:355:0x0602->B:218:0x0602 ?: BREAK  , SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:357:0x05fa A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:375:0x067d A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:378:0x0611 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x01b8  */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x01c6  */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x0205 A[Catch: all -> 0x032b, TRY_LEAVE, TryCatch #6 {all -> 0x032b, blocks: (B:60:0x01db, B:62:0x0205, B:66:0x0215), top: B:305:0x01db }] */
    /* JADX WARNING: Removed duplicated region for block: B:97:0x031d  */
    @Override // com.oplus.aiunit.vision.vm8
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onScan(int r28, com.oplus.aiunit.vision.aej r29) {
        /*
        // Method dump skipped, instructions count: 2241
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.g2f.onScan(int, com.oplus.aiunit.vision.aej):void");
    }

    @Override // com.oplus.aiunit.vision.vm8
    public final boolean runTaskIsNeedCharging() {
        return false;
    }
}
