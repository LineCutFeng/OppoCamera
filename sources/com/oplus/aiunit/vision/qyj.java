package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.foundation.util.R$array;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: SeriesUtils.kt */
@SourceDebugExtension({"SMAP\nSeriesUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SeriesUtils.kt\ncom/oplus/gallery/foundation/util/brandconfig/SeriesUtils\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,200:1\n12720#2,3:201\n1#3:204\n*S KotlinDebug\n*F\n+ 1 SeriesUtils.kt\ncom/oplus/gallery/foundation/util/brandconfig/SeriesUtils\n*L\n62#1:201,3\n*E\n"})
/* loaded from: classes9.dex */
public final class qyj {

    /* renamed from: a  reason: collision with root package name */
    public static final Map<String, Integer> f9216a;

    static {
        Map createMapBuilder = MapsKt.createMapBuilder();
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        String[] i = qxi.i(R$array.series_type, context);
        HashMap hashMap = new HashMap();
        for (String str : i) {
            List list = StringsKt__StringsKt.split$default(str, new String[]{"|"}, false, 0, 6, (Object) null);
            int parseInt = Integer.parseInt((String) list.get(0));
            for (String str2 : CollectionsKt.slice(list, RangesKt.until(1, list.size()))) {
                Integer valueOf = Integer.valueOf(parseInt);
                String lowerCase = str2.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                hashMap.put(lowerCase, valueOf);
            }
        }
        createMapBuilder.putAll(hashMap);
        f9216a = MapsKt.build(createMapBuilder);
    }

    @JvmStatic
    public static final boolean a(String str, int... iArr) {
        Intrinsics.checkNotNullParameter(str, "currentSeries");
        Intrinsics.checkNotNullParameter(iArr, "seriesType");
        kg8.e("SeriesUtils", "checkSeries, currentSeries = " + str + ", seriesType = " + iArr, null);
        String lowerCase = str.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        Integer num = f9216a.get(lowerCase);
        if (num != null) {
            return ArraysKt.contains(iArr, num.intValue());
        }
        return false;
    }
}
