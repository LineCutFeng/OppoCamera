package com.coui.component.responsiveui;

import android.content.Context;
import android.content.res.Configuration;
import android.util.Log;
import com.baidu.mapauto.auth.net.a;
import com.coui.component.responsiveui.layoutgrid.LayoutGridSystem;
import com.coui.component.responsiveui.layoutgrid.MarginType;
import com.coui.component.responsiveui.proxy.ResponsiveUIProxy;
import com.coui.component.responsiveui.status.WindowStatus;
import com.coui.component.responsiveui.unit.Dp;
import com.coui.component.responsiveui.unit.DpKt;
import com.coui.component.responsiveui.window.LayoutGridWindowSize;
import com.coui.component.responsiveui.window.WindowSizeClass;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ResponsiveUIModel.kt */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u0000 <2\u00020\u0001:\u0001<B\u0017\u0012\u0006\u0010/\u001a\u00020*\u0012\u0006\u00106\u001a\u00020\u0004¢\u0006\u0004\b7\u00108B!\b\u0016\u0012\u0006\u00109\u001a\u00020*\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b7\u0010:B!\b\u0016\u0012\u0006\u00109\u001a\u00020*\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n¢\u0006\u0004\b7\u0010;J\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004J\u0016\u0010\u0006\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007J\u0016\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nJ\u000e\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rJ\u0006\u0010\u0012\u001a\u00020\u0011J\u0006\u0010\u0013\u001a\u00020\u0011J\u0006\u0010\u0014\u001a\u00020\nJ\u000e\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u0015J\u0006\u0010\u0019\u001a\u00020\u0018J\u0006\u0010\u001a\u001a\u00020\nJ\u0006\u0010\u001b\u001a\u00020\nJ\u0006\u0010\u001c\u001a\u00020\u0018J\u0013\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00180\u001d¢\u0006\u0004\b\u001e\u0010\u001fJ\u0006\u0010 \u001a\u00020\nJ\u0016\u0010#\u001a\u00020\n2\u0006\u0010!\u001a\u00020\n2\u0006\u0010\"\u001a\u00020\nJ\u000e\u0010%\u001a\u00020\n2\u0006\u0010$\u001a\u00020\nJ\u0006\u0010&\u001a\u00020\nJ\u0006\u0010(\u001a\u00020'J\u0006\u0010)\u001a\u00020\u0004R\u0017\u0010/\u001a\u00020*8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\"\u00106\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105¨\u0006="}, d2 = {"Lcom/coui/component/responsiveui/ResponsiveUIModel;", "", "Lcom/coui/component/responsiveui/IResponsiveUI;", "getResponsiveUI", "Lcom/coui/component/responsiveui/window/LayoutGridWindowSize;", "windowSize", "rebuild", "", "totalWidthDp", "totalHeightDp", "", "totalWidthPx", "totalHeightPx", "Landroid/content/res/Configuration;", "newConfig", "", "onConfigurationChanged", "", "showWindowStatusInfo", "showLayoutGridInfo", "layoutGridWindowWidth", "Lcom/coui/component/responsiveui/layoutgrid/MarginType;", "marginType", "chooseMargin", "", "allMargin", "margin", "columnCount", "columnWidth", "", "allColumnWidth", "()[[I", "gutter", "fromColumnIndex", "toColumnIndex", "width", "gridNumber", "calculateGridWidth", "windowOrientation", "Lcom/coui/component/responsiveui/window/WindowSizeClass;", "windowSizeClass", "layoutGridWindowSize", "Landroid/content/Context;", a.b, "Landroid/content/Context;", "getMContext", "()Landroid/content/Context;", "mContext", "b", "Lcom/coui/component/responsiveui/window/LayoutGridWindowSize;", "getMWindowSize", "()Lcom/coui/component/responsiveui/window/LayoutGridWindowSize;", "setMWindowSize", "(Lcom/coui/component/responsiveui/window/LayoutGridWindowSize;)V", "mWindowSize", "<init>", "(Landroid/content/Context;Lcom/coui/component/responsiveui/window/LayoutGridWindowSize;)V", "context", "(Landroid/content/Context;FF)V", "(Landroid/content/Context;II)V", "Companion", "coui-support-responsiveui_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes5.dex */
public final class ResponsiveUIModel {
    public static final Companion Companion = new Companion(null);
    public static final boolean d;

    /* renamed from: a  reason: collision with root package name */
    public final Context f1339a;
    public LayoutGridWindowSize b;
    public final ResponsiveUIProxy c;

