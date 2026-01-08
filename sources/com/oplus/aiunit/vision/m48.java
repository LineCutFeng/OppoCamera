package com.oplus.aiunit.vision;

import android.content.res.AssetManager;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.HashMap;

/* compiled from: FontAssetManager.java */
/* loaded from: classes.dex */
public final class m48 {
    public final AssetManager d;

    /* renamed from: a  reason: collision with root package name */
    public final ued<String> f7032a = new ued<>();
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    public final String e = ".ttf";

    public m48(Drawable.Callback callback) {
        if (!(callback instanceof View)) {
            p0c.b("LottieDrawable must be inside of a view for images to work.");
            this.d = null;
            return;
        }
        this.d = ((View) callback).getContext().getAssets();
    }
}
