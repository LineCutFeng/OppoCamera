package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.appcompat.content.res.AppCompatResources;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.photo_page.R$drawable;
import com.oplus.gallery.photo_page.ui.section.intelliRecommend.c;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: IntelliFuncGuideDialogBuilder.kt */
/* loaded from: classes9.dex */
public final class sg9 extends c {
    public final String b = "GuideDialogImageQualityEnhance";
    public final String c;
    public final Pair<? extends Drawable, ? extends Drawable> d;
    public final a e;

    /* compiled from: IntelliFuncGuideDialogBuilder.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
        }
    }

    public sg9(Context context) {
        int i;
        Pair<? extends Drawable, ? extends Drawable> pair;
        Intrinsics.checkNotNullParameter(context, "context");
        boolean e = bq4.e("is_realme_brand", false, 6);
        if (e) {
            i = R$string.realme_image_quality_enhance_title;
        } else {
            i = R$string.image_quality_enhance_title;
        }
        String string = context.getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.c = string;
        int i2 = R$drawable.photopage_ic_image_quality_enhance_realme;
        if (e) {
            Drawable drawable = AppCompatResources.getDrawable(context, i2);
            drawable = drawable == null ? b() : drawable;
            Drawable drawable2 = AppCompatResources.getDrawable(context, R$drawable.photopage_ic_image_quality_enhance_realme_night);
            pair = new Pair<>(drawable, drawable2 == null ? b() : drawable2);
        } else {
            Drawable drawable3 = AppCompatResources.getDrawable(context, R$drawable.photopage_ic_image_quality_enhance);
            drawable3 = drawable3 == null ? b() : drawable3;
            Drawable drawable4 = AppCompatResources.getDrawable(context, R$drawable.photopage_ic_image_quality_enhance_night);
            pair = new Pair<>(drawable3, drawable4 == null ? b() : drawable4);
        }
        this.d = pair;
        this.e = a.INSTANCE;
    }

    @Override // com.oplus.gallery.photo_page.ui.section.intelliRecommend.c
    public final Function0<Unit> a() {
        return this.e;
    }

    /* JADX DEBUG: Type inference failed for r0v1. Raw type applied. Possible types: kotlin.Pair<? extends android.graphics.drawable.Drawable, ? extends android.graphics.drawable.Drawable>, kotlin.Pair<android.graphics.drawable.Drawable, android.graphics.drawable.Drawable> */
    @Override // com.oplus.gallery.photo_page.ui.section.intelliRecommend.c
    public final Pair<Drawable, Drawable> c() {
        return this.d;
    }

    @Override // com.oplus.gallery.photo_page.ui.section.intelliRecommend.c
    public final String d() {
        return this.b;
    }

    @Override // com.oplus.gallery.photo_page.ui.section.intelliRecommend.c
    public final String e() {
        return this.c;
    }
}
