package com.oplus.gallery.business_lib.timeline.view;

import android.graphics.Rect;
import android.os.Bundle;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.customview.widget.ExploreByTouchHelper;
import com.oplus.aiunit.vision.fnn;
import com.oplus.aiunit.vision.gnh;
import com.oplus.aiunit.vision.rmn;
import com.oplus.aiunit.vision.y9e;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: TimelineAccessibilityTouchHelper.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/business_lib/timeline/view/TimelineAccessibilityTouchHelper;", "Landroidx/customview/widget/ExploreByTouchHelper;", "business_lib_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nTimelineAccessibilityTouchHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimelineAccessibilityTouchHelper.kt\ncom/oplus/gallery/business_lib/timeline/view/TimelineAccessibilityTouchHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,153:1\n1855#2,2:154\n1855#2,2:156\n*S KotlinDebug\n*F\n+ 1 TimelineAccessibilityTouchHelper.kt\ncom/oplus/gallery/business_lib/timeline/view/TimelineAccessibilityTouchHelper\n*L\n54#1:154,2\n72#1:156,2\n*E\n"})
/* loaded from: classes8.dex */
public final class TimelineAccessibilityTouchHelper extends ExploreByTouchHelper {

    /* renamed from: a  reason: collision with root package name */
    public final TimelineView f13659a;

    /* compiled from: TimelineAccessibilityTouchHelper.kt */
    /* loaded from: classes8.dex */
    public static final class a implements y9e {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ TimelineAccessibilityTouchHelper f13660a;
        public final /* synthetic */ Ref.IntRef b;

        public a(TimelineAccessibilityTouchHelper timelineAccessibilityTouchHelper, Ref.IntRef intRef) {
            this.f13660a = timelineAccessibilityTouchHelper;
            this.b = intRef;
        }

        @Override // com.oplus.aiunit.vision.y9e
        public final void G1(int i, int i2, String str, Bundle bundle) {
            fnn b;
            Intrinsics.checkNotNullParameter(str, "elementType");
            Intrinsics.checkNotNullParameter(bundle, "extra");
            gnh gnh = this.f13660a.f13659a.n.d.u;
            if (gnh != null && (b = gnh.b(i, i2, str)) != null) {
                this.b.element = b.f4218a;
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public TimelineAccessibilityTouchHelper(TimelineView timelineView) {
        super(timelineView);
        Intrinsics.checkNotNullParameter(timelineView, "timelineView");
        this.f13659a = timelineView;
    }

    @Override // androidx.customview.widget.ExploreByTouchHelper
    public final int getVirtualViewAt(float f, float f2) {
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = Integer.MIN_VALUE;
        TimelineView timelineView = this.f13659a;
        timelineView.n.d.i().j((int) f, timelineView.getScrollY() + ((int) f2), false, rmn.d(timelineView.w(), timelineView.getCanShowSelectionMode(), false, 12), new a(this, intRef));
        return intRef.element;
    }

    @Override // androidx.customview.widget.ExploreByTouchHelper
    public final void getVisibleVirtualViews(List<Integer> list) {
        Intrinsics.checkNotNullParameter(list, "virtualViewIds");
        gnh gnh = this.f13659a.n.d.u;
        if (gnh != null) {
            gnh.f4668a.clear();
            for (fnn fnn : gnh.d()) {
                list.add(Integer.valueOf(fnn.f4218a));
            }
        }
    }

    @Override // androidx.customview.widget.ExploreByTouchHelper
    public final boolean onPerformActionForVirtualView(int i, int i2, Bundle bundle) {
        return false;
    }

    @Override // androidx.customview.widget.ExploreByTouchHelper
    public final void onPopulateNodeForVirtualView(int i, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        String str;
        Intrinsics.checkNotNullParameter(accessibilityNodeInfoCompat, "node");
        accessibilityNodeInfoCompat.setClassName("com.oplus.gallery.business_lib.timeline.view.TimelineView");
        Rect rect = new Rect();
        gnh gnh = this.f13659a.n.d.u;
        if (gnh != null) {
            fnn fnn = (fnn) gnh.f4668a.get(Integer.valueOf(i));
            if (fnn != null) {
                gnh.a(fnn);
            } else {
                fnn = null;
            }
            if (fnn != null) {
                str = fnn.e;
                rect.set(fnn.f);
                for (Number number : fnn.g) {
                    accessibilityNodeInfoCompat.addAction(number.intValue());
                }
                accessibilityNodeInfoCompat.setContentDescription(str);
                accessibilityNodeInfoCompat.setBoundsInParent(rect);
            }
        }
        str = "";
        accessibilityNodeInfoCompat.setContentDescription(str);
        accessibilityNodeInfoCompat.setBoundsInParent(rect);
    }
}
