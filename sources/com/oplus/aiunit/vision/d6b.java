package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.f47;
import com.oplus.gallery.framework.abilities.editing.effect.AvEffect;
import com.oplus.gallery.photoeditor.editingvvm.operating.RecordFindType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: IntelligentEditingRecommendationUtils.kt */
@SourceDebugExtension({"SMAP\nIntelligentEditingRecommendationUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IntelligentEditingRecommendationUtils.kt\ncom/oplus/gallery/photoeditor/util/IntelligentEditingRecommendationUtils\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,332:1\n1855#2,2:333\n1855#2,2:335\n1855#2,2:337\n1855#2,2:339\n1855#2,2:341\n1855#2,2:343\n1747#2,3:345\n1603#2,9:348\n1855#2:357\n1856#2:359\n1612#2:360\n1603#2,9:361\n1855#2:370\n1856#2:372\n1612#2:373\n1603#2,9:374\n1855#2:383\n1856#2:385\n1612#2:386\n1603#2,9:387\n1855#2:396\n1856#2:398\n1612#2:399\n1603#2,9:400\n1855#2:409\n1856#2:411\n1612#2:412\n1#3:358\n1#3:371\n1#3:384\n1#3:397\n1#3:410\n*S KotlinDebug\n*F\n+ 1 IntelligentEditingRecommendationUtils.kt\ncom/oplus/gallery/photoeditor/util/IntelligentEditingRecommendationUtils\n*L\n57#1:333,2\n91#1:335,2\n133#1:337,2\n161#1:339,2\n186#1:341,2\n207#1:343,2\n229#1:345,3\n324#1:348,9\n324#1:357\n324#1:359\n324#1:360\n325#1:361,9\n325#1:370\n325#1:372\n325#1:373\n326#1:374,9\n326#1:383\n326#1:385\n326#1:386\n327#1:387,9\n327#1:396\n327#1:398\n327#1:399\n328#1:400,9\n328#1:409\n328#1:411\n328#1:412\n324#1:358\n325#1:371\n326#1:384\n327#1:397\n328#1:410\n*E\n"})
/* loaded from: classes10.dex */
public final class d6b {

