package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.provider.MediaStore;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.oplus.aiunit.vision.x8l;
import com.oplus.cardwidget.BuildConfig;
import com.oplus.dmp.sdk.BusinessConstants;
import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import com.oplus.nearx.track.internal.remoteconfig.cloudconfig.entity.SDKConfig;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.function.Supplier;
import kotlin.jvm.functions.Function0;

/* compiled from: MediaSyncManager.java */
/* loaded from: classes9.dex */
public final class loc {
    public static volatile loc p;
    public final ktl h;
    public final Context i;
    public final boolean n;

    /* renamed from: a  reason: collision with root package name */
    public final HashMap<String, f> f6855a = new HashMap<>();
    public final a b = new a();
    public final b c = new b();
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public Supplier<Boolean> g = null;
    public volatile long j = 0;
    public volatile long k = 0;
    public volatile boolean l = true;
    public boolean m = false;
    public long o = 0;
    public final c d = new c(Looper.getMainLooper());

    /* compiled from: MediaSyncManager.java */
    /* loaded from: classes9.dex */
    public class a extends dn9 {
        public a() {
            super(null);
        }

        @Override // android.database.ContentObserver
        public final boolean deliverSelfNotifications() {
            return true;
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean z, Uri uri) {
            if (bi8.g()) {
                kg8.d("MediaSyncManager", "mMediaObserver.onChange self:" + z + " uri:" + uri);
            }
            loc.a(loc.this, z, uri);
        }
    }

    /* compiled from: MediaSyncManager.java */
    /* loaded from: classes9.dex */
    public class b extends smb {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.smb, com.oplus.aiunit.vision.nt.a
        public final void g() {
            loc loc = loc.this;
            if (loc.g()) {
                c cVar = loc.d;
                boolean hasMessages = cVar.hasMessages(100);
                kg8.e("MediaSyncManager", "mLifecycleListener.onStarted isWaitExecuteFullSync:" + hasMessages, null);
                loc.f();
                if (hasMessages) {
                    cVar.removeMessages(100);
                    kg8.c("MediaSyncManager", 3, new jub(1));
                    loc.c(nj5.b(3, null));
                    return;
                }
                long uptimeMillis = SystemClock.uptimeMillis();
                long j = loc.o;
                if (uptimeMillis - j > 4500 || j == 0) {
                    loc.o = uptimeMillis;
                    loc.c(nj5.b(1, null));
                }
            }
        }
    }

    /* compiled from: MediaSyncManager.java */
    /* loaded from: classes9.dex */
    public class c extends Handler {
        public c(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(@NonNull Message message) {
            int i = message.what;
            loc loc = loc.this;
            if (i == 100) {
                kg8.e("MediaSyncManager", "MSG_FULL_SYNC.enqueueForceFullSync", null);
                loc.getClass();
                kg8.c("MediaSyncManager", 3, new jub(1));
                loc.c(nj5.b(3, null));
            } else if (i == 101) {
                loc.f();
            }
        }
    }

    /* compiled from: MediaSyncManager.java */
    /* loaded from: classes9.dex */
    public class e extends BroadcastReceiver {
        public e() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            Uri data = intent.getData();
            kg8.e("MediaSyncManager", "listenExtendedStorage.onReceive", null);
            if (data != null) {
                String f = OplusEnvironment.f();
                loc loc = loc.this;
                loc.getClass();
                if (!loc.b(f)) {
                    kg8.e("MediaSyncManager", "listenExtendedStorage.onReceive getLastPathSegment", null);
                    f = data.getLastPathSegment();
                    if (!loc.b(f)) {
                        kg8.e("MediaSyncManager", "listenExtendedStorage.onReceive getLastPathSegment, uri error!", null);
                        return;
                    }
                }
                String action = intent.getAction();
                if (!TextUtils.isEmpty(action)) {
                    action.getClass();
                    action.hashCode();
                    char c = 65535;
                    switch (action.hashCode()) {
                        case -1514214344:
                            if (action.equals("android.intent.action.MEDIA_MOUNTED")) {
                                c = 0;
                                break;
                            }
                            break;
                        case -963871873:
                            if (action.equals("android.intent.action.MEDIA_UNMOUNTED")) {
                                c = 1;
                                break;
                            }
                            break;
                        case -625887599:
                            if (action.equals("android.intent.action.MEDIA_EJECT")) {
                                c = 2;
                                break;
                            }
                            break;
                    }
                    switch (c) {
                        case 0:
                            kg8.e("MediaSyncManager", "listenExtendedStorage.onReceive mounted volume:" + f, null);
                            loc.i(f);
                            return;
                        case 1:
                        case 2:
                            if3.b("listenExtendedStorage.onReceive unmount volume:", f, "MediaSyncManager", null);
                            return;
                        default:
                            return;
                    }
                }
            }
        }
    }

