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
public final class rg9 extends c {
    public final String b = "GuideDialogDeReflection";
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

    public rg9(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(R$string.title_ai_repair_deReflection);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.c = string;
        Drawable drawable = AppCompatResources.getDrawable(context, R$drawable.photopage_ic_dereflection);
        drawable = drawable == null ? b() : drawable;
        Intrinsics.checkNotNull(drawable);
        Drawable drawable2 = AppCompatResources.getDrawable(context, R$drawable.photopage_ic_dereflection_night);
        drawable2 = drawable2 == null ? b() : drawable2;
        Intrinsics.checkNotNull(drawable2);
        this.d = new Pair<>(drawable, drawable2);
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
