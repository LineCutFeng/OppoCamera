package com.oplus.gallery.albumsetpage.selection.pictures.preview.ui;

import android.view.View;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.oplus.aiunit.vision.ew7;
import com.oplus.aiunit.vision.vbb;
import com.oplus.gallery.albumsetpage.selection.pictures.preview.ui.SelectionPreviewBottomFragment;
import com.oplus.gallery.basebiz.R$string;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SelectionPreviewBottomFragment.kt */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/oplus/gallery/albumsetpage/selection/pictures/preview/ui/SelectionPreviewBottomFragment$PreviewDataBinding$onBindViewHolder$1$1", "Landroidx/core/view/AccessibilityDelegateCompat;", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class SelectionPreviewBottomFragment$PreviewDataBinding$onBindViewHolder$1$1 extends AccessibilityDelegateCompat {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ vbb f13390a;
    public final /* synthetic */ SelectionPreviewBottomFragment.a b;
    public final /* synthetic */ int c;
    public final /* synthetic */ View d;

    public SelectionPreviewBottomFragment$PreviewDataBinding$onBindViewHolder$1$1(vbb vbb, SelectionPreviewBottomFragment.a aVar, int i, View view) {
        this.f13390a = vbb;
        this.b = aVar;
        this.c = i;
        this.d = view;
    }

    @Override // androidx.core.view.AccessibilityDelegateCompat
    public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(view, "host");
        Intrinsics.checkNotNullParameter(accessibilityNodeInfoCompat, "info");
        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
        boolean z = false;
        vbb vbb = this.f13390a;
        if (vbb != null && vbb.b == 3) {
            z = true;
        }
        SelectionPreviewBottomFragment.a aVar = this.b;
        if (z) {
            str = aVar.q;
        } else {
            str = aVar.p;
        }
        accessibilityNodeInfoCompat.setStateDescription(str);
        accessibilityNodeInfoCompat.setContentDescription(String.valueOf(this.c + 1));
        accessibilityNodeInfoCompat.setRoleDescription(aVar.r);
        boolean c = ew7.c(vbb);
        View view2 = this.d;
        if (c) {
            str2 = view2.getResources().getString(R$string.base_item_selected);
        } else {
            str2 = view2.getResources().getString(R$string.base_item_unselect);
        }
        accessibilityNodeInfoCompat.setHintText(str2);
    }
}
