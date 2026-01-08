package com.oplus.gallery.videoeditorpage.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.content.res.AppCompatResources;
import com.oplus.aiunit.vision.kj1;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ColorItemView.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0001\u0004R*\u0010\n\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00028\u0006@FX\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/widget/ColorItemView;", "Landroid/view/View;", "Lcom/oplus/gallery/videoeditorpage/widget/ColorItemView$a;", "value", com.baidu.mapauto.auth.net.a.b, "Lcom/oplus/gallery/videoeditorpage/widget/ColorItemView$a;", "getItemData", "()Lcom/oplus/gallery/videoeditorpage/widget/ColorItemView$a;", "setItemData", "(Lcom/oplus/gallery/videoeditorpage/widget/ColorItemView$a;)V", "itemData", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public final class ColorItemView extends View {

    /* renamed from: a  reason: collision with root package name */
    public a f15871a;
    public final Paint b;
    public final Paint c;
    public Drawable d;

    /* compiled from: ColorItemView.kt */
    /* loaded from: classes11.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final float f15872a;
        public final float b;
        public final float c;
        public final int d;
        public final int e;
        public final int f;

        public a(float f, int i, int i2, float f2, float f3, int i3) {
            this.f15872a = f;
            this.b = f2;
            this.c = f3;
            this.d = i;
            this.e = i2;
            this.f = i3;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (this.d == aVar.d && this.e == aVar.e) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Integer.hashCode(this.e) + Integer.hashCode(this.d);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("ColorItemViewData(ringWidth=");
            sb.append(this.f15872a);
            sb.append(", innerRadius=");
            sb.append(this.b);
            sb.append(", outerRadius=");
            sb.append(this.c);
            sb.append(", itemColor=");
            sb.append(this.d);
            sb.append(", ringColor=");
            sb.append(this.e);
            sb.append(", iconResId=");
            return kj1.a(sb, this.f, ')');
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ColorItemView(Context context) {
        this(context, null, 0, 14);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final a getItemData() {
        return this.f15871a;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        float width = ((float) getWidth()) / 2.0f;
        float height = ((float) getHeight()) / 2.0f;
        a aVar = this.f15871a;
        if (aVar.e != 0) {
            canvas.drawCircle(width, height, aVar.c, this.b);
        }
        a aVar2 = this.f15871a;
        if (aVar2.d != 0) {
            canvas.drawCircle(width, height, aVar2.b, this.c);
        }
        Drawable drawable = this.d;
        if (drawable != null) {
            float f = this.f15871a.b;
            drawable.setBounds((int) (width - (f / 2.0f)), (int) (height - (f / 2.0f)), (int) ((f / 2.0f) + width), (int) ((f / 2.0f) + height));
            drawable.draw(canvas);
        }
    }

    public final void setItemData(a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "value");
        if (!Intrinsics.areEqual(aVar, this.f15871a)) {
            this.f15871a = aVar;
            this.d = null;
            if (aVar.f != 0) {
                this.d = AppCompatResources.getDrawable(getContext(), aVar.f);
            }
            this.c.setColor(this.f15871a.d);
            this.b.setColor(this.f15871a.e);
            invalidate();
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ColorItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 12);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ColorItemView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 8);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public ColorItemView(android.content.Context r9, android.util.AttributeSet r10, int r11, int r12) {
        /*
            r8 = this;
            r0 = r12 & 2
            if (r0 == 0) goto L_0x0005
            r10 = 0
        L_0x0005:
            r12 = r12 & 4
            r0 = 0
            if (r12 == 0) goto L_0x000b
            r11 = r0
        L_0x000b:
            java.lang.String r12 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r12)
            r8.<init>(r9, r10, r11, r0)
            com.oplus.gallery.videoeditorpage.widget.ColorItemView$a r9 = new com.oplus.gallery.videoeditorpage.widget.ColorItemView$a
            r2 = 0
            r5 = 0
            r6 = 0
            r3 = 0
            r4 = 0
            r7 = 0
            r1 = r9
            r1.<init>(r2, r3, r4, r5, r6, r7)
            r8.f15871a = r9
            android.graphics.Paint r9 = new android.graphics.Paint
            r10 = 1
            r9.<init>(r10)
            r9.setAntiAlias(r10)
            r9.setDither(r10)
            android.graphics.BlendMode r11 = android.graphics.BlendMode.SRC_OVER
            r9.setBlendMode(r11)
            android.graphics.Paint$Style r11 = android.graphics.Paint.Style.STROKE
            r9.setStyle(r11)
            com.oplus.gallery.videoeditorpage.widget.ColorItemView$a r11 = r8.f15871a
            float r11 = r11.f15872a
            r9.setStrokeWidth(r11)
            r8.b = r9
            android.graphics.Paint r9 = new android.graphics.Paint
            r9.<init>(r10)
            r9.setAntiAlias(r10)
            r9.setDither(r10)
            android.graphics.Paint$Style r10 = android.graphics.Paint.Style.FILL
            r9.setStyle(r10)
            r8.c = r9
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.widget.ColorItemView.<init>(android.content.Context, android.util.AttributeSet, int, int):void");
    }
}
