package com.oplus.aiunit.vision;

import android.media.SoundPool;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class i79 implements SoundPool.OnLoadCompleteListener {
    @Override // android.media.SoundPool.OnLoadCompleteListener
    public final void onLoadComplete(SoundPool soundPool, int i, int i2) {
        j79.b = true;
        d3c.a(new StringBuilder("initDeleteSound.onLoadComplete. deleteSoundId="), j79.c, "GlobalDeleteSoundUtil", null);
    }
}
