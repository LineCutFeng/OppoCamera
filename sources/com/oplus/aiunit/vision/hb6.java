package com.oplus.aiunit.vision;

import androidx.lifecycle.MutableLiveData;
import com.coui.appcompat.seekbar.COUISeekBar;
import com.oplus.gallery.foundation.ui.widget.GallerySeekbar;
import com.oplus.gallery.videoeditorpage.video.business.adjust.AdjustBeanId;
import com.oplus.gallery.videoeditorpage.video.business.adjust.AdjustVM;
import com.oplus.gallery.videoeditorpage.video.business.adjust.EditorAdjustSubUIController;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: EditorAdjustSubUIController.kt */
/* loaded from: classes11.dex */
public final class hb6 implements COUISeekBar.OnSeekBarChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ EditorAdjustSubUIController f4998a;

    public hb6(EditorAdjustSubUIController editorAdjustSubUIController) {
        this.f4998a = editorAdjustSubUIController;
    }

    @Override // com.coui.appcompat.seekbar.COUISeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(COUISeekBar cOUISeekBar, int i, boolean z) {
        boolean z2;
        jv jvVar;
        Object obj;
        sl6 sl6;
        jv jvVar2;
        GallerySeekbar gallerySeekbar;
        String str;
        List<sl6> list;
        boolean z3;
        if (z) {
            EditorAdjustSubUIController editorAdjustSubUIController = this.f4998a;
            AdjustVM n0 = editorAdjustSubUIController.n0();
            fv fvVar = n0.g;
            float f = (float) i;
            Float valueOf = Float.valueOf(f);
            Iterator it = fvVar.f4288a.entrySet().iterator();
            while (true) {
                z2 = false;
                jvVar = null;
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (((Number) ((Map.Entry) obj).getKey()).intValue() == fvVar.s) {
                    z3 = true;
                    continue;
                } else {
                    z3 = false;
                    continue;
                }
                if (z3) {
                    break;
                }
            }
            Map.Entry entry = (Map.Entry) obj;
            if (!(entry == null || valueOf == null)) {
                ((av) entry.getValue()).d = valueOf.floatValue();
            }
            int i2 = n0.g.s;
            MutableLiveData<jv> mutableLiveData = n0.f;
            jv value = mutableLiveData.getValue();
            if (value == null || (list = value.g) == null) {
                sl6 = null;
            } else {
                sl6 = list.get(i2);
            }
            if (sl6 != null) {
                if (i2 == 0) {
                    str = "";
                } else {
                    str = String.valueOf((int) ((Number) fv.e(n0.g, Integer.valueOf(i2), 2).getFirst()).floatValue());
                }
                sl6.setCenterText(str);
                if (i2 != 0 && sl6.isDisableStyle()) {
                    sl6.setDisableStyle(false);
                    n0.g.j(i2, Boolean.TRUE);
                    fv fvVar2 = n0.g;
                    fvVar2.t = fvVar2.s;
                }
                sl6.setLoadProgress(n0.z(Float.valueOf(f), Float.valueOf(100.0f)));
                sl6.setOldLoadProgress(n0.z(Float.valueOf(f), Float.valueOf(100.0f)));
            }
            jv value2 = mutableLiveData.getValue();
            if (value2 != null) {
                value2.a(AdjustBeanId.UPDATE_ITEM_VIEW);
                value2.c = n0.g.s;
                jvVar2 = value2;
            } else {
                jvVar2 = null;
            }
            mutableLiveData.setValue(jvVar2);
            if (value2 != null) {
                value2.a(AdjustBeanId.RESTORE_AUTO_ADJUST_BUTTON);
                jvVar = value2;
            }
            mutableLiveData.setValue(jvVar);
            boolean E = n0.E();
            n0.B(E);
            n0.A(n0.g.s, E);
            GallerySeekbar gallerySeekbar2 = editorAdjustSubUIController.G;
            if (gallerySeekbar2 != null && !gallerySeekbar2.isSelected()) {
                z2 = true;
            }
            if (z2 && (gallerySeekbar = editorAdjustSubUIController.G) != null) {
                gallerySeekbar.setSelected(true);
            }
        }
    }

    @Override // com.coui.appcompat.seekbar.COUISeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(COUISeekBar cOUISeekBar) {
        this.f4998a.o0();
    }

    @Override // com.coui.appcompat.seekbar.COUISeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(COUISeekBar cOUISeekBar) {
    }
}
