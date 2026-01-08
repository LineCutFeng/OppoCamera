package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.LinearSystem;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class Chain {
    private static final boolean DEBUG = false;
    public static final boolean USE_CHAIN_OPTIMIZATION = false;

    public static void applyChainConstraints(ConstraintWidgetContainer constraintWidgetContainer, LinearSystem linearSystem, ArrayList<ConstraintWidget> arrayList, int i) {
        int i2;
        ChainHead[] chainHeadArr;
        int i3;
        if (i == 0) {
            i3 = constraintWidgetContainer.mHorizontalChainsSize;
            chainHeadArr = constraintWidgetContainer.mHorizontalChainsArray;
            i2 = 0;
        } else {
            i3 = constraintWidgetContainer.mVerticalChainsSize;
            chainHeadArr = constraintWidgetContainer.mVerticalChainsArray;
            i2 = 2;
        }
        for (int i4 = 0; i4 < i3; i4++) {
            ChainHead chainHead = chainHeadArr[i4];
            chainHead.define();
            if (arrayList == null || arrayList.contains(chainHead.mFirst)) {
                applyChainConstraints(constraintWidgetContainer, linearSystem, i, i2, chainHead);
            }
        }
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:314:0x0125 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v38 */
    /* JADX WARN: Type inference failed for: r1v40, types: [androidx.constraintlayout.core.widgets.ConstraintWidget] */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0031, code lost:
        if (r7 == 2) goto L_0x0044;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0042, code lost:
        if (r7 == 2) goto L_0x0044;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0044, code lost:
        r5 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0046, code lost:
        r5 = false;
     */
    /* JADX WARNING: Removed duplicated region for block: B:107:0x019b  */
    /* JADX WARNING: Removed duplicated region for block: B:110:0x01b8  */
    /* JADX WARNING: Removed duplicated region for block: B:120:0x01d5  */
    /* JADX WARNING: Removed duplicated region for block: B:138:0x0264 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:159:0x02bf A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:199:0x034c  */
    /* JADX WARNING: Removed duplicated region for block: B:217:0x03a3  */
    /* JADX WARNING: Removed duplicated region for block: B:221:0x03ae A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:230:0x03c1  */
    /* JADX WARNING: Removed duplicated region for block: B:278:0x049c  */
    /* JADX WARNING: Removed duplicated region for block: B:283:0x04d1  */
    /* JADX WARNING: Removed duplicated region for block: B:288:0x04e4 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:293:0x04f0  */
    /* JADX WARNING: Removed duplicated region for block: B:296:0x04fc  */
    /* JADX WARNING: Removed duplicated region for block: B:297:0x04ff  */
    /* JADX WARNING: Removed duplicated region for block: B:300:0x0505  */
    /* JADX WARNING: Removed duplicated region for block: B:301:0x0508  */
    /* JADX WARNING: Removed duplicated region for block: B:303:0x050c  */
    /* JADX WARNING: Removed duplicated region for block: B:308:0x051c  */
    /* JADX WARNING: Removed duplicated region for block: B:310:0x0520 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:321:0x03a5 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:332:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void applyChainConstraints(androidx.constraintlayout.core.widgets.ConstraintWidgetContainer r37, androidx.constraintlayout.core.LinearSystem r38, int r39, int r40, androidx.constraintlayout.core.widgets.ChainHead r41) {
        /*
        // Method dump skipped, instructions count: 1345
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.Chain.applyChainConstraints(androidx.constraintlayout.core.widgets.ConstraintWidgetContainer, androidx.constraintlayout.core.LinearSystem, int, int, androidx.constraintlayout.core.widgets.ChainHead):void");
    }
}
