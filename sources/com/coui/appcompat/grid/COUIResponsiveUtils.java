package com.coui.appcompat.grid;

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Size;
import com.coui.appcompat.dialog.AppFeatureUtil;
import com.coui.appcompat.log.COUILog;
import com.coui.component.responsiveui.ResponsiveUIModel;
import com.coui.component.responsiveui.layoutgrid.MarginType;
import com.coui.component.responsiveui.unit.Dp;
import com.coui.component.responsiveui.window.WindowSizeClass;
import com.coui.component.responsiveui.window.WindowTotalSizeClass;
import com.coui.component.responsiveui.window.WindowWidthSizeClass;
import com.oplus.aiunit.vision.al2;
import com.support.responsiveui.R$dimen;
import java.util.Arrays;

/* loaded from: classes5.dex */
public class COUIResponsiveUtils {
    private static final int AUTO_GRID_NUMBER = -1;
    private static final int CARD_LIST_FLAG = 2;
    private static boolean DEBUG = false;
    private static final int DEFAULT_COLUMNS_FOR_CHILD = 8;
    private static final int DEFAULT_COLUMNS_FOR_COMPAT = 4;
    private static final int DEFAULT_COLUMNS_FOR_EXPANDED = 8;
    private static final int DEFAULT_COLUMNS_FOR_MEDIUM = 6;
    private static final int DEFAULT_FLAG = 0;
    private static final int LARGE_PADDING = 0;
    private static final int LIST_FLAG = 1;
    private static final int MARGIN_LARGE_DP_IN_LARGE_SCREEN = 40;
    private static final int MARGIN_LARGE_DP_IN_NON_LARGE_SCREEN = 24;
    private static final int PADDING_COUNT = 2;
    private static final int PADDING_MODE = 0;
    private static final int REMEASURE_MODE = 1;
    private static final int SMALL_PADDING = 1;
    private static final String TAG = "COUIResponsiveUtils";
    private static int sCouiFoldType;
    private static final Rect sRect = new Rect();
    private static final Point sPoint = new Point();

    static {
        boolean z;
        if (COUILog.LOG_DEBUG || COUILog.isLoggable(TAG, 3)) {
            z = true;
        } else {
            z = false;
        }
        DEBUG = z;
        sCouiFoldType = -1;
    }

    public static void calculatePadding(ResponsiveUIModel responsiveUIModel, int i, int i2, boolean z, @NonNull @Size(2) float[] fArr) {
        int margin = responsiveUIModel.margin();
        int gutter = responsiveUIModel.gutter();
        int columnCount = responsiveUIModel.columnCount();
        int[] columnWidth = responsiveUIModel.columnWidth();
        int i3 = (columnCount - i) / 2;
        if (z) {
            margin -= i2;
        }
        float f = (float) margin;
        fArr[1] = f;
        fArr[0] = f;
        for (int i4 = 0; i4 < i3; i4++) {
            fArr[0] = fArr[0] + ((float) columnWidth[i4]);
            fArr[1] = fArr[1] + ((float) columnWidth[(columnCount - i4) - 1]);
        }
        float f2 = (float) (i3 * gutter);
        fArr[0] = fArr[0] + f2;
        fArr[1] = fArr[1] + f2;
    }

    public static float calculateWidth(ResponsiveUIModel responsiveUIModel, int i, int i2, boolean z) {
        int columnCount = (responsiveUIModel.columnCount() - i) / 2;
        float width = (float) responsiveUIModel.width(columnCount, (i + columnCount) - 1);
        if (DEBUG) {
            Log.d(TAG, "calculateWidth: width = " + width);
        }
        if (!z) {
            i2 = 0;
        }
        return width + ((float) (i2 * 2));
    }

    public static int getChildLayerDefaultTypeMargin(Context context, int i) {
        return (int) (((float) (isLargeScreen(context, i) ? 40 : 24)) * context.getResources().getDisplayMetrics().density);
    }

    public static int getDefaultGridNumbers(ResponsiveUIModel responsiveUIModel) {
        WindowTotalSizeClass windowTotalSizeClass = responsiveUIModel.windowSizeClass().getWindowTotalSizeClass();
        if (windowTotalSizeClass.equals(WindowTotalSizeClass.Compact)) {
            return 4;
        }
        if (windowTotalSizeClass.equals(WindowTotalSizeClass.Expanded)) {
            return 8;
        }
        if (windowTotalSizeClass.equals(WindowTotalSizeClass.MediumLandScape) || windowTotalSizeClass.equals(WindowTotalSizeClass.MediumPortrait) || windowTotalSizeClass.equals(WindowTotalSizeClass.MediumSquare) || windowTotalSizeClass.equals(WindowTotalSizeClass.ExpandedLandPortrait) || windowTotalSizeClass.equals(WindowTotalSizeClass.ExpandedPortrait)) {
            return 6;
        }
        return 4;
    }

