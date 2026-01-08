package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.icu.util.TimeZone;
import com.oplus.aiunit.vision.uam;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.gallery.framework.app.GalleryApplication;
import kotlin.Unit;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;

/* compiled from: TimeChangeManager.kt */
@SourceDebugExtension({"SMAP\nTimeChangeManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimeChangeManager.kt\ncom/coloros/gallery3d/app/globalbroadcast/TimeChangeManager\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,162:1\n29#2:163\n81#3:164\n*S KotlinDebug\n*F\n+ 1 TimeChangeManager.kt\ncom/coloros/gallery3d/app/globalbroadcast/TimeChangeManager\n*L\n77#1:163\n77#1:164\n*E\n"})
/* loaded from: classes5.dex */
public final class k9m {
    @SuppressLint({"StaticFieldLeak"})

    /* renamed from: a  reason: collision with root package name */
    public static final a f6241a;

    /* compiled from: TimeChangeManager.kt */
    /* loaded from: classes5.dex */
    public static final class a extends BroadcastReceiver {

        /* renamed from: a  reason: collision with root package name */
        public Context f6242a;

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(intent, Constants.MessagerConstants.INTENT_KEY);
            kg8.e("TimeChangeReceiver", "onReceive. " + intent.getAction(), null);
            if (Intrinsics.areEqual("android.intent.action.TIMEZONE_CHANGED", intent.getAction())) {
                Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, null, null, new j9m(this, null), 3, null);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Throwable, kotlin.coroutines.Continuation, java.lang.String] */
    static {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        a aVar = new a();
        f6241a = aVar;
        uam.k kVar = uam.f10726a;
        String id = TimeZone.getDefault().getID();
        if (id != null) {
            th = 0;
            String i = bq4.i("time_zone", th);
            if (i == null) {
                i = "";
            }
            kg8.e("TimeChangeReceiver", k03.b("refreshTimeZone. curId = ", id, ", oldId = ", i), th);
            if (!Intrinsics.areEqual(id, i)) {
                Context context = zt4.f13129a;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context = th;
                }
                Context applicationContext = context.getApplicationContext();
                if (applicationContext instanceof GalleryApplication) {
                    galleryApplication = (GalleryApplication) applicationContext;
                } else {
                    galleryApplication = th;
                }
                if (galleryApplication != null) {
                    autoCloseable = galleryApplication.a(yla.class);
                } else {
                    autoCloseable = th;
                }
                yla yla = (yla) autoCloseable;
                if (yla != null) {
                    try {
                        yla.z2(id);
                        Unit unit = Unit.INSTANCE;
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } finally {
                            AutoCloseableKt.closeFinally(yla, th);
                        }
                    }
                }
                Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, null, null, new j9m(aVar, th), 3, null);
            }
        }
    }
}
