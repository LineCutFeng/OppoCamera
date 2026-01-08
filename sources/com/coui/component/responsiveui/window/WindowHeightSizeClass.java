package com.coui.component.responsiveui.window;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import com.coui.component.responsiveui.ResponsiveUILog;
import com.coui.component.responsiveui.breakpoints.Breakpoints;
import com.coui.component.responsiveui.unit.Dp;
import com.oplus.aiunit.vision.be8;
import com.oplus.aiunit.vision.vdo;
import com.oplus.aiunit.vision.ynb;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WindowSizeClass.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004J\b\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0005"}, d2 = {"Lcom/coui/component/responsiveui/window/WindowHeightSizeClass;", "", "", "toString", "Companion", "coui-support-responsiveui_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes5.dex */
public final class WindowHeightSizeClass {
    @JvmField
    public static final WindowHeightSizeClass Compact;
    public static final Companion Companion = new Companion(null);
    @JvmField
    public static final WindowHeightSizeClass Expanded;
    @JvmField
    public static final WindowHeightSizeClass Medium;
    public static final boolean b;

    /* renamed from: a  reason: collision with root package name */
    public final String f1354a;

    /* compiled from: WindowSizeClass.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0010J\u0015\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0012H\u0001¢\u0006\u0002\b\u0013R\u0010\u0010\u0003\u001a\u00020\u00048\u0006X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u00020\u00048\u0006X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u00020\u00048\u0006X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nXT¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/coui/component/responsiveui/window/WindowHeightSizeClass$Companion;", "", "()V", "Compact", "Lcom/coui/component/responsiveui/window/WindowHeightSizeClass;", "DEBUG", "", "Expanded", "Medium", "TAG", "", "fromHeight", "context", "Landroid/content/Context;", "height", "", "Lcom/coui/component/responsiveui/unit/Dp;", "heightDp", "", "_hide_fromHeight", "coui-support-responsiveui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmName(name = "_hide_fromHeight")
        public final WindowHeightSizeClass _hide_fromHeight(float f) {
            if (f < Breakpoints.BP_MEDIUM_WINDOW_BASE_HEIGHT.getValue()) {
                return WindowHeightSizeClass.Compact;
            }
            if (f < Breakpoints.BP_EXPANDED_WINDOW_BASE_HEIGHT.getValue()) {
                return WindowHeightSizeClass.Medium;
            }
            return WindowHeightSizeClass.Expanded;
        }

        public final WindowHeightSizeClass fromHeight(Dp dp) {
            Intrinsics.checkNotNullParameter(dp, "height");
            if (WindowHeightSizeClass.b) {
                Log.d("WindowHeightSizeClass", "[fromHeight] height : " + dp);
            }
            if (dp.getValue() >= 0.0f) {
                return _hide_fromHeight(dp.getValue());
            }
            StringBuilder sb = new StringBuilder("height :");
            sb.append(dp.getValue());
            sb.append(" and Build.VERSION.SDK_INT:");
            ynb.a(sb, Build.VERSION.SDK_INT, "WindowHeightSizeClass");
            return WindowHeightSizeClass.Compact;
        }

        public Companion() {
        }

        public final WindowHeightSizeClass fromHeight(Context context, int i) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (WindowHeightSizeClass.b) {
                Log.d("WindowHeightSizeClass", "[fromHeight] height : " + i + " pixel");
            }
            if (i >= 0) {
                return _hide_fromHeight(((float) i) / context.getResources().getDisplayMetrics().density);
            }
            ynb.a(be8.a("height :", i, " and Build.VERSION.SDK_INT:"), Build.VERSION.SDK_INT, "WindowHeightSizeClass");
            return WindowHeightSizeClass.Compact;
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
        Compact = new WindowHeightSizeClass("Compact");
        Medium = new WindowHeightSizeClass("Medium");
        Expanded = new WindowHeightSizeClass("Expanded");
    }

    public WindowHeightSizeClass(String str) {
        this.f1354a = str;
    }

    public String toString() {
        return vdo.a(new StringBuilder(), this.f1354a, " window base-height");
    }
}
