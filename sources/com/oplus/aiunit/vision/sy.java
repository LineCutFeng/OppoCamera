package com.oplus.aiunit.vision;

import android.graphics.RectF;
import androidx.collection.ArrayMap;
import com.oplus.gallery.photoeditor.editingvvm.aicomposition.bean.AiCompositionRule;
import com.oplus.tbluniformeditor.plugins.aicomposition.Constant;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;

/* compiled from: AiCompositionRecord.kt */
@SourceDebugExtension({"SMAP\nAiCompositionRecord.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AiCompositionRecord.kt\ncom/oplus/gallery/photoeditor/editingvvm/aicomposition/AiCompositionRecord\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,310:1\n1#2:311\n800#3,11:312\n766#3:323\n857#3,2:324\n1549#3:326\n1620#3,3:327\n1549#3:332\n1620#3,3:333\n1549#3:338\n1620#3,3:339\n37#4,2:330\n37#4,2:336\n37#4,2:342\n*S KotlinDebug\n*F\n+ 1 AiCompositionRecord.kt\ncom/oplus/gallery/photoeditor/editingvvm/aicomposition/AiCompositionRecord\n*L\n109#1:312,11\n110#1:323\n110#1:324,2\n142#1:326\n142#1:327,3\n143#1:332\n143#1:333,3\n145#1:338\n145#1:339,3\n142#1:330,2\n143#1:336,2\n145#1:342,2\n*E\n"})
/* loaded from: classes10.dex */
public final class sy extends uz5 {
    public static final Map<KClass<? extends yde>, Integer> k = MapsKt.mapOf(TuplesKt.to(Reflection.getOrCreateKotlinClass(jxa.class), 0), TuplesKt.to(Reflection.getOrCreateKotlinClass(sy.class), 1), TuplesKt.to(Reflection.getOrCreateKotlinClass(gv.class), 2), TuplesKt.to(Reflection.getOrCreateKotlinClass(c08.class), 3), TuplesKt.to(Reflection.getOrCreateKotlinClass(tqm.class), 5));
    public final boolean i;
    public final ArrayList j;

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public sy(java.lang.String r10, long r11, boolean r13, int r14, boolean r15, boolean r16) {
        /*
            r9 = this;
            r6 = r9
            r0 = r10
            java.lang.String r1 = "command"
            java.lang.String r2 = "ai_composition_plugin_cmd_start"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r1)
            java.lang.String r1 = "id"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r1)
            com.oplus.gallery.framework.abilities.editing.effect.AvEffect$e r1 = com.oplus.gallery.framework.abilities.editing.effect.AvEffect.e.f14100a
            r1.getClass()
            java.lang.String r1 = com.oplus.gallery.framework.abilities.editing.effect.AvEffect.e.b
            r3 = 8
            kotlin.Pair[] r3 = new kotlin.Pair[r3]
            java.lang.String r4 = "global_key_execute_command"
            kotlin.Pair r2 = kotlin.TuplesKt.to(r4, r2)
            r7 = 0
            r3[r7] = r2
            java.lang.String r2 = "ai_composition_key_id"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r2, r10)
            r2 = 1
            r3[r2] = r0
            java.lang.String r0 = "ai_composition_timeout"
            java.lang.Long r2 = java.lang.Long.valueOf(r11)
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r2)
            r2 = 2
            r3[r2] = r0
            boolean r0 = com.oplus.aiunit.vision.bi8.f2380a
            if (r0 == 0) goto L_0x0049
            kotlin.Lazy r0 = com.oplus.aiunit.vision.ci8.r1
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            goto L_0x004a
        L_0x0049:
            r0 = r7
        L_0x004a:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            java.lang.String r2 = "ai_composition_debug"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r2, r0)
            r2 = 3
            r3[r2] = r0
            long r4 = java.lang.System.currentTimeMillis()
            java.lang.String r0 = java.lang.String.valueOf(r4)
            java.lang.String r2 = "ai_composition_timestamp"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r2, r0)
            r8 = 4
            r3[r8] = r0
            java.lang.String r0 = "ai_composition_tilt_version"
            java.lang.Integer r2 = java.lang.Integer.valueOf(r14)
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r2)
            r2 = 5
            r3[r2] = r0
            java.lang.String r0 = "ai_composition_tilt_x_enable"
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r15)
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r2)
            r2 = 6
            r3[r2] = r0
            java.lang.String r0 = "ai_composition_tilt_y_enable"
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r16)
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r2)
            r2 = 7
            r3[r2] = r0
            androidx.collection.ArrayMap r2 = androidx.collection.ArrayMapKt.arrayMapOf(r3)
            r3 = 0
            r5 = 4
            r0 = r9
            r4 = r13
            r0.<init>(r1, r2, r3, r4, r5)
            java.lang.String r0 = "feature_is_support_project_save"
            boolean r0 = com.oplus.aiunit.vision.bq4.e(r0, r7, r8)
            r6.i = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r0.add(r9)
            r6.j = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.sy.<init>(java.lang.String, long, boolean, int, boolean, boolean):void");
    }

    @Override // com.oplus.aiunit.vision.yde
    public final boolean i() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.yde
    public final boolean j() {
        return this.i;
    }

    @Override // com.oplus.aiunit.vision.yde
    public final void l(yde yde) {
        Intrinsics.checkNotNullParameter(yde, "operatingRecord");
        if (!(yde instanceof sy)) {
            List<yde> m = yde.m();
            ArrayList arrayList = new ArrayList();
            for (Object obj : m) {
                if (obj instanceof jxa) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : m) {
                if (!(((yde) obj2) instanceof jxa)) {
                    arrayList2.add(obj2);
                }
            }
            this.j.addAll(0, CollectionsKt.plus((Collection) arrayList, (Iterable) arrayList2));
        }
    }

    @Override // com.oplus.aiunit.vision.yde
    public final List<yde> m() {
        ArrayList arrayList = this.j;
        Intrinsics.checkNotNullParameter(arrayList, "recordList");
        LinkedList linkedList = new LinkedList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (!((yde) next).d) {
                arrayList3.add(next);
            }
        }
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            yde yde = (yde) it2.next();
            if (!yde.j() || !yde.i()) {
                if (!arrayList2.isEmpty()) {
                    linkedList.add(CollectionsKt.reversed(CollectionsKt.sortedWith(arrayList2, new ry())));
                    arrayList2 = new ArrayList();
                }
                arrayList2.add(yde);
                linkedList.add(arrayList2);
                arrayList2 = new ArrayList();
            } else {
                arrayList2.add(yde);
            }
        }
        if (!arrayList2.isEmpty()) {
            linkedList.add(CollectionsKt.reversed(CollectionsKt.sortedWith(arrayList2, new qy())));
            new ArrayList();
        }
        return CollectionsKt.flatten(linkedList);
    }

    public final void o(cz czVar) {
        int i;
        Intrinsics.checkNotNullParameter(czVar, "result");
        d().put(Constant.AI_COMPOSITION_KEY_RESPONSE_CODE, Integer.valueOf(czVar.f3050a));
        d().put(Constant.AI_COMPOSITION_KEY_RESPONSE_SPECIFY_CODE, Integer.valueOf(czVar.b));
        d().put(Constant.AI_COMPOSITION_KEY_RESPONSE_MSG, czVar.c);
        d().put(Constant.AI_COMPOSITION_KEY_RESPONSE_ROTATION_ANGLE, Float.valueOf(czVar.e));
        d().put(Constant.AI_COMPOSITION_KEY_RESPONSE_TILT_X_ANGLE, Float.valueOf(czVar.f));
        d().put(Constant.AI_COMPOSITION_KEY_RESPONSE_TILT_Y_ANGLE, Float.valueOf(czVar.g));
        ArrayMap<String, Object> d = d();
        List<zw> list = czVar.h;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (zw zwVar : list) {
            arrayList.add(zwVar.f13160a);
        }
        d.put(Constant.AI_COMPOSITION_KEY_RESPONSE_RECOMMEND_TYPE_LIST, arrayList.toArray(new String[0]));
        ArrayMap<String, Object> d2 = d();
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (zw zwVar2 : list) {
            arrayList2.add(zwVar2.b);
        }
        d2.put(Constant.AI_COMPOSITION_KEY_RESPONSE_RECOMMEND_RECT_LIST, arrayList2.toArray(new RectF[0]));
        ArrayMap<String, Object> d3 = d();
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (zw zwVar3 : list) {
            AiCompositionRule aiCompositionRule = zwVar3.c;
            if (aiCompositionRule != null) {
                i = aiCompositionRule.getValue();
            } else {
                i = -1;
            }
            arrayList3.add(Integer.valueOf(i));
        }
        d3.put(Constant.AI_COMPOSITION_KEY_RESPONSE_RECOMMEND_RATIO_TYPE_LIST, arrayList3.toArray(new Integer[0]));
    }
}
