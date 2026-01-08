package com.oplus.aiunit.vision;

import android.content.res.AssetManager;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.HashMap;

/* compiled from: FontAssetManager.java */
/* loaded from: classes7.dex */
public final class l48 {
    public final AssetManager d;

    /* renamed from: a  reason: collision with root package name */
    public final ted<String> f6610a = new ted<>();
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    public String e = ".ttf";

    public l48(Drawable.Callback callback) {
        if (!(callback instanceof View)) {
            l0c.b("EffectiveAnimationDrawable must be inside of a view for images to work.");
            this.d = null;
            return;
        }
        this.d = ((View) callback).getContext().getAssets();
    }
}