    /* compiled from: IntelligentEditingRecommendationUtils.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ String $effectName;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str) {
            super(0);
            this.$effectName = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[isBestTakeEnhanced] " + this.$effectName;
        }
    }

    /* compiled from: IntelligentEditingRecommendationUtils.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ yde $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(yde yde) {
            super(0);
            this.$it = yde;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[isBestTakeEnhanced] isEnhanced:" + ((l4) this.$it).k;
        }
    }

    @JvmStatic
    public static final List<String> a(String str) {
        AvEffect.u uVar = AvEffect.u.f14122a;
        uVar.getClass();
        String str2 = AvEffect.u.b;
        if (Intrinsics.areEqual(str, str2)) {
            uVar.getClass();
            AvEffect.j0.f14111a.getClass();
            String str3 = AvEffect.j0.b;
            AvEffect.j.f14110a.getClass();
            String str4 = AvEffect.j.b;
            AvEffect.g.f14104a.getClass();
            String str5 = AvEffect.g.b;
            AvEffect.d.f14098a.getClass();
            return CollectionsKt.listOf((Object[]) new String[]{str2, str3, str4, str5, AvEffect.d.b});
        }
        AvEffect.j jVar = AvEffect.j.f14110a;
        jVar.getClass();
        String str6 = AvEffect.j.b;
        if (Intrinsics.areEqual(str, str6)) {
            jVar.getClass();
            uVar.getClass();
            AvEffect.g.f14104a.getClass();
            String str7 = AvEffect.g.b;
            AvEffect.d.f14098a.getClass();
            return CollectionsKt.listOf((Object[]) new String[]{str6, str2, str7, AvEffect.d.b});
        }
        AvEffect.d dVar = AvEffect.d.f14098a;
        dVar.getClass();
        String str8 = AvEffect.d.b;
        if (!Intrinsics.areEqual(str, str8)) {
            return null;
        }
        dVar.getClass();
        AvEffect.j0.f14111a.getClass();
        String str9 = AvEffect.j0.b;
        jVar.getClass();
        AvEffect.g.f14104a.getClass();
        String str10 = AvEffect.g.b;
        uVar.getClass();
        return CollectionsKt.listOf((Object[]) new String[]{str8, str9, str6, str10, str2});
    }

    @JvmStatic
    public static final ArrayList b(yde yde, String str) {
        jf jfVar;
        l4 l4Var;
        f47.c cVar;
        kf kfVar;
        eva eva;
        tqm tqm;
        AvEffect.j0.f14111a.getClass();
        if (Intrinsics.areEqual(str, AvEffect.j0.b)) {
            if (yde instanceof tqm) {
                tqm = (tqm) yde;
            } else {
                tqm = null;
            }
            if (tqm != null) {
                return tqm.B;
            }
            return null;
        }
        AvEffect.u.f14122a.getClass();
        if (Intrinsics.areEqual(str, AvEffect.u.b)) {
            if (yde instanceof eva) {
                eva = (eva) yde;
            } else {
                eva = null;
            }
            if (eva != null) {
                return eva.g;
            }
            return null;
        }
        AvEffect.j.f14110a.getClass();
        if (Intrinsics.areEqual(str, AvEffect.j.b)) {
            if (yde instanceof kf) {
                kfVar = (kf) yde;
            } else {
                kfVar = null;
            }
            if (kfVar != null) {
                return kfVar.g;
            }
            return null;
        }
        AvEffect.g.f14104a.getClass();
        if (Intrinsics.areEqual(str, AvEffect.g.b)) {
            if (yde instanceof f47.c) {
                cVar = (f47.c) yde;
            } else {
                cVar = null;
            }
            if (cVar != null) {
                return cVar.g;
            }
            return null;
        }
        AvEffect.d.f14098a.getClass();
        if (Intrinsics.areEqual(str, AvEffect.d.b)) {
            if (yde instanceof l4) {
                l4Var = (l4) yde;
            } else {
                l4Var = null;
            }
            if (l4Var != null) {
                return l4Var.g;
            }
            return null;
        }
        AvEffect.k.f14112a.getClass();
        if (!Intrinsics.areEqual(str, AvEffect.k.b)) {
            return null;
        }
        if (yde instanceof jf) {
            jfVar = (jf) yde;
        } else {
            jfVar = null;
        }
        if (jfVar != null) {
            return jfVar.g;
        }
        return null;
    }

    @JvmStatic
    public static final ArrayList c(String str, xpa xpa) {
        List<yde> list;
        ArrayList arrayList;
        l4 l4Var;
        f47.c cVar;
        kf kfVar;
        tqm tqm;
        eva eva;
        if (xpa != null) {
            list = (List) han.d(xpa, "OperatingVM/FindALLRecord", str);
        } else {
            list = null;
        }
        AvEffect.u.f14122a.getClass();
        if (!Intrinsics.areEqual(str, AvEffect.u.b)) {
            AvEffect.j0.f14111a.getClass();
            if (!Intrinsics.areEqual(str, AvEffect.j0.b)) {
                AvEffect.j.f14110a.getClass();
                if (!Intrinsics.areEqual(str, AvEffect.j.b)) {
                    AvEffect.g.f14104a.getClass();
                    if (!Intrinsics.areEqual(str, AvEffect.g.b)) {
                        AvEffect.d.f14098a.getClass();
                        if (!Intrinsics.areEqual(str, AvEffect.d.b) || list == null) {
                            return null;
                        }
                        arrayList = new ArrayList();
                        for (yde yde : list) {
                            if (yde instanceof l4) {
                                l4Var = (l4) yde;
                            } else {
                                l4Var = null;
                            }
                            if (l4Var != null) {
                                arrayList.add(l4Var);
                            }
                        }
                    } else if (list == null) {
                        return null;
                    } else {
                        arrayList = new ArrayList();
                        for (yde yde2 : list) {
                            if (yde2 instanceof f47.c) {
                                cVar = (f47.c) yde2;
                            } else {
                                cVar = null;
                            }
                            if (cVar != null) {
                                arrayList.add(cVar);
                            }
                        }
                    }
                } else if (list == null) {
                    return null;
                } else {
                    arrayList = new ArrayList();
                    for (yde yde3 : list) {
                        if (yde3 instanceof kf) {
                            kfVar = (kf) yde3;
                        } else {
                            kfVar = null;
                        }
                        if (kfVar != null) {
                            arrayList.add(kfVar);
                        }
                    }
                }
            } else if (list == null) {
                return null;
            } else {
                arrayList = new ArrayList();
                for (yde yde4 : list) {
                    if (yde4 instanceof tqm) {
                        tqm = (tqm) yde4;
                    } else {
                        tqm = null;
                    }
                    if (tqm != null) {
                        arrayList.add(tqm);
                    }
                }
            }
        } else if (list == null) {
            return null;
        } else {
            arrayList = new ArrayList();
            for (yde yde5 : list) {
                if (yde5 instanceof eva) {
                    eva = (eva) yde5;
                } else {
                    eva = null;
                }
                if (eva != null) {
                    arrayList.add(eva);
                }
            }
        }
        return arrayList;
    }

    @JvmStatic
    public static final boolean d(xpa xpa) {
        List list;
        if (!(xpa == null || (list = (List) han.d(xpa, "OperatingVM/FindSpecificRecords", new x18(-1, RecordFindType.FIND_ALL, 4))) == null)) {
            List<yde> list2 = list;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                for (yde yde : list2) {
                    if (yde instanceof f60) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @JvmStatic
    public static final boolean e(xpa xpa) {
        AvEffect.d.f14098a.getClass();
        List<String> a2 = a(AvEffect.d.b);
        if (a2 == null) {
            return false;
        }
        boolean z = false;
        for (String str : a2) {
            if (z) {
                break;
            }
            kg8.c("IntelligentEditingRecommendationUtils", 5, new a(str));
            ArrayList<yde> c = c(str, xpa);
            if (c != null) {
                for (yde yde : c) {
                    if (!z) {
                        if (yde instanceof l4) {
                            kg8.c("IntelligentEditingRecommendationUtils", 5, new b(yde));
                            z = ((l4) yde).k;
                        } else {
                            ArrayList<yde> b2 = b(yde, str);
                            if (b2 != null) {
                                boolean z2 = false;
                                for (yde yde2 : b2) {
                                    if (!z2 && (yde2 instanceof l4)) {
                                        kg8.c("IntelligentEditingRecommendationUtils", 5, new z5b(yde2));
                                        z2 = ((l4) yde2).k;
                                    }
                                }
                                z = z2;
                            } else {
                                z = false;
                            }
                        }
                    }
                }
            }
        }
        return z;
    }
}
