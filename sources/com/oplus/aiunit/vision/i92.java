package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import com.oplus.gallery.photoeditor.R$dimen;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BorderCaptionConfig.kt */
/* loaded from: classes10.dex */
public final class i92 {

    /* renamed from: a  reason: collision with root package name */
    public final Context f5395a;
    public final Bitmap b;
    public final float d;
    public final a e;
    public final int f;
    public final int g;
    public float c = 1.0f;
    public float h = -1.0f;

    /* compiled from: BorderCaptionConfig.kt */
    /* loaded from: classes10.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final float f5396a;
        public final Resources b;
        public final float c;
        public final float d;
        public final float e;
        public final float f;
        public final float g;
        public final float h;
        public final float i;
        public final float j;
        public final float k;
        public final float l;
        public final float m;

        public a(float f, Resources resources) {
            Intrinsics.checkNotNullParameter(resources, "resources");
            this.f5396a = f;
            this.b = resources;
            this.c = ((float) resources.getDimensionPixelSize(R$dimen.picture3d_editor_border_caption_text_size)) * f;
            this.d = ((float) resources.getDimensionPixelSize(R$dimen.picture3d_editor_border_caption_out_bound_pading)) * f;
            this.e = ((float) resources.getDimensionPixelSize(R$dimen.picture3d_editor_border_padding_image_width)) * f;
            this.f = ((float) resources.getDimensionPixelSize(R$dimen.picture3d_editor_border_caption_padding)) * f;
            this.g = ((float) resources.getDimensionPixelSize(R$dimen.picture3d_editor_border_padding_out_bound_width)) * f;
            this.h = ((float) resources.getDimensionPixelSize(R$dimen.picture3d_editor_border_del_size)) * f;
            this.i = ((float) resources.getDimensionPixelSize(R$dimen.picture3d_editor_border_radius)) * f;
            this.j = ((float) resources.getDimensionPixelSize(R$dimen.picture3d_editor_border_caption_device_offset_x)) * f;
            this.k = ((float) resources.getDimensionPixelSize(R$dimen.picture3d_editor_border_caption_device_offset_y)) * f;
            this.l = ((float) resources.getDimensionPixelSize(R$dimen.picture3d_editor_border_caption_device_shadow_y)) * f;
            this.m = ((float) resources.getDimensionPixelSize(R$dimen.picture3d_editor_border_caption_device_shadow_radius)) * f;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Float.compare(this.f5396a, aVar.f5396a) == 0 && Intrinsics.areEqual(this.b, aVar.b)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.b.hashCode() + (Float.hashCode(this.f5396a) * 31);
        }

        public final String toString() {
            return "CaptionParameters(scale=" + this.f5396a + ", resources=" + this.b + ')';
        }
    }

    public i92(Context context, Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bitmap, "srcBitmap");
        this.f5395a = context;
        this.b = bitmap;
        int height = bitmap.getHeight();
        this.f = height;
        int width = bitmap.getWidth();
        this.g = width;
        float min = ((float) Math.min(width, height)) / 151.0f;
        StringBuilder a2 = bl2.a("init srcWidth: ", width, " srcHeight:", height, " scale:");
        a2.append(min);
        kg8.e("BorderCaptionConfig", a2.toString(), null);
        Resources resources = context.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        this.e = new a(min, resources);
        this.d = ((float) Math.min(width, height)) * 0.17f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i92)) {
            return false;
        }
        i92 i92 = (i92) obj;
        if (Intrinsics.areEqual(this.f5395a, i92.f5395a) && Intrinsics.areEqual(this.b, i92.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f5395a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BorderCaptionConfig(context=");
        sb.append(this.f5395a);
        sb.append(", srcBitmap=");
        return lg2.b(sb, this.b, ')');
    }
}
