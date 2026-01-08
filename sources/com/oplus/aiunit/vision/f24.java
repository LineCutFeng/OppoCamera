package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.graphics.Gainmap;
import android.os.Build;
import com.oplus.gallery.cobox.systemdependencies.export.ExportErrorCode;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CoBoxImageExporter.kt */
@SourceDebugExtension({"SMAP\nCoBoxImageExporter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoBoxImageExporter.kt\ncom/oplus/gallery/cobox/systemdependencies/export/CoBoxImageExporter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 SupportExt.kt\ncom/oplus/gallery/cobox/codec/misc/SupportExtKt\n+ 4 Bitmap.kt\nandroidx/core/graphics/BitmapKt\n*L\n1#1,298:1\n1#2:299\n27#3,2:300\n29#3:304\n27#3,3:305\n75#4,2:302\n*S KotlinDebug\n*F\n+ 1 CoBoxImageExporter.kt\ncom/oplus/gallery/cobox/systemdependencies/export/CoBoxImageExporter\n*L\n91#1:300,2\n91#1:304\n192#1:305,3\n99#1:302,2\n*E\n"})
/* loaded from: classes8.dex */
public final class f24 implements AutoCloseable {

    /* renamed from: a  reason: collision with root package name */
    public final xj9 f3931a;
    public final float b;
    public final Function1<zh7, Unit> c;
    public final Lazy d = LazyKt.lazy(g24.INSTANCE);

    /* compiled from: CoBoxImageExporter.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ Bitmap $result;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Bitmap bitmap) {
            super(0);
            this.$result = bitmap;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            Gainmap b;
            ColorSpace colorSpace = null;
            Bitmap gainmapContents = (!il4.f() || (b = il4.b(this.$result)) == null) ? null : b.getGainmapContents();
            int width = this.$result.getWidth();
            int height = this.$result.getHeight();
            Bitmap.Config config = this.$result.getConfig();
            ColorSpace colorSpace2 = this.$result.getColorSpace();
            Integer valueOf = gainmapContents != null ? Integer.valueOf(gainmapContents.getWidth()) : null;
            Integer valueOf2 = gainmapContents != null ? Integer.valueOf(gainmapContents.getHeight()) : null;
            Bitmap.Config config2 = gainmapContents != null ? gainmapContents.getConfig() : null;
            if (gainmapContents != null) {
                colorSpace = gainmapContents.getColorSpace();
            }
            StringBuilder a2 = bl2.a("[exportImageDirectly] primaryImage=(size=", width, "x", height, ", config=");
            a2.append(config);
            a2.append(", colorSpace=");
            a2.append(colorSpace2);
            a2.append("), gainImage=(size=");
            a2.append(valueOf);
            a2.append("x");
            a2.append(valueOf2);
            a2.append(", config=");
            a2.append(config2);
            a2.append(", colorSpace=");
            a2.append(colorSpace);
            a2.append(")");
            return a2.toString();
        }
    }

    /* compiled from: CoBoxImageExporter.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ asi $renderingBuffer;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(asi asi) {
            super(0);
            this.$renderingBuffer = asi;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            asi asi = this.$renderingBuffer;
            return "[exportImageDirectly] failed to fetch colorContent from " + asi;
        }
    }

    public f24(xj9 xj9, float f, tsa tsa) {
        Intrinsics.checkNotNullParameter(xj9, "gxRuntime");
        Intrinsics.checkNotNullParameter(tsa, "onError");
        this.f3931a = xj9;
        this.b = f;
        this.c = tsa;
    }

    public final Bitmap a(asi asi) {
        Bitmap b2;
        boolean z;
        Intrinsics.checkNotNullParameter(asi, "renderingBuffer");
        vyl vyl = (vyl) CollectionsKt.getOrNull(asi.x(), 0);
        Gainmap gainmap = null;
        if (vyl != null) {
            xj9 xj9 = this.f3931a;
            Bitmap b3 = xj9.getResources().b(vyl);
            if (b3 != null) {
                if (Build.VERSION.SDK_INT >= 34) {
                    vyl vyl2 = (vyl) CollectionsKt.getOrNull(asi.x(), 1);
                    if (!(vyl2 == null || (b2 = xj9.getResources().b(vyl2)) == null)) {
                        float f = this.b;
                        if (f == 1.0f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (!z) {
                            Bitmap createScaledBitmap = Bitmap.createScaledBitmap(b2, h19.k(((float) b2.getWidth()) * f), h19.k(((float) b2.getHeight()) * f), true);
                            Intrinsics.checkNotNullExpressionValue(createScaledBitmap, "createScaledBitmap(this, width, height, filter)");
                            b2.recycle();
                            b2 = createScaledBitmap;
                        }
                        if (b2 != null) {
                            float[] fArr = new float[3];
                            for (int i = 0; i < 3; i++) {
                                fArr[i] = 1.0f;
                            }
                            float[] fArr2 = new float[3];
                            for (int i2 = 0; i2 < 3; i2++) {
                                fArr2[i2] = 4.9261084f;
                            }
                            float[] fArr3 = new float[3];
                            for (int i3 = 0; i3 < 3; i3++) {
                                fArr3[i3] = 1.0f;
                            }
                            float[] fArr4 = new float[3];
                            for (int i4 = 0; i4 < 3; i4++) {
                                fArr4[i4] = 1.0E-4f;
                            }
                            float[] fArr5 = new float[3];
                            for (int i5 = 0; i5 < 3; i5++) {
                                fArr5[i5] = 1.0E-4f;
                            }
                            gainmap = new y3n(fArr, fArr2, fArr3, fArr4, fArr5, 1.0f, 4.9261084f, -1.0f).a(b2);
                        }
                    }
                    b3.setGainmap(gainmap);
                }
                cj.f("CoBoxImageExporter", new a(b3));
                return b3;
            }
        }
        cj.d("CoBoxImageExporter", null, new b(asi), 2);
        this.c.invoke(new zh7(ExportErrorCode.EXPORT_IMAGE_CREATE_BITMAP_NULL_ERROR));
        return null;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        ((d24) this.d.getValue()).destroy();
    }
}