    /* compiled from: MediaSyncManager.java */
    /* loaded from: classes9.dex */
    public class f extends dn9 {
        public f() {
            super(null);
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean z, Uri uri) {
            if (bi8.f2380a) {
                kg8.d("MediaSyncManager", "ExtendedStorageObserver.onChange self:" + z + " uri:" + uri);
            }
            loc.a(loc.this, z, uri);
        }
    }

    public loc(Context context) {
        this.n = false;
        if (context == null) {
            kg8.o("MediaSyncManager", "context is null", null);
            return;
        }
        this.i = context;
        boolean c2 = i5i.c();
        this.n = c2;
        if (ktl.r == null) {
            synchronized (ktl.class) {
                if (ktl.r == null) {
                    ktl.r = new ktl(context);
                }
            }
        }
        ktl ktl = ktl.r;
        this.h = ktl;
        ktl.a(new d());
        if (c2) {
            fk0.f4173a.getClass();
            ktl.a((sae) fk0.g.getValue());
            bh0.f2364a = new xd0();
        }
    }

    public static void a(loc loc, boolean z, Uri uri) {
        if (z) {
            loc.getClass();
            return;
        }
        if (!loc.g()) {
            kg8.c("MediaSyncManager", 3, new ioc(0));
        }
        if (uri == null) {
            kg8.l("MediaSyncManager", 3, "onMediaChange uri is null !", null);
        } else if (-1 == x8l.f12013a.match(uri)) {
            kg8.l("MediaSyncManager", 3, "onMediaChange uri is error ! uri = " + uri, null);
        } else {
            synchronized (loc.e) {
                loc.e.add(uri);
                if (!loc.l) {
                    loc.f();
                    return;
                }
                if (loc.j == 0 && !loc.d.hasMessages(101)) {
                    kg8.e("MediaSyncManager", "onMediaChange first time need delay", null);
                    loc.j = System.currentTimeMillis();
                    loc.k = loc.j;
                    loc.d.sendEmptyMessageDelayed(101, 100);
                } else if (loc.j == 0 || !loc.d.hasMessages(101) || System.currentTimeMillis() - loc.k >= 100) {
                    kg8.e("MediaSyncManager", "onMediaChange has task,and >100", null);
                } else {
                    long min = Math.min(1000 - (System.currentTimeMillis() - loc.j), 100L);
                    loc.k = System.currentTimeMillis();
                    if (min > 0) {
                        loc.d.removeMessages(101);
                        loc.d.sendEmptyMessageDelayed(101, min);
                    } else {
                        kg8.e("MediaSyncManager", "onMediaChange leftTime = " + min, null);
                    }
                }
            }
        }
    }

    @VisibleForTesting
    public static boolean b(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (BuildConfig.FLAVOR.equals(str) || "external".equals(str) || "external_primary".equals(str)) {
            return true;
        }
        for (int i = 0; i < str.length(); i++) {
            char charAt = str.charAt(i);
            if (('a' > charAt || charAt > 'f') && (('0' > charAt || charAt > '9') && charAt != '-')) {
                return false;
            }
        }
        return true;
    }

    public final void c(tnl tnl) {
        if (g()) {
            if (!this.n) {
                kg8.e("MediaSyncManager", "enqueueTask fail, must run in main process !", null);
            } else {
                this.h.c(tnl);
            }
        }
    }

    public final void d(tnl tnl) {
        if (g()) {
            ktl ktl = this.h;
            ktl.getClass();
            kg8.e("TaskDispatcher", "execute", null);
            if (tnl == null) {
                kg8.o("TaskDispatcher", "execute task is null", null);
                return;
            }
            tnl.g(ktl.c, new dmb());
        }
    }