    /* compiled from: ResponsiveUIModel.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/coui/component/responsiveui/ResponsiveUIModel$Companion;", "", "()V", "DEBUG", "", "TAG", "", "coui-support-responsiveui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }
    }

    static {
        boolean z;
        ResponsiveUILog responsiveUILog = ResponsiveUILog.INSTANCE;
        if (responsiveUILog.getLOG_DEBUG() || responsiveUILog.isLoggable("ResponsiveUIModel", 3)) {
            z = true;
        } else {
            z = false;
        }
        d = z;
    }

    public ResponsiveUIModel(Context context, LayoutGridWindowSize layoutGridWindowSize) {
        Intrinsics.checkNotNullParameter(context, "mContext");
        Intrinsics.checkNotNullParameter(layoutGridWindowSize, "mWindowSize");
        this.f1339a = context;
        this.b = layoutGridWindowSize;
        WindowStatus windowStatus = new WindowStatus(context.getResources().getConfiguration().orientation, WindowSizeClass.Companion.calculateFromSize(DpKt.pixel2Dp(this.b.getWidth(), context), DpKt.pixel2Dp(this.b.getHeight(), context)), new LayoutGridWindowSize(this.b));
        LayoutGridSystem layoutGridSystem = new LayoutGridSystem(context, windowStatus.windowSizeClass(), this.b.getWidth());
        if (d) {
            Log.d("ResponsiveUIModel", "[init]: " + windowStatus);
            Log.d("ResponsiveUIModel", "[init]: " + layoutGridSystem);
        }
        this.c = new ResponsiveUIProxy(layoutGridSystem, windowStatus);
    }

    public final int[][] allColumnWidth() {
        return this.c.allColumnWidth();
    }

    public final int[] allMargin() {
        return this.c.allMargin();
    }

    public final int calculateGridWidth(int i) {
        ResponsiveUIProxy responsiveUIProxy = this.c;
        if (i > responsiveUIProxy.columnCount()) {
            if (d) {
                Log.w("ResponsiveUIModel", "calculateGridWidth: requested grid number larger then current grid total number, fill the whole grid");
            }
            i = responsiveUIProxy.columnCount();
        }
        int columnCount = (responsiveUIProxy.columnCount() - i) / 2;
        return responsiveUIProxy.width(columnCount, (i + columnCount) - 1);
    }

    public final ResponsiveUIModel chooseMargin(MarginType marginType) {
        Intrinsics.checkNotNullParameter(marginType, "marginType");
        this.c.chooseMargin(marginType);
        return this;
    }

    public final int columnCount() {
        return this.c.columnCount();
    }

    public final int[] columnWidth() {
        return this.c.columnWidth();
    }

    public final Context getMContext() {
        return this.f1339a;
    }

    public final LayoutGridWindowSize getMWindowSize() {
        return this.b;
    }

    public final IResponsiveUI getResponsiveUI() {
        return this.c;
    }

    public final int gutter() {
        return this.c.gutter();
    }

    public final LayoutGridWindowSize layoutGridWindowSize() {
        return this.c.layoutGridWindowSize();
    }

    public final int layoutGridWindowWidth() {
        return this.c.layoutGridWindowWidth();
    }

    public final int margin() {
        return this.c.margin();
    }

    public final void onConfigurationChanged(Configuration configuration) {
        Intrinsics.checkNotNullParameter(configuration, "newConfig");
        LayoutGridWindowSize layoutGridWindowSize = this.b;
        Dp dp = new Dp((float) configuration.screenWidthDp);
        Context context = this.f1339a;
        layoutGridWindowSize.setWidth((int) dp.toPixel(context));
        this.b.setHeight((int) new Dp((float) configuration.screenWidthDp).toPixel(context));
        this.c.rebuild(context, this.b);
    }

    public final ResponsiveUIModel rebuild(LayoutGridWindowSize layoutGridWindowSize) {
        Intrinsics.checkNotNullParameter(layoutGridWindowSize, "windowSize");
        this.b = layoutGridWindowSize;
        this.c.rebuild(this.f1339a, layoutGridWindowSize);
        return this;
    }

    public final void setMWindowSize(LayoutGridWindowSize layoutGridWindowSize) {
        Intrinsics.checkNotNullParameter(layoutGridWindowSize, "<set-?>");
        this.b = layoutGridWindowSize;
    }

    public final String showLayoutGridInfo() {
        return this.c.showLayoutGridInfo();
    }

    public final String showWindowStatusInfo() {
        return this.c.showWindowStatusInfo();
    }

    public final int width(int i, int i2) {
        return this.c.width(i, i2);
    }

    public final int windowOrientation() {
        return this.c.windowOrientation();
    }

    public final WindowSizeClass windowSizeClass() {
        return this.c.windowSizeClass();
    }

    public final ResponsiveUIModel rebuild(float f, float f2) {
        LayoutGridWindowSize layoutGridWindowSize = this.b;
        Dp dp = new Dp(f);
        Context context = this.f1339a;
        layoutGridWindowSize.setWidth((int) dp.toPixel(context));
        this.b.setHeight((int) new Dp(f2).toPixel(context));
        this.c.rebuild(context, this.b);
        return this;
    }

    public final ResponsiveUIModel rebuild(int i, int i2) {
        this.b.setWidth(i);
        this.b.setHeight(i2);
        this.c.rebuild(this.f1339a, this.b);
        return this;
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    public ResponsiveUIModel(Context context, float f, float f2) {
        this(context, new LayoutGridWindowSize(context, new Dp(f), new Dp(f2)));
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    public ResponsiveUIModel(Context context, int i, int i2) {
        this(context, new LayoutGridWindowSize(i, i2));
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
