package com.oplus.aiunit.vision;

import android.graphics.Outline;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import androidx.annotation.ColorInt;
import com.oplus.gallery.photo_page.R$dimen;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ViewExt.kt */
@SourceDebugExtension({"SMAP\nViewExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewExt.kt\ncom/oplus/gallery/tools/ViewExtKt\n+ 2 ViewGroup.kt\nandroidx/core/view/ViewGroupKt\n*L\n1#1,92:1\n55#2,4:93\n55#2,4:97\n*S KotlinDebug\n*F\n+ 1 ViewExt.kt\ncom/oplus/gallery/tools/ViewExtKt\n*L\n74#1:93,4\n89#1:97,4\n*E\n"})
/* loaded from: classes10.dex */
public final class amn {

    /* compiled from: ViewExt.kt */
    /* loaded from: classes10.dex */
    public static final class a extends ViewOutlineProvider {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ View f1995a;

        public a(View view) {
            this.f1995a = view;
        }

        @Override // android.view.ViewOutlineProvider
        public final void getOutline(View view, Outline outline) {
            Intrinsics.checkNotNullParameter(outline, "outline");
            View view2 = this.f1995a;
            outline.setRoundRect(new Rect(0, 0, view2.getWidth(), view2.getHeight()), ((float) view2.getHeight()) / 2.0f);
        }
    }

    public static final void a(@ColorInt int i, View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setOutlineAmbientShadowColor(i);
        view.setElevation(view.getContext().getResources().getDimension(R$dimen.photopage_detail_view_dimen_10dp));
        view.setTranslationZ(view.getContext().getResources().getDimension(com.support.appcompat.R$dimen.support_shadow_size_level_two));
    }

    public static final void b(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setOutlineProvider(new a(view));
        view.setClipToOutline(true);
    }

    public static final void c(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (!(view instanceof ViewGroup)) {
            view.invalidate();
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            c(viewGroup.getChildAt(i));
        }
    }
}
