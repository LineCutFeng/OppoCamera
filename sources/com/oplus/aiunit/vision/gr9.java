package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.Rect;
import com.oplus.gallery.pictureeditorpage.app.preview.section.CropPosition;

/* compiled from: HdrImageEntry.kt */
/* loaded from: classes10.dex */
public final class gr9 implements h16 {

    /* renamed from: a  reason: collision with root package name */
    public up9 f4714a;
    public up9 b;
    public boolean c;
    public boolean d;
    public boolean e;
    public int f;
    public final Rect g;
    public CropPosition h;

    public gr9() {
        this(null);
    }

    public final up9 a() {
        if (this.c) {
            return this.b;
        }
        return this.f4714a;
    }

    @Override // com.oplus.aiunit.vision.h16
    public final void clear() {
        Bitmap bitmap;
        Bitmap bitmap2;
        up9 up9 = this.f4714a;
        if (!(up9 == null || (bitmap2 = up9.f10921a) == null)) {
            bitmap2.recycle();
        }
        up9 up92 = this.b;
        if (up92 != null && (bitmap = up92.f10921a) != null) {
            bitmap.recycle();
        }
    }

    public gr9(up9 up9) {
        this.f4714a = up9;
        this.d = true;
        this.g = new Rect();
        this.h = CropPosition.BOTTOM;
    }
}
