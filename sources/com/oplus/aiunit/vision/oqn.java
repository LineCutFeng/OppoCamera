package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.framework.app.GalleryApplication;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: WatermarkInterceptor.kt */
@SourceDebugExtension({"SMAP\nWatermarkInterceptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatermarkInterceptor.kt\ncom/oplus/gallery/basebiz/helper/function/restrict/WatermarkDownloadInterceptor\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,297:1\n29#2:298\n81#3:299\n*S KotlinDebug\n*F\n+ 1 WatermarkInterceptor.kt\ncom/oplus/gallery/basebiz/helper/function/restrict/WatermarkDownloadInterceptor\n*L\n250#1:298\n250#1:299\n*E\n"})
/* loaded from: classes8.dex */
public final class oqn implements hca<Bundle, Unit> {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f8172a;
    public final boolean b;
    public final Function1<NotificationAction, Unit> c;

    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.gallery.foundation.ui.notification.NotificationAction, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    public oqn(boolean z, boolean z2, Function1<? super NotificationAction, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "postNotificationAction");
        this.f8172a = z;
        this.b = z2;
        this.c = function1;
    }

    @Override // com.oplus.aiunit.vision.hca
    public final Unit a(zfi zfi) {
        Object obj;
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        Unit unit;
        Intrinsics.checkNotNullParameter(zfi, "chain");
        try {
            Result.Companion companion = Result.Companion;
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            Context applicationContext = context.getApplicationContext();
            if (applicationContext instanceof GalleryApplication) {
                galleryApplication = (GalleryApplication) applicationContext;
            } else {
                galleryApplication = null;
            }
            if (galleryApplication != null) {
                autoCloseable = galleryApplication.a(ika.class);
            } else {
                autoCloseable = null;
            }
            ika ika = (ika) autoCloseable;
            if (ika != null) {
                ika.o2(this.b, new nqn(zfi, this));
                Unit unit2 = Unit.INSTANCE;
                AutoCloseableKt.closeFinally(ika, null);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            obj = Result.m99constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r4 = Result.m102exceptionOrNullimpl(obj);
        if (r4 != null) {
            v83.f("[intercept] downloadResourceFiles error: ", r4, "WatermarkDownloadInterceptor", 3, null);
        }
        return Unit.INSTANCE;
    }

    @Override // com.oplus.aiunit.vision.hca
    public final void destroy() {
    }
}
