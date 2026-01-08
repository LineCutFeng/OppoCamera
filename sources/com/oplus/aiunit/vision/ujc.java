package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.util.media.MediaStoreScannerHelper;
import java.util.ArrayList;

/* compiled from: MediaDataScanner.java */
/* loaded from: classes9.dex */
public final class ujc {
    public static boolean b = false;
    public static ujc c;

    /* renamed from: a  reason: collision with root package name */
    public a f10835a;

    /* compiled from: MediaDataScanner.java */
    /* loaded from: classes9.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public final Object f10836a = new Object();
        public final ArrayList<String> b = new ArrayList<>();

        public final void a(String str) {
            synchronized (this.f10836a) {
                if (!com.oplus.gallery.standard_lib.file.utils.a.D(str)) {
                    this.b.add(str);
                    if (ujc.b) {
                        if (this.b.size() >= 10) {
                            ArrayList<String> arrayList = this.b;
                            MediaStoreScannerHelper.a(arrayList, MediaStoreScannerHelper.ScanScene.SCENE_LOGIN_CLOUD_SYNC);
                            arrayList.clear();
                            ujc.b = false;
                        }
                    } else if (this.b.size() >= 50) {
                        ArrayList<String> arrayList2 = this.b;
                        MediaStoreScannerHelper.a(arrayList2, MediaStoreScannerHelper.ScanScene.SCENE_LOGIN_CLOUD_SYNC);
                        arrayList2.clear();
                        ujc.b = false;
                    }
                }
            }
        }
    }

    public static synchronized a a() {
        a aVar;
        synchronized (ujc.class) {
            if (c == null) {
                c = new ujc();
            }
            ujc ujc = c;
            synchronized (ujc) {
                if (ujc.f10835a == null) {
                    ujc.f10835a = new a();
                }
                aVar = ujc.f10835a;
            }
        }
        return aVar;
    }
}
