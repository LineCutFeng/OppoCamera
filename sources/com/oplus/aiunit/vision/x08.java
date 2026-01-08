package com.oplus.aiunit.vision;

import com.oplus.tbluniformeditor.plugins.filter.data.Const;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: FilterTracker.kt */
@SourceDebugExtension({"SMAP\nFilterTracker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FilterTracker.kt\ncom/oplus/gallery/photoeditor/track/FilterTracker\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,146:1\n1855#2,2:147\n*S KotlinDebug\n*F\n+ 1 FilterTracker.kt\ncom/oplus/gallery/photoeditor/track/FilterTracker\n*L\n86#1:147,2\n*E\n"})
/* loaded from: classes10.dex */
public final class x08 {

    /* renamed from: a  reason: collision with root package name */
    public static final Lazy f11920a = LazyKt.lazy(a.INSTANCE);
    public static final Map<String, String> b = MapsKt.mapOf(TuplesKt.to(Const.CMD_FILTER_ORIGINAL, Const.KEY_FILTER_ORIGINAL), TuplesKt.to(Const.CMD_FILTER_FRESH, Const.KEY_FILTER_FRESH), TuplesKt.to(Const.CMD_FILTER_CLEAR, Const.KEY_FILTER_CLEAR), TuplesKt.to(Const.CMD_FILTER_WARM, Const.KEY_FILTER_WARM), TuplesKt.to(Const.CMD_FILTER_FILM, Const.KEY_FILTER_FILM), TuplesKt.to(Const.CMD_FILTER_MODERN, Const.KEY_FILTER_MODERN), TuplesKt.to(Const.CMD_FILTER_JIANG_WEN_ONE, Const.KEY_FILTER_JIANG_WEN_ONE), TuplesKt.to(Const.CMD_FILTER_JIANG_WEN_TWO, Const.KEY_FILTER_JIANG_WEN_TWO), TuplesKt.to(Const.CMD_FILTER_BKANDWH, Const.KEY_FILTER_BKANDWH), TuplesKt.to(Const.CMD_FILTER_CONTRAST, Const.KEY_FILTER_CONTRAST), TuplesKt.to(Const.CMD_FILTER_GRAY, Const.KEY_FILTER_GRAY), TuplesKt.to(Const.CMD_FILTER_COOL, Const.KEY_FILTER_COOL), TuplesKt.to(Const.CMD_FILTER_VINTAGE, Const.KEY_FILTER_VINTAGE), TuplesKt.to(Const.CMD_FILTER_FADE, Const.KEY_FILTER_FADE), TuplesKt.to(Const.CMD_FILTER_MIST, Const.KEY_FILTER_MIST), TuplesKt.to(Const.CMD_FILTER_FOOD, Const.KEY_FILTER_FOOD), TuplesKt.to(Const.CMD_FILTER_AUTUMN, Const.KEY_FILTER_AUTUMN), TuplesKt.to(Const.CMD_FILTER_CITY, Const.KEY_FILTER_CITY), TuplesKt.to(Const.CMD_FILTER_COUNTRY, Const.KEY_FILTER_COUNTRY), TuplesKt.to(Const.CMD_FILTER_SUNSET, Const.KEY_FILTER_SUNSET), TuplesKt.to(Const.CMD_FILTER_VOYAGE, Const.KEY_FILTER_VOYAGE), TuplesKt.to(Const.CMD_FILTER_FOREST, Const.KEY_FILTER_FOREST), TuplesKt.to(Const.CMD_FILTER_FLAMINGO, Const.KEY_FILTER_FLAMINGO), TuplesKt.to(Const.CMD_FILTER_CYBERPUNK, Const.KEY_FILTER_CYBERPUNK));

    /* compiled from: FilterTracker.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<Boolean> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("feature_is_support_ipu_filter", false, 4));
        }
    }
}
