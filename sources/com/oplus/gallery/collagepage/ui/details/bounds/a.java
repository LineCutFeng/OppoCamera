package com.oplus.gallery.collagepage.ui.details.bounds;

import com.coui.appcompat.seekbar.COUISeekBar;
import com.oplus.gallery.collagepage.ui.details.bounds.CollageDetailsMenuBoundsAdapter;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: CollageDetailsMenuBoundsAdapter.kt */
/* loaded from: classes8.dex */
public final class a implements COUISeekBar.OnSeekBarChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CollageDetailsMenuBoundsAdapter.a f13843a;
    public final /* synthetic */ Function1<Integer, Unit> b;

    public a(CollageDetailsMenuBoundsAdapter.a aVar, CollageDetailsMenuBoundsAdapter.d dVar) {
        this.f13843a = aVar;
        this.b = dVar;
    }

    @Override // com.coui.appcompat.seekbar.COUISeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(COUISeekBar cOUISeekBar, int i, boolean z) {
        this.f13843a.b.setText(String.valueOf(i));
        this.b.invoke(Integer.valueOf(i));
    }

    @Override // com.coui.appcompat.seekbar.COUISeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(COUISeekBar cOUISeekBar) {
    }

    @Override // com.coui.appcompat.seekbar.COUISeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(COUISeekBar cOUISeekBar) {
    }
}
