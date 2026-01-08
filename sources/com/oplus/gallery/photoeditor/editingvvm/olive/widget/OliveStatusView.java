package com.oplus.gallery.photoeditor.editingvvm.olive.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import androidx.annotation.DrawableRes;
import androidx.annotation.RawRes;
import com.oplus.anim.EffectiveAnimationView;
import com.oplus.gallery.standard_lib.ui.SuitableSizeTextView;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: OliveStatusView.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\b\u0018\u00002\u00020\u0001J\u0019\u0010\u0007\u001a\u00020\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\u00042\b\b\u0001\u0010\b\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\t\u0010\u0006J\u0017\u0010\u000f\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010H\u0016J\u0010\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0010H\u0016J\u000f\u0010\u0017\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0018H\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001f\u001a\u00020\u0018H\u0000¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/olive/widget/OliveStatusView;", "Landroid/widget/RelativeLayout;", "", "rawRes", "", "setAnimation$photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease", "(I)V", "setAnimation", "resId", "setImageResource$photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease", "setImageResource", "", "textInfo", "setText$photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease", "(Ljava/lang/String;)V", "setText", "", "enabled", "setEnabled", "selected", "setSelected", "getCurrentFrame$photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease", "()I", "getCurrentFrame", "", "progress", "setProgress$photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease", "(F)V", "setProgress", "getProgress$photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease", "()F", "getProgress", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nOliveStatusView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OliveStatusView.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/widget/OliveStatusView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,232:1\n1#2:233\n*E\n"})
/* loaded from: classes10.dex */
public final class OliveStatusView extends RelativeLayout {

    /* renamed from: a  reason: collision with root package name */
    public final EffectiveAnimationView f14917a;
    public boolean b;
    public final SuitableSizeTextView c;

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OliveStatusView(Context context) {
        this(context, null, 0, 14);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void a() {
        boolean z = this.b;
        EffectiveAnimationView effectiveAnimationView = this.f14917a;
        if (z) {
            effectiveAnimationView.cancelAnimation();
            effectiveAnimationView.removeAllAnimatorListeners();
        }
        effectiveAnimationView.setImageBitmap(null);
        effectiveAnimationView.setOnClickListener(null);
    }

    public final void b(int i, int i2) {
        if (this.b) {
            this.f14917a.setMinAndMaxFrame(i, i2);
        }
    }

    public final int getCurrentFrame$photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease() {
        if (this.b) {
            return this.f14917a.getFrame();
        }
        return 0;
    }

    public final float getProgress$photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease() {
        if (this.b) {
            return this.f14917a.getProgress();
        }
        return 0.0f;
    }

    public final void setAnimation$photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease(@RawRes int i) {
        this.b = true;
        this.f14917a.setAnimation(i);
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        this.f14917a.setEnabled(z);
        this.c.setEnabled(z);
        super.setEnabled(z);
    }

    public final void setImageResource$photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease(@DrawableRes int i) {
        this.b = false;
        this.f14917a.setImageResource(i);
    }

    public final void setProgress$photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease(float f) {
        if (this.b) {
            this.f14917a.setProgress(f);
        }
    }

    @Override // android.view.View
    public void setSelected(boolean z) {
        this.f14917a.setSelected(z);
    }

    public final void setText$photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease(String str) {
        Intrinsics.checkNotNullParameter(str, "textInfo");
        this.c.setText(str);
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OliveStatusView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 12);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OliveStatusView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 8);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public OliveStatusView(android.content.Context r4, android.util.AttributeSet r5, int r6, int r7) {
        /*
            r3 = this;
            r0 = r7 & 2
            if (r0 == 0) goto L_0x0005
            r5 = 0
        L_0x0005:
            r7 = r7 & 4
            r0 = 0
            if (r7 == 0) goto L_0x000b
            r6 = r0
        L_0x000b:
            java.lang.String r7 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r7)
            r3.<init>(r4, r5, r6, r0)
            android.view.LayoutInflater r6 = android.view.LayoutInflater.from(r4)
            int r7 = com.oplus.gallery.photoeditor.R$layout.olive_status_view
            r1 = 1
            android.view.View r6 = r6.inflate(r7, r3, r1)
            int r7 = com.oplus.gallery.photoeditor.R$id.status_image
            android.view.View r7 = r6.findViewById(r7)
            java.lang.String r1 = "findViewById(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r1)
            com.oplus.anim.EffectiveAnimationView r7 = (com.oplus.anim.EffectiveAnimationView) r7
            r3.f14917a = r7
            int r2 = com.oplus.gallery.photoeditor.R$id.status_text
            android.view.View r6 = r6.findViewById(r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r1)
            com.oplus.gallery.standard_lib.ui.SuitableSizeTextView r6 = (com.oplus.gallery.standard_lib.ui.SuitableSizeTextView) r6
            r3.c = r6
            int[] r1 = com.oplus.gallery.photoeditor.R$styleable.StatusView
            android.content.res.TypedArray r4 = r4.obtainStyledAttributes(r5, r1)
            java.lang.String r5 = "obtainStyledAttributes(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r5)
            int r5 = com.oplus.gallery.photoeditor.R$styleable.StatusView_anim_rawRes
            boolean r1 = r4.hasValue(r5)
            r3.b = r1
            if (r1 == 0) goto L_0x0056
            int r3 = r4.getResourceId(r5, r0)
            r7.setAnimation(r3)
        L_0x0056:
            int r3 = com.oplus.gallery.photoeditor.R$styleable.StatusView_status_drawable
            android.graphics.drawable.Drawable r3 = r4.getDrawable(r3)
            if (r3 == 0) goto L_0x0061
            r7.setImageDrawable(r3)
        L_0x0061:
            int r3 = com.oplus.gallery.photoeditor.R$styleable.StatusView_status_text
            java.lang.String r3 = r4.getString(r3)
            if (r3 == 0) goto L_0x006c
            r6.setText(r3)
        L_0x006c:
            r4.recycle()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.olive.widget.OliveStatusView.<init>(android.content.Context, android.util.AttributeSet, int, int):void");
    }
}
