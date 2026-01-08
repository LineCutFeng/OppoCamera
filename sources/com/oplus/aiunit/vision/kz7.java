package com.oplus.aiunit.vision;

import android.content.res.Resources;
import android.graphics.Bitmap;
import com.oplus.aiunit.vision.na1;
import com.oplus.gallery.photoeditor.R$dimen;
import java.util.ArrayList;

/* compiled from: FilterManager.java */
/* loaded from: classes10.dex */
public final class kz7 {
    public final rtl b;
    public final Resources c;
    public final int d;
    public na1.e f;

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f6556a = new ArrayList();
    public int e = 0;

    /* compiled from: FilterManager.java */
    /* loaded from: classes10.dex */
    public static class a implements na1.b<Bitmap> {

        /* renamed from: a  reason: collision with root package name */
        public final vn6 f6557a;
        public final int b;

        public a(vn6 vn6, int i) {
            this.f6557a = vn6;
            this.b = i;
        }

        @Override // com.oplus.aiunit.vision.na1.b
        public final boolean a() {
            if (this.f6557a != null) {
                return true;
            }
            return false;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.oplus.aiunit.vision.na1.b
        public final Bitmap b(na1.d dVar) {
            int i = this.b;
            vn6 vn6 = this.f6557a;
            if (vn6 == null) {
                return w52.t(null, i, false);
            }
            Bitmap g = vn6.g();
            if (g != null) {
                return w52.t(g, i, false);
            }
            kg8.I("FilterManager", "MicroBitmap, onRun load bitmap failed!");
            return g;
        }

        @Override // com.oplus.aiunit.vision.na1.b
        public final boolean onRelease() {
            return false;
        }
    }

    public kz7(rtl rtl, Resources resources) {
        this.b = rtl;
        this.c = resources;
        int dimensionPixelSize = resources.getDimensionPixelSize(R$dimen.picture3d_filter_image_item_width);
        if (dimensionPixelSize <= 0 || dimensionPixelSize > 256) {
            this.d = 256;
        } else {
            this.d = dimensionPixelSize;
        }
    }
}
