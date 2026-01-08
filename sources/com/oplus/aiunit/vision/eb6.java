package com.oplus.aiunit.vision;

import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.custom.MeicamClipMultiEffect;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: EditorAdjustState.kt */
@SourceDebugExtension({"SMAP\nEditorAdjustState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditorAdjustState.kt\ncom/oplus/gallery/videoeditorpage/video/business/adjust/EditorAdjustStateKt\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,159:1\n215#2,2:160\n*S KotlinDebug\n*F\n+ 1 EditorAdjustState.kt\ncom/oplus/gallery/videoeditorpage/video/business/adjust/EditorAdjustStateKt\n*L\n141#1:160,2\n*E\n"})
/* loaded from: classes11.dex */
public final class eb6 {
    public static final cv a(MeicamClipMultiEffect meicamClipMultiEffect, Pair<Long, Long> pair) {
        Intrinsics.checkNotNullParameter(meicamClipMultiEffect, "<this>");
        Intrinsics.checkNotNullParameter(pair, "timeRange");
        Map<Integer, Pair<Number, Boolean>> effectDataMap = meicamClipMultiEffect.getEffectDataMap();
        new fv();
        fv h = fv.h(effectDataMap, meicamClipMultiEffect.getAutoSwitch());
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (Map.Entry entry : h.f4288a.entrySet()) {
            int intValue = ((Number) entry.getKey()).intValue();
            if (intValue != 0) {
                arrayList.addAll(h.b(Integer.valueOf(intValue)));
                arrayList2.addAll(h.c(intValue));
                arrayList3.addAll(h.a(intValue));
            }
        }
        boolean autoSwitch = meicamClipMultiEffect.getAutoSwitch();
        long longValue = pair.getFirst().longValue();
        long longValue2 = pair.getSecond().longValue();
        String zhName = meicamClipMultiEffect.getZhName();
        Intrinsics.checkNotNullExpressionValue(zhName, "getZhName(...)");
        String zhName2 = meicamClipMultiEffect.getZhName();
        Intrinsics.checkNotNullExpressionValue(zhName2, "getZhName(...)");
        String enName = meicamClipMultiEffect.getEnName();
        Intrinsics.checkNotNullExpressionValue(enName, "getEnName(...)");
        return new cv(autoSwitch, arrayList2, arrayList, arrayList3, longValue, longValue2, zhName, zhName2, enName);
    }
}
