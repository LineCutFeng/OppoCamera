package com.oplus.gallery.videoeditorpage.video.business.filter;

import com.coui.appcompat.seekbar.COUISeekBar;
import com.oplus.aiunit.vision.sl6;
import com.oplus.gallery.videoeditorpage.video.business.filter.EditorFilterSubUIController;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EditorFilterSubUIController.kt */
/* loaded from: classes11.dex */
public final class b implements COUISeekBar.OnSeekBarChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ EditorFilterSubUIController f15744a;

    public b(EditorFilterSubUIController editorFilterSubUIController) {
        this.f15744a = editorFilterSubUIController;
    }

    @Override // com.coui.appcompat.seekbar.COUISeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(COUISeekBar cOUISeekBar, int i, boolean z) {
        List<T> list;
        Intrinsics.checkNotNullParameter(cOUISeekBar, "seekBar");
        if (z) {
            EditorFilterSubUIController editorFilterSubUIController = this.f15744a;
            EditorFilterSubUIController.a aVar = editorFilterSubUIController.E;
            if (aVar != null) {
                aVar.onProgressChanged(cOUISeekBar, i, true);
            }
            EditorFilterSubUIController$initAdapter$1 editorFilterSubUIController$initAdapter$1 = editorFilterSubUIController.F;
            if (editorFilterSubUIController$initAdapter$1 != null && (list = editorFilterSubUIController$initAdapter$1.c) != 0) {
                EditorFilterSubUIController.c cVar = editorFilterSubUIController.B;
                sl6 sl6 = (sl6) list.get(cVar.f15742a);
                if (sl6 != null) {
                    sl6.setCenterText(String.valueOf((int) ((editorFilterSubUIController.n0() * ((float) 100)) + 0.5f)));
                    EditorFilterSubUIController$initAdapter$1 editorFilterSubUIController$initAdapter$12 = editorFilterSubUIController.F;
                    if (editorFilterSubUIController$initAdapter$12 != null) {
                        editorFilterSubUIController$initAdapter$12.notifyItemChanged(cVar.f15742a);
                    }
                }
            }
        }
    }

    @Override // com.coui.appcompat.seekbar.COUISeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(COUISeekBar cOUISeekBar) {
        Intrinsics.checkNotNullParameter(cOUISeekBar, "seekBar");
        EditorFilterSubUIController.a aVar = this.f15744a.E;
        if (aVar != null) {
            aVar.H(cOUISeekBar.getProgress());
        }
    }

    @Override // com.coui.appcompat.seekbar.COUISeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(COUISeekBar cOUISeekBar) {
        Intrinsics.checkNotNullParameter(cOUISeekBar, "seekBar");
        EditorFilterSubUIController.a aVar = this.f15744a.E;
        if (aVar != null) {
            aVar.onStopTrackingTouch(cOUISeekBar);
        }
    }
}
