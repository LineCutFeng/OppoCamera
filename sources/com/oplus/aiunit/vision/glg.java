package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.Size;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import com.coui.appcompat.darkmode.COUIDarkModeUtil;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.gallery.basebiz.transition.PhotoBackgroundDrawable;
import com.oplus.gallery.basebiz.transition.PhotoPageTransitionManager;
import com.oplus.gallery.basebiz.transition.TransitionAnimStrategy;
import com.oplus.gallery.basebiz.transition.a;
import com.oplus.gallery.basebiz.transition.q;
import com.oplus.gallery.basebiz.transition.widget.PhotoClipBoundTransitionView;
import com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment;
import com.oplus.gallery.business_lib.R$color;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoPagePreTransitionController.kt */
@SourceDebugExtension({"SMAP\nPhotoPagePreTransitionController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoPagePreTransitionController.kt\ncom/oplus/gallery/business_lib/transition/PhotoPagePreTransitionController\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,272:1\n29#2:273\n29#2:275\n81#3:274\n81#3:276\n*S KotlinDebug\n*F\n+ 1 PhotoPagePreTransitionController.kt\ncom/oplus/gallery/business_lib/transition/PhotoPagePreTransitionController\n*L\n183#1:273\n202#1:275\n183#1:274\n202#1:276\n*E\n"})
/* loaded from: classes8.dex */
public final class glg {
    public static PhotoPageTransitionManager a(TemplateFragment templateFragment, PhotoClipBoundTransitionView photoClipBoundTransitionView, View view, Function0 function0) {
        TransitionAnimStrategy transitionAnimStrategy;
        PhotoBackgroundDrawable photoBackgroundDrawable;
        Intrinsics.checkNotNullParameter(templateFragment, "pageInstance");
        Intrinsics.checkNotNullParameter(photoClipBoundTransitionView, "preTransition");
        Intrinsics.checkNotNullParameter(view, TtmlNode.RUBY_CONTAINER);
        Intrinsics.checkNotNullParameter(function0, "transitionRegion");
        if (((Boolean) dvm.f3441a.getValue()).booleanValue()) {
            transitionAnimStrategy = TransitionAnimStrategy.RENDER;
        } else {
            transitionAnimStrategy = TransitionAnimStrategy.NORMAL;
        }
        evh evh = new evh(photoClipBoundTransitionView, transitionAnimStrategy);
        pj1 pj1 = new pj1(view, transitionAnimStrategy);
        Drawable background = view.getBackground();
        if (background instanceof PhotoBackgroundDrawable) {
            photoBackgroundDrawable = (PhotoBackgroundDrawable) background;
        } else {
            photoBackgroundDrawable = null;
        }
        if (photoBackgroundDrawable != null) {
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            photoBackgroundDrawable.setForegroundColor(d(context));
        }
        PhotoPageTransitionManager photoPageTransitionManager = new PhotoPageTransitionManager(templateFragment, evh, pj1, function0, new glh());
        flg flg = new flg(pj1, templateFragment, new elg(photoClipBoundTransitionView), evh);
        Intrinsics.checkNotNullParameter(flg, "listener");
        photoPageTransitionManager.e.y(new q(flg, photoPageTransitionManager));
        return photoPageTransitionManager;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX DEBUG: Type inference failed for r9v4. Raw type applied. Possible types: T */
    /* JADX DEBUG: Type inference failed for r0v14. Raw type applied. Possible types: T */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r4v1, types: [com.oplus.aiunit.vision.f5m] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x00a6  */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x010c  */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.oplus.aiunit.vision.f5m b(android.content.Context r20, com.oplus.aiunit.vision.fue r21) {
        /*
        // Method dump skipped, instructions count: 285
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.glg.b(android.content.Context, com.oplus.aiunit.vision.fue):com.oplus.aiunit.vision.f5m");
    }

    public static Rect c(FragmentActivity fragmentActivity, f5m f5m, qlc qlc) {
        float f;
        Intrinsics.checkNotNullParameter(fragmentActivity, "activity");
        Intrinsics.checkNotNullParameter(f5m, "thumbnail");
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        Point f2 = ogj.f(fragmentActivity);
        Size size = new Size(f2.x, f2.y);
        Size size2 = new Size(f5m.getIntrinsicWidth(), f5m.getIntrinsicHeight());
        String H = qlc.H();
        Intrinsics.checkNotNullExpressionValue(H, "getMimeType(...)");
        fvm fvm = new fvm(size2, H, null, new Bundle());
        cy0 a2 = dy0.a(size2, size);
        new nxg().d(fvm, a2);
        int width = size.getWidth() / 2;
        int height = size.getHeight() / 2;
        Function0<Float> function0 = a2.g;
        Size size3 = fvm.f4302a;
        if (function0 != null) {
            f = function0.invoke().floatValue();
        } else {
            f = oya.j((float) size3.getWidth(), (float) size3.getHeight(), (float) size.getWidth(), (float) size.getHeight(), 2);
        }
        float f3 = (float) 2;
        int x = tgc.x((((float) size3.getWidth()) * f) / f3) + 1;
        int x2 = tgc.x((((float) size3.getHeight()) * f) / f3) + 1;
        return new Rect(width - x, height - x2, width + x, height + x2);
    }

    public static int d(Context context) {
        int i;
        boolean z = false;
        boolean e = bq4.e("feature_is_support_photo_page_light_theme", false, 6);
        if (!COUIDarkModeUtil.isNightMode(context) && e) {
            z = true;
        }
        if (z) {
            i = R$color.photopage_background_light;
        } else {
            i = R$color.photopage_background;
        }
        return ContextCompat.getColor(context, i);
    }

    public static void e(Context context, tlh tlh, Function0 function0, PhotoPageTransitionManager photoPageTransitionManager) {
        int i;
        wy4 wy4;
        int i2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tlh, "startInfo");
        Intrinsics.checkNotNullParameter(function0, "transitionRegion");
        Intrinsics.checkNotNullParameter(photoPageTransitionManager, "transitionManager");
        Bundle bundle = tlh.b;
        bundle.putBoolean("has_pre_transition", true);
        int d = d(context);
        f8b f8b = new f8b(context, d, d);
        Intent intent = tlh.f10406a;
        tum a2 = f8b.a(intent, bundle);
        Intrinsics.checkNotNullParameter(intent, Constants.MessagerConstants.INTENT_KEY);
        a aVar = photoPageTransitionManager.e;
        aVar.setIntent(intent);
        Intrinsics.checkNotNullParameter(a2, "transition");
        aVar.f(a2);
        int i3 = 0;
        qlc qlc = tlh.c;
        if (qlc != null) {
            i = vlc.g(qlc);
        } else {
            i = 0;
        }
        aVar.x(i);
        Rect rect = (Rect) ArraysKt.firstOrNull(a2.g.b().c);
        if (qlc != null) {
            if (rect != null) {
                i2 = rect.width();
            } else {
                i2 = 0;
            }
            if (rect != null) {
                i3 = rect.height();
            }
            wy4 = vlc.a(i2, qlc, i3);
        } else {
            wy4 = null;
        }
        aVar.o(wy4);
        Drawable drawable = tlh.d;
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        aVar.r(drawable);
        photoPageTransitionManager.f = PhotoPageTransitionManager.a.INIT;
        aVar.z();
        photoPageTransitionManager.e(function0, drawable);
    }
}
