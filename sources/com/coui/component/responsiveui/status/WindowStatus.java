package com.coui.component.responsiveui.status;

import com.baidu.mapauto.auth.net.a;
import com.coui.component.responsiveui.window.LayoutGridWindowSize;
import com.coui.component.responsiveui.window.WindowSizeClass;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WindowStatus.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0016\b\b\u0018\u00002\u00020\u0001B!\u0012\b\b\u0002\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b&\u0010'J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\u0007\u001a\u00020\u0006H\u0016J\b\u0010\t\u001a\u00020\bH\u0016J\t\u0010\n\u001a\u00020\u0002HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0004HÆ\u0003J\t\u0010\f\u001a\u00020\u0006HÆ\u0003J'\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\r\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\t\u0010\u000f\u001a\u00020\u0002HÖ\u0001J\u0013\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003R\"\u0010\r\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%¨\u0006("}, d2 = {"Lcom/coui/component/responsiveui/status/WindowStatus;", "Lcom/coui/component/responsiveui/status/IWindowStatus;", "", "windowOrientation", "Lcom/coui/component/responsiveui/window/WindowSizeClass;", "windowSizeClass", "Lcom/coui/component/responsiveui/window/LayoutGridWindowSize;", "layoutGridWindowSize", "", "toString", "component1", "component2", "component3", "orientation", "copy", "hashCode", "", "other", "", "equals", a.b, "I", "getOrientation", "()I", "setOrientation", "(I)V", "b", "Lcom/coui/component/responsiveui/window/WindowSizeClass;", "getWindowSizeClass", "()Lcom/coui/component/responsiveui/window/WindowSizeClass;", "setWindowSizeClass", "(Lcom/coui/component/responsiveui/window/WindowSizeClass;)V", "c", "Lcom/coui/component/responsiveui/window/LayoutGridWindowSize;", "getLayoutGridWindowSize", "()Lcom/coui/component/responsiveui/window/LayoutGridWindowSize;", "setLayoutGridWindowSize", "(Lcom/coui/component/responsiveui/window/LayoutGridWindowSize;)V", "<init>", "(ILcom/coui/component/responsiveui/window/WindowSizeClass;Lcom/coui/component/responsiveui/window/LayoutGridWindowSize;)V", "coui-support-responsiveui_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes5.dex */
public final class WindowStatus implements IWindowStatus {

    /* renamed from: a  reason: collision with root package name */
    public int f1350a;
    public WindowSizeClass b;
    public LayoutGridWindowSize c;

    public WindowStatus(int i, WindowSizeClass windowSizeClass, LayoutGridWindowSize layoutGridWindowSize) {
        Intrinsics.checkNotNullParameter(windowSizeClass, "windowSizeClass");
        Intrinsics.checkNotNullParameter(layoutGridWindowSize, "layoutGridWindowSize");
        this.f1350a = i;
        this.b = windowSizeClass;
        this.c = layoutGridWindowSize;
    }

    public static /* synthetic */ WindowStatus copy$default(WindowStatus windowStatus, int i, WindowSizeClass windowSizeClass, LayoutGridWindowSize layoutGridWindowSize, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = windowStatus.f1350a;
        }
        if ((i2 & 2) != 0) {
            windowSizeClass = windowStatus.b;
        }
        if ((i2 & 4) != 0) {
            layoutGridWindowSize = windowStatus.c;
        }
        return windowStatus.copy(i, windowSizeClass, layoutGridWindowSize);
    }

    public final int component1() {
        return this.f1350a;
    }

    public final WindowSizeClass component2() {
        return this.b;
    }

    public final LayoutGridWindowSize component3() {
        return this.c;
    }

    public final WindowStatus copy(int i, WindowSizeClass windowSizeClass, LayoutGridWindowSize layoutGridWindowSize) {
        Intrinsics.checkNotNullParameter(windowSizeClass, "windowSizeClass");
        Intrinsics.checkNotNullParameter(layoutGridWindowSize, "layoutGridWindowSize");
        return new WindowStatus(i, windowSizeClass, layoutGridWindowSize);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WindowStatus)) {
            return false;
        }
        WindowStatus windowStatus = (WindowStatus) obj;
        if (this.f1350a == windowStatus.f1350a && Intrinsics.areEqual(this.b, windowStatus.b) && Intrinsics.areEqual(this.c, windowStatus.c)) {
            return true;
        }
        return false;
    }

    public final LayoutGridWindowSize getLayoutGridWindowSize() {
        return this.c;
    }

    public final int getOrientation() {
        return this.f1350a;
    }

    public final WindowSizeClass getWindowSizeClass() {
        return this.b;
    }

    public int hashCode() {
        int hashCode = this.b.hashCode();
        return this.c.hashCode() + ((hashCode + (Integer.hashCode(this.f1350a) * 31)) * 31);
    }

    @Override // com.coui.component.responsiveui.status.IWindowStatus
    public LayoutGridWindowSize layoutGridWindowSize() {
        return this.c;
    }

    public final void setLayoutGridWindowSize(LayoutGridWindowSize layoutGridWindowSize) {
        Intrinsics.checkNotNullParameter(layoutGridWindowSize, "<set-?>");
        this.c = layoutGridWindowSize;
    }

    public final void setOrientation(int i) {
        this.f1350a = i;
    }

    public final void setWindowSizeClass(WindowSizeClass windowSizeClass) {
        Intrinsics.checkNotNullParameter(windowSizeClass, "<set-?>");
        this.b = windowSizeClass;
    }

    public String toString() {
        return "WindowStatus { orientation = " + this.f1350a + ", windowSizeClass = " + this.b + ", windowSize = " + this.c + " }";
    }

    @Override // com.coui.component.responsiveui.status.IWindowStatus
    public int windowOrientation() {
        return this.f1350a;
    }

    @Override // com.coui.component.responsiveui.status.IWindowStatus
    public WindowSizeClass windowSizeClass() {
        return this.b;
    }

    public /* synthetic */ WindowStatus(int i, WindowSizeClass windowSizeClass, LayoutGridWindowSize layoutGridWindowSize, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i, windowSizeClass, layoutGridWindowSize);
    }
}
