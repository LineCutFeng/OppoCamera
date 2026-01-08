package com.oplus.tbl.exoplayer2;

import com.oplus.tbl.exoplayer2.AudioFocusManager;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes11.dex */
public final /* synthetic */ class a implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AudioFocusManager.AudioFocusListener f16066a;
    public final /* synthetic */ int b;

    public /* synthetic */ a(AudioFocusManager.AudioFocusListener audioFocusListener, int i) {
        this.f16066a = audioFocusListener;
        this.b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AudioFocusManager.AudioFocusListener.a(this.f16066a, this.b);
    }
}
