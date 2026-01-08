package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.heytap.cloudkit.libcommon.utils.CloudDeviceInfoUtil;
import com.oplus.aiunit.vision.fik;
import com.oplus.gallery.business_lib.cloudsync.OnCloudSwitchListener;
import com.oplus.gallery.framework.abilities.ocloudsync.CloudSyncTriggerReceiver;
import com.oplus.gallery.framework.abilities.ocloudsync.StatusType;
import com.oplus.gallery.framework.abilities.ocloudsync.account.AccountManager;
import com.oplus.gallery.framework.abilities.ocloudsync.sync.h;
import com.oplus.gallery.framework.app.GalleryApplication;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CloudSyncStatusManager.java */
/* loaded from: classes9.dex */
public final class au3 {
    public static final boolean p = fo7.h("debug.gallery.cloud.sync", true);
    public static volatile au3 q;

    /* renamed from: a  reason: collision with root package name */
    public final Context f2086a;
    public final boolean d;
    public s8n f;
    public xt3 g;
    public final a h;
    public final ArrayList b = new ArrayList();
    public final AccountManager c = AccountManager.f14172a;
    public final ut3 e = new ut3(zt4.f13129a);
    public String i = null;
    public volatile boolean j = vid.d();
    public boolean k = i();
    public boolean l = m();
    public boolean m = l("authorization_reconfirmed");
    public volatile boolean n = false;
    public volatile boolean o = false;

