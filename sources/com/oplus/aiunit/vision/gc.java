package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.framework.app.GalleryApplication;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AIFuncPermissionObserver.kt */
@SourceDebugExtension({"SMAP\nAIFuncPermissionObserver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIFuncPermissionObserver.kt\ncom/oplus/gallery/photoeditor/editingvvm/airepair/AIFuncPermissionObserver\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,156:1\n29#2:157\n29#2:159\n29#2:161\n29#2:163\n81#3:158\n81#3:160\n81#3:162\n81#3:164\n*S KotlinDebug\n*F\n+ 1 AIFuncPermissionObserver.kt\ncom/oplus/gallery/photoeditor/editingvvm/airepair/AIFuncPermissionObserver\n*L\n85#1:157\n90#1:159\n115#1:161\n120#1:163\n85#1:158\n90#1:160\n115#1:162\n120#1:164\n*E\n"})
/* loaded from: classes10.dex */
public final class gc implements v1a {

    /* renamed from: a  reason: collision with root package name */
    public final Context f4515a;
    public final hc b;
    public final String c;
    public zfi d;
    public Function0<Unit> e;
    public final a f;
    public final b g;
    public final dc h = new dc(this);

    /* compiled from: AIFuncPermissionObserver.kt */
    /* loaded from: classes10.dex */
    public static final class a extends dn9 {
        public final /* synthetic */ gc b;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(gc gcVar, Handler handler) {
            super(handler);
            this.b = gcVar;
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean z) {
            super.onChange(z);
            kg8.e("IAIFuncPermissionObserver", "onChange: network permission is changed", null);
            if (!vid.d()) {
                this.b.a();
            }
        }
    }

    /* compiled from: AIFuncPermissionObserver.kt */
    /* loaded from: classes10.dex */
    public static final class b extends dn9 {
        public final /* synthetic */ gc b;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(gc gcVar, Handler handler) {
            super(handler);
            this.b = gcVar;
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean z) {
            kg8.e("IAIFuncPermissionObserver", "onChange: privacy permission is changed", null);
            this.b.a();
        }
    }

    public gc(Context context, hc hcVar, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(hcVar, "resIds");
        Intrinsics.checkNotNullParameter(str, "pluginName");
        this.f4515a = context;
        this.b = hcVar;
        this.c = str;
        Handler handler = new Handler(Looper.getMainLooper());
        this.f = new a(this, handler);
        this.g = new b(this, handler);
    }

    @Override // com.oplus.aiunit.vision.v1a
    public final void a() {
        zfi zfi = this.d;
        if (zfi != null) {
            ogc.a(zfi);
        }
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Throwable, kotlin.jvm.functions.Function0<kotlin.Unit>] */
    @Override // com.oplus.aiunit.vision.v1a
    public final void b() {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        GalleryApplication galleryApplication2;
        AutoCloseable autoCloseable2;
        CopyOnWriteArrayList<tj8> copyOnWriteArrayList = vid.f11277a;
        Context context = this.f4515a;
        vid.i(context, this.f);
        Context applicationContext = context.getApplicationContext();
        th = 0;
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = th;
        }
        if (galleryApplication != null) {
            autoCloseable = galleryApplication.a(bja.class);
        } else {
            autoCloseable = th;
        }
        h7a h7a = (bja) autoCloseable;
        if (h7a != null) {
            try {
                h7a.R1(context, this.g);
                Unit unit = Unit.INSTANCE;
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        Context applicationContext2 = context.getApplicationContext();
        if (applicationContext2 instanceof GalleryApplication) {
            galleryApplication2 = (GalleryApplication) applicationContext2;
        } else {
            galleryApplication2 = th;
        }
        if (galleryApplication2 != null) {
            autoCloseable2 = galleryApplication2.a(h7a.class);
        } else {
            autoCloseable2 = th;
        }
        h7a = (h7a) autoCloseable2;
        if (h7a != null) {
            try {
                h7a.i8("is_agree_ai_unit_privacy", this.h);
                Unit unit2 = Unit.INSTANCE;
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        zfi zfi = this.d;
        if (zfi != null) {
            zfi.d();
        }
        this.e = th;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Throwable, java.lang.String] */
    public final void c(Function0<Unit> function0, Function1<? super NotificationAction, Unit> function1) {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        GalleryApplication galleryApplication2;
        AutoCloseable autoCloseable2;
        Intrinsics.checkNotNullParameter(function0, "refuseAction");
        Intrinsics.checkNotNullParameter(function1, "postNotificationAction");
        this.e = function0;
        zfi zfi = this.d;
        Context context = this.f4515a;
        th = 0;
        if (zfi == null) {
            List listOf = CollectionsKt.listOf((Object[]) new String[]{"authorize_cloud_editor", "authorize_request_server_update_and_download"});
            hc hcVar = this.b;
            this.d = new zfi(CollectionsKt.listOf((Object[]) new tp4[]{new exh(context, listOf, hcVar.f5011a, function1), new lhd(Integer.valueOf(hcVar.b), function1, th, 4), new di(context, true), new ph(context, this.c)}), ec.INSTANCE, new fc(this));
        }
        CopyOnWriteArrayList<tj8> copyOnWriteArrayList = vid.f11277a;
        vid.f(context, this.f);
        Context applicationContext = context.getApplicationContext();
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = th;
        }
        if (galleryApplication != null) {
            autoCloseable = galleryApplication.a(bja.class);
        } else {
            autoCloseable = th;
        }
        h7a h7a = (bja) autoCloseable;
        if (h7a != null) {
            try {
                h7a.u8(context, "authorize_request_server_update_and_download", this.g);
                Unit unit = Unit.INSTANCE;
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        Context applicationContext2 = context.getApplicationContext();
        if (applicationContext2 instanceof GalleryApplication) {
            galleryApplication2 = (GalleryApplication) applicationContext2;
        } else {
            galleryApplication2 = th;
        }
        if (galleryApplication2 != null) {
            autoCloseable2 = galleryApplication2.a(h7a.class);
        } else {
            autoCloseable2 = th;
        }
        h7a = (h7a) autoCloseable2;
        if (h7a != null) {
            try {
                h7a.Y7("is_agree_ai_unit_privacy", this.h);
                Unit unit2 = Unit.INSTANCE;
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        zfi zfi2 = this.d;
        if (zfi2 != null) {
            ogc.a(zfi2);
        }
    }
}
