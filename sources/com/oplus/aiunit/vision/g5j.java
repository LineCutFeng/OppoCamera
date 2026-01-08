package com.oplus.aiunit.vision;

import android.content.res.ColorStateList;
import android.graphics.RectF;
import android.graphics.drawable.RippleDrawable;
import android.view.View;
import android.widget.ImageButton;
import androidx.core.view.ViewCompat;
import com.oplus.gallery.photoeditor.editingvvm.beauty.BeautyFeatureType;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: RippleHelper.kt */
@SourceDebugExtension({"SMAP\nRippleHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RippleHelper.kt\ncom/oplus/gallery/foundation/ui/helper/RippleHelper\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,77:1\n68#2,4:78\n40#2:82\n56#2:83\n75#2:84\n*S KotlinDebug\n*F\n+ 1 RippleHelper.kt\ncom/oplus/gallery/foundation/ui/helper/RippleHelper\n*L\n35#1:78,4\n35#1:82\n35#1:83\n35#1:84\n*E\n"})
/* loaded from: classes9.dex */
public final class g5j implements n4a {

    /* renamed from: a  reason: collision with root package name */
    public static final int[] f4430a = {121, 101, 101, 97, 98, 43, 62, 62};
    public static final int[] b = {124, 117, 97};
    public static final int[] c = {60, 100, 98, 116, 99, 101, 99, 112, 114, 116};
    public static final int[] d = {60, 114, 127};
    public static final int[] e = {63, 121, 116, 104, 101, 112, 97, 124, 126, 115, 120};
    public static final int[] f = {63, 114, 126, 124};
    public static final float[] g = {0.0f, 0.6f, 0.0f};
    public static final float[] h = {0.3f, 0.0f, 0.1f, 1.0f};

    /* compiled from: View.kt */
    @SourceDebugExtension({"SMAP\nView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 View.kt\nandroidx/core/view/ViewKt$doOnNextLayout$1\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 RippleHelper.kt\ncom/oplus/gallery/foundation/ui/helper/RippleHelper\n*L\n1#1,432:1\n72#2:433\n73#2:442\n36#3,8:434\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class a implements View.OnLayoutChangeListener {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ View f4431a;
        public final /* synthetic */ RippleDrawable b;

        public a(View view, RippleDrawable rippleDrawable) {
            this.f4431a = view;
            this.b = rippleDrawable;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            view.removeOnLayoutChangeListener(this);
            View view2 = this.f4431a;
            float width = ((float) view2.getWidth()) / 2.0f;
            float height = ((float) view2.getHeight()) / 2.0f;
            float max = Math.max(width, height);
            float width2 = (new RectF(width - max, height - max, width + max, max + height).width() / ((float) Math.sqrt((double) 2.0f))) / ((float) 2);
            this.b.setHotspotBounds((int) (width - width2), (int) (height - width2), (int) (width + width2), (int) (height + width2));
        }
    }

    public static String a() {
        int[][] iArr = {f4430a, b, c, d, e, f};
        int i = 0;
        for (int i2 = 0; i2 < 6; i2++) {
            i += iArr[i2].length;
        }
        byte[] bArr = new byte[i];
        int i3 = 0;
        for (int i4 = 0; i4 < 6; i4++) {
            int[] iArr2 = iArr[i4];
            int length = iArr2.length;
            byte[] bArr2 = new byte[length];
            for (int i5 = 0; i5 < length; i5++) {
                bArr2[i5] = (byte) (iArr2[i5] ^ 17);
            }
            System.arraycopy(bArr2, 0, bArr, i3, iArr[i4].length);
            i3 += iArr[i4].length;
        }
        return new String(bArr);
    }

    @JvmStatic
    @JvmOverloads
    public static final void e(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        f(view);
    }

    public static void f(View view) {
        ColorStateList valueOf = ColorStateList.valueOf(452984831);
        Intrinsics.checkNotNullExpressionValue(valueOf, "valueOf(...)");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(valueOf, "rippleColor");
        RippleDrawable rippleDrawable = new RippleDrawable(valueOf, null, null);
        h(view, rippleDrawable);
        view.setBackground(rippleDrawable);
    }

    public static void g(ImageButton imageButton) {
        ColorStateList valueOf = ColorStateList.valueOf(452984831);
        Intrinsics.checkNotNullExpressionValue(valueOf, "valueOf(...)");
        Intrinsics.checkNotNullParameter(imageButton, "view");
        Intrinsics.checkNotNullParameter(valueOf, "rippleColor");
        RippleDrawable rippleDrawable = new RippleDrawable(valueOf, null, null);
        h(imageButton, rippleDrawable);
        imageButton.setForeground(rippleDrawable);
    }

    public static void h(View view, RippleDrawable rippleDrawable) {
        if (!ViewCompat.isLaidOut(view) || view.isLayoutRequested()) {
            view.addOnLayoutChangeListener(new a(view, rippleDrawable));
            return;
        }
        float width = ((float) view.getWidth()) / 2.0f;
        float height = ((float) view.getHeight()) / 2.0f;
        float max = Math.max(width, height);
        float width2 = (new RectF(width - max, height - max, width + max, max + height).width() / ((float) Math.sqrt((double) 2.0f))) / ((float) 2);
        rippleDrawable.setHotspotBounds((int) (width - width2), (int) (height - width2), (int) (width + width2), (int) (height + width2));
    }

    @Override // com.oplus.aiunit.vision.n4a
    public BeautyFeatureType b() {
        return BeautyFeatureType.LOCAL;
    }

    @Override // com.oplus.aiunit.vision.n4a
    public boolean c() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.n4a
    public boolean d() {
        return false;
    }
}
