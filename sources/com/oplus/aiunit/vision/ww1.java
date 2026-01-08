package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.widget.ImageView;

/* compiled from: BaseThumbnailLoader.java */
/* loaded from: classes11.dex */
public final class ww1 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ wb5 f11878a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Bitmap c;

    public ww1(wb5 wb5, Object obj, Bitmap bitmap) {
        this.f11878a = wb5;
        this.b = obj;
        this.c = bitmap;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ImageView imageView = this.f11878a.f11630a.get();
        if (imageView != null) {
            Object tag = imageView.getTag();
            if (tag == null || tag.equals(this.b)) {
                imageView.setImageBitmap(this.c);
            }
        }
    }
}
