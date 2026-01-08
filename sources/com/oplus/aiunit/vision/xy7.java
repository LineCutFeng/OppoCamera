package com.oplus.aiunit.vision;

import com.oplus.tbluniformeditor.plugins.filter.data.Const;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: FilterConstant.kt */
@SourceDebugExtension({"SMAP\nFilterConstant.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FilterConstant.kt\ncom/oplus/gallery/basebiz/constants/FilterConstant\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,510:1\n453#2:511\n403#2:512\n1238#3,4:513\n*S KotlinDebug\n*F\n+ 1 FilterConstant.kt\ncom/oplus/gallery/basebiz/constants/FilterConstant\n*L\n445#1:511\n445#1:512\n445#1:513,4\n*E\n"})
/* loaded from: classes8.dex */
public final class xy7 {

    /* renamed from: a  reason: collision with root package name */
    public static final Map<String, String> f12325a = MapsKt.mapOf(TuplesKt.to(Const.KEY_FILTER_FRESH, Const.CMD_FILTER_FRESH), TuplesKt.to(Const.KEY_FILTER_CLEAR, Const.CMD_FILTER_CLEAR), TuplesKt.to(Const.KEY_FILTER_WARM, Const.CMD_FILTER_WARM), TuplesKt.to(Const.KEY_FILTER_FILM, Const.CMD_FILTER_FILM), TuplesKt.to(Const.KEY_FILTER_MODERN, Const.CMD_FILTER_MODERN), TuplesKt.to(Const.KEY_FILTER_JIANG_WEN_ONE, Const.CMD_FILTER_JIANG_WEN_ONE), TuplesKt.to(Const.KEY_FILTER_JIANG_WEN_TWO, Const.CMD_FILTER_JIANG_WEN_TWO), TuplesKt.to(Const.KEY_FILTER_BKANDWH, Const.CMD_FILTER_BKANDWH), TuplesKt.to(Const.KEY_FILTER_CONTRAST, Const.CMD_FILTER_CONTRAST), TuplesKt.to(Const.KEY_FILTER_GRAY, Const.CMD_FILTER_GRAY), TuplesKt.to(Const.KEY_FILTER_COOL, Const.CMD_FILTER_COOL), TuplesKt.to(Const.KEY_FILTER_VINTAGE, Const.CMD_FILTER_VINTAGE), TuplesKt.to(Const.KEY_FILTER_FADE, Const.CMD_FILTER_FADE), TuplesKt.to(Const.KEY_FILTER_MIST, Const.CMD_FILTER_MIST), TuplesKt.to(Const.KEY_FILTER_FOOD, Const.CMD_FILTER_FOOD), TuplesKt.to(Const.KEY_FILTER_AUTUMN, Const.CMD_FILTER_AUTUMN), TuplesKt.to(Const.KEY_FILTER_CITY, Const.CMD_FILTER_CITY), TuplesKt.to(Const.KEY_FILTER_COUNTRY, Const.CMD_FILTER_COUNTRY), TuplesKt.to(Const.KEY_FILTER_SUNSET, Const.CMD_FILTER_SUNSET), TuplesKt.to(Const.KEY_FILTER_VOYAGE, Const.CMD_FILTER_VOYAGE), TuplesKt.to(Const.KEY_FILTER_FOREST, Const.CMD_FILTER_FOREST), TuplesKt.to(Const.KEY_FILTER_FLAMINGO, Const.CMD_FILTER_FLAMINGO), TuplesKt.to(Const.KEY_FILTER_CYBERPUNK, Const.CMD_FILTER_CYBERPUNK), TuplesKt.to(Const.KEY_CAMERA_FILTER_RADIANCE, Const.CMD_CAMERA_FILTER_RADIANCE), TuplesKt.to(Const.KEY_CAMERA_FILTER_SERENITY, Const.CMD_CAMERA_FILTER_SERENITY), TuplesKt.to(Const.KEY_CAMERA_FILTER_EMERALD, Const.CMD_CAMERA_FILTER_EMERALD));
    public static final Map<String, String> b = MapsKt.mapOf(TuplesKt.to("4D3FAEAB8C300C19B7BB53D8BE12029A", "fuji-eterna-v2.cube.rgb.bin"), TuplesKt.to("F6CAE5F4488D6193A7B15FADAD143060", "vivid-warm.cube.rgb.bin"), TuplesKt.to("B00BD05F55C4FFA4ABBD4A4B45D8A2E9", "vivid-cool.cube.rgb.bin"), TuplesKt.to("ABEF4E662C79BF96119F1D448F1D45C4", "vivid-lut.cube.rgb.bin"), TuplesKt.to("6CA0079885CF060F5B8D3B1E3D2F7F85", "mono.cube.rgb.bin"), TuplesKt.to("B4A1F3551E525603BCF562C9F44126E0", "blackandwhite.cube.rgb.bin"), TuplesKt.to("F999E3C0D4B7DF3B360FF59E026552AF", "natural.cube.rgb.bin"), TuplesKt.to("7342526D702884C9D67E8AB375F52B33", "gourmet.cube.rgb.bin"), TuplesKt.to("711D72D82F076199A99344815631EC9F", "kodak.cube.rgb.bin"), TuplesKt.to("B903DBA304F5848F3FC00527421E72EE", "fuji.cube.rgb.bin"), TuplesKt.to("31ECA56CF8EF45B57035967CF91A41DD", "morandi.cube.rgb.bin"), TuplesKt.to("EE3CF9F64F3AF8B56039FF2E0FC6148A", "cyberpunk-kitsch-3.1.CUBE.rgb.bin"), TuplesKt.to("BF7B94FDC08B73D0CC07A9465A0089A4", "Radiance.cube.rgb.bin"), TuplesKt.to("88A184C54B745AEE029D012DF8EB0475", "Serenity.cube.rgb.bin"), TuplesKt.to("5C5B8B9EBB4F909D35931D3FF866CD1A", "Emerald.cube.rgb.bin"), TuplesKt.to("1752091CDB54CCC48344A788355BF7E9", "neon-2020.cube.rgb.bin"));
    public static final Map<String, String> c = MapsKt.mapOf(TuplesKt.to("fuji-eterna-v2.cube.rgb.bin", Const.CMD_CAMERA_FILTER_FUJI_ETERNA), TuplesKt.to("vivid-warm.cube.rgb.bin", Const.CMD_CAMERA_FILTER_VIVID_WARM), TuplesKt.to("vivid-cool.cube.rgb.bin", Const.CMD_CAMERA_FILTER_VIVID_COOL), TuplesKt.to("vivid-lut.cube.rgb.bin", Const.CMD_CAMERA_FILTER_VIVID_LUT), TuplesKt.to("mono.cube.rgb.bin", Const.CMD_CAMERA_FILTER_MONO), TuplesKt.to("blackandwhite.cube.rgb.bin", Const.CMD_CAMERA_FILTER_BLACK_AND_WHITE), TuplesKt.to("natural.cube.rgb.bin", Const.CMD_CAMERA_FILTER_NATURAL), TuplesKt.to("gourmet.cube.rgb.bin", Const.CMD_CAMERA_FILTER_GOURMET), TuplesKt.to("kodak.cube.rgb.bin", Const.CMD_CAMERA_FILTER_KODAK), TuplesKt.to("fuji.cube.rgb.bin", Const.CMD_CAMERA_FILTER_FUJI), TuplesKt.to("morandi.cube.rgb.bin", Const.CMD_CAMERA_FILTER_MORANDI), TuplesKt.to("cyberpunk-kitsch-3.1.CUBE.rgb.bin", Const.CMD_CAMERA_FILTER_CYBERPUNK), TuplesKt.to("Radiance.cube.rgb.bin", Const.CMD_CAMERA_FILTER_RADIANCE), TuplesKt.to("Serenity.cube.rgb.bin", Const.CMD_CAMERA_FILTER_SERENITY), TuplesKt.to("Emerald.cube.rgb.bin", Const.CMD_CAMERA_FILTER_EMERALD), TuplesKt.to("neon-2020.cube.rgb.bin", Const.CMD_CAMERA_FILTER_NEON_2020));
    public static final Map<String, String> d = MapsKt.mapOf(TuplesKt.to("fuji-eterna-v2.cube.rgb.bin", Const.KEY_CAMERA_FILTER_FUJI_ETERNA), TuplesKt.to("vivid-warm.cube.rgb.bin", Const.KEY_CAMERA_FILTER_VIVID_WARM), TuplesKt.to("vivid-cool.cube.rgb.bin", Const.KEY_CAMERA_FILTER_VIVID_COOL), TuplesKt.to("vivid-lut.cube.rgb.bin", Const.KEY_CAMERA_FILTER_VIVID_LUT), TuplesKt.to("mono.cube.rgb.bin", Const.KEY_CAMERA_FILTER_MONO), TuplesKt.to("blackandwhite.cube.rgb.bin", Const.KEY_CAMERA_FILTER_BLACK_AND_WHITE), TuplesKt.to("natural.cube.rgb.bin", Const.KEY_CAMERA_FILTER_NATURAL), TuplesKt.to("gourmet.cube.rgb.bin", Const.KEY_CAMERA_FILTER_GOURMET), TuplesKt.to("kodak.cube.rgb.bin", Const.KEY_CAMERA_FILTER_KODAK), TuplesKt.to("fuji.cube.rgb.bin", Const.KEY_CAMERA_FILTER_FUJI), TuplesKt.to("morandi.cube.rgb.bin", Const.KEY_CAMERA_FILTER_MORANDI), TuplesKt.to("cyberpunk-kitsch-3.1.CUBE.rgb.bin", Const.KEY_CAMERA_FILTER_CYBERPUNK), TuplesKt.to("Radiance.cube.rgb.bin", Const.KEY_CAMERA_FILTER_RADIANCE), TuplesKt.to("Serenity.cube.rgb.bin", Const.KEY_CAMERA_FILTER_SERENITY), TuplesKt.to("Emerald.cube.rgb.bin", Const.KEY_CAMERA_FILTER_EMERALD), TuplesKt.to("neon-2020.cube.rgb.bin", Const.KEY_CAMERA_FILTER_NEON_2020));
    public static final ArrayList<String> e = CollectionsKt.arrayListOf(Const.KEY_FILTER_JIANG_WEN_ONE, Const.KEY_FILTER_JIANG_WEN_TWO);
    public static final ArrayList<String> f = CollectionsKt.arrayListOf(Const.KEY_CAMERA_FILTER_RADIANCE, Const.KEY_CAMERA_FILTER_SERENITY, Const.KEY_CAMERA_FILTER_EMERALD);
    public static final ArrayList<String> g = CollectionsKt.arrayListOf("ccd_base_warm.bin", "800t.bin");
    public static final LinkedHashMap h;

    static {
        Map<String, Object> c2 = v08.c(null);
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(c2.size()));
        Iterator<T> it = c2.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Object key = entry.getKey();
            Object value = entry.getValue();
            Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.Int");
            linkedHashMap.put(key, Integer.valueOf(((Integer) value).intValue()));
        }
        h = linkedHashMap;
    }
}
