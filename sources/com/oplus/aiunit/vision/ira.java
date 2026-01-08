package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.Nullable;
import java.util.Map;

/* compiled from: ImageAssetManager.java */
/* loaded from: classes7.dex */
public final class ira {
    public static final Object d = new Object();

    /* renamed from: a  reason: collision with root package name */
    public final Context f5612a;
    public final String b;
    public final Map<String, vz6> c;

    public ira(Drawable.Callback callback, String str, Map map) {
        if (TextUtils.isEmpty(str) || str.charAt(str.length() - 1) == '/') {
            this.b = str;
        } else {
            this.b = str.concat("/");
        }
        this.c = map;
        if (!(callback instanceof View)) {
            l0c.b("EffectiveAnimationDrawable must be inside of a view for images to work.");
            this.f5612a = null;
            return;
        }
        this.f5612a = ((View) callback).getContext().getApplicationContext();
    }

    public final void a(@Nullable Bitmap bitmap, String str) {
        synchronized (d) {
            l0c.b("putBitmap key = " + str);
            this.c.get(str).d = bitmap;
        }
    }
}
