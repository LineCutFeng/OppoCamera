package com.coui.appcompat.grid;

import android.content.Context;
import android.content.res.Resources;
import com.support.grid.R$dimen;

@Deprecated
/* loaded from: classes5.dex */
public class COUIPercentUtils {
    private static final int CARD_LIST_FLAG = 2;
    private static final int LARGE_SCRREN_GRID_SIZE = 12;
    private static final int LARGE_SCRREN_WIDTH_LIMIT = 840;
    private static final int MEDIUM_SCRREN_GRID_SIZE = 8;
    private static final int MEDIUM_SCRREN_WIDTH_LIMIT = 600;
    private static final int PADDING_COUNT = 2;
    private static final int PREFERENCE_FLAG = 1;
    private static final int SMALL_SCRREN_GRID_SIZE = 4;
    private static final int SMALL_SCRREN_WIDTH_LIMIT = 480;

    @Deprecated
    public static float calculateWidth(float f, int i, int i2, int i3, Context context) {
        boolean z;
        int i4;
        if (i <= 0 || i > i2) {
            return f;
        }
        int i5 = 0;
        if (i3 == 1 || i3 == 2) {
            z = true;
        } else {
            z = false;
        }
        if (i3 == 2) {
            i4 = context.getResources().getDimensionPixelOffset(R$dimen.grid_guide_column_card_margin_start);
        } else {
            i4 = context.getResources().getDimensionPixelOffset(R$dimen.grid_guide_column_default_margin_start);
        }
        int i6 = i4 * 2;
        Resources resources = context.getResources();
        int i7 = R$dimen.grid_guide_column_gap;
        float dimensionPixelOffset = ((((f - ((float) i6)) - ((float) (resources.getDimensionPixelOffset(i7) * (i2 - 1)))) / ((float) i2)) * ((float) i)) + ((float) (Math.max(i - 1, 0) * context.getResources().getDimensionPixelOffset(i7)));
        if (z) {
            i5 = i6;
        }
        return dimensionPixelOffset + ((float) i5);
    }

    @Deprecated
    public static int getTotalGridSize(Context context) {
        int i = context.getResources().getConfiguration().screenWidthDp;
        if (i < 600) {
            return 4;
        }
        if (i < 840) {
            return 8;
        }
        if (i > 840) {
            return 12;
        }
        return 4;
    }
}
