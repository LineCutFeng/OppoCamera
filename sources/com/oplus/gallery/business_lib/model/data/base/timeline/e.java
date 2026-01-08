package com.oplus.gallery.business_lib.model.data.base.timeline;

import android.text.format.DateUtils;
import com.oplus.aiunit.vision.gam;
import com.oplus.aiunit.vision.uam;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PickedDayAlbum.kt */
/* loaded from: classes8.dex */
public final class e extends Lambda implements Function2<List<? extends gam>, gam, Boolean> {
    final /* synthetic */ Map<String, Integer> $monthItemCountMap;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public e(Map<String, Integer> map) {
        super(2);
        this.$monthItemCountMap = map;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Boolean invoke(List<? extends gam> list, gam gam) {
        return invoke((List<gam>) list, gam);
    }

    public final Boolean invoke(List<gam> list, gam gam) {
        Intrinsics.checkNotNullParameter(list, "mergeNodes");
        Intrinsics.checkNotNullParameter(gam, "nextNode");
        gam gam2 = (gam) CollectionsKt.last((List<? extends Object>) list);
        int i = PickedDayAlbum.Y;
        int i2 = 0;
        String substring = gam.f4497a.substring(0, 4);
        Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
        String substring2 = gam2.f4497a.substring(0, 4);
        Intrinsics.checkNotNullExpressionValue(substring2, "substring(...)");
        if (!Intrinsics.areEqual(substring, substring2)) {
            return Boolean.FALSE;
        }
        uam.k kVar = uam.f10726a;
        if (DateUtils.isToday(gam2.c) || DateUtils.isToday(gam.c)) {
            return Boolean.FALSE;
        }
        Map<String, Integer> map = this.$monthItemCountMap;
        String substring3 = gam2.f4497a.substring(0, 6);
        Intrinsics.checkNotNullExpressionValue(substring3, "substring(...)");
        Integer num = map.get(substring3);
        int intValue = num != null ? num.intValue() : 0;
        Map<String, Integer> map2 = this.$monthItemCountMap;
        String substring4 = gam.f4497a.substring(0, 6);
        Intrinsics.checkNotNullExpressionValue(substring4, "substring(...)");
        Integer num2 = map2.get(substring4);
        if (num2 != null) {
            i2 = num2.intValue();
        }
        if (intValue > 2 || i2 > 2) {
            return Boolean.FALSE;
        }
        return Boolean.TRUE;
    }
}
