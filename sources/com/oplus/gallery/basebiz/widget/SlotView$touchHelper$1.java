package com.oplus.gallery.basebiz.widget;

import android.content.Context;
import android.os.Bundle;
import android.widget.Button;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.customview.widget.ExploreByTouchHelper;
import com.oplus.gallery.basebiz.R$string;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SlotView.kt */
@Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/oplus/gallery/basebiz/widget/SlotView$touchHelper$1", "Landroidx/customview/widget/ExploreByTouchHelper;", "basebiz_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class SlotView$touchHelper$1 extends ExploreByTouchHelper {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SlotView f13521a;
    public final /* synthetic */ Context b;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public SlotView$touchHelper$1(SlotView slotView, Context context) {
        super(slotView);
        this.f13521a = slotView;
        this.b = context;
    }

    @Override // androidx.customview.widget.ExploreByTouchHelper
    public final int getVirtualViewAt(float f, float f2) {
        SlotView slotView = this.f13521a;
        if (!slotView.f13520a.contains((int) f, (int) f2) || !slotView.m) {
            return Integer.MIN_VALUE;
        }
        return 1;
    }

    @Override // androidx.customview.widget.ExploreByTouchHelper
    public final void getVisibleVirtualViews(List<Integer> list) {
        Intrinsics.checkNotNullParameter(list, "virtualViewIds");
        list.add(1);
    }

    @Override // androidx.customview.widget.ExploreByTouchHelper
    public final boolean onPerformActionForVirtualView(int i, int i2, Bundle bundle) {
        if (i != 1 || i2 != 16) {
            return false;
        }
        this.f13521a.performClick();
        return true;
    }

    @Override // androidx.customview.widget.ExploreByTouchHelper
    public final void onPopulateNodeForVirtualView(int i, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        Intrinsics.checkNotNullParameter(accessibilityNodeInfoCompat, "node");
        if (i == 1) {
            String string = this.b.getString(R$string.base_talkback_expand_to_preview);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            accessibilityNodeInfoCompat.setText(string);
            accessibilityNodeInfoCompat.setContentDescription(string);
            accessibilityNodeInfoCompat.setClassName(Button.class.getName());
            accessibilityNodeInfoCompat.setBoundsInParent(this.f13521a.f13520a);
            accessibilityNodeInfoCompat.addAction(16);
            accessibilityNodeInfoCompat.setClickable(true);
            accessibilityNodeInfoCompat.setFocusable(true);
        }
    }
}
