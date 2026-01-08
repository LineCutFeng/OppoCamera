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
@SourceDebugExtension({"SMAP\nAIUnitModelDownloadInterceptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIUnitModelDownloadInterceptor.kt\ncom/oplus/gallery/basebiz/uiflowinterceptor/aiunit/AIUnitPluginState\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,484:1\n29#2:485\n81#3:486\n*S KotlinDebug\n*F\n+ 1 AIUnitModelDownloadInterceptor.kt\ncom/oplus/gallery/basebiz/uiflowinterceptor/aiunit/AIUnitPluginState\n*L\n472#1:485\n472#1:486\n*E\n"})
/* loaded from: classes8.dex */
public final class bi implements x1a {

    /* renamed from: a  reason: collision with root package name */
    public final ai f2376a;
    public final String b;
    public final String c;
    public final a d = new a(this);
    public final c e = new c(this);
    public final b f = b.INSTANCE;
    public final String g;

    /* compiled from: AIUnitModelDownloadInterceptor.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<Boolean> {
        final /* synthetic */ bi this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(bi biVar) {
            super(0);
            this.this$0 = biVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z = false;
            if (bq4.f(this.this$0.b, 0) == 1) {
                z = true;
            }
            return Boolean.valueOf(z);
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
        final /* synthetic */ bi this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(bi biVar) {
            super(0);
            this.this$0 = biVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z = false;
            if (bq4.f(this.this$0.b, 0) == 2) {
                z = true;
            }
            return Boolean.valueOf(z);
        }
    }

    public bi(ai aiVar, String str, String str2) {
        Intrinsics.checkNotNullParameter(aiVar, "pluginId");
        Intrinsics.checkNotNullParameter(str, "downloadStateConfigId");
        Intrinsics.checkNotNullParameter(str2, "updateTimeStampConfigId");
        this.f2376a = aiVar;
        this.b = str;
        this.c = str2;
        this.g = str;
    }

    @Override // com.oplus.aiunit.vision.x1a
    public final String a() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.x1a
    public final String b() {
        return this.g;
    }

    @Override // com.oplus.aiunit.vision.x1a
    public final Function0<Boolean> c() {
        return this.e;
    }

    @Override // com.oplus.aiunit.vision.x1a
    public final Function0<Boolean> d() {
        return this.d;
    }

    @Override // com.oplus.aiunit.vision.x1a
    public final Function0<Boolean> e() {
        return this.f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bi)) {
            return false;
        }
        bi biVar = (bi) obj;
        if (Intrinsics.areEqual(this.f2376a, biVar.f2376a) && Intrinsics.areEqual(this.b, biVar.b) && Intrinsics.areEqual(this.c, biVar.c)) {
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
                yla.U6(context, this.b, "is_aiunit_config_available");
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
        return this.f2376a;
    }

    public final int hashCode() {
        return this.c.hashCode() + nl.b(this.b, this.f2376a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "AIUnitPluginState(id:" + this.f2376a + ", downloadable:" + this.d.invoke().booleanValue() + ", updatable:" + this.e.invoke().booleanValue() + ", stateValid:" + this.f.invoke().booleanValue() + ')';
    }
}
