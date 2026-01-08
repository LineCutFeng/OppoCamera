package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.oplus.aiunit.vision.e9m;
import com.oplus.gallery.photopager.renderer.SkImageView;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TiledImageRenderer.kt */
/* loaded from: classes8.dex */
public final class f9m extends dw5<SkImageView, Drawable> {
    public final Context j;
    public final a k = new a(this);
    public Drawable l;

    /* compiled from: TiledImageRenderer.kt */
    /* loaded from: classes8.dex */
    public static final class a implements e9m.a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ f9m f4048a;

        public a(f9m f9m) {
            this.f4048a = f9m;
        }

        @Override // com.oplus.aiunit.vision.e9m.a
        public final void a() {
            f9m f9m = this.f4048a;
            e9m e9m = null;
            f9m.v().setForeground(null);
            kg8.e("TiledImageRenderer", "TileDrawable drawn, remove the presentation background", null);
            Drawable P = f9m.k();
            if (P instanceof e9m) {
                e9m = (e9m) P;
            }
            if (e9m != null) {
                Intrinsics.checkNotNullParameter(this, "listener");
                synchronized (e9m.D) {
                    e9m.D.remove(this);
                }
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public f9m(Context context) {
        super(new ftk(context));
        Intrinsics.checkNotNullParameter(context, "context");
        this.j = context;
    }

    /* renamed from: P */
    public final Drawable k() {
        return (Drawable) super.k();
    }

    @Override // com.oplus.aiunit.vision.dw5, com.oplus.aiunit.vision.p7a
    public final void t(Object obj) {
        e9m e9m;
        Unit unit;
        Drawable drawable = (Drawable) obj;
        if (!Intrinsics.areEqual(this.l, drawable)) {
            Drawable drawable2 = this.l;
            if (drawable2 instanceof e9m) {
                e9m = (e9m) drawable2;
            } else {
                e9m = null;
            }
            if (e9m != null) {
                a aVar = this.k;
                Intrinsics.checkNotNullParameter(aVar, "listener");
                synchronized (e9m.D) {
                    e9m.D.remove(aVar);
                }
            }
            if (!(drawable instanceof e9m)) {
                super.t(drawable);
                return;
            }
            this.l = drawable;
            e9m e9m2 = (e9m) drawable;
            c7m c7m = e9m2.w;
            c7m.g();
            c7m.f();
            Bitmap l = c7m.l();
            if (l != null) {
                v().setForeground(new BitmapDrawable(this.j.getResources(), l));
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                kg8.K("TiledImageRenderer", "no thumbnail in tileAdapter", null);
            }
            a aVar2 = this.k;
            Intrinsics.checkNotNullParameter(aVar2, "listener");
            synchronized (e9m2.D) {
                if (!e9m2.D.contains(aVar2)) {
                    e9m2.D.add(aVar2);
                }
            }
            super.t(drawable);
        }
    }
}
