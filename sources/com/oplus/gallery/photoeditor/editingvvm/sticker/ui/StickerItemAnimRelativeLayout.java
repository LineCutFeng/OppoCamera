package com.oplus.gallery.photoeditor.editingvvm.sticker.ui;

import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.oplus.aiunit.vision.bt7;
import com.oplus.aiunit.vision.kg6;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.krj;
import com.oplus.aiunit.vision.xs7;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: StickerItemAnimRelativeLayout.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002J\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003J\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016R\u001b\u0010\u0010\u001a\u00020\u000b8BX\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/sticker/ui/StickerItemAnimRelativeLayout;", "Landroid/widget/RelativeLayout;", "Lcom/oplus/aiunit/vision/krj;", "Lcom/oplus/gallery/photoeditor/editingvvm/sticker/ui/StickerIconView;", "getStickerIconView", "Landroid/widget/ImageView;", "getDeleteIconView", "", "selectedState", "", "setSelectedState", "Lcom/oplus/aiunit/vision/kg6;", "d", "Lkotlin/Lazy;", "getBorderAnimation", "()Lcom/oplus/aiunit/vision/kg6;", "borderAnimation", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class StickerItemAnimRelativeLayout extends RelativeLayout implements krj {

    /* renamed from: a  reason: collision with root package name */
    public final xs7 f15033a;
    public final StickerIconView b;
    public final ImageView c;
    public final Lazy d;

    /* compiled from: StickerItemAnimRelativeLayout.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<kg6> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final kg6 invoke() {
            return new kg6();
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public StickerItemAnimRelativeLayout(Context context) {
        this(context, null, 0, 14);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final kg6 getBorderAnimation() {
        return (kg6) this.d.getValue();
    }

    public final ImageView getDeleteIconView() {
        return this.c;
    }

    public final StickerIconView getStickerIconView() {
        return this.b;
    }

    @Override // android.view.View, com.oplus.aiunit.vision.krj
    public final boolean isSelected() {
        if (getBorderAnimation().e == 1) {
            return true;
        }
        return false;
    }

    @Override // android.view.View, android.view.ViewGroup
    public final void onDetachedFromWindow() {
        ValueAnimator valueAnimator;
        super.onDetachedFromWindow();
        getBorderAnimation().onViewRecycled(null);
        xs7 xs7 = this.f15033a;
        if (xs7 != null) {
            boolean z = true;
            xs7.u = true;
            ValueAnimator valueAnimator2 = xs7.c;
            if (valueAnimator2 == null || !valueAnimator2.isRunning()) {
                z = false;
            }
            if (z && (valueAnimator = xs7.c) != null) {
                valueAnimator.cancel();
            }
        }
        kg8.e("StickerItemAnimRelativeLayout", "onDetachedFromWindow: hashcode:" + hashCode(), null);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        xs7 xs7;
        if (!(motionEvent == null || (xs7 = this.f15033a) == null)) {
            bt7.c(xs7, motionEvent);
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.oplus.aiunit.vision.krj
    public void setSelectedState(int i) {
        getBorderAnimation().setSelectedState(i);
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public StickerItemAnimRelativeLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 12);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public StickerItemAnimRelativeLayout(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 8);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public StickerItemAnimRelativeLayout(android.content.Context r9, android.util.AttributeSet r10, int r11, int r12) {
        /*
            r8 = this;
            r0 = r12 & 2
            r1 = 0
            if (r0 == 0) goto L_0x0006
            r10 = r1
        L_0x0006:
            r0 = 4
            r12 = r12 & r0
            r2 = 0
            if (r12 == 0) goto L_0x000c
            r11 = r2
        L_0x000c:
            java.lang.String r12 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r12)
            r8.<init>(r9, r10, r11, r2)
            com.oplus.gallery.photoeditor.editingvvm.sticker.ui.StickerItemAnimRelativeLayout$a r10 = com.oplus.gallery.photoeditor.editingvvm.sticker.ui.StickerItemAnimRelativeLayout.a.INSTANCE
            kotlin.Lazy r10 = kotlin.LazyKt.lazy(r10)
            r8.d = r10
            android.content.res.Resources r10 = r9.getResources()
            int r11 = com.oplus.gallery.photoeditor.R$dimen.picture3d_sticker_grid_view_width
            int r10 = r10.getDimensionPixelSize(r11)
            android.content.res.Resources r11 = r9.getResources()
            int r12 = com.oplus.gallery.photoeditor.R$dimen.picture3d_sticker_grid_view_height
            int r11 = r11.getDimensionPixelSize(r12)
            android.widget.RelativeLayout$LayoutParams r12 = new android.widget.RelativeLayout$LayoutParams
            android.widget.RelativeLayout$LayoutParams r3 = new android.widget.RelativeLayout$LayoutParams
            r3.<init>(r10, r11)
            r12.<init>(r3)
            r10 = 13
            r12.addRule(r10)
            android.widget.RelativeLayout r10 = new android.widget.RelativeLayout
            r10.<init>(r9)
            android.content.res.Resources r11 = r9.getResources()
            int r3 = com.oplus.gallery.photoeditor.R$dimen.picture3d_sticker_grid_view_column_width
            int r11 = r11.getDimensionPixelSize(r3)
            android.content.res.Resources r3 = r9.getResources()
            int r4 = com.oplus.gallery.photoeditor.R$dimen.picture3d_sticker_grid_view_column_height
            int r3 = r3.getDimensionPixelSize(r4)
            android.content.res.Resources r4 = r9.getResources()
            int r5 = com.oplus.gallery.photoeditor.R$dimen.picture3d_sticker_grid_view_outline_radius
            int r4 = r4.getDimensionPixelSize(r5)
            com.oplus.gallery.photoeditor.editingvvm.sticker.ui.StickerIconView r5 = new com.oplus.gallery.photoeditor.editingvvm.sticker.ui.StickerIconView
            r5.<init>(r9)
            r8.b = r5
            int r6 = com.oplus.gallery.photoeditor.R$drawable.picture3d_sticker_item_selected_background
            android.graphics.drawable.Drawable r6 = androidx.appcompat.content.res.AppCompatResources.getDrawable(r9, r6)
            int r7 = com.oplus.gallery.photoeditor.R$drawable.picture3d_editor_menu_item_background
            android.graphics.drawable.Drawable r7 = androidx.appcompat.content.res.AppCompatResources.getDrawable(r9, r7)
            r5.setDrawable(r7)
            r5.setSelectedDrawable(r6)
            r5.setViewOutlineRadius(r4)
            android.graphics.Bitmap r1 = com.oplus.aiunit.vision.w52.n(r6, r1)
            r5.setDefaultThumbnail(r1)
            android.widget.RelativeLayout$LayoutParams r1 = new android.widget.RelativeLayout$LayoutParams
            r1.<init>(r11, r3)
            r11 = 12
            r1.addRule(r11)
            r10.addView(r5, r1)
            android.content.res.Resources r11 = r9.getResources()
            int r1 = com.oplus.gallery.photoeditor.R$dimen.picture3d_sticker_delete_icon_size
            int r11 = r11.getDimensionPixelSize(r1)
            android.content.res.Resources r3 = r9.getResources()
            int r1 = r3.getDimensionPixelSize(r1)
            android.widget.ImageView r3 = new android.widget.ImageView
            r3.<init>(r9)
            r8.c = r3
            int r4 = com.oplus.gallery.photoeditor.R$drawable.picture3d_editor_ic_ai_filter_delete
            android.graphics.drawable.Drawable r9 = androidx.appcompat.content.res.AppCompatResources.getDrawable(r9, r4)
            r3.setImageDrawable(r9)
            r3.setVisibility(r0)
            android.widget.RelativeLayout$LayoutParams r9 = new android.widget.RelativeLayout$LayoutParams
            r9.<init>(r11, r1)
            r11 = 21
            r9.addRule(r11)
            r10.addView(r3, r9)
            r8.addView(r10, r12)
            com.oplus.aiunit.vision.xs7 r9 = new com.oplus.aiunit.vision.xs7
            r9.<init>(r8, r2)
            r8.f15033a = r9
            r9.s = r2
            com.oplus.aiunit.vision.kg6 r9 = r8.getBorderAnimation()
            r9.b = r5
            com.oplus.aiunit.vision.kg6 r8 = r8.getBorderAnimation()
            r9 = 1
            r8.f6297a = r9
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.sticker.ui.StickerItemAnimRelativeLayout.<init>(android.content.Context, android.util.AttributeSet, int, int):void");
    }
}
