package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.core.content.ContextCompat;
import com.oplus.gallery.photoeditor.R$drawable;

/* compiled from: BitmapIconPack.java */
/* loaded from: classes10.dex */
public final class j42 {

    /* renamed from: a  reason: collision with root package name */
    public Drawable f5742a;
    public Drawable b;
    public Drawable c;
    public final Context d;

    public j42(Context context) {
        this.d = context;
    }

    public final Drawable a() {
        Drawable drawable = this.f5742a;
        if (drawable != null) {
            return drawable;
        }
        Drawable drawable2 = ContextCompat.getDrawable(this.d, R$drawable.picture3d_edit_ic_sticker_delete);
        this.f5742a = drawable2;
        return drawable2;
    }

    public final Drawable b() {
        Drawable drawable = this.b;
        if (drawable != null) {
            return drawable;
        }
        Drawable drawable2 = ContextCompat.getDrawable(this.d, R$drawable.picture3d_edit_ic_sticker_rotate);
        this.b = drawable2;
        return drawable2;
    }

    public final Drawable c() {
        Drawable drawable = this.c;
        if (drawable != null) {
            return drawable;
        }
        Drawable drawable2 = ContextCompat.getDrawable(this.d, R$drawable.picture3d_edit_ic_sticker_scale);
        this.c = drawable2;
        return drawable2;
    }

    public final void d() {
        this.f5742a = null;
        this.b = null;
        this.c = null;
    }
}
