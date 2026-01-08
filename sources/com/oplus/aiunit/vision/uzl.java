package com.oplus.aiunit.vision;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import com.oplus.gallery.videoeditorpage.resource.room.bean.ThemeItem;
import java.util.ArrayList;
import java.util.List;

/* compiled from: ThemeAutoDownloadHelper.java */
/* loaded from: classes11.dex */
public final class uzl extends Thread {
    public static uzl k;
    public static String l;

    /* renamed from: a  reason: collision with root package name */
    public boolean f11043a = false;
    public boolean b = false;
    public int c = 0;
    public int d = -1;
    public int e = -1;
    public final Context f;
    public final a g;
    public List<ThemeItem> h;
    public b i;
    public rzl j;

    /* compiled from: ThemeAutoDownloadHelper.java */
    /* loaded from: classes11.dex */
    public interface a {
        void onResult(int i);
    }

    /* compiled from: ThemeAutoDownloadHelper.java */
    /* loaded from: classes11.dex */
    public class b extends BroadcastReceiver {
        public b() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            boolean z;
            uzl uzl = uzl.this;
            uzl.getClass();
            String action = intent.getAction();
            if (TextUtils.equals(action, "com.oplus.gallery.videoeditorpage.themeDownloadState") || TextUtils.equals(action, "com.oplus.gallery.videoeditorpage.musicDownloadState")) {
                int intExtra = intent.getIntExtra("download_state", -1);
                int intExtra2 = intent.getIntExtra("download_resource_id", -1);
                if (intExtra == -1) {
                    return;
                }
                if (intExtra2 == uzl.d || intExtra2 == uzl.e) {
                    if (TextUtils.equals(action, "com.oplus.gallery.videoeditorpage.themeDownloadState")) {
                        z = com.oplus.gallery.videoeditorpage.memories.resource.manager.b.v().h(intExtra2);
                    } else if (TextUtils.equals(action, "com.oplus.gallery.videoeditorpage.musicDownloadState")) {
                        z = com.oplus.gallery.videoeditorpage.memories.resource.manager.a.t().h(intExtra2);
                    } else {
                        z = true;
                    }
                    if (z) {
                        int intExtra3 = intent.getIntExtra("download_code", 264);
                        if (TextUtils.equals(action, "com.oplus.gallery.videoeditorpage.themeDownloadState")) {
                            if (intExtra != 2) {
                                if (intExtra == 4) {
                                    uzl.b();
                                }
                            } else if (intExtra3 == 33 || intExtra3 == 36) {
                                uzl.c();
                            }
                        } else if (TextUtils.equals(action, "com.oplus.gallery.videoeditorpage.musicDownloadState")) {
                            boolean booleanExtra = intent.getBooleanExtra("download_theme", false);
                            if (intExtra != 1) {
                                if (intExtra != 2) {
                                    if (intExtra == 4) {
                                        uzl.b();
                                    }
                                } else if (booleanExtra || uzl.b) {
                                    com.oplus.gallery.videoeditorpage.memories.resource.manager.b.v().u(intExtra2);
                                    uzl.b = false;
                                }
                            } else if (booleanExtra) {
                                uzl.b = true;
                            }
                        }
                    }
                }
            }
        }
    }

    public uzl(Context context, a aVar) {
        Context applicationContext = context.getApplicationContext();
        this.f = applicationContext;
        this.g = aVar;
        if (this.i == null) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("com.oplus.gallery.videoeditorpage.themeDownloadState");
            intentFilter.addAction("com.oplus.gallery.videoeditorpage.musicDownloadState");
            this.i = new b();
            LocalBroadcastManager.getInstance(applicationContext).registerReceiver(this.i, intentFilter);
        }
        if (this.j == null) {
            rzl rzl = new rzl(this);
            this.j = rzl;
            NetworkMonitor.a(rzl);
        }
    }

    public static void a(a aVar) {
        Context context = zt4.f13129a;
        if (context == null) {
            kg8.e("ThemeAutoDownloadHelper", "autoDownloadInWifi, context is null", null);
            aVar.onResult(4);
        } else if (!vid.d()) {
            kg8.e("ThemeAutoDownloadHelper", "autoDownloadInWifi, had not open use network", null);
            aVar.onResult(32);
        } else if (!NetworkMonitor.d()) {
            kg8.e("ThemeAutoDownloadHelper", "autoDownloadInWifi, is not wifi", null);
            aVar.onResult(2);
        } else {
            l = com.oplus.gallery.videoeditorpage.memories.resource.manager.a.t().y(new szl(context, aVar), false, true);
        }
    }

    public final void b() {
        kg8.e("ThemeAutoDownloadHelper", "cancelAutoDownloadTask", null);
        this.f11043a = true;
        com.oplus.gallery.videoeditorpage.memories.resource.manager.a.t().l(this.e);
        com.oplus.gallery.videoeditorpage.memories.resource.manager.b.v().l(this.d);
        ihd.c().b(l);
        d();
    }

    public final void c() {
        List<ThemeItem> list = this.h;
        if (list == null) {
            this.g.onResult(16);
        } else if (this.c > list.size() - 1 || this.f11043a) {
            d();
        } else {
            d3c.a(new StringBuilder("downloadSingleTheme:"), this.c, "ThemeAutoDownloadHelper", null);
            ThemeItem themeItem = this.h.get(this.c);
            this.c++;
            if (!themeItem.isNeedDownloadFile()) {
                c();
                return;
            }
            this.d = themeItem.getThemeId();
            this.e = themeItem.getSongId();
            l = com.oplus.gallery.videoeditorpage.memories.resource.manager.b.v().s(2, themeItem);
        }
    }

    public final void d() {
        kg8.e("ThemeAutoDownloadHelper", "onAllThemeDownloaded!", null);
        if (this.i != null) {
            LocalBroadcastManager.getInstance(this.f).unregisterReceiver(this.i);
            this.i = null;
        }
        rzl rzl = this.j;
        if (rzl != null) {
            NetworkMonitor.f(rzl);
            this.j = null;
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        ArrayList arrayList;
        k0m k0m = (k0m) com.oplus.gallery.videoeditorpage.memories.resource.manager.b.v().c;
        k0m.getClass();
        try {
            arrayList = ((wzl) ((aqk) k0m.f7713a)).j();
        } catch (Exception e) {
            mq1.b("queryNeedDownloadMemoriesTheme e:", e, "ThemeTableHelper", null);
            arrayList = null;
        }
        this.h = arrayList;
        kg8.e("ThemeAutoDownloadHelper", "startDownloadTheme", null);
        c();
    }
}
