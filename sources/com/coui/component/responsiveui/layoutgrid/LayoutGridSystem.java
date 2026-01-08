package com.coui.component.responsiveui.layoutgrid;

import android.content.Context;
import android.util.Log;
import com.coui.component.responsiveui.ResponsiveUILog;
import com.coui.component.responsiveui.window.WindowSizeClass;
import com.coui.component.responsiveui.window.WindowTotalSizeClass;
import com.support.responsiveui.R$dimen;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* compiled from: LayoutGridSystem.kt */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0011\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB\u001f\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0017\u001a\u00020\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\b\u0010\n\u001a\u00020\u0005H\u0016J\b\u0010\u000b\u001a\u00020\u0002H\u0016J\b\u0010\f\u001a\u00020\u0002H\u0016J\u0018\u0010\u000f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u0002H\u0016J\u0010\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u0010H\u0016J\u001e\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0002J\b\u0010\u001b\u001a\u00020\u001aH\u0016¨\u0006\u001f"}, d2 = {"Lcom/coui/component/responsiveui/layoutgrid/LayoutGridSystem;", "Lcom/coui/component/responsiveui/layoutgrid/ILayoutGrid;", "", "layoutGridWindowWidth", "columnCount", "", "columnWidth", "", "allColumnWidth", "()[[I", "allMargin", "margin", "gutter", "fromColumnIndex", "toColumnIndex", "width", "Lcom/coui/component/responsiveui/layoutgrid/MarginType;", "marginType", "chooseMargin", "Landroid/content/Context;", "context", "Lcom/coui/component/responsiveui/window/WindowSizeClass;", "windowSizeClass", "windowWidth", "", "rebuild", "", "toString", "<init>", "(Landroid/content/Context;Lcom/coui/component/responsiveui/window/WindowSizeClass;I)V", "Companion", "coui-support-responsiveui_release"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nLayoutGridSystem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LayoutGridSystem.kt\ncom/coui/component/responsiveui/layoutgrid/LayoutGridSystem\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,219:1\n1#2:220\n13579#3,2:221\n13579#3,2:223\n13579#3,2:225\n*S KotlinDebug\n*F\n+ 1 LayoutGridSystem.kt\ncom/coui/component/responsiveui/layoutgrid/LayoutGridSystem\n*L\n87#1:221,2\n132#1:223,2\n138#1:225,2\n*E\n"})
/* loaded from: classes5.dex */
public final class LayoutGridSystem implements ILayoutGrid {
    public static final Companion Companion = new Companion(null);
    public static final boolean g;
    public int b;
    public int c;
    public LayoutGrid d;

    /* renamed from: a  reason: collision with root package name */
    public final int[] f1341a = new int[MarginType.values().length];
    public MarginType e = MarginType.MARGIN_LARGE;
    public final AccumulationCalculator f = new AccumulationCalculator();