    /* compiled from: CloudSyncStatusManager.java */
    /* loaded from: classes9.dex */
    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(@NonNull Message message) {
            if (message.what == 1) {
                au3 au3 = au3.this;
                au3.getClass();
                kg8.b("CloudSyncStatusManager", 3, "onCloudAppPackageChange");
                s8n s8n = au3.f;
                if (s8n != null) {
                    sr3.a(s8n);
                }
            }
        }
    }

    /* compiled from: CloudSyncStatusManager.java */
    /* loaded from: classes9.dex */
    public static /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f2088a;

        static {
            int[] iArr = new int[StatusType.values().length];
            f2088a = iArr;
            try {
                iArr[StatusType.MOBILE_DATA_SYNC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2088a[StatusType.ALBUM_SYNC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2088a[StatusType.SLIMMING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f2088a[StatusType.SHARED_ALBUM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* compiled from: CloudSyncStatusManager.java */
    /* loaded from: classes9.dex */
    public class c extends BroadcastReceiver {
        public static final /* synthetic */ int b = 0;

        public c() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            kg8.b("CloudSyncStatusManager", 3, "permission granted onReceive.");
            au3 au3 = au3.this;
            au3.h.post(new mv3(au3, 4));
        }
    }

    public au3() {
        this.h = null;
        qi8.d("CloudSyncStatusManager.init");
        Context applicationContext = zt4.f13129a.getApplicationContext();
        this.f2086a = applicationContext;
        boolean r = r();
        this.d = r;
        a aVar = new a(de3.a("CloudSyncStatusManager").getLooper());
        this.h = aVar;
        aVar.post(new ski(this, 2));
        kg8.b("CloudSyncStatusManager", 3, "registerNetworkStateListeners");
        if (this.g == null) {
            xt3 xt3 = new xt3(this);
            this.g = xt3;
            CopyOnWriteArrayList<tj8> copyOnWriteArrayList = vid.f11277a;
            Intrinsics.checkNotNullParameter(xt3, "listener");
            vid.f11277a.addIfAbsent(xt3);
        }
        kg8.b("CloudSyncStatusManager", 3, "registerAuthorizationObserver");
        bu3 bu3 = new bu3(this, aVar);
        tcd.c(applicationContext, "authorize_cloud_sync", bu3);
        tcd.c(applicationContext, "authorize_share_album", bu3);
        tcd.c(applicationContext, "authorization_reconfirmed", bu3);
        if (!r) {
            kg8.G(3, "CloudSyncStatusManager", "CloudSyncStatusManager, don't surpport cloud sync");
            qi8.g();
            return;
        }
        aVar.post(new a21(this, 5));
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.oplus.gallery.permission_granted");
        LocalBroadcastManager.getInstance(applicationContext).registerReceiver(new c(), intentFilter);
        qi8.g();
    }

    public static void b(boolean z) {
        kg8.b("CloudSyncStatusManager", 3, "clearSyncInfo, deleteAllUploadedFile:" + z);
        hs3.b().a(z, true);
    }

    public static au3 d() {
        if (q == null) {
            synchronized (au3.class) {
                if (q == null) {
                    q = new au3();
                }
            }
        }
        return q;
    }

    public static boolean i() {
        return l("authorize_cloud_sync");
    }

    public static boolean l(String str) {
        bja bja = (bja) ((GalleryApplication) zt4.f13129a).a(bja.class);
        if (bja == null) {
            return true;
        }
        Boolean A1 = bja.A1(str);
        yfa.b(bja);
        if (A1 == null) {
            return false;
        }
        return A1.booleanValue();
    }

    public static boolean m() {
        return l("authorize_share_album");
    }

    public static boolean r() {
        h7a h7a = (h7a) ((GalleryApplication) zt4.f13129a).a(h7a.class);
        try {
            if (h7a != null) {
                Boolean bool = Boolean.TRUE;
                if (bool.equals(h7a.l6("is_multi_system_user", false))) {
                    kg8.G(3, "CloudSyncStatusManager", "isSupportCloudSyncByEnvironment isMultiSystemUser");
                    h7a.close();
                    return false;
                } else if (bool.equals(h7a.l6("is_container_user", false))) {
                    kg8.G(3, "CloudSyncStatusManager", "isSupportCloudSyncByEnvironment isContainerUser");
                    h7a.close();
                    return false;
                } else if (bool.equals(h7a.l6("is_children_mode", false))) {
                    kg8.G(3, "CloudSyncStatusManager", "isSupportCloudSyncByEnvironment isChildrenMode");
                    h7a.close();
                    return false;
                } else {
                    h7a.close();
                    return true;
                }
            } else {
                kg8.G(3, "CloudSyncStatusManager", "isSupportCloudSyncByEnvironment config unknown");
                if (h7a != null) {
                    h7a.close();
                }
                return false;
            }
        } catch (Throwable th) {
            if (h7a != null) {
                try {
                    h7a.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public final void A(boolean z) {
        Context context = this.f2086a;
        r8j.h(context, "CloudFunctionEnable", "function_enable", z);
        Intent intent = new Intent("com.oplus.gallery.cloudsync.function.change");
        intent.putExtra("cloud_func_enable", j());
        LocalBroadcastManager.getInstance(context).sendBroadcast(intent);
    }

    public final void B(boolean z) {
        yla yla = (yla) ((GalleryApplication) this.f2086a.getApplicationContext()).a(yla.class);
        if (yla != null) {
            try {
                yla.s8(z);
            } catch (Throwable th) {
                try {
                    yla.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        if (yla != null) {
            yla.close();
        }
    }

    public final void C(boolean z) {
        kg8.b("CloudSyncStatusManager", 3, "setSharedAlbumEnable enable:" + z);
        this.h.post(new Runnable(z) { // from class: com.oplus.aiunit.vision.vt3
            public final /* synthetic */ boolean b;

            {
                this.b = r2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                au3 au3 = au3.this;
                au3.getClass();
                au3.w(StatusType.SHARED_ALBUM, Integer.valueOf(this.b ? 1 : 0));
            }
        });
    }

    public final boolean a() {
        if (this.e.a(StatusType.MOBILE_DATA_SYNC) == 1) {
            return true;
        }
        return false;
    }

    public final String c() {
        if (this.i == null) {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            String a2 = rd3.a(context);
            this.i = a2;
            if (TextUtils.isEmpty(a2)) {
                this.i = CloudDeviceInfoUtil.CLOUD_PACKAGE_NAME;
            }
        }
        return this.i;
    }

    public final synchronized long e() {
        Context context = this.f2086a;
        String str = tr3.f10479a;
        long e = r8j.e(context, str, "metadata_count", -1);
        if (e >= 0) {
            return e;
        }
        if (!vid.d()) {
            kg8.b("CloudSyncStatusManager", 3, "getServerMediaMetadataCount isUseOpenNetwork=false return");
            return 0;
        } else if (!this.c.e()) {
            kg8.b("CloudSyncStatusManager", 3, "getServerMediaMetadataCount isLogin=false return");
            return 0;
        } else {
            h.z.getClass();
            Long g = h.c.a().g();
            if (g == null) {
                return 0;
            }
            r8j.k(this.f2086a, str, "metadata_count", g.longValue());
            return g.longValue();
        }
    }

    public final boolean f() {
        if (this.e.a(StatusType.ALBUM_SYNC) == 0) {
            return true;
        }
        return false;
    }

    public final boolean g(boolean z, boolean z2) {
        if (!q()) {
            kg8.b("CloudSyncStatusManager", 3, "isAlbumSyncEnable, unsupported CloudSync");
            return false;
        } else if (!j()) {
            kg8.b("CloudSyncStatusManager", 3, "isAlbumSyncEnable, cloud sync func disable");
            return false;
        } else if (!this.c.e()) {
            kg8.b("CloudSyncStatusManager", 3, "isAlbumSyncEnable, not login");
            return false;
        } else if (!z7j.d(this.f2086a)) {
            kg8.b("CloudSyncStatusManager", 3, "isAlbumSyncEnable, necessary permission not enable.");
            return false;
        } else if (!z7j.c()) {
            kg8.b("CloudSyncStatusManager", 3, "isAlbumSyncEnable, ManageExternalStorage permission not enable.");
            return false;
        } else if (!z && !vid.d()) {
            kg8.b("CloudSyncStatusManager", 3, "isAlbumSyncEnable, not open network switch");
            return false;
        } else if (z2 || this.k) {
            return !f();
        } else {
            kg8.b("CloudSyncStatusManager", 3, "isAlbumSyncEnable, privacy agreement required not permitted");
            return false;
        }
    }

    public final boolean h() {
        return g(true, false);
    }

    public final boolean j() {
        return r8j.b(this.f2086a, "CloudFunctionEnable", "function_enable", true);
    }

    public final boolean k(boolean z) {
        if (!g(false, false)) {
            return false;
        }
        if (z) {
            h.z.getClass();
            if (!h.c.a().h()) {
                return false;
            }
        } else if (!this.n && !this.o) {
            return false;
        }
        return true;
    }

    public final boolean n() {
        if (this.e.a(StatusType.SHARED_ALBUM_OFFLINE) == 0) {
            return true;
        }
        return false;
    }

    public final boolean o(boolean z) {
        boolean z2;
        if (!q()) {
            kg8.b("CloudSyncStatusManager", 3, "isSharedAlbumEnable, unsupported CloudSync");
            return false;
        } else if (!j()) {
            kg8.b("CloudSyncStatusManager", 3, "isSharedAlbumEnable, cloud sync func disable");
            return false;
        } else if (!this.c.e()) {
            kg8.G(3, "CloudSyncStatusManager", "isSharedAlbumEnable, not login");
            return false;
        } else if (z || vid.d()) {
            d().getClass();
            if (!m()) {
                kg8.G(3, "CloudSyncStatusManager", "isSharedAlbumEnable, privacy agreement required not permitted");
                return false;
            }
            if (!q() || !ps7.h() || ((Boolean) ps7.l0.getValue()).booleanValue()) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (!z2) {
                kg8.G(3, "CloudSyncStatusManager", "isSharedAlbumEnable, unsupported");
                return false;
            } else if (this.e.a(StatusType.SHARED_ALBUM) == 1) {
                return true;
            } else {
                return false;
            }
        } else {
            kg8.G(3, "CloudSyncStatusManager", "isSharedAlbumEnable, not open network switch");
            return false;
        }
    }

    public final boolean p() {
        if (this.e.a(StatusType.SLIMMING) != 0) {
            return true;
        }
        return false;
    }

    public final boolean q() {
        if (!this.d || !p) {
            return false;
        }
        return true;
    }

    @SuppressLint({"WrongConstant"})
    public final void s() {
        try {
            for (Uri uri : (Uri[]) xkl.b.clone()) {
                this.f2086a.getContentResolver().notifyChange(uri, (ContentObserver) null, 32768);
            }
        } catch (Exception e) {
            kg8.l("CloudSyncStatusManager", 3, "notifySharedAlbumStatusChanged, error:", e);
        }
    }

    public final void t(OnCloudSwitchListener.SwitchType switchType, boolean z) {
        synchronized (this.b) {
            if (!this.b.isEmpty()) {
                Iterator it = new ArrayList(this.b).iterator();
                while (it.hasNext()) {
                    ((OnCloudSwitchListener) it.next()).a(switchType, z);
                }
            }
        }
    }

    public final void u() {
        Object obj;
        if (g(false, false)) {
            kg8.b("CloudSyncStatusManager", 3, "onAlbumSyncEnabled");
            if (!g(false, false)) {
                kg8.b("CloudSyncStatusManager", 3, "syncSwitchState, isAlbumSyncEnable is false, return");
            } else {
                Context context = zt4.f13129a;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context = null;
                }
                if (r8j.a(context, "cloudSyncStatus", StatusType.MOBILE_DATA_SYNC.getSPKey())) {
                    kg8.b("CloudSyncStatusManager", 3, "syncSwitchState, set AllowMobileDataSync Switch");
                    qkl qkl = qkl.f9039a;
                    boolean a2 = a();
                    qkl.getClass();
                    qkl.f(null, a2);
                }
                Context context2 = zt4.f13129a;
                if (context2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context2 = null;
                }
                if (r8j.a(context2, "cloudSyncStatus", StatusType.SLIMMING.getSPKey())) {
                    kg8.b("CloudSyncStatusManager", 3, "syncSwitchState, set Slimming Switch");
                    qkl qkl2 = qkl.f9039a;
                    boolean p2 = p();
                    qkl2.getClass();
                    qkl.h(null, p2);
                }
            }
            CloudSyncTriggerReceiver.a aVar = CloudSyncTriggerReceiver.f14168a;
            Context context3 = this.f2086a;
            aVar.getClass();
            CloudSyncTriggerReceiver.a.a(context3);
            h.z.getClass();
            h.c.a().l(0);
        } else {
            kg8.c("CloudSyncStatusManager", 3, new w54(1));
            Context context4 = this.f2086a;
            CloudSyncTriggerReceiver.f14168a.getClass();
            Intrinsics.checkNotNullParameter(context4, "context");
            try {
                Result.Companion companion = Result.Companion;
                nf2 nf2 = nf2.f7573a;
                CloudSyncTriggerReceiver cloudSyncTriggerReceiver = CloudSyncTriggerReceiver.b;
                nf2.getClass();
                nf2.i(context4, cloudSyncTriggerReceiver);
                obj = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r1 = Result.m102exceptionOrNullimpl(obj);
            if (r1 != null) {
                kg8.o("CloudSyncTriggerReceiver", "[unregisterReceiver] error:", r1);
            }
            h.z.getClass();
            h a3 = h.c.a();
            a3.getClass();
            kg8.c("GallerySyncManager", 3, eu8.INSTANCE);
            a3.j();
            a3.u.l();
            a3.f14205a = null;
            a3.b = null;
            a3.c = null;
            this.c.getClass();
            AccountManager.d().getClass();
            if (!AccountManager.b.d()) {
                kg8.b("CloudSyncStatusManager", 3, "clearSyncInfoIfNeed, logout, return");
            } else if (!f()) {
                kg8.b("CloudSyncStatusManager", 3, "clearSyncInfoIfNeed, switch is open, return");
            } else {
                b(false);
            }
        }
        t(OnCloudSwitchListener.SwitchType.ALBUM_SYNC, h());
        t(OnCloudSwitchListener.SwitchType.GPRS_SYNC, a());
    }

    public final void v() {
        f6k.a();
        s();
        t(OnCloudSwitchListener.SwitchType.SHARED_ALBUM, o(true));
        if (!o(true)) {
            mfk.d.getValue().f();
            Lazy<fik> lazy = fik.b;
            fik.b.a().f4155a.j();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:23:0x0077  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0080  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void w(com.oplus.gallery.framework.abilities.ocloudsync.StatusType r7, java.lang.Integer r8) {
        /*
        // Method dump skipped, instructions count: 253
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.au3.w(com.oplus.gallery.framework.abilities.ocloudsync.StatusType, java.lang.Integer):void");
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:76:0x011b */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:35:0x011b */
    /* JADX DEBUG: Multi-variable search result rejected for r12v0, resolved type: java.util.Map */
    /* JADX DEBUG: Multi-variable search result rejected for r12v1, resolved type: java.util.Map */
    /* JADX DEBUG: Multi-variable search result rejected for r12v2, resolved type: java.util.Map */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v7, types: [java.util.HashMap] */
    /* JADX WARNING: Code restructure failed: missing block: B:71:0x020f, code lost:
        if (com.oplus.aiunit.vision.voe.h(r6, "com.coloros.encryption") != false) goto L_0x0214;
     */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x011d  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x0129  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x0146  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x0155  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void x() {
        /*
        // Method dump skipped, instructions count: 560
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.au3.x():void");
    }

    public final void y(OnCloudSwitchListener onCloudSwitchListener) {
        if (onCloudSwitchListener != null) {
            synchronized (this.b) {
                if (!this.b.contains(onCloudSwitchListener)) {
                    this.b.add(onCloudSwitchListener);
                }
            }
        }
    }

    public final void z() {
        kg8.b("CloudSyncStatusManager", 3, "reset");
        qkl.f9039a.getClass();
        if (!qkl.c()) {
            w(StatusType.ALBUM_SYNC, 0);
        }
        xt3 xt3 = this.g;
        if (xt3 != null) {
            CopyOnWriteArrayList<tj8> copyOnWriteArrayList = vid.f11277a;
            Intrinsics.checkNotNullParameter(xt3, "listener");
            vid.f11277a.remove(xt3);
        }
    }
}
