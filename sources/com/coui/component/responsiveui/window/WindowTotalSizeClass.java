package com.coui.component.responsiveui.window;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import com.coui.component.responsiveui.ResponsiveUILog;
import com.coui.component.responsiveui.breakpoints.Breakpoints;
import com.coui.component.responsiveui.unit.Dp;
import com.oplus.aiunit.vision.bl2;
import com.oplus.aiunit.vision.nx9;
import com.oplus.aiunit.vision.vdo;
import com.oplus.aiunit.vision.ynb;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WindowSizeClass.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004J\b\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0005"}, d2 = {"Lcom/coui/component/responsiveui/window/WindowTotalSizeClass;", "", "", "toString", "Companion", "coui-support-responsiveui_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes5.dex */
public final class WindowTotalSizeClass {
    @JvmField
    public static final WindowTotalSizeClass Compact;
    public static final Companion Companion = new Companion(null);
    @JvmField
    public static final WindowTotalSizeClass Expanded;
    @JvmField
    public static final WindowTotalSizeClass ExpandedLandPortrait;
    @JvmField
    public static final WindowTotalSizeClass ExpandedPortrait;
    @JvmField
    public static final WindowTotalSizeClass MediumLandScape;
    @JvmField
    public static final WindowTotalSizeClass MediumPortrait;
    @JvmField
    public static final WindowTotalSizeClass MediumSquare;
    public static final boolean b;

    /* renamed from: a  reason: collision with root package name */
    public final String f1356a;

    /* compiled from: WindowSizeClass.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0016\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002J\u001e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\tR\u0014\u0010\n\u001a\u00020\u00058\u0006X\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00058\u0006X\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\u00058\u0006X\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u000bR\u0014\u0010\u0011\u001a\u00020\u00058\u0006X\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u000bR\u0014\u0010\u0012\u001a\u00020\u00058\u0006X\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u000bR\u0014\u0010\u0013\u001a\u00020\u00058\u0006X\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u000bR\u0014\u0010\u0014\u001a\u00020\u00058\u0006X\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u000bR\u0014\u0010\u0016\u001a\u00020\u00158\u0002XT¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u001a"}, d2 = {"Lcom/coui/component/responsiveui/window/WindowTotalSizeClass$Companion;", "", "Lcom/coui/component/responsiveui/unit/Dp;", "width", "height", "Lcom/coui/component/responsiveui/window/WindowTotalSizeClass;", "fromWidthAndHeight", "Landroid/content/Context;", "context", "", "Compact", "Lcom/coui/component/responsiveui/window/WindowTotalSizeClass;", "", "DEBUG", "Z", "Expanded", "ExpandedLandPortrait", "ExpandedPortrait", "MediumLandScape", "MediumPortrait", "MediumSquare", "", "TAG", "Ljava/lang/String;", "<init>", "()V", "coui-support-responsiveui_release"}, k = 1, mv = {1, 8, 0})
    /* loaded from: classes5.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static WindowTotalSizeClass a(float f, float f2) {
            boolean z;
            WindowWidthSizeClass _hide_fromWidth = WindowWidthSizeClass.Companion._hide_fromWidth(f);
            if (Intrinsics.areEqual(_hide_fromWidth, WindowWidthSizeClass.Compact)) {
                return WindowTotalSizeClass.Compact;
            }
            if (Intrinsics.areEqual(_hide_fromWidth, WindowWidthSizeClass.Medium)) {
                WindowHeightSizeClass _hide_fromHeight = WindowHeightSizeClass.Companion._hide_fromHeight(f2);
                if (Intrinsics.areEqual(_hide_fromHeight, WindowHeightSizeClass.Compact)) {
                    return WindowTotalSizeClass.MediumLandScape;
                }
                if (Intrinsics.areEqual(_hide_fromHeight, WindowHeightSizeClass.Medium)) {
                    return WindowTotalSizeClass.MediumSquare;
                }
                return WindowTotalSizeClass.MediumPortrait;
            }
            WindowHeightSizeClass _hide_fromHeight2 = WindowHeightSizeClass.Companion._hide_fromHeight(f2);
            if (Intrinsics.areEqual(_hide_fromHeight2, WindowHeightSizeClass.Compact)) {
                return WindowTotalSizeClass.ExpandedLandPortrait;
            }
            if (Intrinsics.areEqual(_hide_fromHeight2, WindowHeightSizeClass.Medium)) {
                return WindowTotalSizeClass.Expanded;
            }
            if (f2 <= f || f >= Breakpoints.BP_EXPANDED_WINDOW_MAXIMUM_WIDTH.getValue()) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                return WindowTotalSizeClass.ExpandedPortrait;
            }
            return WindowTotalSizeClass.Expanded;
        }

        public final WindowTotalSizeClass fromWidthAndHeight(Dp dp, Dp dp2) {
            Intrinsics.checkNotNullParameter(dp, "width");
            Intrinsics.checkNotNullParameter(dp2, "height");
            if (WindowTotalSizeClass.b) {
                Log.d("WindowHeightSizeClass", "[fromWidthAndHeight] width : " + dp + ", height : " + dp2);
            }
            if (dp.getValue() >= 0.0f && dp2.getValue() >= 0.0f) {
                return a(dp.getValue(), dp2.getValue());
            }
            StringBuilder sb = new StringBuilder("width :");
            sb.append(dp.getValue());
            sb.append(" height :");
            sb.append(dp2.getValue());
            sb.append(" and Build.VERSION.SDK_INT:");
            ynb.a(sb, Build.VERSION.SDK_INT, "WindowHeightSizeClass");
            return WindowTotalSizeClass.Compact;
        }

        public Companion() {
        }

        public final WindowTotalSizeClass fromWidthAndHeight(Context context, int i, int i2) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (WindowTotalSizeClass.b) {
                Log.d("WindowHeightSizeClass", nx9.a("[fromWidthAndHeight] width : ", i, " pixel, height : ", i2, " pixel"));
            }
            if (i < 0 || i2 < 0) {
                ynb.a(bl2.a("width :", i, " height :", i2, " and Build.VERSION.SDK_INT:"), Build.VERSION.SDK_INT, "WindowHeightSizeClass");
                return WindowTotalSizeClass.Compact;
            }
            float f = context.getResources().getDisplayMetrics().density;
            return a(((float) i) / f, ((float) i2) / f);
        }
    }

    static {
        boolean z;
        ResponsiveUILog responsiveUILog = ResponsiveUILog.INSTANCE;
        if (responsiveUILog.getLOG_DEBUG() || responsiveUILog.isLoggable("WindowSizeClass", 3)) {
            z = true;
        } else {
            z = false;
        }
        b = z;
        Compact = new WindowTotalSizeClass("Compact");
        MediumLandScape = new WindowTotalSizeClass("MediumLandScape");
        MediumSquare = new WindowTotalSizeClass("MediumSquare");
        MediumPortrait = new WindowTotalSizeClass("MediumPortrait");
        Expanded = new WindowTotalSizeClass("Expanded");
        ExpandedLandPortrait = new WindowTotalSizeClass("ExpandedLandPortrait");
        ExpandedPortrait = new WindowTotalSizeClass("ExpandedPortrait");
    }

    public WindowTotalSizeClass(String str) {
        this.f1356a = str;
    }

    public String toString() {
        return vdo.a(new StringBuilder(), this.f1356a, " window base-total");
    }
}
