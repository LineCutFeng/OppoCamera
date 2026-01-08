package com.coui.component.responsiveui.layoutgrid;

import com.baidu.mapauto.auth.net.a;
import com.oplus.aiunit.vision.cic;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* compiled from: LayoutGridSystem.kt */
/* access modifiers changed from: package-private */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0015\n\u0002\b!\b\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0010\u001a\u00020\u0005\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0010\u0012\u001a\u00020\u0005\u0012\u0006\u0010\u0013\u001a\u00020\u000b¢\u0006\u0004\b*\u0010+J\u0013\u0010\u0004\u001a\u00020\u00032\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0002J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016J\t\u0010\t\u001a\u00020\u0005HÆ\u0003J\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u000f\u001a\u00020\u000bHÆ\u0003J>\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0010\u001a\u00020\u00052\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\b\u0002\u0010\u0012\u001a\u00020\u00052\b\b\u0002\u0010\u0013\u001a\u00020\u000bHÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015R\"\u0010\u0010\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR(\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\r\"\u0004\b\u001f\u0010 R\"\u0010\u0012\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b!\u0010\u0017\u001a\u0004\b\"\u0010\u0019\"\u0004\b#\u0010\u001bR\"\u0010\u0013\u001a\u00020\u000b8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)¨\u0006,"}, d2 = {"Lcom/coui/component/responsiveui/layoutgrid/LayoutGrid;", "", "other", "", "equals", "", "hashCode", "", "toString", "component1", "", "", "component2", "()[[I", "component3", "component4", "columnCount", "columnsWidth", "gutter", "margin", "copy", "(I[[II[I)Lcom/coui/component/responsiveui/layoutgrid/LayoutGrid;", a.b, "I", "getColumnCount", "()I", "setColumnCount", "(I)V", "b", "[[I", "getColumnsWidth", "setColumnsWidth", "([[I)V", "c", "getGutter", "setGutter", "d", "[I", "getMargin", "()[I", "setMargin", "([I)V", "<init>", "(I[[II[I)V", "coui-support-responsiveui_release"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nLayoutGridSystem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LayoutGridSystem.kt\ncom/coui/component/responsiveui/layoutgrid/LayoutGrid\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,219:1\n13579#2,2:220\n*S KotlinDebug\n*F\n+ 1 LayoutGridSystem.kt\ncom/coui/component/responsiveui/layoutgrid/LayoutGrid\n*L\n201#1:220,2\n*E\n"})
/* loaded from: classes5.dex */
public final class LayoutGrid {

    /* renamed from: a  reason: collision with root package name */
    public int f1340a;
    public int[][] b;
    public int c;
    public int[] d;

    public LayoutGrid(int i, int[][] iArr, int i2, int[] iArr2) {
        Intrinsics.checkNotNullParameter(iArr, "columnsWidth");
        Intrinsics.checkNotNullParameter(iArr2, "margin");
        this.f1340a = i;
        this.b = iArr;
        this.c = i2;
        this.d = iArr2;
    }

    public static /* synthetic */ LayoutGrid copy$default(LayoutGrid layoutGrid, int i, int[][] iArr, int i2, int[] iArr2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = layoutGrid.f1340a;
        }
        if ((i3 & 2) != 0) {
            iArr = layoutGrid.b;
        }
        if ((i3 & 4) != 0) {
            i2 = layoutGrid.c;
        }
        if ((i3 & 8) != 0) {
            iArr2 = layoutGrid.d;
        }
        return layoutGrid.copy(i, iArr, i2, iArr2);
    }

    public final int component1() {
        return this.f1340a;
    }

    public final int[][] component2() {
        return this.b;
    }

    public final int component3() {
        return this.c;
    }

    public final int[] component4() {
        return this.d;
    }

    public final LayoutGrid copy(int i, int[][] iArr, int i2, int[] iArr2) {
        Intrinsics.checkNotNullParameter(iArr, "columnsWidth");
        Intrinsics.checkNotNullParameter(iArr2, "margin");
        return new LayoutGrid(i, iArr, i2, iArr2);
    }

    public boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(LayoutGrid.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.coui.component.responsiveui.layoutgrid.LayoutGrid");
        LayoutGrid layoutGrid = (LayoutGrid) obj;
        if (this.f1340a == layoutGrid.f1340a && ArraysKt.contentDeepEquals(this.b, layoutGrid.b) && this.c == layoutGrid.c && Arrays.equals(this.d, layoutGrid.d)) {
            return true;
        }
        return false;
    }

    public final int getColumnCount() {
        return this.f1340a;
    }

    public final int[][] getColumnsWidth() {
        return this.b;
    }

    public final int getGutter() {
        return this.c;
    }

    public final int[] getMargin() {
        return this.d;
    }

    public int hashCode() {
        int contentDeepHashCode = ArraysKt.contentDeepHashCode(this.b);
        return Arrays.hashCode(this.d) + ((((contentDeepHashCode + (this.f1340a * 31)) * 31) + this.c) * 31);
    }

    public final void setColumnCount(int i) {
        this.f1340a = i;
    }

    public final void setColumnsWidth(int[][] iArr) {
        Intrinsics.checkNotNullParameter(iArr, "<set-?>");
        this.b = iArr;
    }

    public final void setGutter(int i) {
        this.c = i;
    }

    public final void setMargin(int[] iArr) {
        Intrinsics.checkNotNullParameter(iArr, "<set-?>");
        this.d = iArr;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer(cic.a(new StringBuilder("[LayoutGrid] columnCount = "), this.f1340a, ", "));
        stringBuffer.append("gutter = " + this.c + ", ");
        stringBuffer.append("margins = " + ArraysKt.asList(this.d) + ", ");
        stringBuffer.append("columnWidth = [");
        for (int[] iArr : this.b) {
            stringBuffer.append(ArraysKt.asList(iArr).toString());
            stringBuffer.append(", ");
        }
        Intrinsics.checkNotNullExpressionValue(stringBuffer, "value");
        stringBuffer.delete(StringsKt.getLastIndex(stringBuffer) - 1, StringsKt.getLastIndex(stringBuffer) + 1);
        stringBuffer.append("]");
        String stringBuffer2 = stringBuffer.toString();
        Intrinsics.checkNotNullExpressionValue(stringBuffer2, "value.toString()");
        return stringBuffer2;
    }
}
