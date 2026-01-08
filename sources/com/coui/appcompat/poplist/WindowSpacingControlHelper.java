package com.coui.appcompat.poplist;

import android.annotation.SuppressLint;
import android.util.Log;
import android.view.View;
import android.view.ViewParent;
import androidx.appcompat.widget.Toolbar;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WindowSpacingControlHelper.kt */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0015\n\u0002\b\t\u0018\u0000 )2\u00020\u0001:\u0002()B\u0005¢\u0006\u0002\u0010\u0002J\u0016\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\tJ\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\tJ\u0018\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\tH\u0002J\u0016\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\tJ\u0016\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\tJ\u000e\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\tJ\u000e\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u0017J'\u0010\u001c\u001a\u00020\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\tH\u0002¢\u0006\u0002\u0010\u001dJ0\u0010\u001e\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020!2\u0006\u0010\u0012\u001a\u00020\tH\u0002J\u000e\u0010#\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\tJ\u0006\u0010$\u001a\u00020\u0014J \u0010%\u001a\u00020\u00102\u0006\u0010&\u001a\u00020!2\u0006\u0010'\u001a\u00020!2\u0006\u0010\u0016\u001a\u00020\u0017H\u0007R\u0014\u0010\u0003\u001a\u00020\u0004XD¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R&\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006*"}, d2 = {"Lcom/coui/appcompat/poplist/WindowSpacingControlHelper;", "", "()V", "TAG", "", "getTAG", "()Ljava/lang/String;", "marginMap", "", "Lcom/coui/appcompat/poplist/WindowSpacingControlHelper$AnchorViewTypeEnum;", "", "getMarginMap", "()Ljava/util/Map;", "setMarginMap", "(Ljava/util/Map;)V", "addAnchorViewSpacingMap", "", "margin", "enumType", "checkInMarginMap", "", "checkViewFromEnumType", "anchorView", "Landroid/view/View;", "getAnchorViewParentView", "viewTypeEnum", "getAnchorViewSpacing", "getAnchorViewTypeEnum", "getEnumViewSpacing", "(Ljava/lang/Integer;Landroid/view/View;Lcom/coui/appcompat/poplist/WindowSpacingControlHelper$AnchorViewTypeEnum;)I", "getOrientationSpacing", "parentView", "parentLocation", "", "anchorViewLocation", "getOrientationValue", "isUtilMapInit", "setOriginCenterPoint", "anchorViewLocationInScreen", "resultOriginCenterPoint", "AnchorViewTypeEnum", "Companion", "coui-support-poplist_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class WindowSpacingControlHelper {
    private final String TAG = "WindowSpacingControlHelper";
    private Map<AnchorViewTypeEnum, Integer> marginMap = new HashMap();
    public static final Companion Companion = new Companion(null);
    private static final int ORIENTATION_VERTICAL_TOP = 1;
    private static final int ORIENTATION_VERTICAL_BOTTOM = 2;

    /* compiled from: WindowSpacingControlHelper.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/coui/appcompat/poplist/WindowSpacingControlHelper$AnchorViewTypeEnum;", "", "(Ljava/lang/String;I)V", "NORMAL", "TOOLBAR", "NAVIGATION", "START", "END", "TOP", "BOTTOM", "coui-support-poplist_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public enum AnchorViewTypeEnum {
        NORMAL,
        TOOLBAR,
        NAVIGATION,
        START,
        END,
        TOP,
        BOTTOM
    }

    /* compiled from: WindowSpacingControlHelper.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u00020\u00048\u0006XD¢\u0006\u000e\n\u0000\u0012\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0006\u0010\u0007R\u001c\u0010\b\u001a\u00020\u00048\u0006XD¢\u0006\u000e\n\u0000\u0012\u0004\b\t\u0010\u0002\u001a\u0004\b\n\u0010\u0007¨\u0006\u000b"}, d2 = {"Lcom/coui/appcompat/poplist/WindowSpacingControlHelper$Companion;", "", "()V", "ORIENTATION_VERTICAL_BOTTOM", "", "getORIENTATION_VERTICAL_BOTTOM$annotations", "getORIENTATION_VERTICAL_BOTTOM", "()I", "ORIENTATION_VERTICAL_TOP", "getORIENTATION_VERTICAL_TOP$annotations", "getORIENTATION_VERTICAL_TOP", "coui-support-poplist_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int getORIENTATION_VERTICAL_BOTTOM() {
            return WindowSpacingControlHelper.ORIENTATION_VERTICAL_BOTTOM;
        }

        public final int getORIENTATION_VERTICAL_TOP() {
            return WindowSpacingControlHelper.ORIENTATION_VERTICAL_TOP;
        }

        private Companion() {
        }

        @JvmStatic
        public static /* synthetic */ void getORIENTATION_VERTICAL_BOTTOM$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getORIENTATION_VERTICAL_TOP$annotations() {
        }
    }

    /* compiled from: WindowSpacingControlHelper.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AnchorViewTypeEnum.values().length];
            try {
                iArr[AnchorViewTypeEnum.TOOLBAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AnchorViewTypeEnum.NAVIGATION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private final boolean checkViewFromEnumType(View view, AnchorViewTypeEnum anchorViewTypeEnum) {
        int i = WhenMappings.$EnumSwitchMapping$0[anchorViewTypeEnum.ordinal()];
        if (i == 1) {
            return view instanceof Toolbar;
        }
        if (i != 2) {
            return false;
        }
        return view instanceof BottomNavigationView;
    }

    private final int getEnumViewSpacing(Integer num, View view, AnchorViewTypeEnum anchorViewTypeEnum) {
        Integer num2;
        View view2 = view;
        while (view2 != null) {
            if (checkViewFromEnumType(view2, anchorViewTypeEnum)) {
                int[] iArr = new int[2];
                view.getLocationInWindow(iArr);
                int[] iArr2 = new int[2];
                view2.getLocationInWindow(iArr2);
                if (num != null) {
                    num2 = Integer.valueOf(num.intValue() + getOrientationSpacing(view2, view, iArr2, iArr, anchorViewTypeEnum));
                } else {
                    num2 = null;
                }
                if (num2 != null) {
                    return num2.intValue();
                }
                return 0;
            } else if (!(view2.getParent() instanceof View)) {
                Log.e(WindowSpacingControlHelper.class.getName(), "getToolbarViewSpacing  tempView ".concat(view2.getClass().getName()));
                if (num != null) {
                    return num.intValue();
                }
                return 0;
            } else {
                ViewParent parent = view2.getParent();
                Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
                view2 = (View) parent;
            }
        }
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public static final int getORIENTATION_VERTICAL_BOTTOM() {
        return Companion.getORIENTATION_VERTICAL_BOTTOM();
    }

    public static final int getORIENTATION_VERTICAL_TOP() {
        return Companion.getORIENTATION_VERTICAL_TOP();
    }

    private final int getOrientationSpacing(View view, View view2, int[] iArr, int[] iArr2, AnchorViewTypeEnum anchorViewTypeEnum) {
        int orientationValue = getOrientationValue(anchorViewTypeEnum);
        if (orientationValue == ORIENTATION_VERTICAL_TOP) {
            return iArr[1] - iArr2[1];
        }
        if (orientationValue != ORIENTATION_VERTICAL_BOTTOM) {
            return 0;
        }
        return (view.getHeight() + iArr[1]) - (view2.getHeight() + iArr2[1]);
    }

    public final void addAnchorViewSpacingMap(int i, AnchorViewTypeEnum anchorViewTypeEnum) {
        Intrinsics.checkNotNullParameter(anchorViewTypeEnum, "enumType");
        Map<AnchorViewTypeEnum, Integer> map = this.marginMap;
        if (map != null) {
            map.put(anchorViewTypeEnum, Integer.valueOf(i));
        }
    }

    public final boolean checkInMarginMap(AnchorViewTypeEnum anchorViewTypeEnum) {
        Intrinsics.checkNotNullParameter(anchorViewTypeEnum, "enumType");
        if (this.marginMap.isEmpty()) {
            return false;
        }
        for (AnchorViewTypeEnum anchorViewTypeEnum2 : this.marginMap.keySet()) {
            if (anchorViewTypeEnum2 == anchorViewTypeEnum) {
                return true;
            }
        }
        return false;
    }

    public final View getAnchorViewParentView(View view, AnchorViewTypeEnum anchorViewTypeEnum) {
        Intrinsics.checkNotNullParameter(view, "anchorView");
        Intrinsics.checkNotNullParameter(anchorViewTypeEnum, "viewTypeEnum");
        while (!checkViewFromEnumType(view, anchorViewTypeEnum)) {
            if (!(view.getParent() instanceof View)) {
                Log.e(WindowSpacingControlHelper.class.getName(), "getAnchorViewParentView  tempView ".concat(view.getClass().getName()));
                return view;
            }
            ViewParent parent = view.getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
            view = (View) parent;
        }
        return view;
    }

    public final int getAnchorViewSpacing(AnchorViewTypeEnum anchorViewTypeEnum) {
        Integer num;
        Intrinsics.checkNotNullParameter(anchorViewTypeEnum, "enumType");
        if (this.marginMap.isEmpty() || this.marginMap.get(anchorViewTypeEnum) == null || (num = this.marginMap.get(anchorViewTypeEnum)) == null) {
            return 0;
        }
        return num.intValue();
    }

    public final AnchorViewTypeEnum getAnchorViewTypeEnum(View view) {
        Intrinsics.checkNotNullParameter(view, "anchorView");
        while (!(view instanceof Toolbar)) {
            if (view instanceof BottomNavigationView) {
                return AnchorViewTypeEnum.NAVIGATION;
            }
            if (!(view.getParent() instanceof View)) {
                Log.e(WindowSpacingControlHelper.class.getName(), "getAnchorViewTypeEnum  tempView ".concat(view.getClass().getName()));
                return AnchorViewTypeEnum.NORMAL;
            }
            ViewParent parent = view.getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
            view = (View) parent;
        }
        return AnchorViewTypeEnum.TOOLBAR;
    }

    public final Map<AnchorViewTypeEnum, Integer> getMarginMap() {
        return this.marginMap;
    }

    public final int getOrientationValue(AnchorViewTypeEnum anchorViewTypeEnum) {
        Intrinsics.checkNotNullParameter(anchorViewTypeEnum, "enumType");
        int i = WhenMappings.$EnumSwitchMapping$0[anchorViewTypeEnum.ordinal()];
        if (i == 1) {
            return ORIENTATION_VERTICAL_BOTTOM;
        }
        if (i != 2) {
            return ORIENTATION_VERTICAL_TOP;
        }
        return ORIENTATION_VERTICAL_TOP;
    }

    public final String getTAG() {
        return this.TAG;
    }

    public final boolean isUtilMapInit() {
        return !this.marginMap.isEmpty();
    }

    public final void setMarginMap(Map<AnchorViewTypeEnum, Integer> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.marginMap = map;
    }

    @SuppressLint({"LongLogTag"})
    public final void setOriginCenterPoint(int[] iArr, int[] iArr2, View view) {
        Intrinsics.checkNotNullParameter(iArr, "anchorViewLocationInScreen");
        Intrinsics.checkNotNullParameter(iArr2, "resultOriginCenterPoint");
        Intrinsics.checkNotNullParameter(view, "anchorView");
        if (view.getWidth() <= 0 || view.getHeight() <= 0) {
            Log.e(this.TAG, "setOriginCenterPoint anchorView.width <= 0 or anchorView.height <= 0");
            iArr2[0] = (int) view.getPivotX();
            iArr2[1] = (int) view.getPivotY();
        }
        float pivotX = view.getPivotX() / ((float) view.getWidth());
        float pivotY = view.getPivotY() / ((float) view.getHeight());
        float f = (float) 2;
        float scaleX = ((view.getScaleX() * ((float) view.getWidth())) / f) + ((float) iArr[0]);
        float scaleY = ((view.getScaleY() * ((float) view.getHeight())) / f) + ((float) iArr[1]);
        float f2 = (float) 1;
        iArr2[0] = Math.round(((view.getScaleX() - f2) * (pivotX - 0.5f) * ((float) view.getWidth())) + scaleX);
        iArr2[1] = Math.round(((view.getScaleY() - f2) * (pivotY - 0.5f) * ((float) view.getHeight())) + scaleY);
    }

    public final int getAnchorViewSpacing(View view, AnchorViewTypeEnum anchorViewTypeEnum) {
        Intrinsics.checkNotNullParameter(view, "anchorView");
        Intrinsics.checkNotNullParameter(anchorViewTypeEnum, "enumType");
        if (this.marginMap.isEmpty() || this.marginMap.get(anchorViewTypeEnum) == null) {
            return 0;
        }
        return getEnumViewSpacing(this.marginMap.get(anchorViewTypeEnum), view, anchorViewTypeEnum);
    }
}
