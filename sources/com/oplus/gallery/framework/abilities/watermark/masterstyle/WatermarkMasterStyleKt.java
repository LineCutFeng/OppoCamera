package com.oplus.gallery.framework.abilities.watermark.masterstyle;

import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import java.util.HashMap;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WatermarkMasterStyle.kt */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\"\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0015\u001a\u00020\u0007*\u00020\u0016\"\u000e\u0010\u0000\u001a\u00020\u0001XT¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001XT¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001XT¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001XT¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0001XT¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0007XT¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\u0007XT¢\u0006\u0002\n\u0000\"\u000e\u0010\t\u001a\u00020\u0007XT¢\u0006\u0002\n\u0000\"\u000e\u0010\n\u001a\u00020\u0007XT¢\u0006\u0002\n\u0000\"\u000e\u0010\u000b\u001a\u00020\u0007XT¢\u0006\u0002\n\u0000\"\u000e\u0010\f\u001a\u00020\u0007XT¢\u0006\u0002\n\u0000\"\u000e\u0010\r\u001a\u00020\u0001XT¢\u0006\u0002\n\u0000\"\u000e\u0010\u000e\u001a\u00020\u0001XT¢\u0006\u0002\n\u0000\"!\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\u00108BX\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0017"}, d2 = {"BG_TYPE_CUR_PIC_BLUR", "", "BG_TYPE_GRADIENT", "BG_TYPE_PURE_COLOR", "BG_TYPE_TEXTURE", "BG_TYPE_URL", "COLORS_NORMAL_GAMUT", "", "COLORS_P3_GAMUT", "PURE_COLOR_BLACK", "PURE_COLOR_FILM", "PURE_COLOR_WHITE", "PURE_FRAME_BLACK", "THUMBNAIL_TYPE_FILEPATH", "THUMBNAIL_TYPE_URL", "XPAN_STYLE_FIELDS", "", "getXPAN_STYLE_FIELDS", "()Ljava/util/Set;", "XPAN_STYLE_FIELDS$delegate", "Lkotlin/Lazy;", "toJsonString", "Lcom/oplus/gallery/framework/abilities/watermark/masterstyle/WatermarkMasterStyle;", "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 2, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class WatermarkMasterStyleKt {
    public static final int BG_TYPE_CUR_PIC_BLUR = 2;
    public static final int BG_TYPE_GRADIENT = 4;
    public static final int BG_TYPE_PURE_COLOR = 0;
    public static final int BG_TYPE_TEXTURE = 1;
    public static final int BG_TYPE_URL = 3;
    public static final String COLORS_NORMAL_GAMUT = "colorsNormal";
    public static final String COLORS_P3_GAMUT = "colorsP3";
    public static final String PURE_COLOR_BLACK = "#000000";
    public static final String PURE_COLOR_FILM = "#FFFFFF";
    public static final String PURE_COLOR_WHITE = "#FFFFFF";
    public static final String PURE_FRAME_BLACK = "#1E1E1E";
    public static final int THUMBNAIL_TYPE_FILEPATH = 1;
    public static final int THUMBNAIL_TYPE_URL = 2;
    private static final Lazy XPAN_STYLE_FIELDS$delegate = LazyKt.lazy(WatermarkMasterStyleKt$XPAN_STYLE_FIELDS$2.INSTANCE);

    /* access modifiers changed from: private */
    public static final Set<String> getXPAN_STYLE_FIELDS() {
        return (Set) XPAN_STYLE_FIELDS$delegate.getValue();
    }

    public static final String toJsonString(WatermarkMasterStyle watermarkMasterStyle) {
        Intrinsics.checkNotNullParameter(watermarkMasterStyle, "<this>");
        watermarkMasterStyle.getTitlesMap().clear();
        String json = new GsonBuilder().setPrettyPrinting().registerTypeAdapter(new TypeToken<HashMap<String, String>>() { // from class: com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkMasterStyleKt$toJsonString$1
        }.getType(), new JsonMapDeserializer()).create().toJson(watermarkMasterStyle);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }
}
