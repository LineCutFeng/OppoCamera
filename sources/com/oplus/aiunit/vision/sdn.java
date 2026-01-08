package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.framework.app.GalleryApplication;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.Job;

/* compiled from: RefreshRateUpdater.kt */
/* loaded from: classes11.dex */
public final class sdn {

    /* renamed from: a  reason: collision with root package name */
    public final Context f9867a;
    public final Lazy b = LazyKt.lazy(new a(this));
    public Job c;
    public int d;

    /* compiled from: RefreshRateUpdater.kt */
    @SourceDebugExtension({"SMAP\nRefreshRateUpdater.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RefreshRateUpdater.kt\ncom/oplus/gallery/videoeditorpage/abilities/brighten/VideoEditorRefreshRateUpdater$hardwareAbility$2\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,138:1\n29#2:139\n81#3:140\n*S KotlinDebug\n*F\n+ 1 RefreshRateUpdater.kt\ncom/oplus/gallery/videoeditorpage/abilities/brighten/VideoEditorRefreshRateUpdater$hardwareAbility$2\n*L\n69#1:139\n69#1:140\n*E\n"})
    /* loaded from: classes11.dex */
    public static final class a extends Lambda implements Function0<pba> {
        final /* synthetic */ sdn this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(sdn sdn) {
            super(0);
            this.this$0 = sdn;
        }

        @Override // kotlin.jvm.functions.Function0
        public final pba invoke() {
            Context applicationContext = this.this$0.f9867a.getApplicationContext();
            AutoCloseable autoCloseable = null;
            GalleryApplication galleryApplication = applicationContext instanceof GalleryApplication ? (GalleryApplication) applicationContext : null;
            if (galleryApplication != null) {
                autoCloseable = galleryApplication.a(pba.class);
            }
            return (pba) autoCloseable;
        }
    }

    public sdn(Context context) {
        Intrinsics.checkNotNullParameter(context, "appContext");
        this.f9867a = context;
    }
}
