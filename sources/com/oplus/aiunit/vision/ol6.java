package com.oplus.aiunit.vision;

import android.view.View;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.oplus.gallery.business_lib.template.editor.adapter.EditorMenuAdapter;

/* compiled from: EditorMenuAdapter.java */
/* loaded from: classes8.dex */
public final class ol6 extends AccessibilityDelegateCompat {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ EditorMenuAdapter f8101a;

    public ol6(EditorMenuAdapter editorMenuAdapter) {
        this.f8101a = editorMenuAdapter;
    }

    @Override // androidx.core.view.AccessibilityDelegateCompat
    public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
        accessibilityNodeInfoCompat.setHintText(this.f8101a.p);
    }
}
