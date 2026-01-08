package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.RectF;
import android.util.SizeF;
import com.oplus.gallery.videoeditorpage.R$dimen;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: UiConfigManager.kt */
/* loaded from: classes11.dex */
public final class v3n {

    /* renamed from: a  reason: collision with root package name */
    public static final Lazy f11090a = LazyKt.lazy(a.INSTANCE);
    public static final boolean b = true;
    public static final boolean c = true;

    /* compiled from: UiConfigManager.kt */
    /* loaded from: classes11.dex */
    public static final class a extends Lambda implements Function0<SizeF> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final SizeF invoke() {
            return new SizeF(v3n.a().getResources().getDimension(R$dimen.editor_transform_min_content_width), v3n.a().getResources().getDimension(R$dimen.editor_transform_min_content_height));
        }
    }

    public static Context a() {
        Context context = zt4.f13129a;
        if (context != null) {
            return context;
        }
        Intrinsics.throwUninitializedPropertyAccessException("context");
        return null;
    }

    public static RectF b(boolean z, boolean z2) {
        float f;
        int i;
        if (z2) {
            f = a().getResources().getDimension(R$dimen.videoeditor_preview_area_horizontal_margin);
        } else {
            f = 0.0f;
        }
        Resources resources = a().getResources();
        if (z) {
            i = R$dimen.videoeditor_preview_area_top_margin_with_action_bar;
        } else {
            i = R$dimen.videoeditor_preview_area_top_margin;
        }
        return new RectF(f, resources.getDimension(i), f, a().getResources().getDimension(R$dimen.videoeditor_preview_area_bottom_margin));
    }
}