    public final void e(Uri[] uriArr) {
        int i;
        if (uriArr != null && uriArr.length > 0) {
            if (!g()) {
                kg8.e("MediaSyncManager", "executeUrisSync, not allow do media sync", null);
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (Uri uri : uriArr) {
                if (uri == null) {
                    x8l.a aVar = x8l.f12013a;
                    i = -1;
                } else {
                    i = x8l.f12013a.match(uri);
                }
                if (-1 == i) {
                    kg8.o("MediaSyncManager", "executeUrisSync uri is error ! uri = " + uri, null);
                } else {
                    long i2 = oc7.i(uri);
                    if (i2 != -1) {
                        arrayList.add(Long.valueOf(i2));
                    }
                }
            }
            d(nj5.b(0, arrayList));
        }
    }

    public final void f() {
        synchronized (this.e) {
            kg8.e("MediaSyncManager", "handleRecvUris count:" + this.e.size(), null);
            this.j = 0;
            ArrayList arrayList = new ArrayList();
            Iterator it = this.e.iterator();
            boolean z = false;
            boolean z2 = false;
            boolean z3 = false;
            while (it.hasNext()) {
                Uri uri = (Uri) it.next();
                long i = oc7.i(uri);
                if (i == -1) {
                    z3 = true;
                } else if (this.f.remove(Long.valueOf(i))) {
                    kg8.c("MediaSyncManager", 3, new Function0(uri) { // from class: com.oplus.aiunit.vision.koc

                        /* renamed from: a  reason: collision with root package name */
                        public final /* synthetic */ Uri f6405a;

                        {
                            this.f6405a = r1;
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return "handleRecvUris uri is interrupt, uri:" + this.f6405a;
                        }
                    });
                    z2 = true;
                } else {
                    arrayList.add(Long.valueOf(i));
                }
            }
            if (arrayList.size() > 0) {
                c(nj5.b(0, arrayList));
            }
            if (z2 && arrayList.isEmpty()) {
                z = true;
            }
            if (z) {
                qe7.f8943a.getClass();
                qe7.e();
            }
            if (z3) {
                c(nj5.b(1, null));
                if (!this.d.hasMessages(100)) {
                    kg8.e("MediaSyncManager", "handleRecvUris delay 10 sec.", null);
                    this.d.sendEmptyMessageDelayed(100, SDKConfig.CWR_TIME);
                }
            }
            this.e.clear();
        }
    }

    public final boolean g() {
        Boolean bool;
        Supplier<Boolean> supplier = this.g;
        if (supplier == null || (bool = supplier.get()) == null) {
            return true;
        }
        if (!bool.booleanValue()) {
            kg8.d("MediaSyncManager", "isAllowDoMediaSync, isAllowDoMediaSync is false");
        }
        return bool.booleanValue();
    }

    @SuppressLint({"getLastPathSegmentRisk"})
    public final void h() {
        String e2 = OplusEnvironment.e();
        if (b(e2)) {
            i(e2);
        }
        IntentFilter intentFilter = new IntentFilter("android.intent.action.MEDIA_EJECT");
        intentFilter.addAction("android.intent.action.MEDIA_UNMOUNTED");
        intentFilter.addAction("android.intent.action.MEDIA_MOUNTED");
        intentFilter.addDataScheme(BusinessConstants.AI_RECALL_RESOURCE_FILE);
        nf2 nf2 = nf2.f7573a;
        e eVar = new e();
        nf2.getClass();
        nf2.h(this.i, eVar, intentFilter);
    }

    public final void i(String str) {
        HashMap<String, f> hashMap = this.f6855a;
        if (!hashMap.containsKey(str)) {
            Uri contentUri = MediaStore.Images.Media.getContentUri(str);
            Uri contentUri2 = MediaStore.Video.Media.getContentUri(str);
            f fVar = new f();
            Context context = this.i;
            et4.a(context, contentUri, true, fVar);
            et4.a(context, contentUri2, true, fVar);
            hashMap.put(str, fVar);
        }
    }

    /* compiled from: MediaSyncManager.java */
    /* loaded from: classes9.dex */
    public class d implements sae {
        @Override // com.oplus.aiunit.vision.sae
        public final void a() {
            qe7.f8943a.getClass();
            qe7.e();
        }

        @Override // com.oplus.aiunit.vision.sae
        public final void b() {
        }
    }
}
