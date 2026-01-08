package com.oplus.aiunit.vision;

import android.app.Application;
import android.content.Context;
import android.content.res.Resources;
import com.oplus.gallery.photoeditor.R$dimen;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BorderCaptionConfig.kt */
/* loaded from: classes10.dex */
public final class h92 {

    /* renamed from: a  reason: collision with root package name */
    public final Context f4973a;
    public final int b;
    public final int c;
    public final float e;
    public final a f;
    public float d = 1.0f;
    public float g = -1.0f;

    /* compiled from: BorderCaptionConfig.kt */
    /* loaded from: classes10.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final float f4974a;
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
            this.f4974a = f;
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
            if (Float.compare(this.f4974a, aVar.f4974a) == 0 && Intrinsics.areEqual(this.b, aVar.b)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.b.hashCode() + (Float.hashCode(this.f4974a) * 31);
        }

        public final String toString() {
            return "CaptionParameters(scale=" + this.f4974a + ", resources=" + this.b + ')';
        }
    }

    public h92(Application application, int i, int i2) {
        Intrinsics.checkNotNullParameter(application, "context");
        this.f4973a = application;
        this.b = i;
        this.c = i2;
        float min = ((float) Math.min(i, i2)) / 151.0f;
        StringBuilder a2 = bl2.a("init srcWidth: ", i, " srcHeight:", i2, " scale:");
        a2.append(min);
        kg8.e("BorderCaptionConfig", a2.toString(), null);
        Resources resources = application.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        this.f = new a(min, resources);
        this.e = ((float) Math.min(i, i2)) * 0.17f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h92)) {
            return false;
        }
        h92 h92 = (h92) obj;
        if (Intrinsics.areEqual(this.f4973a, h92.f4973a) && this.b == h92.b && this.c == h92.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + l65.a(this.b, this.f4973a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BorderCaptionConfig(context=");
        sb.append(this.f4973a);
        sb.append(", srcWidth=");
        sb.append(this.b);
        sb.append(", srcHeight=");
        return kj1.a(sb, this.c, ')');
    }
}
