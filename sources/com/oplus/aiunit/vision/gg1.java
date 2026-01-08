package com.oplus.aiunit.vision;

import androidx.collection.ArrayMap;
import com.oplus.aiunit.vision.y4d;
import com.oplus.tbluniformeditor.plugins.mosaic.Consts;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MosaicRecord.kt */
/* loaded from: classes10.dex */
public final class gg1 extends x4d {
    public gg1(eg1 eg1) {
        Intrinsics.checkNotNullParameter(eg1, "param");
        d().put(Constants.GLOBAL_KEY_EXECUTE_COMMAND, Consts.CMD_MOSAIC_AUTO_MOSAIC);
        d().put(Consts.KEY_PIXEL_SIZE, Float.valueOf(eg1.b));
        d().put(Consts.KEY_DOT_SIZE, Float.valueOf(eg1.c));
        d().put(Consts.KEY_BLUR_LEVEL, Float.valueOf(eg1.d));
        ArrayMap<String, Object> d = d();
        int i = y4d.a.f12401a[eg1.e.ordinal()];
        int i2 = 1;
        if (i != 1) {
            if (i != 2) {
                if (i == 4) {
                    i2 = 2;
                }
            }
            d.put(Consts.KEY_AUTO_MOSAIC_TYPE, Integer.valueOf(i2));
            d().put(Consts.KEY_AUTO_MOSAIC_RECTS, eg1.f);
            d().put(Consts.KEY_RESET_CONTEXT, Boolean.valueOf(eg1.f3671a));
        }
        i2 = 0;
        d.put(Consts.KEY_AUTO_MOSAIC_TYPE, Integer.valueOf(i2));
        d().put(Consts.KEY_AUTO_MOSAIC_RECTS, eg1.f);
        d().put(Consts.KEY_RESET_CONTEXT, Boolean.valueOf(eg1.f3671a));
    }

    @Override // com.oplus.aiunit.vision.yde
    public final boolean k(yde yde) {
        Intrinsics.checkNotNullParameter(yde, "record");
        if (!(yde instanceof gg1) || !Intrinsics.areEqual(e(), yde.e())) {
            return false;
        }
        return true;
    }
}
