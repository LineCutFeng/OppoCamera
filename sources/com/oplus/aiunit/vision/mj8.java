package com.oplus.aiunit.vision;

import android.app.Application;
import android.content.Context;
import com.oplus.gallery.framework.app.GalleryApplication;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: GalleryLifecycleListener.kt */
/* loaded from: classes7.dex */
public final class mj8 extends smb {

    /* renamed from: a  reason: collision with root package name */
    public final Application f7202a;
    public final Lazy b = LazyKt.lazy(new a(this));
    public volatile boolean c;

    /* compiled from: GalleryLifecycleListener.kt */
    @SourceDebugExtension({"SMAP\nGalleryLifecycleListener.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GalleryLifecycleListener.kt\ncom/oplus/gallery/photo_page/viewmodel/bridge/GalleryLifecycleListener$ipcAbility$2\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,90:1\n29#2:91\n81#3:92\n*S KotlinDebug\n*F\n+ 1 GalleryLifecycleListener.kt\ncom/oplus/gallery/photo_page/viewmodel/bridge/GalleryLifecycleListener$ipcAbility$2\n*L\n40#1:91\n40#1:92\n*E\n"})
    /* loaded from: classes7.dex */
    public static final class a extends Lambda implements Function0<aca> {
        final /* synthetic */ mj8 this$0;

        /* compiled from: GalleryLifecycleListener.kt */
        /* renamed from: com.oplus.aiunit.vision.mj8$a$a  reason: collision with other inner class name */
        /* loaded from: classes7.dex */
        public static final class C0333a extends Lambda implements Function0<String> {
            public static final C0333a INSTANCE = new C0333a();

            public C0333a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[ipcAbility]init ipcAbility failed , ipcAbility is null";
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(mj8 mj8) {
            super(0);
            this.this$0 = mj8;
        }

        @Override // kotlin.jvm.functions.Function0
        public final aca invoke() {
            Context applicationContext = this.this$0.f7202a.getApplicationContext();
            AutoCloseable autoCloseable = null;
            GalleryApplication galleryApplication = applicationContext instanceof GalleryApplication ? (GalleryApplication) applicationContext : null;
            if (galleryApplication != null) {
                autoCloseable = galleryApplication.a(aca.class);
            }
            aca aca = (aca) autoCloseable;
            if (aca == null) {
                kg8.x("GalleryLifecycleListener", 3, C0333a.INSTANCE);
            }
            return aca;
        }
    }

    public mj8(Application application) {
        Intrinsics.checkNotNullParameter(application, "app");
        this.f7202a = application;
    }

    @Override // com.oplus.aiunit.vision.smb, com.oplus.aiunit.vision.nt.a
    public final void g() {
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.h(Dispatchers.INSTANCE), null, new nj8(this, null), 2, null);
    }

    @Override // com.oplus.aiunit.vision.smb, com.oplus.aiunit.vision.nt.a
    public final void h() {
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.h(Dispatchers.INSTANCE), null, new oj8(this, null), 2, null);
    }
}
