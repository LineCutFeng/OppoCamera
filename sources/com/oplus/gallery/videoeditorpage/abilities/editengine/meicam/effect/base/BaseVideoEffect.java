package com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.base;

/* loaded from: classes11.dex */
public abstract class BaseVideoEffect {
    protected String mName;

    public BaseVideoEffect(String str) {
        this.mName = str;
    }

    public String getName() {
        return this.mName;
    }

    public String setName(String str) {
        this.mName = str;
        return str;
    }

    public void seekTo(long j) {
    }
}
