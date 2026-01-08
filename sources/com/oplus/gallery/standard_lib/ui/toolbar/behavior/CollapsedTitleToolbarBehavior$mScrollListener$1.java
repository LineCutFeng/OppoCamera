package com.oplus.gallery.standard_lib.ui.toolbar.behavior;

import android.view.View;
import androidx.core.view.ViewGroupKt;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CollapsedTitleToolbarBehavior.kt */
@Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/oplus/gallery/standard_lib/ui/toolbar/behavior/CollapsedTitleToolbarBehavior$mScrollListener$1", "Landroidx/recyclerview/widget/RecyclerView$OnScrollListener;", "libui_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nCollapsedTitleToolbarBehavior.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CollapsedTitleToolbarBehavior.kt\ncom/oplus/gallery/standard_lib/ui/toolbar/behavior/CollapsedTitleToolbarBehavior$mScrollListener$1\n+ 2 ViewGroup.kt\nandroidx/core/view/ViewGroupKt\n*L\n1#1,295:1\n48#2:296\n*S KotlinDebug\n*F\n+ 1 CollapsedTitleToolbarBehavior.kt\ncom/oplus/gallery/standard_lib/ui/toolbar/behavior/CollapsedTitleToolbarBehavior$mScrollListener$1\n*L\n123#1:296\n*E\n"})
/* loaded from: classes10.dex */
public final class CollapsedTitleToolbarBehavior$mScrollListener$1 extends RecyclerView.OnScrollListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CollapsedTitleToolbarBehavior f15567a;

    public CollapsedTitleToolbarBehavior$mScrollListener$1(CollapsedTitleToolbarBehavior collapsedTitleToolbarBehavior) {
        this.f15567a = collapsedTitleToolbarBehavior;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        Unit unit;
        boolean z;
        boolean z2;
        boolean z3;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        CollapsedTitleToolbarBehavior collapsedTitleToolbarBehavior = this.f15567a;
        if (collapsedTitleToolbarBehavior.u && i == 0) {
            View view = collapsedTitleToolbarBehavior.d;
            int[] iArr = collapsedTitleToolbarBehavior.t;
            if (view != null) {
                view.getLocationOnScreen(iArr);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit != null) {
                int i2 = iArr[1];
                if (recyclerView.getChildCount() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    ViewGroupKt.get(recyclerView, 0).getLocationOnScreen(iArr);
                    int i3 = iArr[1];
                    int i4 = collapsedTitleToolbarBehavior.f;
                    int i5 = collapsedTitleToolbarBehavior.g;
                    int i6 = (i4 + i5) / 2;
                    if (i6 > i2 || i2 >= i5) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (z2) {
                        collapsedTitleToolbarBehavior.r = 0;
                        CollapsedTitleToolbarBehavior.b(collapsedTitleToolbarBehavior).d(0.0d, true);
                        CollapsedTitleToolbarBehavior.b(collapsedTitleToolbarBehavior).e(((double) i3) - ((double) collapsedTitleToolbarBehavior.e));
                    } else if (i3 > collapsedTitleToolbarBehavior.s) {
                        if (i4 > i2 || i2 >= i6) {
                            z3 = false;
                        } else {
                            z3 = true;
                        }
                        if (z3) {
                            collapsedTitleToolbarBehavior.r = 0;
                            CollapsedTitleToolbarBehavior.b(collapsedTitleToolbarBehavior).d(0.0d, true);
                            CollapsedTitleToolbarBehavior.b(collapsedTitleToolbarBehavior).e(((double) i3) - ((double) collapsedTitleToolbarBehavior.s));
                        }
                    }
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
    }
}
