package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.framework.app.GalleryApplication;
import kotlin.Unit;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AIUnitModelDownloadInterceptor.kt */
@SourceDebugExtension({"SMAP\nAIUnitModelDownloadInterceptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIUnitModelDownloadInterceptor.kt\ncom/oplus/gallery/basebiz/uiflowinterceptor/aiunit/SceneNamePluginState\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,484:1\n29#2:485\n81#3:486\n*S KotlinDebug\n*F\n+ 1 AIUnitModelDownloadInterceptor.kt\ncom/oplus/gallery/basebiz/uiflowinterceptor/aiunit/SceneNamePluginState\n*L\n432#1:485\n432#1:486\n*E\n"})
/* loaded from: classes8.dex */
public final class ofj implements x1a {

    /* renamed from: a  reason: collision with root package name */
    public final ai f8029a;
    public final String b;
    public final String c;
    public final String d;
    public final String g;
    public final a e = new a(this);
    public final c f = new c(this);
    public final b h = b.INSTANCE;

    /* compiled from: AIUnitModelDownloadInterceptor.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<Boolean> {
        final /* synthetic */ ofj this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(ofj ofj) {
            super(0);
            this.this$0 = ofj;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e(this.this$0.b, false, 4));
        }
    }

    /* compiled from: AIUnitModelDownloadInterceptor.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<Boolean> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("is_aiunit_config_available", false, 6));
        }
    }

    /* compiled from: AIUnitModelDownloadInterceptor.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<Boolean> {
        final /* synthetic */ ofj this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(ofj ofj) {
            super(0);
            this.this$0 = ofj;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e(this.this$0.c, false, 4));
        }
    }

    public ofj(ai aiVar, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(aiVar, "pluginId");
        Intrinsics.checkNotNullParameter(str, "downloadableConfigID");
        Intrinsics.checkNotNullParameter(str2, "updatableConfigID");
        Intrinsics.checkNotNullParameter(str3, "updateTimeStampConfigId");
        this.f8029a = aiVar;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.g = str;
    }

    @Override // com.oplus.aiunit.vision.x1a
    public final String a() {
        return this.d;
    }

    @Override // com.oplus.aiunit.vision.x1a
    public final String b() {
        return this.g;
    }

    @Override // com.oplus.aiunit.vision.x1a
    public final Function0<Boolean> c() {
        return this.f;
    }

    @Override // com.oplus.aiunit.vision.x1a
    public final Function0<Boolean> d() {
        return this.e;
    }

    @Override // com.oplus.aiunit.vision.x1a
    public final Function0<Boolean> e() {
        return this.h;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ofj)) {
            return false;
        }
        ofj ofj = (ofj) obj;
        if (Intrinsics.areEqual(this.f8029a, ofj.f8029a) && Intrinsics.areEqual(this.b, ofj.b) && Intrinsics.areEqual(this.c, ofj.c) && Intrinsics.areEqual(this.d, ofj.d)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r0v7 */
    @Override // com.oplus.aiunit.vision.x1a
    public final void f(Context context) {
        GalleryApplication galleryApplication;
        Object obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Context applicationContext = context.getApplicationContext();
        Throwable th = null;
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = th;
        }
        if (galleryApplication != 0) {
            obj = galleryApplication.a(yla.class);
        } else {
            obj = th;
        }
        yla yla = (yla) obj;
        if (yla != null) {
            try {
                yla.U6(context, this.b, this.c, "is_aiunit_config_available");
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } finally {
                    AutoCloseableKt.closeFinally(yla, th2);
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.x1a
    public final ai g() {
        return this.f8029a;
    }

    public final int hashCode() {
        return this.d.hashCode() + nl.b(this.c, nl.b(this.b, this.f8029a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SceneNamePluginState(pluginId=");
        sb.append(this.f8029a);
        sb.append(", downloadableConfigID=");
        sb.append(this.b);
        sb.append(", updatableConfigID=");
        sb.append(this.c);
        sb.append(", updateTimeStampConfigId=");
        return q15.a(sb, this.d, ')');
    }
}
