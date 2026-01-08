package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorSpace;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.LruCache;
import android.util.Size;
import com.oplus.aiunit.vision.asn;
import com.oplus.gallery.foundation.fileaccess.extension.FileExtendedContainer;
import com.oplus.gallery.foundation.fileaccess.extension.OpenFileMode;
import com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkMasterStyle;
import com.oplus.gallery.framework.abilities.watermarkmaster.WatermarkStyleOperatorImpl;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.List;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* compiled from: WatermarkMasterAbilityImpl.kt */
@SourceDebugExtension({"SMAP\nWatermarkMasterAbilityImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatermarkMasterAbilityImpl.kt\ncom/oplus/gallery/framework/abilities/watermarkmaster/WatermarkMasterAbilityImpl\n+ 2 Rect.kt\nandroidx/core/graphics/RectKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,270:1\n364#2:271\n1#3:272\n*S KotlinDebug\n*F\n+ 1 WatermarkMasterAbilityImpl.kt\ncom/oplus/gallery/framework/abilities/watermarkmaster/WatermarkMasterAbilityImpl\n*L\n253#1:271\n253#1:272\n*E\n"})
/* loaded from: classes9.dex */
public final class ysn extends fl implements fqa {
    public final Context b;
    public final ysn c = this;

    /* compiled from: WatermarkMasterAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ int $originHeight;
        final /* synthetic */ int $originWidth;
        final /* synthetic */ Bitmap $srcBitmap;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Bitmap bitmap, int i, int i2) {
            super(0);
            this.$srcBitmap = bitmap;
            this.$originWidth = i;
            this.$originHeight = i2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[removeAllWatermark] input invalid. srcBitmap[");
            zgl.a(this.$srcBitmap, sb, 'x');
            rpb.a(this.$srcBitmap, sb, "], origin[");
            sb.append(this.$originWidth);
            sb.append('x');
            return kj1.a(sb, this.$originHeight, ']');
        }
    }

    /* compiled from: WatermarkMasterAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ jsn $info;
        final /* synthetic */ long $start;
        final /* synthetic */ Uri $uri;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Uri uri, jsn jsn, long j) {
            super(0);
            this.$uri = uri;
            this.$info = jsn;
            this.$start = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[removeAllWatermark] Removed. uri=");
            sb.append(this.$uri);
            sb.append(", watermarkInfo=");
            sb.append(this.$info);
            sb.append(", consume=");
            long j = this.$start;
            kg8 kg8 = kg8.f6299a;
            return wr3.a(j, sb);
        }
    }

    /* compiled from: WatermarkMasterAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[removeAllWatermark] No watermark. skip.";
        }
    }

    /* compiled from: WatermarkMasterAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ Rect $originalDisplayRect;
        final /* synthetic */ int $rotation;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(Rect rect, int i) {
            super(0);
            this.$originalDisplayRect = rect;
            this.$rotation = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "removeWatermarkWithCaptureBitmap: displayRect = " + this.$originalDisplayRect + " , rotation = " + this.$rotation;
        }
    }

    /* compiled from: WatermarkMasterAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<String> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "removeWatermarkWithCaptureBitmap: displayRect size  exceed src bitmap size";
        }
    }

    public ysn(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = context;
    }

    @Override // com.oplus.aiunit.vision.fqa
    public final void D8(String str) {
        Intrinsics.checkNotNullParameter(str, "styleId");
        ArrayList arrayList = dwn.f3451a;
        Intrinsics.checkNotNullParameter(str, "styleId");
        Intrinsics.checkNotNullParameter(str, "styleId");
        ArrayList arrayList2 = dwn.f3451a;
        if (!arrayList2.contains(str)) {
            arrayList2.add(str);
        }
    }

    @Override // com.oplus.aiunit.vision.fqa
    public final WatermarkStyleOperatorImpl E(WatermarkMasterStyle watermarkMasterStyle) {
        Intrinsics.checkNotNullParameter(watermarkMasterStyle, TtmlNode.TAG_STYLE);
        Intrinsics.checkNotNullParameter(watermarkMasterStyle, TtmlNode.TAG_STYLE);
        WatermarkStyleOperatorImpl watermarkStyleOperatorImpl = new WatermarkStyleOperatorImpl();
        watermarkStyleOperatorImpl.c = watermarkMasterStyle;
        watermarkStyleOperatorImpl.b = true;
        return watermarkStyleOperatorImpl;
    }

    @Override // com.oplus.aiunit.vision.fqa
    public final void R3(float f, String str) {
        boolean z;
        Intrinsics.checkNotNullParameter(str, "filePath");
        if (f == 1.0f) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            OpenFileMode openFileMode = OpenFileMode.MODE_READ_AND_WRITE;
            Intrinsics.checkNotNullParameter(str, "filePath");
            Intrinsics.checkNotNullParameter(openFileMode, "openFileMode");
            orn orn = new orn();
            orn.k(this.b, str, openFileMode);
            try {
                t90 G3 = orn.G3();
                if (G3 != null) {
                    if (!G3.d()) {
                        G3 = null;
                    }
                    if (G3 != null) {
                        RectF rectF = G3.g;
                        if (rectF == null) {
                            CloseableKt.closeFinally(orn, null);
                            return;
                        }
                        Matrix matrix = new Matrix();
                        matrix.setScale(f, f);
                        matrix.mapRect(rectF);
                        Float valueOf = Float.valueOf(rectF.left);
                        Intrinsics.checkNotNullParameter(valueOf, "<this>");
                        rectF.left = (float) tgc.e(valueOf, 2);
                        Float valueOf2 = Float.valueOf(rectF.top);
                        Intrinsics.checkNotNullParameter(valueOf2, "<this>");
                        rectF.top = (float) tgc.e(valueOf2, 2);
                        Float valueOf3 = Float.valueOf(rectF.right);
                        Intrinsics.checkNotNullParameter(valueOf3, "<this>");
                        rectF.right = (float) tgc.l(valueOf3, 2);
                        Float valueOf4 = Float.valueOf(rectF.bottom);
                        Intrinsics.checkNotNullParameter(valueOf4, "<this>");
                        rectF.bottom = (float) tgc.l(valueOf4, 2);
                        t90 a2 = t90.a(G3, null, rectF, 63);
                        kg8.b("WatermarkMasterAbility", 3, "scaleVideoDisplayRect new videoDisplayRect:" + a2.g);
                        orn.m(a2);
                        CloseableKt.closeFinally(orn, null);
                        return;
                    }
                }
                CloseableKt.closeFinally(orn, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(orn, th);
                    throw th2;
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.fqa
    public final Bitmap R5(int i, RectF rectF, Bitmap bitmap, Size size, boolean z) {
        int i2;
        Intrinsics.checkNotNullParameter(bitmap, "srcBitmap");
        if (rectF == null) {
            return bitmap;
        }
        if (size == null) {
            return bitmap;
        }
        if (a42.k(bitmap)) {
            return bitmap;
        }
        RectF b2 = wpn.b(rectF, i, size, new Size(bitmap.getWidth(), bitmap.getHeight()), !z, 32);
        float f = b2.left;
        float f2 = b2.top;
        float width = b2.width();
        float height = b2.height();
        int i3 = (int) width;
        if (i3 <= 0 || (i2 = (int) height) <= 0) {
            StringBuilder a2 = be8.a("[trimBitmap] Invalid width or height , width: ", i3, ", height: ");
            a2.append((int) height);
            kg8.l("WatermarkMasterAbility", 3, a2.toString(), null);
            return bitmap;
        }
        int max = Math.max((int) f, 0);
        int max2 = Math.max((int) f2, 0);
        Bitmap createBitmap = Bitmap.createBitmap(bitmap, max, max2, Math.min(i3, bitmap.getWidth() - max), Math.min(i2, bitmap.getHeight() - max2), (Matrix) null, false);
        Intrinsics.checkNotNull(createBitmap);
        return createBitmap;
    }

    @Override // com.oplus.aiunit.vision.fqa
    public final boolean T0(String str) {
        Intrinsics.checkNotNullParameter(str, "styleId");
        ArrayList arrayList = dwn.f3451a;
        Intrinsics.checkNotNullParameter(str, "styleId");
        return dwn.f3451a.contains(str);
    }

    @Override // com.oplus.aiunit.vision.fqa
    public final pqn b(Bitmap bitmap, jsn jsn) {
        Intrinsics.checkNotNullParameter(bitmap, "srcBitmap");
        Intrinsics.checkNotNullParameter(jsn, "watermarkInfo");
        return new q80(this.b).b(bitmap, jsn);
    }

    @Override // com.oplus.aiunit.vision.fqa
    public final Bitmap c6(int i, Rect rect, Bitmap bitmap, Bitmap bitmap2) {
        Intrinsics.checkNotNullParameter(rect, "originalDisplayRect");
        Intrinsics.checkNotNullParameter(bitmap, "previewBitmap");
        Intrinsics.checkNotNullParameter(bitmap2, "originalCaptureBitmap");
        kg8.c("WatermarkMasterAbility", 3, new d(rect, i));
        Size size = new Size(bitmap.getWidth(), bitmap.getHeight());
        Intrinsics.checkNotNullParameter(size, "rotatedSize");
        double radians = Math.toRadians((double) i);
        double abs = Math.abs(Math.cos(radians));
        double abs2 = Math.abs(Math.sin(radians));
        double d2 = (abs * abs) - (abs2 * abs2);
        RectF c2 = wpn.c(new Size((int) Math.ceil(((((double) size.getWidth()) * abs) - (((double) size.getHeight()) * abs2)) / d2), (int) Math.ceil(((((double) size.getHeight()) * abs) - (((double) size.getWidth()) * abs2)) / d2)), new RectF(rect), i);
        if (c2.width() > ((float) bitmap.getWidth()) || c2.height() > ((float) bitmap.getHeight())) {
            kg8.H("WatermarkMasterAbility", 3, e.INSTANCE);
            return bitmap;
        }
        boolean z = true;
        Bitmap copy = bitmap.copy(a42.f(bitmap), true);
        ColorSpace colorSpace = bitmap.getColorSpace();
        if (colorSpace != null) {
            w52.I(copy, colorSpace, "CaptureColorSpace");
        }
        Canvas canvas = new Canvas(copy);
        canvas.save();
        float f = (float) i;
        float f2 = (float) 2;
        canvas.rotate(f, ((float) copy.getWidth()) / f2, ((float) copy.getHeight()) / f2);
        if (f % 180.0f != 0.0f) {
            z = false;
        }
        if (!z) {
            canvas.translate(((float) (copy.getWidth() - copy.getHeight())) / f2, (-((float) (copy.getWidth() - copy.getHeight()))) / f2);
        }
        canvas.drawBitmap(bitmap2, (Rect) null, rect, (Paint) null);
        canvas.restore();
        Intrinsics.checkNotNull(copy);
        return copy;
    }

    @Override // com.oplus.aiunit.vision.fqa
    public final void clearCache() {
        if (bi8.e()) {
            kg8.b("WatermarkMasterAbility", 3, "MasterStyleDebug:[clearCache]");
        }
        com.oplus.gallery.framework.abilities.watermarkmaster.a.f14245a.evictAll();
        dwn.f3451a.clear();
        asn.f2064a.getClass();
        LruCache<asn.a, Bitmap> lruCache = asn.b;
        for (Bitmap bitmap : lruCache.snapshot().values()) {
            if (bitmap != null) {
                Intrinsics.checkNotNull(bitmap);
                if (!(!bitmap.isRecycled())) {
                    bitmap = null;
                }
                if (bitmap != null) {
                    bitmap.recycle();
                }
            }
        }
        lruCache.evictAll();
    }

    @Override // com.oplus.aiunit.vision.fqa
    public final com.oplus.gallery.framework.abilities.watermarkmaster.d m4() {
        return new com.oplus.gallery.framework.abilities.watermarkmaster.d(this.b);
    }

    @Override // com.oplus.aiunit.vision.m3a
    public final AutoCloseable n0() {
        return this.c;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r12v1, resolved type: com.oplus.aiunit.vision.orn */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.Throwable, android.util.Size] */
    @Override // com.oplus.aiunit.vision.fqa
    public final Bitmap r(Bitmap bitmap, Uri uri, int i, int i2, int i3) {
        orn orn;
        Throwable th;
        String str;
        Bitmap bitmap2;
        Closeable closeable;
        List<q90> list;
        q90 q90;
        RectF rectF;
        Intrinsics.checkNotNullParameter(bitmap, "srcBitmap");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Throwable th2 = 0;
        if (i <= 0 || i2 <= 0 || bitmap.getWidth() <= 0 || bitmap.getHeight() <= 0) {
            kg8.s("WatermarkMasterAbility", 3, null, new a(bitmap, i, i2), 4);
            return bitmap;
        }
        long currentTimeMillis = System.currentTimeMillis();
        eqa eqa = x(uri, OpenFileMode.MODE_READ);
        try {
            orn = (orn) eqa;
            jsn f8 = orn.f8(th2);
            t90 t90 = f8.j;
            try {
                if (t90 == null) {
                    kg8.c("WatermarkMasterAbility", 3, c.INSTANCE);
                    return bitmap;
                }
                if (t90.d()) {
                    bitmap2 = R5(i3, t90.f, bitmap, f8.d, true);
                    str = "WatermarkMasterAbility";
                    orn = eqa;
                    closeable = orn;
                } else if (t90.e()) {
                    float coerceAtLeast = ((float) RangesKt.coerceAtLeast(i, i2)) / ((float) RangesKt.coerceAtLeast(bitmap.getWidth(), bitmap.getHeight()));
                    Bitmap r4 = orn.r4(bitmap.getColorSpace(), coerceAtLeast, f8);
                    if (r4 == null) {
                        return bitmap;
                    }
                    Rect rect = new Rect();
                    t90 t902 = f8.j;
                    if (t902 == null || (list = t902.e) == null || (q90 = list.get(0)) == null || (rectF = q90.c) == null) {
                        str = "WatermarkMasterAbility";
                        orn = eqa;
                        closeable = orn;
                    } else {
                        str = "WatermarkMasterAbility";
                        orn = eqa;
                        closeable = orn;
                        try {
                            rect.set((int) ((float) Math.floor((double) (rectF.left / coerceAtLeast))), (int) ((float) Math.floor((double) (rectF.top / coerceAtLeast))), (int) ((float) Math.ceil((double) (rectF.right / coerceAtLeast))), (int) ((float) Math.ceil((double) (rectF.bottom / coerceAtLeast))));
                        } catch (Throwable th3) {
                            th = th3;
                            th2 = th;
                            try {
                                throw th2;
                            } finally {
                                CloseableKt.closeFinally(orn, th2);
                            }
                        }
                    }
                    bitmap2 = c6(i3, rect, bitmap, r4);
                } else {
                    str = "WatermarkMasterAbility";
                    orn = eqa;
                    closeable = orn;
                    bitmap2 = bitmap;
                }
                kg8.c(str, 3, new b(uri, f8, currentTimeMillis));
                th2 = null;
                return bitmap2;
            } catch (Throwable th4) {
                th2 = th4;
                orn = eqa;
                throw th2;
            }
        } catch (Throwable th5) {
            th = th5;
            orn = eqa;
        }
    }

    @Override // com.oplus.aiunit.vision.fqa
    public final orn x(Uri uri, OpenFileMode openFileMode) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(openFileMode, "openFileMode");
        orn orn = new orn();
        orn.c(this.b, uri, openFileMode);
        return orn;
    }

    @Override // com.oplus.aiunit.vision.fqa
    public final orn z4(ParcelFileDescriptor parcelFileDescriptor, OpenFileMode openFileMode) {
        Intrinsics.checkNotNullParameter(parcelFileDescriptor, "parcelFileDescriptor");
        Intrinsics.checkNotNullParameter(openFileMode, "openFileMode");
        orn orn = new orn();
        Context context = this.b;
        Intrinsics.checkNotNullParameter(context, "ctx");
        Intrinsics.checkNotNullParameter(parcelFileDescriptor, "parcelFileDescriptor");
        Intrinsics.checkNotNullParameter(openFileMode, "openFileMode");
        orn.c = context;
        orn.b = parcelFileDescriptor;
        FileExtendedContainer fileExtendedContainer = new FileExtendedContainer();
        FileExtendedContainer.setDataSource$default(fileExtendedContainer, parcelFileDescriptor, openFileMode, false, 4, (Object) null);
        kg8.i("WatermarkFileOperator", new wrn(fileExtendedContainer), 2);
        orn.f8190a = fileExtendedContainer;
        return orn;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
    }
}
