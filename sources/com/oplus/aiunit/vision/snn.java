package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import androidx.core.app.NotificationCompat;
import androidx.core.os.BundleKt;
import com.oplus.appcache.OplusAppCacheManager;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import com.oplus.gallery.foundation.util.storage.StorageLimitHelper;
import com.oplus.gallery.videoeditorpage.R$string;
import com.oplus.wrapper.os.UserHandle;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: WallpaperHelper.kt */
@SourceDebugExtension({"SMAP\nWallpaperHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WallpaperHelper.kt\ncom/oplus/gallery/videoeditorpage/video/business/wallpaper/WallpaperHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,336:1\n1#2:337\n*E\n"})
/* loaded from: classes11.dex */
public final class snn {

    /* renamed from: a  reason: collision with root package name */
    public static final String f10011a;
    public static int b;
    public static tt7 c;
    public static Uri d;

    /* compiled from: WallpaperHelper.kt */
    /* loaded from: classes11.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ long $startTime;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(long j) {
            super(0);
            this.$startTime = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return lh0.a(System.currentTimeMillis(), this.$startTime, new StringBuilder("queryParamFromWallpaper: isSupportVideoWallpaper cost: "), "ms");
        }
    }

    /* compiled from: WallpaperHelper.kt */
    /* loaded from: classes11.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ long $startTime;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(long j) {
            super(0);
            this.$startTime = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return lh0.a(System.currentTimeMillis(), this.$startTime, new StringBuilder("queryParamFromWallpaper: isSupportVideoWallpaper cost: "), "ms");
        }
    }

    /* compiled from: WallpaperHelper.kt */
    /* loaded from: classes11.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[queryParamFromWallpaper] Failed to obtain parameters through provider.";
        }
    }

    static {
        StringBuilder sb = new StringBuilder();
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        sb.append(context.getExternalFilesDir(null));
        sb.append("/.wallpaper");
        f10011a = sb.toString();
    }

    public static boolean a(BaseActivity baseActivity) {
        Intrinsics.checkNotNullParameter(baseActivity, "context");
        OplusEnvironment.StorageType storageType = OplusEnvironment.StorageType.PHONE_STORAGE;
        if (!StorageLimitHelper.f(storageType, 104857600)) {
            if (!OplusEnvironment.n()) {
                wcl.c(baseActivity, storageType, StorageLimitHelper.State.NO_SPACE, R$string.videoeditor_video_editor_disk_space_not_enough);
                return false;
            }
            OplusEnvironment.StorageType storageType2 = OplusEnvironment.StorageType.SDCARD_STORAGE;
            if (!StorageLimitHelper.f(storageType2, 104857600)) {
                wcl.c(baseActivity, storageType2, StorageLimitHelper.State.NO_SPACE, R$string.videoeditor_video_editor_disk_space_not_enough);
                return false;
            }
        }
        return true;
    }

    public static Bundle b() {
        Object obj;
        Bundle bundle;
        Bundle bundle2;
        if (UserHandle.myUserId() == UserHandle.USER_SYSTEM) {
            long currentTimeMillis = System.currentTimeMillis();
            Bundle queryProviderCache = OplusAppCacheManager.getInstance().queryProviderCache(NotificationCompat.CATEGORY_CALL, BundleKt.bundleOf(TuplesKt.to("client_pkg", zt4.a().getPackageName()), TuplesKt.to("uri", "content://com.oplus.wallpapers.InspirationThemeProvider"), TuplesKt.to("ob_uri", "content://com.oplus.wallpapers.InspirationThemeProvider"), TuplesKt.to("call_method", "support_video_wallpaper"), TuplesKt.to("client_version", "1"), TuplesKt.to("server_pkg", "com.oplus.wallpapers"), TuplesKt.to("local_changed", Boolean.FALSE)));
            if (queryProviderCache == null || (bundle2 = queryProviderCache.getBundle("video_wallpaper_param")) == null) {
                bundle2 = new Bundle();
            }
            kg8.c("WallpaperHelper", 3, new a(currentTimeMillis));
            return bundle2;
        }
        try {
            Result.Companion companion = Result.Companion;
            long currentTimeMillis2 = System.currentTimeMillis();
            Bundle call = zt4.a().getContentResolver().call("com.oplus.wallpapers.InspirationThemeProvider", "support_video_wallpaper", (String) null, (Bundle) null);
            if (call == null || (bundle = call.getBundle("video_wallpaper_param")) == null) {
                bundle = new Bundle();
            }
            kg8.c("WallpaperHelper", 3, new b(currentTimeMillis2));
            obj = Result.m99constructorimpl(bundle);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r1 = Result.m102exceptionOrNullimpl(obj);
        if (r1 != null) {
            kg8.m("WallpaperHelper", 3, r1, c.INSTANCE);
        }
        if (Result.m102exceptionOrNullimpl(obj) != null) {
            obj = new Bundle();
        }
        return (Bundle) obj;
    }
}
