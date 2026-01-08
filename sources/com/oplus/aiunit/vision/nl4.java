package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import com.oplus.gallery.framework.abilities.graphiceditor.R$dimen;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ColorWatermarkDrawEngineImpl.kt */
/* loaded from: classes9.dex */
public final class nl4 extends ub8 {
    public boolean e;
    public float i;
    public int j;
    public int k;
    public String d = "";
    public String f = "";
    public String g = "";
    public boolean h = true;

    /* compiled from: ColorWatermarkDrawEngineImpl.kt */
    /* loaded from: classes9.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final float f7637a;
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
        public final float n;
        public final float o;
        public final float p;
        public final float q;
        public final float r;
        public final float s;
        public final float t;
        public final float u;
        public final float v;

        public a(float f, Resources resources) {
            Intrinsics.checkNotNullParameter(resources, "resources");
            this.f7637a = f;
            this.b = resources;
            this.c = ((float) resources.getDimensionPixelSize(R$dimen.graphiceditorability_color_device_text_size)) * f;
            this.d = ((float) resources.getDimensionPixelSize(R$dimen.graphiceditorability_color_shot_text_size)) * f;
            this.e = ((float) resources.getDimensionPixelSize(R$dimen.graphiceditorability_color_director_title_text_size)) * f;
            this.f = ((float) resources.getDimensionPixelSize(R$dimen.graphiceditorability_color_director_shot_text_size)) * f;
            this.g = ((float) resources.getDimensionPixelSize(R$dimen.graphiceditorability_color_device_text_offset_y)) * f;
            this.h = ((float) resources.getDimensionPixelSize(R$dimen.graphiceditorability_color_shot_text_offset_y)) * f;
            this.i = ((float) resources.getDimensionPixelSize(R$dimen.graphiceditorability_color_director_first_divider_padding)) * f;
            this.j = ((float) resources.getDimensionPixelSize(R$dimen.graphiceditorability_color_director_second_divider_padding)) * f;
            this.k = ((float) resources.getDimensionPixelSize(R$dimen.graphiceditorability_color_director_second_divider_radius)) * f;
            this.l = ((float) resources.getDimensionPixelSize(R$dimen.graphiceditorability_color_padding)) * f;
            this.m = ((float) resources.getDimensionPixelSize(R$dimen.graphiceditorability_color_director_first_divider_stroke_width)) * f;
            this.n = ((float) resources.getDimensionPixelSize(R$dimen.graphiceditorability_color_director_first_divider_height)) * f;
            this.o = ((float) resources.getDimensionPixelSize(R$dimen.graphiceditorability_color_card_text_offset_y)) * f;
            this.p = ((float) resources.getDimensionPixelSize(R$dimen.graphiceditorability_color_card_distance)) * f;
            this.q = ((float) resources.getDimensionPixelSize(R$dimen.graphiceditorability_color_card_circle_radius)) * f;
            this.r = ((float) resources.getDimensionPixelSize(R$dimen.graphiceditorability_color_card_start_offset_y)) * f;
            this.s = ((float) resources.getDimensionPixelSize(R$dimen.graphiceditorability_color_hyper_image_interval)) * f;
            this.t = ((float) resources.getDimensionPixelSize(R$dimen.graphiceditorability_color_hyper_image_shot_text_size)) * f;
            this.u = ((float) resources.getDimensionPixelSize(R$dimen.graphiceditorability_color_hyper_image_hight)) * f;
            this.v = ((float) resources.getDimensionPixelSize(R$dimen.graphiceditorability_color_hyper_image_logo_offset_y)) * f;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Float.compare(this.f7637a, aVar.f7637a) == 0 && Intrinsics.areEqual(this.b, aVar.b)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.b.hashCode() + (Float.hashCode(this.f7637a) * 31);
        }

        public final String toString() {
            return "ColorParameters(scale=" + this.f7637a + ", resources=" + this.b + ')';
        }
    }

    public nl4(w5f w5f) {
        Intrinsics.checkNotNullParameter(w5f, "phoneInfo");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:131:0x0270, code lost:
        if (r1.f7710a == true) goto L_0x0274;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:76:0x00f3, code lost:
        if (r10 == false) goto L_0x0103;
     */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x007d  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x0082  */
    @Override // com.oplus.aiunit.vision.cqa
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void b(com.oplus.aiunit.vision.jsn r17, float r18, android.graphics.Canvas r19, int r20, int r21) {
        /*
        // Method dump skipped, instructions count: 773
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.nl4.b(com.oplus.aiunit.vision.jsn, float, android.graphics.Canvas, int, int):void");
    }

    @Override // com.oplus.aiunit.vision.cqa
    public final float getWatermarkHeight(Context context, float f) {
        Intrinsics.checkNotNullParameter(context, "context");
        return context.getResources().getDimension(R$dimen.graphiceditorability_lonely_planet_water_mark_height) * f;
    }

    @Override // com.oplus.aiunit.vision.cqa
    public final float getWatermarkRealScale(float f, float f2) {
        return Math.min(f, f2) / 656.0f;
    }
}