    public static int getScreenPhysicalHeight(Activity activity) {
        return activity.getWindowManager().getMaximumWindowMetrics().getBounds().height();
    }

    public static int getScreenPhysicalWidth(Activity activity) {
        return activity.getWindowManager().getMaximumWindowMetrics().getBounds().width();
    }

    @Deprecated
    public static boolean isActivityEmbedded(Context context) {
        return false;
    }

    public static boolean isLargePadWindow(Context context, int i, int i2) {
        if (sCouiFoldType == -1) {
            sCouiFoldType = AppFeatureUtil.isFoldDisplayFeature(context) ? 1 : 0;
        }
        boolean isLargeScreenDp = isLargeScreenDp(i, i2);
        boolean isLargeScreenDp2 = isLargeScreenDp(i2, i);
        if ((isLargeScreenDp || isLargeScreenDp2) && sCouiFoldType != 1) {
            return true;
        }
        return false;
    }

    @Deprecated
    public static boolean isLargeScreen(Context context, int i) {
        return WindowWidthSizeClass.Companion.fromWidth(context, i) == WindowWidthSizeClass.Expanded;
    }

    @Deprecated
    public static boolean isLargeScreenDp(int i) {
        return WindowWidthSizeClass.Companion.fromWidth(new Dp((float) i)) == WindowWidthSizeClass.Expanded;
    }

    @Deprecated
    public static boolean isMediumScreen(Context context, int i) {
        return WindowWidthSizeClass.Companion.fromWidth(context, i) == WindowWidthSizeClass.Medium;
    }

    @Deprecated
    public static boolean isMediumScreenDp(int i) {
        return WindowWidthSizeClass.Companion.fromWidth(new Dp((float) i)) == WindowWidthSizeClass.Medium;
    }

    public static boolean isSmallScreen(Context context, int i) {
        if (WindowWidthSizeClass.Companion.fromWidth(context, i) == WindowWidthSizeClass.Compact) {
            return true;
        }
        return false;
    }

    public static boolean isSmallScreenDp(int i) {
        return WindowWidthSizeClass.Companion.fromWidth(new Dp((float) i)) == WindowWidthSizeClass.Compact;
    }