    /* compiled from: LayoutGridSystem.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nXT¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/coui/component/responsiveui/layoutgrid/LayoutGridSystem$Companion;", "", "()V", "COLUMN_COUNT_COMPACT", "", "COLUMN_COUNT_EXPANDED", "COLUMN_COUNT_MEDIUM", "DEBUG", "", "TAG", "", "coui-support-responsiveui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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
        if (responsiveUILog.getLOG_DEBUG() || responsiveUILog.isLoggable("LayoutGridSystem", 3)) {
            z = true;
        } else {
            z = false;
        }
        g = z;
    }

    public LayoutGridSystem(Context context, WindowSizeClass windowSizeClass, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(windowSizeClass, "windowSizeClass");
        rebuild(context, windowSizeClass, i);
    }

    @Override // com.coui.component.responsiveui.layoutgrid.ILayoutGrid
    public int[][] allColumnWidth() {
        LayoutGrid layoutGrid = this.d;
        if (layoutGrid == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutGrid");
            layoutGrid = null;
        }
        return layoutGrid.getColumnsWidth();
    }

    @Override // com.coui.component.responsiveui.layoutgrid.ILayoutGrid
    public int[] allMargin() {
        LayoutGrid layoutGrid = this.d;
        if (layoutGrid == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutGrid");
            layoutGrid = null;
        }
        return layoutGrid.getMargin();
    }

    @Override // com.coui.component.responsiveui.layoutgrid.ILayoutGrid
    public ILayoutGrid chooseMargin(MarginType marginType) {
        Intrinsics.checkNotNullParameter(marginType, "marginType");
        this.e = marginType;
        return this;
    }

    @Override // com.coui.component.responsiveui.layoutgrid.ILayoutGrid
    public int columnCount() {
        LayoutGrid layoutGrid = this.d;
        if (layoutGrid == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutGrid");
            layoutGrid = null;
        }
        return layoutGrid.getColumnCount();
    }

    @Override // com.coui.component.responsiveui.layoutgrid.ILayoutGrid
    public int[] columnWidth() {
        LayoutGrid layoutGrid = this.d;
        if (layoutGrid == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutGrid");
            layoutGrid = null;
        }
        return layoutGrid.getColumnsWidth()[this.e.ordinal()];
    }

    @Override // com.coui.component.responsiveui.layoutgrid.ILayoutGrid
    public int gutter() {
        LayoutGrid layoutGrid = this.d;
        if (layoutGrid == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutGrid");
            layoutGrid = null;
        }
        return layoutGrid.getGutter();
    }

    @Override // com.coui.component.responsiveui.layoutgrid.ILayoutGrid
    public int layoutGridWindowWidth() {
        return this.c;
    }

    @Override // com.coui.component.responsiveui.layoutgrid.ILayoutGrid
    public int margin() {
        LayoutGrid layoutGrid = this.d;
        if (layoutGrid == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutGrid");
            layoutGrid = null;
        }
        return layoutGrid.getMargin()[this.e.ordinal()];
    }

    public final void rebuild(Context context, WindowSizeClass windowSizeClass, int i) {
        boolean z;
        int[] iArr;
        int i2;
        int i3;
        boolean z2;
        boolean z3;
        boolean z4;
        int i4;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(windowSizeClass, "windowSizeClass");
        MarginType[] values = MarginType.values();
        int length = values.length;
        int i5 = 0;
        while (true) {
            z = true;
            iArr = this.f1341a;
            if (i5 >= length) {
                break;
            }
            MarginType marginType = values[i5];
            int ordinal = marginType.ordinal();
            WindowTotalSizeClass windowTotalSizeClass = windowSizeClass.getWindowTotalSizeClass();
            if (Intrinsics.areEqual(windowTotalSizeClass, WindowTotalSizeClass.Compact)) {
                i4 = context.getResources().getDimensionPixelSize(marginType.resId()[0]);
            } else if (Intrinsics.areEqual(windowTotalSizeClass, WindowTotalSizeClass.Expanded)) {
                i4 = context.getResources().getDimensionPixelSize(marginType.resId()[2]);
            } else {
                i4 = context.getResources().getDimensionPixelSize(marginType.resId()[1]);
            }
            iArr[ordinal] = i4;
            i5++;
        }
        if (Intrinsics.areEqual(windowSizeClass.getWindowTotalSizeClass(), WindowTotalSizeClass.Expanded)) {
            i2 = context.getResources().getDimensionPixelSize(R$dimen.layout_grid_gutter_expanded);
        } else {
            i2 = context.getResources().getDimensionPixelSize(R$dimen.layout_grid_gutter);
        }
        this.b = i2;
        this.c = i;
        WindowTotalSizeClass windowTotalSizeClass2 = windowSizeClass.getWindowTotalSizeClass();
        if (Intrinsics.areEqual(windowTotalSizeClass2, WindowTotalSizeClass.Compact)) {
            i3 = 4;
        } else {
            if (Intrinsics.areEqual(windowTotalSizeClass2, WindowTotalSizeClass.MediumLandScape)) {
                z2 = true;
            } else {
                z2 = Intrinsics.areEqual(windowTotalSizeClass2, WindowTotalSizeClass.MediumPortrait);
            }
            if (z2) {
                z3 = true;
            } else {
                z3 = Intrinsics.areEqual(windowTotalSizeClass2, WindowTotalSizeClass.MediumSquare);
            }
            if (z3) {
                z4 = true;
            } else {
                z4 = Intrinsics.areEqual(windowTotalSizeClass2, WindowTotalSizeClass.ExpandedLandPortrait);
            }
            if (!z4) {
                z = Intrinsics.areEqual(windowTotalSizeClass2, WindowTotalSizeClass.ExpandedPortrait);
            }
            if (z) {
                i3 = 8;
            } else {
                i3 = 12;
            }
        }
        MarginType[] values2 = MarginType.values();
        int length2 = values2.length;
        int[][] iArr2 = new int[length2];
        for (int i6 = 0; i6 < length2; i6++) {
            iArr2[i6] = new int[i3];
        }
        for (MarginType marginType2 : values2) {
            iArr2[marginType2.ordinal()] = this.f.calculate(this.c, iArr[marginType2.ordinal()], this.b, i3);
        }
        LayoutGrid layoutGrid = new LayoutGrid(i3, iArr2, this.b, iArr);
        if (g) {
            Log.d("LayoutGridSystem", "[calculateLayoutGrid] widthSizeClass: " + windowTotalSizeClass2 + ", layoutGridWindowWidth: " + this.c + ", " + layoutGrid);
        }
        this.d = layoutGrid;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("layout-grid width = ");
        sb.append(this.c);
        sb.append(", current margin = ");
        sb.append(margin());
        sb.append(", all margin = ");
        sb.append(allMargin());
        sb.append(", ");
        LayoutGrid layoutGrid = this.d;
        if (layoutGrid == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutGrid");
            layoutGrid = null;
        }
        sb.append(layoutGrid);
        return sb.toString();
    }

    @Override // com.coui.component.responsiveui.layoutgrid.ILayoutGrid
    public int width(int i, int i2) {
        boolean z;
        int coerceAtMost = RangesKt.coerceAtMost(i, i2);
        int coerceAtLeast = RangesKt.coerceAtLeast(i, i2);
        boolean z2 = false;
        if (coerceAtMost >= 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            LayoutGrid layoutGrid = this.d;
            LayoutGrid layoutGrid2 = null;
            if (layoutGrid == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layoutGrid");
                layoutGrid = null;
            }
            if (coerceAtLeast < layoutGrid.getColumnCount()) {
                z2 = true;
            }
            if (!z2) {
                StringBuilder sb = new StringBuilder("column index must be less than ");
                LayoutGrid layoutGrid3 = this.d;
                if (layoutGrid3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("layoutGrid");
                } else {
                    layoutGrid2 = layoutGrid3;
                }
                sb.append(layoutGrid2.getColumnCount());
                throw new IllegalArgumentException(sb.toString());
            }
            int i3 = coerceAtLeast - coerceAtMost;
            LayoutGrid layoutGrid4 = this.d;
            if (layoutGrid4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layoutGrid");
                layoutGrid4 = null;
            }
            int gutter = i3 * layoutGrid4.getGutter();
            if (coerceAtMost <= coerceAtLeast) {
                while (true) {
                    LayoutGrid layoutGrid5 = this.d;
                    if (layoutGrid5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("layoutGrid");
                        layoutGrid5 = null;
                    }
                    gutter += layoutGrid5.getColumnsWidth()[this.e.ordinal()][coerceAtMost];
                    if (coerceAtMost == coerceAtLeast) {
                        break;
                    }
                    coerceAtMost++;
                }
            }
            return gutter;
        }
        throw new IllegalArgumentException("column index must not be negative");
    }
}
