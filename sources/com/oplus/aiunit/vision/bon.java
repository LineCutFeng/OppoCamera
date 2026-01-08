package com.oplus.aiunit.vision;

import android.content.ContentUris;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorSpace;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.media.ExifInterface;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.provider.MediaStore;
import com.oplus.aiunit.vision.eqa;
import com.oplus.aiunit.vision.ssn;
import com.oplus.appability.impl.AppAbilityBrokerImpl;
import com.oplus.gallery.foundation.fileaccess.extension.OpenFileMode;
import com.oplus.gallery.framework.abilities.watermark.file.WatermarkPattern;
import com.oplus.gallery.framework.datatmp.R$array;
import com.oplus.ocs.camera.ipuapi.IPUClient;
import java.io.Closeable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.RangesKt;

/* compiled from: WatermarkAbilityImpl.kt */
/* loaded from: classes9.dex */
public final class bon extends fl implements aqa {
    public static final String[] e;
    public final Context b;
    public h7a c;
    public final bon d = this;

    /* compiled from: WatermarkAbilityImpl.kt */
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

    /* compiled from: WatermarkAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ long $start;
        final /* synthetic */ Uri $uri;
        final /* synthetic */ nwn $watermarkParams;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Uri uri, nwn nwn, long j) {
            super(0);
            this.$uri = uri;
            this.$watermarkParams = nwn;
            this.$start = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[removeAllWatermark] Removed. uri=");
            sb.append(this.$uri);
            sb.append(", pattern=");
            sb.append(this.$watermarkParams.f7819a.name());
            sb.append(", consume=");
            long j = this.$start;
            kg8 kg8 = kg8.f6299a;
            return wr3.a(j, sb);
        }
    }

    /* compiled from: WatermarkAbilityImpl.kt */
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

    static {
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        String[] stringArray = context.getResources().getStringArray(R$array.base_tagflags_prefixes);
        Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
        e = stringArray;
    }

    public bon(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = context;
    }

    @Override // com.oplus.aiunit.vision.fl, com.oplus.aiunit.vision.m3a
    public final void G0(z1a z1a, a2a a2a) {
        Intrinsics.checkNotNullParameter(z1a, "abilityBus");
        Intrinsics.checkNotNullParameter(a2a, "abilityConfig");
        super.G0(z1a, a2a);
        this.c = (h7a) ((AppAbilityBrokerImpl) z1a).c(h7a.class);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v9, types: [com.oplus.gallery.framework.abilities.watermark.file.WatermarkPattern] */
    public final kba Y0(jsn jsn) {
        boolean z;
        int i;
        boolean z2;
        int i2;
        boolean z3;
        boolean z4;
        IPUClient.IPUFeature iPUFeature = IPUClient.IPUFeature.WATERMARK;
        Context context = this.b;
        boolean b2 = IPUClient.b(context, iPUFeature);
        h7a h7a = (h7a) U0().c(h7a.class);
        Throwable th = null;
        boolean z5 = false;
        if (h7a != null) {
            try {
                Boolean l6 = h7a.l6("feature_is_support_ipu_watermark", false);
                if (l6 != null) {
                    z = l6.booleanValue();
                } else {
                    z = false;
                }
                Integer d4 = h7a.d4(0, "first_api_level");
                if (d4 != null) {
                    i = d4.intValue();
                } else {
                    i = 0;
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } finally {
                    AutoCloseableKt.closeFinally(h7a, th2);
                }
            }
        } else {
            z = false;
            i = 0;
        }
        nl.f("getGraphicWatermarkEditor: isIPUSupported = ", b2, "WatermarkAbilityImpl", null);
        nwn nwn = jsn.b;
        if (nwn != null) {
            th = nwn.f7819a;
        }
        if (th == WatermarkPattern.PATTERN_NORMAL) {
            rpn rpn = jsn.f6031a;
            if (rpn == null || rpn.f9571a) {
                z3 = false;
            } else {
                z3 = true;
            }
            if (z3) {
                if (i >= 34) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (!z4) {
                    z2 = true;
                    if (b2 && z && nwn != null) {
                        WatermarkPattern watermarkPattern = nwn.f7819a;
                        Intrinsics.checkNotNullParameter(watermarkPattern, "<this>");
                        i2 = ssn.a.f10065a[watermarkPattern.ordinal()];
                        if (i2 != 1 || i2 == 2 || i2 == 3 || i2 == 4 || i2 == 5) {
                            z5 = true;
                        }
                        if (z5 && !z2 && !nwn.k) {
                            return new lha(context, U0());
                        }
                    }
                    return new nu8(context, U0());
                }
            }
        }
        z2 = false;
        if (b2) {
            WatermarkPattern watermarkPattern = nwn.f7819a;
            Intrinsics.checkNotNullParameter(watermarkPattern, "<this>");
            i2 = ssn.a.f10065a[watermarkPattern.ordinal()];
            if (i2 != 1) {
            }
            z5 = true;
            if (z5) {
                return new lha(context, U0());
            }
        }
        return new nu8(context, U0());
    }

    @Override // com.oplus.aiunit.vision.aqa
    public final Bitmap Y4(int i, Rect rect, Bitmap bitmap, Bitmap bitmap2) {
        Intrinsics.checkNotNullParameter(rect, "displayRect");
        Intrinsics.checkNotNullParameter(bitmap, "srcBitmap");
        Intrinsics.checkNotNullParameter(bitmap2, "captureBitmap");
        kg8.e("WatermarkAbilityImpl", "removeWatermarkWithCaptureBitmap: displayRect = " + rect + " , rotation = " + i, null);
        if (rect.width() > bitmap.getWidth() || rect.height() > bitmap.getHeight()) {
            kg8.K("WatermarkAbilityImpl", "removeWatermarkWithCaptureBitmap: displayRect size  exceed src bitmap size", null);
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

    @Override // com.oplus.aiunit.vision.aqa
    public final Bitmap a8(int i, RectF rectF, Bitmap bitmap) {
        Bitmap bitmap2;
        Intrinsics.checkNotNullParameter(bitmap, "srcBitmap");
        if (rectF == null) {
            return bitmap;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        float width2 = rectF.width();
        float height2 = rectF.height();
        StringBuilder a2 = d0f.a("[removeWatermark] watermarkWidth: ", width2, ", watermarkHeight: ", height2, ", bitmapWidth: ");
        u61.b(a2, width, ", bitmapHeight: ", height, ", rotation: ");
        d3c.a(a2, i, "WatermarkAbilityImpl", null);
        if (i == 0) {
            bitmap2 = Bitmap.createBitmap(bitmap, 0, 0, width, (int) (((float) height) - ((height2 * ((float) width)) / width2)), (Matrix) null, false);
        } else if (i == 90) {
            float f = (height2 * ((float) height)) / width2;
            bitmap2 = Bitmap.createBitmap(bitmap, (int) f, 0, (int) (((float) width) - f), height, (Matrix) null, false);
        } else if (i == 180) {
            float f2 = (height2 * ((float) width)) / width2;
            bitmap2 = Bitmap.createBitmap(bitmap, 0, (int) f2, width, (int) (((float) height) - f2), (Matrix) null, false);
        } else if (i != 270) {
            bitmap2 = Bitmap.createBitmap(bitmap, 0, 0, width, (int) (((float) height) - ((height2 * ((float) width)) / width2)), (Matrix) null, false);
        } else {
            bitmap2 = Bitmap.createBitmap(bitmap, 0, 0, (int) (((float) width) - ((height2 * ((float) height)) / width2)), height, (Matrix) null, false);
        }
        Intrinsics.checkNotNull(bitmap2);
        return bitmap2;
    }

    @Override // com.oplus.aiunit.vision.aqa
    public final synchronized pqn b(Bitmap bitmap, jsn jsn) {
        Bitmap z;
        kba Y0;
        Intrinsics.checkNotNullParameter(bitmap, "srcBitmap");
        Intrinsics.checkNotNullParameter(jsn, "watermarkInfo");
        kg8.e("WatermarkAbilityImpl", "addWatermark: srcBitmap width = " + bitmap.getWidth() + " , height = " + bitmap.getHeight(), null);
        z = w52.z(bitmap);
        Y0 = Y0(jsn);
        Intrinsics.checkNotNull(z);
        return Y0.b(z, jsn);
    }

    @Override // com.oplus.aiunit.vision.aqa
    public final orn h1() {
        orn orn = new orn();
        kg8.e("WatermarkAbilityImpl", "<newWatermarkFileOperator> none params method..", null);
        return orn;
    }

    @Override // com.oplus.aiunit.vision.aqa
    public final Boolean j5(long j, long j2) {
        Object obj;
        Unit unit;
        if (j2 != -1 && (j2 & 131072) == 131072) {
            return Boolean.TRUE;
        }
        Uri withAppendedId = ContentUris.withAppendedId(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, j);
        Intrinsics.checkNotNullExpressionValue(withAppendedId, "withAppendedId(...)");
        try {
            Result.Companion companion = Result.Companion;
            ParcelFileDescriptor openFileDescriptor = this.b.getContentResolver().openFileDescriptor(withAppendedId, "r");
            if (openFileDescriptor != null) {
                long b2 = ae7.b(new ExifInterface(openFileDescriptor.getFileDescriptor()), openFileDescriptor.getFileDescriptor(), e);
                if (b2 == -1 || (b2 & 131072) != 131072) {
                    Unit unit2 = Unit.INSTANCE;
                    CloseableKt.closeFinally(openFileDescriptor, null);
                    unit = Unit.INSTANCE;
                } else {
                    Boolean bool = Boolean.TRUE;
                    CloseableKt.closeFinally(openFileDescriptor, null);
                    return bool;
                }
            } else {
                unit = null;
            }
            obj = Result.m99constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r5 = Result.m102exceptionOrNullimpl(obj);
        if (r5 != null) {
            jq.a("isPortraitBlurPhoto, not found. e=", r5, "WatermarkAbilityImpl", null);
        }
        return Boolean.FALSE;
    }

    @Override // com.oplus.aiunit.vision.m3a
    public final AutoCloseable n0() {
        return this.d;
    }

    @Override // com.oplus.aiunit.vision.aqa
    public final eqa n3(String str, OpenFileMode openFileMode) {
        Intrinsics.checkNotNullParameter(str, "filePath");
        Intrinsics.checkNotNullParameter(openFileMode, "openFileMode");
        orn orn = new orn();
        orn.k(this.b, str, openFileMode);
        return orn;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r13v1, resolved type: com.oplus.aiunit.vision.orn */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.Throwable, android.util.Size] */
    @Override // com.oplus.aiunit.vision.aqa
    public final Bitmap r(Bitmap bitmap, Uri uri, int i, int i2, int i3) {
        orn orn;
        Throwable th;
        nwn nwn;
        long j;
        String str;
        Bitmap bitmap2;
        Closeable closeable;
        Intrinsics.checkNotNullParameter(bitmap, "srcBitmap");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Throwable th2 = 0;
        if (i <= 0 || i2 <= 0 || bitmap.getWidth() <= 0 || bitmap.getHeight() <= 0) {
            kg8.s("WatermarkAbilityImpl", 3, null, new a(bitmap, i, i2), 4);
            return bitmap;
        }
        long currentTimeMillis = System.currentTimeMillis();
        eqa eqa = x(uri, OpenFileMode.MODE_READ);
        try {
            orn = (orn) eqa;
            nwn = orn.f8(th2).b;
        } catch (Throwable th3) {
            th = th3;
            orn = eqa;
        }
        try {
            if (nwn == null) {
                kg8.c("WatermarkAbilityImpl", 3, c.INSTANCE);
                return bitmap;
            }
            WatermarkPattern watermarkPattern = nwn.f7819a;
            boolean b2 = ssn.b(watermarkPattern);
            RectF rectF = nwn.g;
            if (b2) {
                bitmap2 = a8(i3, rectF, bitmap);
                j = currentTimeMillis;
                orn = eqa;
                closeable = orn;
                str = "WatermarkAbilityImpl";
            } else if (watermarkPattern == WatermarkPattern.PATTERN_NORMAL) {
                float coerceAtLeast = ((float) RangesKt.coerceAtLeast(i, i2)) / ((float) RangesKt.coerceAtLeast(bitmap.getWidth(), bitmap.getHeight()));
                Bitmap a2 = eqa.a.a(orn, bitmap.getColorSpace(), coerceAtLeast, 4);
                if (a2 == null) {
                    th2 = null;
                    return bitmap;
                }
                Rect rect = new Rect();
                orn = eqa;
                closeable = orn;
                try {
                    j = currentTimeMillis;
                    str = "WatermarkAbilityImpl";
                    rect.set((int) ((float) Math.floor((double) (rectF.left / coerceAtLeast))), (int) ((float) Math.floor((double) (rectF.top / coerceAtLeast))), (int) ((float) Math.ceil((double) (rectF.right / coerceAtLeast))), (int) ((float) Math.ceil((double) (rectF.bottom / coerceAtLeast))));
                    bitmap2 = Y4(i3, rect, bitmap, a2);
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                    try {
                        throw th2;
                    } finally {
                        CloseableKt.closeFinally(orn, th2);
                    }
                }
            } else {
                j = currentTimeMillis;
                orn = eqa;
                closeable = orn;
                str = "WatermarkAbilityImpl";
                bitmap2 = bitmap;
            }
            kg8.c(str, 3, new b(uri, nwn, j));
            th2 = null;
            return bitmap2;
        } catch (Throwable th5) {
            th2 = th5;
            orn = eqa;
            throw th2;
        }
    }

    @Override // com.oplus.aiunit.vision.fl, com.oplus.aiunit.vision.m3a
    public final void s(z1a z1a, a2a a2a) {
        Intrinsics.checkNotNullParameter(z1a, "abilityBus");
        Intrinsics.checkNotNullParameter(a2a, "abilityConfig");
        super.s(z1a, a2a);
        h7a h7a = this.c;
        if (h7a != null) {
            h7a.close();
        }
        this.c = null;
    }

    @Override // com.oplus.aiunit.vision.aqa
    public final u3i u3() {
        return new u3i();
    }

    @Override // com.oplus.aiunit.vision.aqa
    public final orn x(Uri uri, OpenFileMode openFileMode) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(openFileMode, "openFileMode");
        orn orn = new orn();
        orn.c(this.b, uri, openFileMode);
        return orn;
    }

    @Override // com.oplus.aiunit.vision.aqa
    public final pqn y(Bitmap bitmap, jsn jsn, Bitmap bitmap2) {
        Intrinsics.checkNotNullParameter(bitmap, "srcBitmap");
        Intrinsics.checkNotNullParameter(jsn, "watermarkInfo");
        WatermarkPattern watermarkPattern = null;
        kg8.e("WatermarkAbilityImpl", "removeWatermark: srcBitmap width = " + bitmap.getWidth() + " , height = " + bitmap.getHeight(), null);
        nu8 nu8 = new nu8(this.b, U0());
        Intrinsics.checkNotNullParameter(bitmap, "srcBitmap");
        Intrinsics.checkNotNullParameter(jsn, "watermarkInfo");
        nwn nwn = jsn.b;
        if (nwn != null) {
            watermarkPattern = nwn.f7819a;
        }
        return nu8.a(watermarkPattern).y(bitmap, jsn, bitmap2);
    }

    @Override // com.oplus.aiunit.vision.aqa
    public final boolean y7(long j) {
        if (j == -1 || (j & 1048576) != 1048576) {
            return false;
        }
        return true;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
    }
}
