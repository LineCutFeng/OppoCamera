package com.oplus.gallery.framework.abilities.watermark.masterstyle;

import com.oplus.ocs.ipu.watermark.masterwatermark.MasterWatermarkJsonReader;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: WatermarkMasterStyle.kt */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class WatermarkMasterStyleKt$XPAN_STYLE_FIELDS$2 extends Lambda implements Function0<Set<? extends String>> {
    public static final WatermarkMasterStyleKt$XPAN_STYLE_FIELDS$2 INSTANCE = new WatermarkMasterStyleKt$XPAN_STYLE_FIELDS$2();

    public WatermarkMasterStyleKt$XPAN_STYLE_FIELDS$2() {
        super(0);
    }

    /* Return type fixed from 'java.util.Set<java.lang.String>' to match base method */
    @Override // kotlin.jvm.functions.Function0
    public final Set<? extends String> invoke() {
        return SetsKt.setOf((Object[]) new String[]{"xpanMaxScale", "xpanMinScale", MasterWatermarkJsonReader.ElementContentChild.XPAN_WIDTH, MasterWatermarkJsonReader.ElementContentChild.XPAN_HEIGHT, MasterWatermarkJsonReader.ElementPaintChild.FONT_WEIGHT_XPAN, MasterWatermarkJsonReader.ElementPaintChild.TEXT_SIZE_XPAN, MasterWatermarkJsonReader.ElementPaintChild.LETTER_SPACING_XPAN, MasterWatermarkJsonReader.ElementPaintChild.LINE_HEIGHT_XPAN});
    }
}
