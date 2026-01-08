package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.android.providers.downloads.Downloads;
import com.oplus.gallery.framework.editingability.codec.CodecType;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ImageHardwareDecoderImpl.kt */
/* loaded from: classes9.dex */
public final class vta extends fsa {
    public final String h = "Codec#ImageHardwareDecoderImpl";

    /* compiled from: ImageHardwareDecoderImpl.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "assembleOptions, Not yet implemented";
        }
    }

    /* compiled from: ImageHardwareDecoderImpl.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "assembleSampleSize, Not yet implemented";
        }
    }

    /* compiled from: ImageHardwareDecoderImpl.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "decodeBitmap, Not yet implemented";
        }
    }

    /* compiled from: ImageHardwareDecoderImpl.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "decodeBonds, Not yet implemented";
        }
    }

    /* compiled from: ImageHardwareDecoderImpl.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<String> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "resizeBitmap, Not yet implemented";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vta(String str, int i, int i2, float f) {
        super(str, i, i2, f);
        Intrinsics.checkNotNullParameter(str, Downloads.Impl.COLUMN_MIME_TYPE);
        CodecType codecType = CodecType.SOFTWARE;
    }

    @Override // com.oplus.aiunit.vision.fsa
    public final void a() {
        f96.b(kg8.f6299a, "Codec#ImageHardwareDecoderImpl", a.INSTANCE);
    }

    @Override // com.oplus.aiunit.vision.fsa
    public final void e() {
        f96.b(kg8.f6299a, "Codec#ImageHardwareDecoderImpl", b.INSTANCE);
    }

    @Override // com.oplus.aiunit.vision.fsa
    public final Bitmap f(boolean z) {
        f96.b(kg8.f6299a, "Codec#ImageHardwareDecoderImpl", c.INSTANCE);
        return null;
    }

    @Override // com.oplus.aiunit.vision.fsa
    public final void g() {
        f96.b(kg8.f6299a, "Codec#ImageHardwareDecoderImpl", d.INSTANCE);
    }

    @Override // com.oplus.aiunit.vision.fsa
    public final String k() {
        return this.h;
    }

    @Override // com.oplus.aiunit.vision.fsa
    public final Bitmap l(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        f96.b(kg8.f6299a, "Codec#ImageHardwareDecoderImpl", e.INSTANCE);
        return null;
    }
}
