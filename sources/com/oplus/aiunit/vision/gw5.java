package com.oplus.aiunit.vision;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.resource.gif.GifDrawable;

/* compiled from: DrawableResource.java */
/* loaded from: classes5.dex */
public abstract class gw5<T extends Drawable> implements zwi<T>, o1b {

    /* renamed from: a  reason: collision with root package name */
    public final T f4813a;

    public gw5(T t) {
        im5.b(t);
        this.f4813a = t;
    }

    @Override // com.oplus.aiunit.vision.zwi
    @NonNull
    public final Object get() {
        T t = this.f4813a;
        Drawable.ConstantState constantState = t.getConstantState();
        if (constantState == null) {
            return t;
        }
        return constantState.newDrawable();
    }

    @Override // com.oplus.aiunit.vision.o1b
    public void initialize() {
        T t = this.f4813a;
        if (t instanceof BitmapDrawable) {
            ((BitmapDrawable) t).getBitmap().prepareToDraw();
        } else if (t instanceof GifDrawable) {
            ((GifDrawable) t).f1270a.f1271a.l.prepareToDraw();
        }
    }
}
