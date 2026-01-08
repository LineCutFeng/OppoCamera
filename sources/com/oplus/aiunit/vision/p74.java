package com.oplus.aiunit.vision;

import android.app.Application;
import android.content.Context;
import com.oplus.aiunit.vision.g5a;
import com.oplus.gallery.framework.app.GalleryApplication;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CollageCacheManager.kt */
@SourceDebugExtension({"SMAP\nCollageCacheManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CollageCacheManager.kt\ncom/oplus/gallery/collagepage/cache/CollageCacheManager\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,186:1\n29#2:187\n29#2:189\n29#2:191\n29#2:193\n29#2:195\n29#2:197\n29#2:199\n29#2:201\n29#2:203\n81#3:188\n81#3:190\n81#3:192\n81#3:194\n81#3:196\n81#3:198\n81#3:200\n81#3:202\n81#3:204\n*S KotlinDebug\n*F\n+ 1 CollageCacheManager.kt\ncom/oplus/gallery/collagepage/cache/CollageCacheManager\n*L\n49#1:187\n65#1:189\n81#1:191\n97#1:193\n111#1:195\n121#1:197\n131#1:199\n141#1:201\n150#1:203\n49#1:188\n65#1:190\n81#1:192\n97#1:194\n111#1:196\n121#1:198\n131#1:200\n141#1:202\n150#1:204\n*E\n"})
/* loaded from: classes8.dex */
public final class p74 {

    /* renamed from: a  reason: collision with root package name */
    public final Context f8367a;
    public uu2 b;
    public uu2 c;
    public uu2 d;
    public uu2 e;
    public final Object f = new Object();
    public final Object g = new Object();
    public final Object h = new Object();
    public final Object i = new Object();

    /* compiled from: CollageCacheManager.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "createOrFindPopoutCache: get ICachingAbility failed.";
        }
    }

    /* compiled from: CollageCacheManager.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "createOrFindExtractCache: get ICachingAbility failed.";
        }
    }

    /* compiled from: CollageCacheManager.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "createOrFindPopoutCache: get ICachingAbility failed.";
        }
    }

    /* compiled from: CollageCacheManager.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "createOrFindTransformCodeCache: get ICachingAbility failed.";
        }
    }

    public p74(Application application) {
        Intrinsics.checkNotNullParameter(application, "context");
        this.f8367a = application;
    }

    public final uu2 a() {
        uu2 uu2;
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        g5a.d P5;
        synchronized (this.f) {
            if (this.b == null) {
                Context applicationContext = this.f8367a.getApplicationContext();
                uu2 uu22 = null;
                if (applicationContext instanceof GalleryApplication) {
                    galleryApplication = (GalleryApplication) applicationContext;
                } else {
                    galleryApplication = null;
                }
                if (galleryApplication != null) {
                    autoCloseable = galleryApplication.a(g5a.class);
                } else {
                    autoCloseable = null;
                }
                g5a g5a = (g5a) autoCloseable;
                if (!(g5a == null || (P5 = g5a.P5()) == null)) {
                    uu22 = P5.b("collage_export");
                }
                this.b = uu22;
                if (uu22 == null) {
                    kg8.c("CollageCacheManager", 3, a.INSTANCE);
                    Unit unit = Unit.INSTANCE;
                }
            }
            uu2 = this.b;
        }
        return uu2;
    }

    public final uu2 b() {
        uu2 uu2;
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        g5a.d P5;
        synchronized (this.i) {
            if (this.e == null) {
                Context applicationContext = this.f8367a.getApplicationContext();
                uu2 uu22 = null;
                if (applicationContext instanceof GalleryApplication) {
                    galleryApplication = (GalleryApplication) applicationContext;
                } else {
                    galleryApplication = null;
                }
                if (galleryApplication != null) {
                    autoCloseable = galleryApplication.a(g5a.class);
                } else {
                    autoCloseable = null;
                }
                g5a g5a = (g5a) autoCloseable;
                if (!(g5a == null || (P5 = g5a.P5()) == null)) {
                    uu22 = P5.b("collage_extract");
                }
                this.e = uu22;
                if (uu22 == null) {
                    kg8.c("CollageCacheManager", 3, b.INSTANCE);
                    Unit unit = Unit.INSTANCE;
                }
            }
            uu2 = this.e;
        }
        return uu2;
    }

    public final uu2 c() {
        uu2 uu2;
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        g5a.d P5;
        synchronized (this.h) {
            if (this.d == null) {
                Context applicationContext = this.f8367a.getApplicationContext();
                uu2 uu22 = null;
                if (applicationContext instanceof GalleryApplication) {
                    galleryApplication = (GalleryApplication) applicationContext;
                } else {
                    galleryApplication = null;
                }
                if (galleryApplication != null) {
                    autoCloseable = galleryApplication.a(g5a.class);
                } else {
                    autoCloseable = null;
                }
                g5a g5a = (g5a) autoCloseable;
                if (!(g5a == null || (P5 = g5a.P5()) == null)) {
                    uu22 = P5.b("collage_popout");
                }
                this.d = uu22;
                if (uu22 == null) {
                    kg8.c("CollageCacheManager", 3, c.INSTANCE);
                    Unit unit = Unit.INSTANCE;
                }
            }
            uu2 = this.d;
        }
        return uu2;
    }

    public final uu2 d() {
        uu2 uu2;
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        g5a.d P5;
        synchronized (this.g) {
            if (this.c == null) {
                Context applicationContext = this.f8367a.getApplicationContext();
                uu2 uu22 = null;
                if (applicationContext instanceof GalleryApplication) {
                    galleryApplication = (GalleryApplication) applicationContext;
                } else {
                    galleryApplication = null;
                }
                if (galleryApplication != null) {
                    autoCloseable = galleryApplication.a(g5a.class);
                } else {
                    autoCloseable = null;
                }
                g5a g5a = (g5a) autoCloseable;
                if (!(g5a == null || (P5 = g5a.P5()) == null)) {
                    uu22 = P5.b("collage_transform_code");
                }
                this.c = uu22;
                if (uu22 == null) {
                    kg8.c("CollageCacheManager", 3, d.INSTANCE);
                    Unit unit = Unit.INSTANCE;
                }
            }
            uu2 = this.c;
        }
        return uu2;
    }
}
