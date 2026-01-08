package com.oplus.gallery.videoeditorpage.video.business.track.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.graphics.Typeface;
import com.oplus.aiunit.vision.zt4;
import com.oplus.gallery.videoeditorpage.R$color;
import com.oplus.gallery.videoeditorpage.R$dimen;
import com.oplus.gallery.videoeditorpage.R$integer;
import com.oplus.gallery.videoeditorpage.R$string;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: VideoLabelDrawAttr.kt */
/* loaded from: classes11.dex */
public final class d {
    @JvmField
    public static final int d;
    @JvmField
    public static final Typeface e;
    @JvmField
    public static final float f;
    @JvmField
    public static final int g;

    /* renamed from: a  reason: collision with root package name */
    public final b f15830a;
    public final RectF b;
    public final a c;

    /* compiled from: VideoLabelDrawAttr.kt */
    /* loaded from: classes11.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final Bitmap f15831a;
        public final float b;
        public final float c;

        public a(Bitmap bitmap, float f, float f2) {
            this.f15831a = bitmap;
            this.b = f;
            this.c = f2;
        }
    }

    /* compiled from: VideoLabelDrawAttr.kt */
    /* loaded from: classes11.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public final String f15832a;
        public final float b;
        public final float c;
        public final float d;

        public b(float f, float f2, float f3, String str) {
            Intrinsics.checkNotNullParameter(str, "text");
            this.f15832a = str;
            this.b = f;
            this.c = f2;
            this.d = f3;
        }
    }

    static {
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        d = context.getResources().getColor(R$color.white, null);
        Context context2 = zt4.f13129a;
        if (context2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context2 = null;
        }
        Typeface create = Typeface.create(context2.getResources().getString(R$string.videoeditor_font_family_oppo_sans_4_0_sc), 0);
        Context context3 = zt4.f13129a;
        if (context3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context3 = null;
        }
        Typeface create2 = Typeface.create(create, context3.getResources().getInteger(R$integer.font_weight_600), false);
        Intrinsics.checkNotNullExpressionValue(create2, "create(...)");
        e = create2;
        Context context4 = zt4.f13129a;
        if (context4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context4 = null;
        }
        f = (float) context4.getResources().getDimensionPixelSize(R$dimen.dp_1);
        Context context5 = zt4.f13129a;
        if (context5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context5 = null;
        }
        g = context5.getResources().getColor(R$color.black_50, null);
    }

    public d(b bVar, RectF rectF, a aVar) {
        Intrinsics.checkNotNullParameter(bVar, "labelTextAttr");
        Intrinsics.checkNotNullParameter(rectF, "bgRectF");
        this.f15830a = bVar;
        this.b = rectF;
        this.c = aVar;
    }
}
