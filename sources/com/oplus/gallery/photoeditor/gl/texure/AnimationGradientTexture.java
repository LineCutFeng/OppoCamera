package com.oplus.gallery.photoeditor.gl.texure;

import android.graphics.RectF;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.oplus.aiunit.vision.kj1;
import com.oplus.aiunit.vision.l65;
import com.oplus.aiunit.vision.pe8;
import com.oplus.aiunit.vision.ym4;
import com.oplus.aiunit.vision.zy1;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import com.oplus.gallery.foundation.opengl.renderer.GLCanvas;
import com.oplus.ocs.ipu.watermark.masterwatermark.MasterWatermarkJsonReader;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AnimationGradientTexture.kt */
/* loaded from: classes10.dex */
public final class AnimationGradientTexture extends zy1 {
    public static final a u = new a(GradientType.SolidColor, 0.0f, 0.0f, 0.0f, 0.0f, -1, -1);
    public a p;
    public a q;
    public boolean t;
    public final RectF n = new RectF();
    public final RectF o = new RectF();
    public float r = 1.0f;
    public float s = 1.0f;

    /* compiled from: AnimationGradientTexture.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/oplus/gallery/photoeditor/gl/texure/AnimationGradientTexture$GradientType;", "", TriggerEvent.NOTIFICATION_TAG, "", "(Ljava/lang/String;II)V", "getTag", "()I", "SolidColor", "LinearGradient", "CircularGradient", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes10.dex */
    public static final class GradientType extends Enum<GradientType> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ GradientType[] $VALUES;
        private final int tag;
        public static final GradientType SolidColor = new GradientType("SolidColor", 0, 0);
        public static final GradientType LinearGradient = new GradientType("LinearGradient", 1, 1);
        public static final GradientType CircularGradient = new GradientType("CircularGradient", 2, 2);

        private static final /* synthetic */ GradientType[] $values() {
            return new GradientType[]{SolidColor, LinearGradient, CircularGradient};
        }

        static {
            GradientType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private GradientType(String str, int i, int i2) {
            this.tag = i2;
        }

        public static EnumEntries<GradientType> getEntries() {
            return $ENTRIES;
        }

        public static GradientType valueOf(String str) {
            return (GradientType) Enum.valueOf(GradientType.class, str);
        }

        public static GradientType[] values() {
            return (GradientType[]) $VALUES.clone();
        }

        public final int getTag() {
            return this.tag;
        }
    }

    /* compiled from: AnimationGradientTexture.kt */
    /* loaded from: classes10.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final GradientType f15130a;
        public final float b;
        public final float c;
        public final float d;
        public final float e;
        public final int f;
        public final int g;

        public a(GradientType gradientType, float f, float f2, float f3, float f4, int i, int i2) {
            Intrinsics.checkNotNullParameter(gradientType, MasterWatermarkJsonReader.ElementPaintChild.GRADIENT_TYPE);
            this.f15130a = gradientType;
            this.b = f;
            this.c = f2;
            this.d = f3;
            this.e = f4;
            this.f = i;
            this.g = i2;
        }

        public final boolean equals(Object obj) {
            a aVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof a) && this.f15130a == (aVar = (a) obj).f15130a && Float.compare(this.b, aVar.b) == 0 && Float.compare(this.c, aVar.c) == 0 && Float.compare(this.d, aVar.d) == 0 && Float.compare(this.e, aVar.e) == 0 && this.f == aVar.f && this.g == aVar.g) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Integer.hashCode(this.g) + l65.a(this.f, ym4.a(this.e, ym4.a(this.d, ym4.a(this.c, ym4.a(this.b, this.f15130a.hashCode() * 31, 31), 31), 31), 31), 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("GradientConfig(gradientType=");
            sb.append(this.f15130a);
            sb.append(", startX=");
            sb.append(this.b);
            sb.append(", startY=");
            sb.append(this.c);
            sb.append(", endX=");
            sb.append(this.d);
            sb.append(", endY=");
            sb.append(this.e);
            sb.append(", startColor=");
            sb.append(this.f);
            sb.append(", endColor=");
            return kj1.a(sb, this.g, ')');
        }
    }

    public AnimationGradientTexture() {
        a aVar = u;
        this.p = aVar;
        this.q = aVar;
        this.k = false;
        p(1, 1);
    }

    public static float[] q(int i) {
        return new float[]{((float) ((i >>> 16) & 255)) / 255.0f, ((float) ((i >>> 8) & 255)) / 255.0f, ((float) (i & 255)) / 255.0f, 1.0f};
    }

    @Override // com.oplus.aiunit.vision.j4a
    public final boolean b(GLCanvas gLCanvas) {
        Intrinsics.checkNotNullParameter(gLCanvas, "canvas");
        return true;
    }

    @Override // com.oplus.aiunit.vision.zy1, com.oplus.aiunit.vision.koa
    public final int getHeight() {
        return 1;
    }

    @Override // com.oplus.aiunit.vision.j4a
    public final int getTarget() {
        return -2;
    }

    @Override // com.oplus.aiunit.vision.zy1, com.oplus.aiunit.vision.koa
    public final int getWidth() {
        return 1;
    }

    @Override // com.oplus.aiunit.vision.koa
    public final boolean isOpaque() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.zy1
    public final void m(GLCanvas gLCanvas, RectF rectF, RectF rectF2) {
        Intrinsics.checkNotNullParameter(gLCanvas, "canvas");
        Intrinsics.checkNotNullParameter(rectF, "source");
        Intrinsics.checkNotNullParameter(rectF2, TypedValues.AttributesType.S_TARGET);
        ((pe8) gLCanvas).A(rectF, rectF2, this);
    }
}