    public static void measureChildWithPercent(Context context, View view, int i, int i2, int i3, int i4, int i5) {
        if (i4 == 0) {
            return;
        }
        if (i5 == 0) {
            int size = (View.MeasureSpec.getSize(i) - ((int) calculateWidth((float) View.MeasureSpec.getSize(i), i4, i2, i3, context))) / 2;
            if (view.getPaddingLeft() != size || view.getPaddingRight() != size) {
                view.setPaddingRelative(size, view.getPaddingTop(), size, view.getPaddingBottom());
                return;
            }
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.width = (int) calculateWidth((float) View.MeasureSpec.getSize(i), i4, i2, i3, context);
        view.setLayoutParams(layoutParams);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:102:0x02ae, code lost:
        if (((float) r17.getPaddingRight()) != r3[1]) goto L_0x02b3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x01af, code lost:
        if (r15 == 0) goto L_0x01b4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:91:0x0271, code lost:
        if (((float) r17.getPaddingRight()) != r3[1]) goto L_0x0275;
     */
    /* JADX WARNING: Removed duplicated region for block: B:107:0x02c6  */
    /* JADX WARNING: Removed duplicated region for block: B:112:0x02d7 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x0208  */
    /* JADX WARNING: Removed duplicated region for block: B:78:0x0213  */
    /* JADX WARNING: Removed duplicated region for block: B:81:0x0218  */
    /* JADX WARNING: Removed duplicated region for block: B:83:0x024e  */
    /* JADX WARNING: Removed duplicated region for block: B:94:0x0289  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static int measureLayout(android.view.View r17, int r18, int r19, int r20, int r21, int r22, int r23, int r24, int r25, boolean r26, boolean r27) {
        /*
        // Method dump skipped, instructions count: 759
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.grid.COUIResponsiveUtils.measureLayout(android.view.View, int, int, int, int, int, int, int, int, boolean, boolean):int");
    }

    public static void setDebug(boolean z) {
        DEBUG = z;
    }

    public static boolean isLargeScreen(Context context, int i, int i2) {
        return WindowTotalSizeClass.Companion.fromWidthAndHeight(context, i, i2) == WindowTotalSizeClass.Expanded;
    }

    public static boolean isLargeScreenDp(int i, int i2) {
        return WindowTotalSizeClass.Companion.fromWidthAndHeight(new Dp((float) i), new Dp((float) i2)) == WindowTotalSizeClass.Expanded;
    }

    public static boolean isMediumScreen(Context context, int i, int i2) {
        WindowTotalSizeClass fromWidthAndHeight = WindowTotalSizeClass.Companion.fromWidthAndHeight(context, i, i2);
        return fromWidthAndHeight == WindowTotalSizeClass.MediumPortrait || fromWidthAndHeight == WindowTotalSizeClass.MediumLandScape || fromWidthAndHeight == WindowTotalSizeClass.MediumSquare || fromWidthAndHeight == WindowTotalSizeClass.ExpandedPortrait || fromWidthAndHeight == WindowTotalSizeClass.ExpandedLandPortrait;
    }

    @Deprecated
    public static boolean isMediumScreenDp(Context context, int i) {
        float f = (float) i;
        return WindowSizeClass.Companion.calculateFromSize(new Dp(f), new Dp(f)).getWindowWidthSizeClass() == WindowWidthSizeClass.Medium;
    }

    @Deprecated
    public static boolean isSmallScreenDp(Context context, int i) {
        float f = (float) i;
        return WindowSizeClass.Companion.calculateFromSize(new Dp(f), new Dp(f)).getWindowWidthSizeClass() == WindowWidthSizeClass.Compact;
    }

    public static int getChildLayerDefaultTypeMargin(Context context, int i, int i2) {
        float f;
        float f2;
        if (isLargeScreen(context, i, i2)) {
            f = context.getResources().getDisplayMetrics().density;
            f2 = 40.0f;
        } else {
            f = context.getResources().getDisplayMetrics().density;
            f2 = 24.0f;
        }
        return (int) (f * f2);
    }

    @Deprecated
    public static boolean isLargeScreenDp(Context context, int i) {
        float f = (float) i;
        return WindowSizeClass.Companion.calculateFromSize(new Dp(f), new Dp(f)).getWindowWidthSizeClass() == WindowWidthSizeClass.Expanded;
    }

    public static boolean isMediumScreenDp(int i, int i2) {
        WindowTotalSizeClass fromWidthAndHeight = WindowTotalSizeClass.Companion.fromWidthAndHeight(new Dp((float) i), new Dp((float) i2));
        return fromWidthAndHeight == WindowTotalSizeClass.MediumPortrait || fromWidthAndHeight == WindowTotalSizeClass.MediumLandScape || fromWidthAndHeight == WindowTotalSizeClass.MediumSquare || fromWidthAndHeight == WindowTotalSizeClass.ExpandedPortrait;
    }

    @Deprecated
    public static float calculateWidth(float f, int i, int i2, int i3, Context context) {
        return calculateWidth(f, (float) (context instanceof Activity ? getScreenPhysicalHeight((Activity) context) : 0), i, i2, i3, context);
    }

    public static float calculateWidth(float f, float f2, int i, int i2, int i3, Context context) {
        int i4;
        MarginType marginType = i3 == 1 ? MarginType.MARGIN_SMALL : MarginType.MARGIN_LARGE;
        int i5 = 0;
        boolean z = i2 == 1 || i2 == 2;
        ResponsiveUIModel chooseMargin = new ResponsiveUIModel(context, (int) f, (int) f2).chooseMargin(marginType);
        int margin = chooseMargin.margin();
        int columnCount = chooseMargin.columnCount();
        if (DEBUG) {
            Log.d(TAG, "calculateWidth: responsiveUIProxy.columnCount() = " + chooseMargin.columnCount() + " gridNumber = " + i + " screenSize = " + f);
        }
        int defaultGridNumbers = i == -1 ? getDefaultGridNumbers(chooseMargin) : Math.min(i, columnCount);
        float calculateGridWidth = (float) chooseMargin.calculateGridWidth(defaultGridNumbers);
        if (DEBUG) {
            StringBuilder sb = new StringBuilder("calculateWidth = ");
            sb.append(calculateGridWidth);
            sb.append(" gridNumber = ");
            sb.append(defaultGridNumbers);
            sb.append(" getColumnsCount = ");
            sb.append(chooseMargin.columnCount());
            sb.append(" width = ");
            sb.append(calculateGridWidth);
            sb.append(" margin = ");
            sb.append(margin);
            sb.append(" screenWidth = ");
            sb.append(f);
            sb.append(" columnWidth = ");
            sb.append(Arrays.toString(chooseMargin.columnWidth()));
            sb.append(" typeFlag = ");
            sb.append(i2);
            sb.append("isAddPadding = ");
            al2.a(sb, z, TAG);
        }
        if (z) {
            i4 = i2 == 1 ? context.getResources().getDimensionPixelOffset(R$dimen.grid_list_special_padding) : context.getResources().getDimensionPixelOffset(R$dimen.grid_card_special_padding);
        } else {
            i4 = 0;
        }
        if (z) {
            i5 = i4;
        }
        return calculateGridWidth + ((float) (i5 * 2));
    }

    @Deprecated
    public static int measureLayout(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, boolean z, boolean z2) {
        return measureLayout(view, i, i3, i4, i5, i6, i7, i8, i9, z, z2);
    }
}
