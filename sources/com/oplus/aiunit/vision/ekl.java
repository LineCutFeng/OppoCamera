package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import com.oplus.gallery.framework.abilities.map.IMapAbility;
import com.oplus.gallery.framework.app.GalleryApplication;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SupportTypeHelper.kt */
/* loaded from: classes8.dex */
public final class ekl {

    /* renamed from: a  reason: collision with root package name */
    public static final Lazy f3730a = LazyKt.lazy(c.INSTANCE);
    public static final Lazy b = LazyKt.lazy(d.INSTANCE);
    public static final Lazy c = LazyKt.lazy(a.INSTANCE);
    public static final Lazy d = LazyKt.lazy(b.INSTANCE);

    /* compiled from: SupportTypeHelper.kt */
    @SourceDebugExtension({"SMAP\nSupportTypeHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SupportTypeHelper.kt\ncom/oplus/gallery/albumsetpage/base/util/SupportTypeHelper$isSupportDOLBY$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,75:1\n1#2:76\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<Boolean> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z = false;
            if (bq4.e("is_support_dolby_decode", false, 6) && bq4.e("is_support_dolby_encode", false, 6)) {
                z = true;
            }
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: SupportTypeHelper.kt */
    @SourceDebugExtension({"SMAP\nSupportTypeHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SupportTypeHelper.kt\ncom/oplus/gallery/albumsetpage/base/util/SupportTypeHelper$isSupportMap$2\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,75:1\n29#2:76\n81#3:77\n*S KotlinDebug\n*F\n+ 1 SupportTypeHelper.kt\ncom/oplus/gallery/albumsetpage/base/util/SupportTypeHelper$isSupportMap$2\n*L\n51#1:76\n51#1:77\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<Boolean> {
        public static final b INSTANCE = new b();

        /* compiled from: SupportTypeHelper.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ boolean $result;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(boolean z) {
                super(0);
                this.$result = z;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "SupportTypeHelper isSupportMap " + this.$result;
            }
        }

        public b() {
            super(0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Throwable] */
        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean T7;
            Context context = zt4.f13129a;
            th = 0;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = th;
            }
            Context applicationContext = context.getApplicationContext();
            GalleryApplication galleryApplication = applicationContext instanceof GalleryApplication ? (GalleryApplication) applicationContext : th;
            IMapAbility iMapAbility = (IMapAbility) (galleryApplication != null ? galleryApplication.a(IMapAbility.class) : th);
            if (iMapAbility != null) {
                try {
                    T7 = iMapAbility.T7();
                } finally {
                    try {
                        throw th;
                    } finally {
                    }
                }
            } else {
                T7 = false;
            }
            kg8.c("SupportTypeHelper", 3, new a(T7));
            return Boolean.valueOf(T7);
        }
    }

    /* compiled from: SupportTypeHelper.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<Boolean> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("feature_is_support_olive", false, 6));
        }
    }

    /* compiled from: SupportTypeHelper.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<Boolean> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("feature_is_support_portraitblur", false, 6));
        }
    }

    @JvmStatic
    public static final Bundle a(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        if (!((Boolean) f3730a.getValue()).booleanValue()) {
            bundle.putBoolean("unsupportOlive", true);
        }
        if (!((Boolean) b.getValue()).booleanValue()) {
            bundle.putBoolean("unsupportPortraitBlur", true);
        }
        if (!((Boolean) c.getValue()).booleanValue()) {
            bundle.putBoolean("unsupportDolby", true);
        }
        return bundle;
    }

    public static boolean b() {
        return ((Boolean) d.getValue()).booleanValue();
    }
}
