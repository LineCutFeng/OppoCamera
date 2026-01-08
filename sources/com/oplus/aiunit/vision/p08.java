package com.oplus.aiunit.vision;

import android.view.View;
import com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView;
import com.oplus.gallery.photoeditor.editingvvm.aicomposition.filterselector.FilterSelector;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: View.kt */
@SourceDebugExtension({"SMAP\nView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 View.kt\nandroidx/core/view/ViewKt$doOnNextLayout$1\n+ 2 FilterSelector.kt\ncom/oplus/gallery/photoeditor/editingvvm/aicomposition/filterselector/FilterSelector\n*L\n1#1,432:1\n714#2,5:433\n*E\n"})
/* loaded from: classes10.dex */
public final class p08 implements View.OnLayoutChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ FilterSelector f8297a;
    public final /* synthetic */ EditorLinearListView b;

    public p08(EditorLinearListView editorLinearListView, FilterSelector filterSelector) {
        this.f8297a = filterSelector;
        this.b = editorLinearListView;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        view.removeOnLayoutChangeListener(this);
        int scrollState = this.b.getScrollState();
        FilterSelector filterSelector = this.f8297a;
        if (!FilterSelector.d(filterSelector, scrollState)) {
            kg8.H("FilterSelector", 3, o08.INSTANCE);
            EditorLinearListView editorLinearListView = filterSelector.i;
            if (editorLinearListView != null) {
                editorLinearListView.addOnLayoutChangeListener(new p08(editorLinearListView, filterSelector));
            }
        }
    }
}
