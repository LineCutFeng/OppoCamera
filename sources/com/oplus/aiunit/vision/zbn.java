package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.framework.app.GalleryApplication;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: VideoAutoPlayHelper.kt */
@SourceDebugExtension({"SMAP\nVideoAutoPlayHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoAutoPlayHelper.kt\ncom/oplus/gallery/business_lib/helper/VideoAutoPlayHelper\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,69:1\n29#2:70\n81#3:71\n*S KotlinDebug\n*F\n+ 1 VideoAutoPlayHelper.kt\ncom/oplus/gallery/business_lib/helper/VideoAutoPlayHelper\n*L\n57#1:70\n57#1:71\n*E\n"})
/* loaded from: classes8.dex */
public final class zbn {

    /* renamed from: a  reason: collision with root package name */
    public static final Lazy f12926a = LazyKt.lazy(b.INSTANCE);
    public static boolean b = a();

    /* compiled from: VideoAutoPlayHelper.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z) {
            super(0);
            this.$it = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getAutoPlayFromSP] isVideoAutoPlay=" + this.$it;
        }
    }

    /* compiled from: VideoAutoPlayHelper.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<Boolean> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("video_auto_play_default_value", true, 4));
        }
    }

    public static boolean a() {
        boolean d = bq4.d("video_auto_play", ((Boolean) f12926a.getValue()).booleanValue(), true);
        kg8.i("VideoAutoPlayHelper", new a(d), 2);
        return d;
    }

    public static boolean b() {
        boolean a2 = a();
        if (b != a2) {
            b = a2;
        }
        return a2;
    }

    /* JADX INFO: finally extract failed */
    public static void c(boolean z) {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        if (z != b) {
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
                autoCloseable = galleryApplication.a(yla.class);
            } else {
                autoCloseable = null;
            }
            try {
                yla yla = (yla) autoCloseable;
                if (yla != null) {
                    yla.N3(z);
                    Unit unit = Unit.INSTANCE;
                }
                AutoCloseableKt.closeFinally(autoCloseable, null);
                kg8.i("VideoAutoPlayHelper", new acn(z), 2);
                b = z;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AutoCloseableKt.closeFinally(autoCloseable, th);
                    throw th2;
                }
            }
        }
    }
}
