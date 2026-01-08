package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import androidx.core.graphics.Insets;
import com.oplus.gallery.photopager.renderer.content.tile.TileDrawable;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: TiledDrawable.kt */
@SourceDebugExtension({"SMAP\nTiledDrawable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TiledDrawable.kt\ncom/oplus/gallery/business/drawable/TiledDrawable\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,205:1\n1#2:206\n1855#3,2:207\n*S KotlinDebug\n*F\n+ 1 TiledDrawable.kt\ncom/oplus/gallery/business/drawable/TiledDrawable\n*L\n180#1:207,2\n*E\n"})
/* loaded from: classes8.dex */
public class e9m extends TileDrawable {
    public final /* synthetic */ uv5 C;
    public final ArrayList<a> D;

    /* compiled from: TiledDrawable.kt */
    /* loaded from: classes8.dex */
    public interface a {
        void a();
    }

    public /* synthetic */ e9m(c7m c7m, Insets insets, int i, TileDrawable.ProgressiveDisplayType progressiveDisplayType, boolean z) {
        this(c7m, 1024, insets, 1, i, progressiveDisplayType, false, z);
    }

    @Override // com.oplus.gallery.photopager.renderer.content.tile.TileDrawable, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Bitmap bitmap = this.k;
        if (bitmap != null) {
            Intrinsics.checkNotNullParameter(this, "drawable");
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            this.C.a(this, bitmap);
        }
        synchronized (this.D) {
            for (a aVar : CollectionsKt.toList(this.D)) {
                aVar.a();
            }
            Unit unit = Unit.INSTANCE;
        }
        super.draw(canvas);
    }

    @Override // com.oplus.gallery.photopager.renderer.content.tile.TileDrawable
    public final void j(Bitmap bitmap, Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(bitmap, "tileBitmap");
        Intrinsics.checkNotNullParameter(this, "drawable");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        this.C.a(this, bitmap);
        super.j(bitmap, canvas);
    }

    @Override // java.lang.Object
    public String toString() {
        return "TiledDrawable@" + hashCode() + "(tileAdapter=" + this.w + ')';
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public e9m(c7m c7m, int i, Insets insets, int i2, int i3, TileDrawable.ProgressiveDisplayType progressiveDisplayType, boolean z, boolean z2) {
        super(c7m, i, insets, i2, i3, progressiveDisplayType, z, z2);
        Intrinsics.checkNotNullParameter(c7m, "tileAdapter");
        Intrinsics.checkNotNullParameter(insets, "tilePadding");
        Intrinsics.checkNotNullParameter(progressiveDisplayType, "progressiveDisplayType");
        this.C = new uv5();
        this.D = new ArrayList<>();
        t0h t0h = c7m instanceof t0h ? (t0h) c7m : null;
        if (t0h != null ? t0h.k : false) {
            this.e = new PorterDuffXfermode(PorterDuff.Mode.SRC);
            this.f = new PorterDuffXfermode(PorterDuff.Mode.SRC);
            this.g = true;
        }
    }
}
