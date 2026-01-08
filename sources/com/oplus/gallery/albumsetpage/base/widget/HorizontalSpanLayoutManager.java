package com.oplus.gallery.albumsetpage.base.widget;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GalleryLinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HorizontalSpanLayoutManager.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/albumsetpage/base/widget/HorizontalSpanLayoutManager;", "Landroidx/recyclerview/widget/GalleryLinearLayoutManager;", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class HorizontalSpanLayoutManager extends GalleryLinearLayoutManager {

    /* renamed from: a  reason: collision with root package name */
    public final Function0<Integer> f13348a;
    public final Function0<Integer> b;
    public final Function0<Integer> c;
    public int d = -1;
    public int e = -1;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public HorizontalSpanLayoutManager(Context context, Function0<Integer> function0, Function0<Integer> function02, Function0<Integer> function03) {
        super(context, 0, false);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(function0, "onSpanCountGet");
        Intrinsics.checkNotNullParameter(function02, "onItemEdgeGet");
        Intrinsics.checkNotNullParameter(function03, "onItemSpacingGet");
        this.f13348a = function0;
        this.b = function02;
        this.c = function03;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void measureChildWithMargins(View view, int i, int i2) {
        Intrinsics.checkNotNullParameter(view, "child");
        if (getWidth() <= 0 || this.d == -1) {
            super.measureChildWithMargins(view, i, i2);
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
        RecyclerView.LayoutParams layoutParams2 = (RecyclerView.LayoutParams) layoutParams;
        int i3 = ((ViewGroup.MarginLayoutParams) layoutParams2).width;
        int i4 = this.d;
        if (i3 != i4) {
            ((ViewGroup.MarginLayoutParams) layoutParams2).width = i4;
            view.setLayoutParams(layoutParams2);
        }
        super.measureChildWithMargins(view, i, i2);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:7:0x000e, code lost:
        if (r8.isPreLayout() == true) goto L_0x0012;
     */
    @Override // androidx.recyclerview.widget.GalleryLinearLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onLayoutChildren(androidx.recyclerview.widget.RecyclerView.Recycler r7, androidx.recyclerview.widget.RecyclerView.State r8) {
        /*
            r6 = this;
            int r0 = r6.getWidth()
            if (r0 <= 0) goto L_0x0051
            r1 = 0
            if (r8 == 0) goto L_0x0011
            boolean r2 = r8.isPreLayout()
            r3 = 1
            if (r2 != r3) goto L_0x0011
            goto L_0x0012
        L_0x0011:
            r3 = r1
        L_0x0012:
            if (r3 == 0) goto L_0x0015
            goto L_0x0051
        L_0x0015:
            int r2 = r6.e
            if (r0 == r2) goto L_0x004d
            kotlin.jvm.functions.Function0<java.lang.Integer> r2 = r6.f13348a
            java.lang.Object r2 = r2.invoke()
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            kotlin.jvm.functions.Function0<java.lang.Integer> r3 = r6.b
            java.lang.Object r3 = r3.invoke()
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            kotlin.jvm.functions.Function0<java.lang.Integer> r4 = r6.c
            java.lang.Object r4 = r4.invoke()
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
            int r3 = r3 * 2
            int r3 = r0 - r3
            int r5 = r2 + -1
            int r5 = r5 * r4
            int r3 = r3 - r5
            if (r2 <= 0) goto L_0x0049
            int r1 = r3 / r2
        L_0x0049:
            r6.d = r1
            r6.e = r0
        L_0x004d:
            super.onLayoutChildren(r7, r8)
            return
        L_0x0051:
            super.onLayoutChildren(r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.albumsetpage.base.widget.HorizontalSpanLayoutManager.onLayoutChildren(androidx.recyclerview.widget.RecyclerView$Recycler, androidx.recyclerview.widget.RecyclerView$State):void");
    }
}
