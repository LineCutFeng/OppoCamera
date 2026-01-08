package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.framework.app.GalleryApplication;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: GifSynthesisToolsHelper.kt */
@SourceDebugExtension({"SMAP\nGifSynthesisToolsHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GifSynthesisToolsHelper.kt\ncom/oplus/gallery/business_lib/gifsynthesis/GifSynthesisToolsHelper\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,45:1\n81#2:46\n*S KotlinDebug\n*F\n+ 1 GifSynthesisToolsHelper.kt\ncom/oplus/gallery/business_lib/gifsynthesis/GifSynthesisToolsHelper\n*L\n38#1:46\n*E\n"})
/* loaded from: classes8.dex */
public final class d59 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Throwable] */
    @JvmStatic
    public static final boolean a() {
        GalleryApplication galleryApplication;
        h7a h7a;
        Context context = zt4.f13129a;
        th = 0;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = th;
        }
        if (context instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) context;
        } else {
            galleryApplication = th;
        }
        if (galleryApplication != null) {
            h7a = (h7a) galleryApplication.a(h7a.class);
        } else {
            h7a = th;
        }
        boolean z = false;
        if (h7a != null) {
            try {
                Boolean l6 = h7a.l6("feature_is_support_gif_synthesis", false);
                if (l6 != null) {
                    z = l6.booleanValue();
                }
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        } else {
            kg8.o("GifSynthesisToolsHelper", "getBoolean configAbility is null, configId:feature_is_support_gif_synthesis", th);
        }
        return z;
    }
}
