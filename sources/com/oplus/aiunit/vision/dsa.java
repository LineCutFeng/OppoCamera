package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import com.oplus.gallery.standard_lib.codec.ImageCode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ImageData.kt */
@SourceDebugExtension({"SMAP\nImageData.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageData.kt\ncom/oplus/gallery/standard_lib/codec/ImageData\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,116:1\n1#2:117\n*E\n"})
/* loaded from: classes10.dex */
public class dsa {

    /* renamed from: a  reason: collision with root package name */
    public boolean f3397a;
    public int b;
    public int c;
    public rgd d;
    public final ImageCode e;
    public Bitmap f;

    /* compiled from: ImageData.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "getColorSpace(): bitmap is recycled";
        }
    }

    public dsa() {
        this.e = ImageCode.UNKNOWN;
    }

    public final Bitmap b() {
        return this.f;
    }

    public ColorSpace c() {
        Bitmap bitmap = this.f;
        boolean z = false;
        if (bitmap != null && bitmap.isRecycled()) {
            z = true;
        }
        if (z) {
            kg8.H(getClass().getName(), 3, a.INSTANCE);
        }
        Bitmap bitmap2 = this.f;
        if (bitmap2 == null) {
            return null;
        }
        if (!(!bitmap2.isRecycled())) {
            bitmap2 = null;
        }
        if (bitmap2 != null) {
            return bitmap2.getColorSpace();
        }
        return null;
    }

    public Bitmap.Config d() {
        Bitmap bitmap = this.f;
        if (bitmap != null) {
            return bitmap.getConfig();
        }
        return null;
    }

    public final int e() {
        Bitmap bitmap = this.f;
        if (bitmap != null) {
            return bitmap.getHeight();
        }
        return this.c;
    }

    public final int f() {
        Bitmap bitmap = this.f;
        if (bitmap != null) {
            return bitmap.getWidth();
        }
        return this.b;
    }

    public boolean g() {
        Bitmap bitmap = this.f;
        if (bitmap != null) {
            return bitmap.isRecycled();
        }
        return false;
    }

    public final void i(Bitmap bitmap) {
        this.f = bitmap;
        if (bitmap != null) {
            this.f3397a = false;
            this.b = bitmap.getWidth();
            this.c = bitmap.getHeight();
        }
    }

    public final String toString() {
        Boolean bool;
        StringBuilder sb = new StringBuilder("Image(code=");
        sb.append(this.e);
        sb.append(", size=");
        sb.append(f());
        sb.append('*');
        sb.append(e());
        sb.append(",isYuv=");
        sb.append(this.f3397a);
        sb.append(FileHighlighter.PARAMS_DIVIDER);
        Bitmap bitmap = this.f;
        if (bitmap != null) {
            bool = Boolean.valueOf(bitmap.isRecycled());
        } else {
            bool = null;
        }
        sb.append(bool);
        sb.append(')');
        return sb.toString();
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    public dsa(ImageCode imageCode) {
        this(null, imageCode);
        Intrinsics.checkNotNullParameter(imageCode, "code");
    }

    public dsa(Bitmap bitmap, ImageCode imageCode) {
        this();
        i(bitmap);
        this.e = imageCode == null ? bitmap != null ? ImageCode.SUCCESS : ImageCode.UNKNOWN : imageCode;
    }

    public void h() {
    }
}
