package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import java.util.HashMap;
import java.util.Map;

/* compiled from: ImageAssetManager.java */
/* loaded from: classes.dex */
public final class jra {
    public static final Object d = new Object();

    /* renamed from: a  reason: collision with root package name */
    public final Context f6011a;
    public final String b;
    public final Map<String, i1c> c;

    public jra(Drawable.Callback callback, String str, Map map) {
        this.b = str;
        if (!TextUtils.isEmpty(str) && str.charAt(str.length() - 1) != '/') {
            this.b = str.concat("/");
        }
        if (!(callback instanceof View)) {
            p0c.b("LottieDrawable must be inside of a view for images to work.");
            this.c = new HashMap();
            this.f6011a = null;
            return;
        }
        this.f6011a = ((View) callback).getContext();
        this.c = map;
    }
}
