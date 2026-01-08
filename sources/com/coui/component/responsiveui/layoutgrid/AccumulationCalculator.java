package com.coui.component.responsiveui.layoutgrid;

import com.coui.component.responsiveui.unit.Dp;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* compiled from: AccumulationCalculator.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J3\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH\u0016¢\u0006\u0002\u0010\u000bJ(\u0010\u0003\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\nH\u0016¨\u0006\r"}, d2 = {"Lcom/coui/component/responsiveui/layoutgrid/AccumulationCalculator;", "Lcom/coui/component/responsiveui/layoutgrid/IColumnsWidthCalculator;", "()V", "calculate", "", "Lcom/coui/component/responsiveui/unit/Dp;", "layoutGridWidth", "margin", "gutter", "columnCount", "", "(Lcom/coui/component/responsiveui/unit/Dp;Lcom/coui/component/responsiveui/unit/Dp;Lcom/coui/component/responsiveui/unit/Dp;I)[Lcom/coui/component/responsiveui/unit/Dp;", "", "coui-support-responsiveui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class AccumulationCalculator implements IColumnsWidthCalculator {
    @Override // com.coui.component.responsiveui.layoutgrid.IColumnsWidthCalculator
    public Dp[] calculate(Dp dp, Dp dp2, Dp dp3, int i) {
        Intrinsics.checkNotNullParameter(dp, "layoutGridWidth");
        Intrinsics.checkNotNullParameter(dp2, "margin");
        Intrinsics.checkNotNullParameter(dp3, "gutter");
        Dp[] dpArr = new Dp[i];
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            dpArr[i3] = new Dp(0.0f);
        }
        float f = (float) (i - 1);
        if ((((double) dp2.getValue()) * 2.0d) + ((double) (dp3.getValue() * f)) > ((double) dp.getValue())) {
            return dpArr;
        }
        double value = ((((double) dp.getValue()) - (((double) dp2.getValue()) * 2.0d)) - ((double) (dp3.getValue() * f))) / ((double) i);
        int lastIndex = ArraysKt.getLastIndex(dpArr);
        if (lastIndex >= 0) {
            double d = 0.0d;
            while (true) {
                int i4 = i2 + 1;
                int roundToInt = MathKt.roundToInt((((double) i4) * value) - d);
                dpArr[i2] = new Dp((float) roundToInt);
                d += (double) roundToInt;
                if (i2 == lastIndex) {
                    break;
                }
                i2 = i4;
            }
        }
        return dpArr;
    }

    @Override // com.coui.component.responsiveui.layoutgrid.IColumnsWidthCalculator
    public int[] calculate(int i, int i2, int i3, int i4) {
        int[] iArr = new int[i4];
        double d = (double) ((i4 - 1) * i3);
        double d2 = ((double) i2) * 2.0d;
        double d3 = (double) i;
        if (d + d2 > d3) {
            return iArr;
        }
        double d4 = ((d3 - d2) - d) / ((double) i4);
        int lastIndex = ArraysKt.getLastIndex(iArr);
        if (lastIndex >= 0) {
            double d5 = 0.0d;
            int i5 = 0;
            while (true) {
                int i6 = i5 + 1;
                int roundToInt = MathKt.roundToInt((((double) i6) * d4) - d5);
                iArr[i5] = roundToInt;
                d5 += (double) roundToInt;
                if (i5 == lastIndex) {
                    break;
                }
                i5 = i6;
            }
        }
        return iArr;
    }
}
