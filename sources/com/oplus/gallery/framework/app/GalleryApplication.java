package com.oplus.gallery.framework.app;

import android.app.Application;
import android.content.Context;
import androidx.annotation.WorkerThread;
import com.oplus.aiunit.vision.qi8;
import com.oplus.aiunit.vision.v11;
import com.oplus.aiunit.vision.w01;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: GalleryApplication.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/framework/app/GalleryApplication;", "Landroid/app/Application;", "", "<init>", "()V", "framework_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public class GalleryApplication extends Application {

    /* renamed from: a  reason: collision with root package name */
    public final w01 f14248a;

    /* compiled from: GalleryApplication.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<w01> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final w01 invoke() {
            return new w01(0);
        }
    }

    /* compiled from: GalleryApplication.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<Unit> {
        final /* synthetic */ GalleryApplication this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(GalleryApplication galleryApplication) {
            super(0);
            this.this$0 = galleryApplication;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            GalleryApplication galleryApplication = this.this$0;
            w01 w01 = galleryApplication.f14248a;
            w01.getClass();
            Intrinsics.checkNotNullParameter(galleryApplication, "context");
            w01.f11502a.b(new v11(galleryApplication));
        }
    }

    public GalleryApplication() {
        w01 w01 = (w01) qi8.b("AppAbilityManager", a.INSTANCE);
        Intrinsics.checkNotNullParameter(w01, "abilityBrokerManager");
        this.f14248a = w01;
    }

    @WorkerThread
    public final <T extends AutoCloseable> T a(Class<? extends T> cls) {
        Intrinsics.checkNotNullParameter(cls, "domainInterfaceClass");
        w01 w01 = this.f14248a;
        w01.getClass();
        Intrinsics.checkNotNullParameter(cls, "domainInterfaceClass");
        return (T) w01.f11502a.c(cls);
    }

    @Override // android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(context);
        b();
        qi8.b("bootstrap", new b(this));
    }

    @Override // android.app.Application, android.content.ComponentCallbacks
    public void onLowMemory() {
        super.onLowMemory();
        this.f14248a.f11502a.a(80);
    }

    @Override // android.app.Application, android.content.ComponentCallbacks2
    public void onTrimMemory(int i) {
        super.onTrimMemory(i);
        this.f14248a.f11502a.a(i);
    }

    public void b() {
    }
}
