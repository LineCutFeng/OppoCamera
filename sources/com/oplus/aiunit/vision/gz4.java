package com.oplus.aiunit.vision;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView;
import com.oplus.gallery.photoeditor.editingvvm.aicomposition.cropselector.CropListAdapter;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: View.kt */
@SourceDebugExtension({"SMAP\nView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 View.kt\nandroidx/core/view/ViewKt$doOnNextLayout$1\n+ 2 CropSelector.kt\ncom/oplus/gallery/photoeditor/editingvvm/aicomposition/cropselector/CropSelector\n*L\n1#1,432:1\n178#2,5:433\n*E\n"})
/* loaded from: classes10.dex */
public final class gz4 implements View.OnLayoutChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ dz4 f4861a;

    public gz4(dz4 dz4) {
        this.f4861a = dz4;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        RecyclerView.LayoutManager layoutManager;
        int i9;
        view.removeOnLayoutChangeListener(this);
        dz4 dz4 = this.f4861a;
        EditorLinearListView editorLinearListView = dz4.b;
        LinearLayoutManager linearLayoutManager = null;
        if (editorLinearListView != null) {
            layoutManager = editorLinearListView.getLayoutManager();
        } else {
            layoutManager = null;
        }
        if (layoutManager instanceof LinearLayoutManager) {
            linearLayoutManager = (LinearLayoutManager) layoutManager;
        }
        boolean z = true;
        if (linearLayoutManager != null) {
            CropListAdapter cropListAdapter = dz4.c;
            if (cropListAdapter != null) {
                i9 = cropListAdapter.getItemCount();
            } else {
                i9 = 0;
            }
            int findFirstCompletelyVisibleItemPosition = linearLayoutManager.findFirstCompletelyVisibleItemPosition();
            int findLastCompletelyVisibleItemPosition = linearLayoutManager.findLastCompletelyVisibleItemPosition();
            if (findFirstCompletelyVisibleItemPosition == -1 && findLastCompletelyVisibleItemPosition == -1) {
                z = false;
            } else if (findFirstCompletelyVisibleItemPosition == 0 && findLastCompletelyVisibleItemPosition == i9 - 1) {
                EditorLinearListView editorLinearListView2 = dz4.b;
                if (editorLinearListView2 != null) {
                    editorLinearListView2.setOverScrollEnable(false);
                }
            } else {
                EditorLinearListView editorLinearListView3 = dz4.b;
                if (editorLinearListView3 != null) {
                    editorLinearListView3.setOverScrollEnable(true);
                }
            }
        }
        if (!z) {
            kg8.H("CropSelector", 3, fz4.INSTANCE);
            EditorLinearListView editorLinearListView4 = dz4.b;
            if (editorLinearListView4 != null) {
                editorLinearListView4.addOnLayoutChangeListener(new gz4(dz4));
            }
        }
    }
}
