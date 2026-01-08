package com.oplus.aiunit.vision;

import com.coui.appcompat.seekbar.COUISeekBar;
import com.oplus.aiunit.vision.fm6;
import com.oplus.aiunit.vision.q6d;
import com.oplus.gallery.photoeditor.widget.ThickSizeView;

/* compiled from: EditorMosaicUIController.java */
/* loaded from: classes10.dex */
public final class gm6 implements COUISeekBar.OnSeekBarChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ fm6 f4649a;

    public gm6(fm6 fm6) {
        this.f4649a = fm6;
    }

    @Override // com.coui.appcompat.seekbar.COUISeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(COUISeekBar cOUISeekBar, int i, boolean z) {
        fm6 fm6 = this.f4649a;
        fm6.e eVar = fm6.V;
        if (eVar != null && fm6.l0 >= 0 && fm6.m != null) {
            q6d.c cVar = (q6d.c) eVar;
            synchronized (q6d.this) {
                q6d.this.E = i;
                kg8.e("MosaicSheet", "update mBrushSize:" + q6d.this.E, null);
            }
            this.f4649a.e0.getClass();
            fm6 fm62 = this.f4649a;
            fm62.m.setSize(((((float) (i * 99)) / ((float) fm62.h0.f4204a.getMax())) + 21.0f) / 2.0f);
        }
    }

    @Override // com.coui.appcompat.seekbar.COUISeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(COUISeekBar cOUISeekBar) {
        fm6 fm6 = this.f4649a;
        ThickSizeView thickSizeView = fm6.m;
        if (thickSizeView != null) {
            thickSizeView.setSize(((((float) (fm6.h0.f4204a.getProgress() * 99)) / ((float) fm6.h0.f4204a.getMax())) + 21.0f) / 2.0f);
            fm6.m.getMainHandler().sendEmptyMessage(2);
        }
    }

    @Override // com.coui.appcompat.seekbar.COUISeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(COUISeekBar cOUISeekBar) {
        ThickSizeView thickSizeView = this.f4649a.m;
        if (thickSizeView != null) {
            thickSizeView.w();
        }
    }
}
