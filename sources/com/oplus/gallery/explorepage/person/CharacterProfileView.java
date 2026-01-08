package com.oplus.gallery.explorepage.person;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.core.graphics.ColorUtils;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.theme.COUIThemeUtils;
import com.oplus.gallery.foundation.ui.R$attr;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CharacterProfileView.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tJ\u0010\u0010\r\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u000bJ\u000e\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u000bJ\u000e\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0006R\u001b\u0010\u0017\u001a\u00020\u00128BX\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R*\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00188\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR*\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00188\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b \u0010\u001a\u001a\u0004\b!\u0010\u001c\"\u0004\b\"\u0010\u001eR*\u0010'\u001a\u00020\u00022\u0006\u0010$\u001a\u00020\u00028\u0006@FX\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*¨\u0006+"}, d2 = {"Lcom/oplus/gallery/explorepage/person/CharacterProfileView;", "Landroid/widget/LinearLayout;", "", "editMode", "", "setProfileForegroundState", "", "titleRes", "setTitle", "", "title", "Landroid/graphics/drawable/Drawable;", "profileDrawable", "setProfileDrawable", "drawable", "setProfileBackground", "colorId", "setProfileBackgroundColor", "Landroid/graphics/drawable/ColorDrawable;", "c", "Lkotlin/Lazy;", "getAshingMask", "()Landroid/graphics/drawable/ColorDrawable;", "ashingMask", "Lkotlin/Function0;", "d", "Lkotlin/jvm/functions/Function0;", "getProfileClickCallback", "()Lkotlin/jvm/functions/Function0;", "setProfileClickCallback", "(Lkotlin/jvm/functions/Function0;)V", "profileClickCallback", "e", "getTitleClickCallback", "setTitleClickCallback", "titleClickCallback", "value", "f", "Z", "isEditMode", "()Z", "setEditMode", "(Z)V", "explorepage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class CharacterProfileView extends LinearLayout {
    public static final /* synthetic */ int g = 0;

    /* renamed from: a  reason: collision with root package name */
    public final ImageView f13932a;
    public final COUIButton b;
    public final Lazy c;
    public Function0<Unit> d;
    public Function0<Unit> e;
    public boolean f;

    /* compiled from: CharacterProfileView.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<ColorDrawable> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context) {
            super(0);
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ColorDrawable invoke() {
            return new ColorDrawable(ColorUtils.setAlphaComponent(COUIThemeUtils.getThemeAttrColor(this.$context, R$attr.gColorBackgroundWithCard), 178));
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CharacterProfileView(Context context) {
        this(context, null, 0, 14);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final ColorDrawable getAshingMask() {
        return (ColorDrawable) this.c.getValue();
    }

    private final void setProfileForegroundState(boolean z) {
        ColorDrawable colorDrawable;
        this.f13932a.setEnabled(!z);
        if (z) {
            colorDrawable = getAshingMask();
        } else {
            colorDrawable = null;
        }
        setForeground(colorDrawable);
    }

    public final Function0<Unit> getProfileClickCallback() {
        return this.d;
    }

    public final Function0<Unit> getTitleClickCallback() {
        return this.e;
    }

    public final void setEditMode(boolean z) {
        if (this.f != z) {
            this.f = z;
            setProfileForegroundState(z);
        }
    }

    public final void setProfileBackground(Drawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        this.f13932a.setBackground(drawable);
    }

    public final void setProfileBackgroundColor(int i) {
        this.f13932a.setBackgroundColor(i);
    }

    public final void setProfileClickCallback(Function0<Unit> function0) {
        this.d = function0;
    }

    public final void setProfileDrawable(Drawable drawable) {
        this.f13932a.setImageDrawable(drawable);
    }

    public final void setTitle(int i) {
        this.b.setText(i);
    }

    public final void setTitleClickCallback(Function0<Unit> function0) {
        this.e = function0;
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CharacterProfileView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 12);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void setTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "title");
        this.b.setText(str);
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CharacterProfileView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 8);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public CharacterProfileView(android.content.Context r3, android.util.AttributeSet r4, int r5, int r6) {
        /*
            r2 = this;
            r0 = r6 & 2
            r1 = 0
            if (r0 == 0) goto L_0x0006
            r4 = r1
        L_0x0006:
            r6 = r6 & 4
            r0 = 0
            if (r6 == 0) goto L_0x000c
            r5 = r0
        L_0x000c:
            java.lang.String r6 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r6)
            r2.<init>(r3, r4, r5, r0)
            com.oplus.gallery.explorepage.person.CharacterProfileView$a r4 = new com.oplus.gallery.explorepage.person.CharacterProfileView$a
            r4.<init>(r3)
            kotlin.Lazy r3 = kotlin.LazyKt.lazy(r4)
            r2.c = r3
            r3 = 1
            r2.setOrientation(r3)
            android.content.Context r4 = r2.getContext()
            android.view.LayoutInflater r4 = android.view.LayoutInflater.from(r4)
            int r5 = com.oplus.gallery.basebiz.R$layout.main_character_album_profile_layout
            r4.inflate(r5, r2, r3)
            int r4 = com.oplus.gallery.basebiz.R$id.person_album_header_cover
            android.view.View r4 = r2.findViewById(r4)
            java.lang.String r5 = "findViewById(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r5)
            android.widget.ImageView r4 = (android.widget.ImageView) r4
            r2.f13932a = r4
            int r4 = com.oplus.gallery.basebiz.R$id.person_album_header_cover_container
            android.view.View r4 = r2.findViewById(r4)
            com.oplus.aiunit.vision.yg4 r5 = new com.oplus.aiunit.vision.yg4
            r5.<init>(r2, r3)
            r4.setOnClickListener(r5)
            com.coui.appcompat.pressfeedback.COUIPressFeedbackHelper r5 = new com.coui.appcompat.pressfeedback.COUIPressFeedbackHelper
            r5.<init>(r4, r0)
            com.oplus.aiunit.vision.bt7.a(r1, r4, r5)
            int r4 = com.oplus.gallery.basebiz.R$id.person_album_header_person_name
            android.view.View r4 = r2.findViewById(r4)
            r5 = r4
            com.coui.appcompat.button.COUIButton r5 = (com.coui.appcompat.button.COUIButton) r5
            com.oplus.aiunit.vision.zg4 r6 = new com.oplus.aiunit.vision.zg4
            r6.<init>(r2, r3)
            r5.setOnClickListener(r6)
            java.lang.String r3 = "apply(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r3)
            r2.b = r5
            r2.setProfileForegroundState(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.explorepage.person.CharacterProfileView.<init>(android.content.Context, android.util.AttributeSet, int, int):void");
    }
}
