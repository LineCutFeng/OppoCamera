package com.oplus.aiunit.vision;

import com.coui.appcompat.seekbar.COUISeekBar;
import com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView;
import com.oplus.gallery.foundation.ui.widget.GallerySeekbar;
import com.oplus.gallery.photoeditor.editingvvm.adjustment.AdjustBeanId;
import com.oplus.gallery.photoeditor.editingvvm.adjustment.AdjustmentSection;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WeakRefRuleScrollerListener.kt */
/* loaded from: classes10.dex */
public final class k1o implements COUISeekBar.OnSeekBarChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final WeakReference<AdjustmentSection> f6129a;
    public int b;

    public k1o(WeakReference<AdjustmentSection> weakReference) {
        Intrinsics.checkNotNullParameter(weakReference, "sectionRef");
        this.f6129a = weakReference;
    }

    @Override // com.coui.appcompat.seekbar.COUISeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(COUISeekBar cOUISeekBar, int i, boolean z) {
        boolean z2;
        gmd<Unit> gmd;
        GallerySeekbar gallerySeekbar;
        GallerySeekbar gallerySeekbar2;
        if (z) {
            WeakReference<AdjustmentSection> weakReference = this.f6129a;
            AdjustmentSection adjustmentSection = weakReference.get();
            if (adjustmentSection == null || (gallerySeekbar2 = adjustmentSection.t) == null || gallerySeekbar2.isSelected()) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (z2) {
                AdjustmentSection adjustmentSection2 = weakReference.get();
                if (adjustmentSection2 != null) {
                    gallerySeekbar = adjustmentSection2.t;
                } else {
                    gallerySeekbar = null;
                }
                if (gallerySeekbar != null) {
                    gallerySeekbar.setSelected(true);
                }
            }
            this.b = i;
            AdjustmentSection adjustmentSection3 = weakReference.get();
            if (adjustmentSection3 != null && (gmd = adjustmentSection3.w) != null) {
                gmd.a(new kv(AdjustBeanId.RULE_SELECT_VALUE_CHANGED, 0, 0, i, 0, null, false, 16350));
            }
        }
    }

    @Override // com.coui.appcompat.seekbar.COUISeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(COUISeekBar cOUISeekBar) {
        EditorLinearListView editorLinearListView;
        AdjustmentSection adjustmentSection = this.f6129a.get();
        if (adjustmentSection != null && (editorLinearListView = adjustmentSection.v) != null) {
            editorLinearListView.setTouchable(false);
        }
    }

    @Override // com.coui.appcompat.seekbar.COUISeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(COUISeekBar cOUISeekBar) {
        EditorLinearListView editorLinearListView;
        gmd<Unit> gmd;
        kv kvVar = new kv(AdjustBeanId.RULE_SELECT_VALUE_CHANGED, 0, 0, this.b, 0, null, true, 8158);
        WeakReference<AdjustmentSection> weakReference = this.f6129a;
        AdjustmentSection adjustmentSection = weakReference.get();
        if (!(adjustmentSection == null || (gmd = adjustmentSection.w) == null)) {
            gmd.a(kvVar);
        }
        AdjustmentSection adjustmentSection2 = weakReference.get();
        if (adjustmentSection2 != null && (editorLinearListView = adjustmentSection2.v) != null) {
            editorLinearListView.setTouchable(true);
        }
    }
}
