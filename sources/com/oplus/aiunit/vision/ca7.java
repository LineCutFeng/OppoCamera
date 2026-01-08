package com.oplus.aiunit.vision;

import android.content.ContentResolver;
import android.content.Context;
import android.graphics.Bitmap;
import android.media.ExifInterface;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import com.oplus.gallery.foundation.codec.extend.HdrTransformData;
import com.oplus.gallery.foundation.codec.extend.HdrTransformDataStruct;
import com.oplus.gallery.framework.datatmp.R$array;
import com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.IProcessor;
import com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.b;
import kotlin.Result;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* compiled from: EnhancerInputParamsConverter.kt */
@SourceDebugExtension({"SMAP\nEnhancerInputParamsConverter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EnhancerInputParamsConverter.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/engine/request/input/converters/EnhancerInputParamsConverter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,151:1\n1#2:152\n*E\n"})
/* loaded from: classes10.dex */
public final class ca7 implements gca {

    /* renamed from: a  reason: collision with root package name */
    public static final String[] f2694a;

    /* compiled from: EnhancerInputParamsConverter.kt */
    /* loaded from: classes10.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final boolean f2695a;
        public final float b;
        public final float c;
        public final int d;

        public a(float f, float f2, int i, boolean z) {
            this.f2695a = z;
            this.b = f;
            this.c = f2;
            this.d = i;
        }

        public final boolean equals(Object obj) {
            a aVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof a) && this.f2695a == (aVar = (a) obj).f2695a && Float.compare(this.b, aVar.b) == 0 && Float.compare(this.c, aVar.c) == 0 && this.d == aVar.d) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Integer.hashCode(this.d) + ym4.a(this.c, ym4.a(this.b, Boolean.hashCode(this.f2695a) * 31, 31), 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("ExifInfo(cameraMode=");
            sb.append(this.f2695a);
            sb.append(", exposureTime=");
            sb.append(this.b);
            sb.append(", zoomValue=");
            sb.append(this.c);
            sb.append(", iso=");
            return kj1.a(sb, this.d, ')');
        }
    }

    /* compiled from: EnhancerInputParamsConverter.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ Bitmap $inputFrame;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Bitmap bitmap) {
            super(0);
            this.$inputFrame = bitmap;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[convert] size >= 3840, return null, width: ");
            mqa.a(this.$inputFrame, sb, " height: ");
            sb.append(this.$inputFrame.getHeight());
            return sb.toString();
        }
    }

    /* compiled from: EnhancerInputParamsConverter.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[convert] check your code, srcData convert fail. return null";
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
        f2694a = stringArray;
    }

    /* JADX INFO: finally extract failed */
    @Override // com.oplus.aiunit.vision.gca
    public final IProcessor.a convert(Object obj) {
        tui tui;
        boolean z;
        a aVar;
        int[] iArr;
        Intrinsics.checkNotNullParameter(obj, "srcData");
        int[] iArr2 = null;
        if (obj instanceof tui) {
            tui = (tui) obj;
        } else {
            tui = null;
        }
        if (tui == null) {
            kg8.s("EnhancerParamsConverter", 3, null, c.INSTANCE, 4);
            return null;
        }
        long currentTimeMillis = System.currentTimeMillis();
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        ContentResolver contentResolver = context.getContentResolver();
        Uri uri = tui.f;
        ParcelFileDescriptor openFileDescriptor = contentResolver.openFileDescriptor(uri, "r");
        boolean z2 = true;
        if (openFileDescriptor != null) {
            try {
                ExifInterface exifInterface = new ExifInterface(openFileDescriptor.getFileDescriptor());
                ae7 ae7 = ae7.f1894a;
                if ((ae7.b(exifInterface, openFileDescriptor.getFileDescriptor(), f2694a) & 1) == 1) {
                    z = true;
                } else {
                    z = false;
                }
                Result.Companion companion = Result.Companion;
                String attribute = exifInterface.getAttribute(androidx.exifinterface.media.ExifInterface.TAG_EXPOSURE_TIME);
                if (attribute == null) {
                    attribute = "";
                }
                Intrinsics.checkNotNull(attribute);
                Object r0 = Result.m99constructorimpl(Float.valueOf(Float.parseFloat(attribute)));
                Float valueOf = Float.valueOf(0.0f);
                if (Result.m105isFailureimpl(r0)) {
                    r0 = valueOf;
                }
                float floatValue = ((Number) r0).floatValue();
                String a2 = com.oplus.gallery.foundation.exif.raw.b.a(exifInterface.getAttribute(androidx.exifinterface.media.ExifInterface.TAG_FOCAL_LENGTH_IN_35MM_FILM));
                Intrinsics.checkNotNullExpressionValue(a2, "convertFocalLength(...)");
                Object r02 = Result.m99constructorimpl(Float.valueOf(Float.parseFloat(a2)));
                Float valueOf2 = Float.valueOf(0.0f);
                if (Result.m105isFailureimpl(r02)) {
                    r02 = valueOf2;
                }
                float floatValue2 = ((Number) r02).floatValue();
                String i = com.oplus.gallery.foundation.exif.raw.b.i(exifInterface.getAttribute(androidx.exifinterface.media.ExifInterface.TAG_ISO_SPEED_RATINGS), false);
                Intrinsics.checkNotNullExpressionValue(i, "getIsoSpeedRating(...)");
                Object r03 = Result.m99constructorimpl(Integer.valueOf(Integer.parseInt(i)));
                if (Result.m105isFailureimpl(r03)) {
                    r03 = 0;
                }
                aVar = new a(floatValue, floatValue2, ((Number) r03).intValue(), z);
                kg8.u("EnhancerParamsConverter", null, new ea7(aVar), 2);
                CloseableKt.closeFinally(openFileDescriptor, null);
                kg8.i("EnhancerParamsConverter", new da7(currentTimeMillis), 2);
            } finally {
                try {
                    throw th;
                } catch (Throwable th) {
                }
            }
        } else {
            aVar = null;
        }
        if (aVar == null) {
            return null;
        }
        Bitmap bitmap = tui.d.f10528a;
        Bitmap bitmap2 = tui.e;
        if (bitmap2.getWidth() >= 3832 || bitmap2.getHeight() >= 3832) {
            kg8.i("EnhancerParamsConverter", new b(bitmap2), 2);
            return null;
        }
        Float valueOf3 = Float.valueOf(RangesKt.coerceAtLeast(((float) bitmap2.getWidth()) / ((float) bitmap.getWidth()), ((float) bitmap2.getHeight()) / ((float) bitmap.getHeight())));
        if (valueOf3.floatValue() >= 0.99f) {
            z2 = false;
        }
        if (!z2) {
            valueOf3 = null;
        }
        if (valueOf3 == null) {
            return null;
        }
        float floatValue3 = valueOf3.floatValue();
        Bitmap createBitmap = Bitmap.createBitmap((int) (((float) bitmap2.getWidth()) / floatValue3), (int) (((float) bitmap2.getHeight()) / floatValue3), a42.f(bitmap2));
        w52.I(createBitmap, bitmap2.getColorSpace(), "EnhancerParamsConverter.convert");
        Intrinsics.checkNotNullExpressionValue(createBitmap, "apply(...)");
        HdrTransformData hdrTransformData = (HdrTransformData) am7.a(uri, "hdr.transform.data", HdrTransformDataStruct.class);
        long j = tui.f10527a;
        boolean z3 = aVar.f2695a;
        float f = aVar.b;
        float f2 = aVar.c;
        int i2 = aVar.d;
        if (hdrTransformData != null) {
            iArr = hdrTransformData.getHlgDstGammaTable();
        } else {
            iArr = null;
        }
        if (hdrTransformData != null) {
            iArr2 = hdrTransformData.getSrgbDstGammaTable();
        }
        return new b.a(j, bitmap, bitmap2, createBitmap, z3, f, f2, i2, iArr, iArr2);
    }
}
