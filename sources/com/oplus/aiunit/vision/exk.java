package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.core.content.ContextCompat;
import com.oplus.gallery.basebiz.R$array;
import com.oplus.gallery.basebiz.R$drawable;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.StringCompanionObject;

/* compiled from: SlotOverlayHelper.kt */
/* loaded from: classes8.dex */
public final class exk {

    /* renamed from: a  reason: collision with root package name */
    public static final String[] f3887a;
    public static final Lazy b;
    public static final Lazy c;
    public static final Lazy d;
    public static final Lazy e;

    /* compiled from: SlotOverlayHelper.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<Boolean> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("feature_is_support_ai_id_photo", false, 6));
        }
    }

    /* compiled from: SlotOverlayHelper.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<Boolean> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("feature_is_support_olive", false, 6));
        }
    }

    /* compiled from: SlotOverlayHelper.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<Boolean> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("feature_is_support_portraitblur", false, 6));
        }
    }

    /* compiled from: SlotOverlayHelper.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<Boolean> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("feature_is_support_super_text_v2", false, 6));
        }
    }

    static {
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        String[] stringArray = context.getResources().getStringArray(R$array.base_slot_view_cover_video_duration);
        Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
        f3887a = stringArray;
        b = LazyKt.lazy(a.INSTANCE);
        c = LazyKt.lazy(d.INSTANCE);
        d = LazyKt.lazy(c.INSTANCE);
        e = LazyKt.lazy(b.INSTANCE);
    }

    public static long a(qlc qlc) {
        boolean z;
        Intrinsics.checkNotNullParameter(qlc, "<this>");
        long O = qlc.O(671100032);
        if ((128 & O) != 0) {
            return 1;
        }
        if ((536870912 & O) != 0) {
            return 14;
        }
        boolean z2 = false;
        if ((1048576 & O) == 0) {
            z = false;
        } else {
            z = ((Boolean) d.getValue()).booleanValue();
        }
        if (z) {
            return 11;
        }
        if (((Boolean) e.getValue()).booleanValue() && (O & 134217728) != 0) {
            z2 = true;
        }
        if (z2) {
            return 15;
        }
        return 0;
    }

    public static Drawable b(long j, Context context) {
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        if (j == 1) {
            i = R$drawable.base_ic_corner_bursts;
        } else if (j == 13) {
            i = R$drawable.base_icon_cloud;
        } else if (j == 14) {
            i = R$drawable.base_img_corner_panorama;
        } else if (j == 15) {
            i = R$drawable.base_icon_olive;
        } else {
            i = 0;
        }
        if (i != 0) {
            return ContextCompat.getDrawable(context, i);
        }
        return null;
    }

    public static String c(long j) {
        int[] A = uam.A(j);
        int i = A[0];
        String[] strArr = f3887a;
        Context context = null;
        if (i > 0) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            Context context2 = zt4.f13129a;
            if (context2 != null) {
                context = context2;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("context");
            }
            Locale a2 = xxb.a(context);
            String str = strArr[1];
            Intrinsics.checkNotNullExpressionValue(str, "get(...)");
            return dob.a(new Object[]{Integer.valueOf(A[0]), Integer.valueOf(A[1]), Integer.valueOf(A[2])}, 3, a2, str, "format(...)");
        }
        StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
        Context context3 = zt4.f13129a;
        if (context3 != null) {
            context = context3;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("context");
        }
        Locale a3 = xxb.a(context);
        String str2 = strArr[0];
        Intrinsics.checkNotNullExpressionValue(str2, "get(...)");
        return dob.a(new Object[]{Integer.valueOf(A[1]), Integer.valueOf(A[2])}, 2, a3, str2, "format(...)");
    }
}
