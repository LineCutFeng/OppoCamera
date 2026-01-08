package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.fm6;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.widget.DownloadState;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class em6 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ fm6.a f3753a;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;

    public /* synthetic */ em6(fm6.a aVar, long j, long j2) {
        this.f3753a = aVar;
        this.b = j;
        this.c = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        float f = ((float) this.b) / ((float) this.c);
        fm6 fm6 = fm6.this;
        fm6.F.setCompoundDrawables(null, null, null, null);
        fm6.F.setState(DownloadState.STATE_DOWNLOADING);
        fm6.F.setProgress(f);
        fm6.F.setText(fm6.c.getString(R$string.picture3d_percentage, Integer.valueOf((int) (f * 100.0f))));
    }
}
