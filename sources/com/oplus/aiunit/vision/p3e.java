package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.framework.app.GalleryApplication;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: OliveThumbnailParser.kt */
@SourceDebugExtension({"SMAP\nOliveThumbnailParser.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OliveThumbnailParser.kt\ncom/oplus/gallery/pictureeditorpage/app/gifsynthesis/common/OliveThumbnailParser$cachingAbility$2\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,202:1\n29#2:203\n81#3:204\n*S KotlinDebug\n*F\n+ 1 OliveThumbnailParser.kt\ncom/oplus/gallery/pictureeditorpage/app/gifsynthesis/common/OliveThumbnailParser$cachingAbility$2\n*L\n62#1:203\n62#1:204\n*E\n"})
/* loaded from: classes10.dex */
public final class p3e extends Lambda implements Function0<g5a> {
    public static final p3e INSTANCE = new p3e();

    public p3e() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final g5a invoke() {
        Context context = zt4.f13129a;
        AutoCloseable autoCloseable = null;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        Context applicationContext = context.getApplicationContext();
        GalleryApplication galleryApplication = applicationContext instanceof GalleryApplication ? (GalleryApplication) applicationContext : null;
        if (galleryApplication != null) {
            autoCloseable = galleryApplication.a(g5a.class);
        }
        return (g5a) autoCloseable;
    }
}
