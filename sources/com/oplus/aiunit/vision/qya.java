package com.oplus.aiunit.vision;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* compiled from: ImageViewTarget.java */
/* loaded from: classes5.dex */
public abstract class qya<Z> extends vmn<ImageView, Z> {
    @Nullable
    public Animatable d;

    public qya(ImageView imageView) {
        super(imageView);
    }

    @Override // com.oplus.aiunit.vision.vmn, com.oplus.aiunit.vision.osl
    public final void c(@Nullable Drawable drawable) {
        super.c(drawable);
        Animatable animatable = this.d;
        if (animatable != null) {
            animatable.stop();
        }
        d(null);
        this.d = null;
        ((ImageView) this.f11332a).setImageDrawable(drawable);
    }

    public abstract void d(@Nullable Z z);

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.oplus.aiunit.vision.osl
    public final void g(@NonNull Object obj) {
        d(obj);
        if (obj instanceof Animatable) {
            Animatable animatable = (Animatable) obj;
            this.d = animatable;
            animatable.start();
            return;
        }
        this.d = null;
    }

    @Override // com.oplus.aiunit.vision.osl
    public final void h(@Nullable Drawable drawable) {
        d(null);
        this.d = null;
        ((ImageView) this.f11332a).setImageDrawable(drawable);
    }

    @Override // com.oplus.aiunit.vision.osl
    public final void i(@Nullable Drawable drawable) {
        d(null);
        this.d = null;
        ((ImageView) this.f11332a).setImageDrawable(drawable);
    }

    @Override // com.oplus.aiunit.vision.rmb
    public final void onStart() {
        Animatable animatable = this.d;
        if (animatable != null) {
            animatable.start();
        }
    }

    @Override // com.oplus.aiunit.vision.rmb
    public final void onStop() {
        Animatable animatable = this.d;
        if (animatable != null) {
            animatable.stop();
        }
    }
}
