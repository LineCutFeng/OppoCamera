package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.ColorFilter;
import android.graphics.Gainmap;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.Size;
import androidx.annotation.VisibleForTesting;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ThumbnailDrawable.kt */
@SourceDebugExtension({"SMAP\nThumbnailDrawable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ThumbnailDrawable.kt\ncom/oplus/gallery/standard_lib/graphics/drawable/ThumbnailDrawable\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,294:1\n1#2:295\n*E\n"})
/* loaded from: classes10.dex */
public class f5m extends Drawable {

    /* renamed from: a  reason: collision with root package name */
    public final int f4002a;
    public Bitmap c;
    public volatile boolean d;
    public boolean e;
    public final Size g;
    public int j;
    public boolean l;
    public final /* synthetic */ uv5 b = new uv5();
    public final Object f = new Object();
    public final Paint h = new Paint();
    public final Lazy i = LazyKt.lazy(new b(this));
    public boolean k = true;

    /* compiled from: ThumbnailDrawable.kt */
    @VisibleForTesting(otherwise = 2)
    /* loaded from: classes10.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final float f4003a;
        public final float b;
        public final float c;
        public final float d;

        public a() {
            this(0);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Float.compare(this.f4003a, aVar.f4003a) == 0 && Float.compare(this.b, aVar.b) == 0 && Float.compare(this.c, aVar.c) == 0 && Float.compare(this.d, aVar.d) == 0) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Float.hashCode(this.d) + ym4.a(this.c, ym4.a(this.b, Float.hashCode(this.f4003a) * 31, 31), 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("TransformData(rotation=");
            sb.append(this.f4003a);
            sb.append(", scale=");
            sb.append(this.b);
            sb.append(", translateX=");
            sb.append(this.c);
            sb.append(", translateY=");
            return tue.b(sb, this.d, ')');
        }

        public a(float f, float f2, float f3, float f4) {
            this.f4003a = f;
            this.b = f2;
            this.c = f3;
            this.d = f4;
        }

        public /* synthetic */ a(int i) {
            this(0.0f, 1.0f, 0.0f, 0.0f);
        }
    }

    /* compiled from: ThumbnailDrawable.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<Rect> {
        final /* synthetic */ f5m this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(f5m f5m) {
            super(0);
            this.this$0 = f5m;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Rect invoke() {
            return new Rect(this.this$0.getBounds());
        }
    }

    /* compiled from: ThumbnailDrawable.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "recycle:skip because it isProtected";
        }
    }

    /* compiled from: ThumbnailDrawable.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ f5m this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(f5m f5m) {
            super(0);
            this.this$0 = f5m;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            Gainmap gainmap;
            StringBuilder sb = new StringBuilder("recycle ");
            sb.append(this.this$0.hashCode());
            sb.append(" 's bitmap. hashcode");
            Bitmap a2 = this.this$0.a();
            Bitmap bitmap = null;
            sb.append(a2 != null ? Integer.valueOf(a2.hashCode()) : null);
            sb.append(" bitmap: ");
            sb.append(this.this$0.a());
            sb.append("  gainmap.gainmapContents ");
            Bitmap a3 = this.this$0.a();
            if (!(a3 == null || (gainmap = a3.getGainmap()) == null)) {
                bitmap = gainmap.getGainmapContents();
            }
            sb.append(bitmap);
            return sb.toString();
        }
    }

    /* compiled from: ThumbnailDrawable.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ f5m this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(f5m f5m) {
            super(0);
            this.this$0 = f5m;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("recycle ");
            sb.append(this.this$0.hashCode());
            sb.append(" 's bitmap. hashcode");
            Bitmap bitmap = this.this$0.c;
            sb.append(bitmap != null ? Integer.valueOf(bitmap.hashCode()) : null);
            sb.append(" bitmap: ");
            return lg2.b(sb, this.this$0.c, ' ');
        }
    }

    public f5m(Bitmap bitmap, int i) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        this.f4002a = i;
        this.c = bitmap;
        this.g = new Size(bitmap.getWidth(), bitmap.getHeight());
    }

    public final Bitmap a() {
        return this.c;
    }

    public final void b() {
        Bitmap bitmap;
        Gainmap gainmap;
        synchronized (this.f) {
            if (this.e) {
                kg8.i("ThumbnailDrawable", c.INSTANCE, 2);
            } else {
                this.d = true;
                if (h01.c()) {
                    kg8.c("ThumbnailDrawable", 5, new d(this));
                    Bitmap bitmap2 = this.c;
                    if (bitmap2 == null || (gainmap = bitmap2.getGainmap()) == null) {
                        bitmap = null;
                    } else {
                        bitmap = gainmap.getGainmapContents();
                    }
                    w42.g(bitmap);
                    Bitmap bitmap3 = this.c;
                    if (bitmap3 != null) {
                        bitmap3.setGainmap(null);
                    }
                } else {
                    kg8.c("ThumbnailDrawable", 5, new e(this));
                }
                w42.g(this.c);
                this.c = null;
                if (bi8.M()) {
                    kg8.i("ThumbnailDrawable", new g5m(this, null), 2);
                }
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:31:0x005b, code lost:
        if (r0 == false) goto L_0x005d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x00cf, code lost:
        if (r14 != 270) goto L_0x00dc;
     */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x0074  */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x00ea  */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x0100  */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x0131  */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x0134  */
    @Override // android.graphics.drawable.Drawable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void draw(android.graphics.Canvas r18) {
        /*
        // Method dump skipped, instructions count: 355
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.f5m.draw(android.graphics.Canvas):void");
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        boolean z;
        if ((this.f4002a + 90) % 180 == 0) {
            z = true;
        } else {
            z = false;
        }
        Size size = this.g;
        if (z) {
            return size.getWidth();
        }
        return size.getHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        boolean z;
        if ((this.f4002a + 90) % 180 == 0) {
            z = true;
        } else {
            z = false;
        }
        Size size = this.g;
        if (z) {
            return size.getHeight();
        }
        return size.getWidth();
    }

    @Override // android.graphics.drawable.Drawable
    @Deprecated(message = "Deprecated in Java", replaceWith = @ReplaceWith(expression = "PixelFormat.TRANSLUCENT", imports = {"android.graphics.PixelFormat"}))
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        Paint paint = this.h;
        if (i != paint.getAlpha()) {
            paint.setAlpha(i);
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setBounds(int i, int i2, int i3, int i4) {
        super.setBounds(i, i2, i3, i4);
        ((Rect) this.i.getValue()).set(i, i2, i3, i4);
        this.k = true;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        Paint paint = this.h;
        if (!Intrinsics.areEqual(paint.getColorFilter(), colorFilter)) {
            paint.setColorFilter(colorFilter);
            super.invalidateSelf();
        }
    }
}
