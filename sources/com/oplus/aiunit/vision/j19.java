package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import com.bumptech.glide.load.resource.gif.a;

/* compiled from: GifDrawableResource.java */
/* loaded from: classes5.dex */
public final class j19 extends gw5<GifDrawable> {
    public j19(GifDrawable gifDrawable) {
        super(gifDrawable);
    }

    @Override // com.oplus.aiunit.vision.zwi
    @NonNull
    public final Class<GifDrawable> a() {
        return GifDrawable.class;
    }

    @Override // com.oplus.aiunit.vision.zwi
    public final int getSize() {
        a aVar = ((GifDrawable) this.f4813a).f1270a.f1271a;
        return aVar.f1272a.c() + aVar.o;
    }

    @Override // com.oplus.aiunit.vision.gw5, com.oplus.aiunit.vision.o1b
    public final void initialize() {
        ((GifDrawable) this.f4813a).f1270a.f1271a.l.prepareToDraw();
    }

    @Override // com.oplus.aiunit.vision.zwi
    public final void recycle() {
        GifDrawable gifDrawable = (GifDrawable) this.f4813a;
        gifDrawable.stop();
        gifDrawable.d = true;
        a aVar = gifDrawable.f1270a.f1271a;
        aVar.c.clear();
        Bitmap bitmap = aVar.l;
        if (bitmap != null) {
            aVar.e.a(bitmap);
            aVar.l = null;
        }
        aVar.f = false;
        a.C0061a aVar2 = aVar.i;
        fvi fvi = aVar.d;
        if (aVar2 != null) {
            fvi.d(aVar2);
            aVar.i = null;
        }
        a.C0061a aVar3 = aVar.k;
        if (aVar3 != null) {
            fvi.d(aVar3);
            aVar.k = null;
        }
        a.C0061a aVar4 = aVar.n;
        if (aVar4 != null) {
            fvi.d(aVar4);
            aVar.n = null;
        }
        aVar.f1272a.clear();
        aVar.j = true;
    }
}
