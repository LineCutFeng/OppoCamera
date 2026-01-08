package com.oplus.aiunit.vision;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.gallery.videoeditorpage.video.business.sort.EditorSortItemView;
import com.oplus.gallery.videoeditorpage.video.business.sort.EditorSortUIController;
import java.util.function.Function;

/* compiled from: EditorSortUIController.java */
/* loaded from: classes11.dex */
public final class lr6 implements RecyclerView.OnChildAttachStateChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Function f6886a;
    public final /* synthetic */ EditorSortUIController b;

    public lr6(EditorSortUIController editorSortUIController, ir6 ir6) {
        this.b = editorSortUIController;
        this.f6886a = ir6;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
    public final void onChildViewAttachedToWindow(@NonNull View view) {
        lr6 lr6;
        EditorSortUIController editorSortUIController = this.b;
        if (editorSortUIController.t == null) {
            kg8.l("EditorSortUIController", 3, "[onChildViewAttachedToWindow] mHorizontalListView is null", null);
        } else if (editorSortUIController.A == null) {
            kg8.l("EditorSortUIController", 3, "[onChildViewAttachedToWindow] mSortMenuDataAdapter is null", null);
        } else if (!(view instanceof EditorSortItemView)) {
            kg8.l("EditorSortUIController", 3, "[onChildViewAttachedToWindow] view is".concat(view.getClass().getName()), null);
        } else {
            EditorSortItemView editorSortItemView = (EditorSortItemView) view;
            Function function = this.f6886a;
            if (function != null && ((Boolean) function.apply(Integer.valueOf(editorSortItemView.getCurrentIndex()))).booleanValue() && (lr6 = editorSortUIController.C) != null) {
                editorSortUIController.t.removeOnChildAttachStateChangeListener(lr6);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
    public final void onChildViewDetachedFromWindow(@NonNull View view) {
    }
}
