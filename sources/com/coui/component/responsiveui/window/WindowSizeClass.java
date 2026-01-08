package com.coui.component.responsiveui.window;

import com.baidu.mapauto.auth.net.a;
import com.coui.component.responsiveui.unit.Dp;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WindowSizeClass.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bJ\u0013\u0010\u0004\u001a\u00020\u00032\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0002J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016R\u0017\u0010\u000e\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0014\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u001a\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001c"}, d2 = {"Lcom/coui/component/responsiveui/window/WindowSizeClass;", "", "other", "", "equals", "", "hashCode", "", "toString", "Lcom/coui/component/responsiveui/window/WindowWidthSizeClass;", a.b, "Lcom/coui/component/responsiveui/window/WindowWidthSizeClass;", "getWindowWidthSizeClass", "()Lcom/coui/component/responsiveui/window/WindowWidthSizeClass;", "windowWidthSizeClass", "Lcom/coui/component/responsiveui/window/WindowHeightSizeClass;", "b", "Lcom/coui/component/responsiveui/window/WindowHeightSizeClass;", "getWindowHeightSizeClass", "()Lcom/coui/component/responsiveui/window/WindowHeightSizeClass;", "windowHeightSizeClass", "Lcom/coui/component/responsiveui/window/WindowTotalSizeClass;", "c", "Lcom/coui/component/responsiveui/window/WindowTotalSizeClass;", "getWindowTotalSizeClass", "()Lcom/coui/component/responsiveui/window/WindowTotalSizeClass;", "windowTotalSizeClass", "Companion", "coui-support-responsiveui_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes5.dex */
public final class WindowSizeClass {
    public static final Companion Companion = new Companion(null);

    /* renamed from: a  reason: collision with root package name */
    public final WindowWidthSizeClass f1355a;
    public final WindowHeightSizeClass b;
    public final WindowTotalSizeClass c;

    /* compiled from: WindowSizeClass.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bR\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/coui/component/responsiveui/window/WindowSizeClass$Companion;", "", "()V", "TAG", "", "calculateFromSize", "Lcom/coui/component/responsiveui/window/WindowSizeClass;", "width", "Lcom/coui/component/responsiveui/unit/Dp;", "height", "coui-support-responsiveui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final WindowSizeClass calculateFromSize(Dp dp, Dp dp2) {
            Intrinsics.checkNotNullParameter(dp, "width");
            Intrinsics.checkNotNullParameter(dp2, "height");
            return new WindowSizeClass(WindowWidthSizeClass.Companion.fromWidth(dp), WindowHeightSizeClass.Companion.fromHeight(dp2), WindowTotalSizeClass.Companion.fromWidthAndHeight(dp, dp2), null);
        }

        public Companion() {
        }
    }

    public WindowSizeClass(WindowWidthSizeClass windowWidthSizeClass, WindowHeightSizeClass windowHeightSizeClass, WindowTotalSizeClass windowTotalSizeClass, DefaultConstructorMarker defaultConstructorMarker) {
        this.f1355a = windowWidthSizeClass;
        this.b = windowHeightSizeClass;
        this.c = windowTotalSizeClass;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || WindowSizeClass.class != obj.getClass()) {
            return false;
        }
        WindowSizeClass windowSizeClass = (WindowSizeClass) obj;
        if (Intrinsics.areEqual(this.f1355a, windowSizeClass.f1355a) && Intrinsics.areEqual(this.b, windowSizeClass.b) && Intrinsics.areEqual(this.c, windowSizeClass.c)) {
            return true;
        }
        return false;
    }

    public final WindowHeightSizeClass getWindowHeightSizeClass() {
        return this.b;
    }

    public final WindowTotalSizeClass getWindowTotalSizeClass() {
        return this.c;
    }

    public final WindowWidthSizeClass getWindowWidthSizeClass() {
        return this.f1355a;
    }

    public int hashCode() {
        int hashCode = this.b.hashCode();
        return this.c.hashCode() + ((hashCode + (this.f1355a.hashCode() * 31)) * 31);
    }

    public String toString() {
        return "WindowSizeClass(" + this.f1355a + ", " + this.b + ", " + this.c + ')';
    }
}
