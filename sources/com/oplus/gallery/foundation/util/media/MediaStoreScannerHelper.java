package com.oplus.gallery.foundation.util.media;

import android.content.Context;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.d3c;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.ou4;
import com.oplus.aiunit.vision.s6o;
import com.oplus.aiunit.vision.tad;
import com.oplus.aiunit.vision.yxh;
import com.oplus.aiunit.vision.zt4;
import com.oplus.gallery.foundation.util.media.MediaStoreScannerHelper;
import com.oplus.nearx.track.internal.remoteconfig.cloudconfig.entity.SDKConfig;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes9.dex */
public final class MediaStoreScannerHelper {

    /* loaded from: classes9.dex */
    public enum ScanScene {
        SCENE_DEFAULT("DEFAULT"),
        SCENE_RETORE_FROM_RECYLE("RECYLE_FROM_RECYLE"),
        SCENE_MOVE_TO_ENCRYPT("SCENE_MOVE_TO_ENCRYPT"),
        SCENE_COPY("COPY"),
        SCENE_CLEAR_USER_INFO("CLEAR_USER_INFO"),
        SCENE_LOGIN_CLOUD_SYNC("LOGIN_CLOUD_SYNC"),
        SCENE_NOMEDIA_SCAN("NOMEDIA_SCAN"),
        SCENE_CHECK_CAMERA_SCAN("CHECK_CAMERA_SCAN");
        
        private String mScene;

        ScanScene(String str) {
            this.mScene = str;
        }

        public String getScene() {
            return zt4.f13129a.getPackageName() + "_" + this.mScene;
        }
    }

    /* loaded from: classes9.dex */
    public class a implements MediaScannerConnection.OnScanCompletedListener {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ String[] f14063a;
        public final /* synthetic */ d b;

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public a(String[] strArr, d dVar) {
            this.f14063a = strArr;
            this.b = dVar;
        }

        @Override // android.media.MediaScannerConnection.OnScanCompletedListener
        public final void onScanCompleted(String str, Uri uri) {
            synchronized (this.f14063a) {
                d dVar = this.b;
                if (dVar != null) {
                    dVar.b();
                }
            }
        }
    }

    /* loaded from: classes9.dex */
    public interface b {
        void a(Map<String, Uri> map);
    }

    /* loaded from: classes9.dex */
    public interface c {
        void onScanCompleted(String str, @Nullable Uri uri);
    }

    /* loaded from: classes9.dex */
    public interface d {
        void b();
    }

    public static void a(ArrayList<String> arrayList, ScanScene scanScene) {
        if (arrayList != null && !arrayList.isEmpty()) {
            if (scanScene == null) {
                scanScene = ScanScene.SCENE_DEFAULT;
            }
            kg8.d("MediaStoreScannerHelper", "notifyMediaMultiDirScan, paths=" + arrayList.size() + ", scanScene=" + scanScene.getScene());
            b(arrayList);
        }
    }

    public static void b(ArrayList<String> arrayList) {
        String[] strArr = new String[arrayList.size()];
        Iterator<String> it = arrayList.iterator();
        int i = 0;
        while (it.hasNext()) {
            strArr[i] = tad.b(it.next());
            i++;
        }
        MediaScannerConnection.scanFile(zt4.f13129a, strArr, null, null);
    }

    public static void c(String str) {
        ScanScene scanScene = ScanScene.SCENE_DEFAULT;
        StringBuilder a2 = yxh.a("notifyMediaSingleDirScan, path=", str, ", scanScene=");
        a2.append(scanScene.getScene());
        kg8.e("MediaStoreScannerHelper", a2.toString(), null);
        MediaScannerConnection.scanFile(zt4.f13129a, new String[]{tad.b(str)}, null, null);
    }

    public static void d(Context context, String[] strArr, b bVar) {
        d3c.a(new StringBuilder("scanFileByMediaStore: size = "), strArr.length, "MediaStoreScannerHelper", null);
        if (strArr.length != 0) {
            HashSet hashSet = new HashSet();
            for (String str : strArr) {
                hashSet.add(tad.b(str));
            }
            MediaScannerConnection.scanFile(context, (String[]) hashSet.toArray(new String[0]), null, new MediaScannerConnection.OnScanCompletedListener(new HashMap(), hashSet.size(), bVar) { // from class: com.oplus.aiunit.vision.unc

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ Map f10897a;
                public final /* synthetic */ int b;
                public final /* synthetic */ MediaStoreScannerHelper.b c;

                {
                    this.f10897a = r1;
                    this.b = r2;
                    this.c = r3;
                }

                @Override // android.media.MediaScannerConnection.OnScanCompletedListener
                public final void onScanCompleted(String str2, Uri uri) {
                    Map<String, Uri> map = this.f10897a;
                    int i = this.b;
                    MediaStoreScannerHelper.b bVar2 = this.c;
                    synchronized (map) {
                        map.put(tad.a(str2), uri);
                        if (map.size() == i) {
                            bVar2.a(map);
                        }
                    }
                }
            });
        }
    }

    public static void e(Context context, ArrayList arrayList, boolean z, ou4 ou4) {
        if (s6o.j()) {
            kg8.o("MediaStoreScannerHelper", "scanFileByMediaStoreMulti block is should not use in Main Thread !", null);
        } else if (arrayList.isEmpty()) {
            kg8.o("MediaStoreScannerHelper", "scanFileByMediaStoreMulti filePath is null !", null);
        } else {
            int size = arrayList.size();
            String[] strArr = new String[size];
            Iterator it = arrayList.iterator();
            int i = 0;
            while (it.hasNext()) {
                strArr[i] = tad.b((String) it.next());
                i++;
            }
            if (z) {
                MediaScannerConnection.scanFile(context, strArr, null, new MediaScannerConnection.OnScanCompletedListener(strArr, ou4, new AtomicInteger(), size) { // from class: com.oplus.aiunit.vision.snc

                    /* renamed from: a  reason: collision with root package name */
                    public final /* synthetic */ String[] f10005a;
                    public final /* synthetic */ MediaStoreScannerHelper.c b;
                    public final /* synthetic */ AtomicInteger c;
                    public final /* synthetic */ int d;

                    {
                        this.f10005a = r1;
                        this.b = r2;
                        this.c = r3;
                        this.d = r4;
                    }

                    @Override // android.media.MediaScannerConnection.OnScanCompletedListener
                    public final void onScanCompleted(String str, Uri uri) {
                        String[] strArr2 = this.f10005a;
                        MediaStoreScannerHelper.c cVar = this.b;
                        AtomicInteger atomicInteger = this.c;
                        int i2 = this.d;
                        synchronized (strArr2) {
                            if (cVar != null) {
                                cVar.onScanCompleted(str, uri);
                            }
                            if (atomicInteger.incrementAndGet() == i2) {
                                strArr2.notifyAll();
                            }
                        }
                    }
                });
                try {
                    synchronized (strArr) {
                        strArr.wait(SDKConfig.CWR_TIME);
                    }
                } catch (Exception e) {
                    kg8.e("MediaStoreScannerHelper", "scanFileByMediaStoreMulti error: ", e);
                }
            } else {
                MediaScannerConnection.scanFile(context, strArr, null, null);
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x0046  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x0050 A[EDGE_INSN: B:29:0x0050->B:21:0x0050 ?: BREAK  , SYNTHETIC] */
    @androidx.annotation.WorkerThread
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static android.net.Uri f(android.content.Context r9, @androidx.annotation.Nullable java.lang.String r10, long r11) {
        /*
            boolean r0 = android.text.TextUtils.isEmpty(r10)
            r1 = 0
            if (r0 == 0) goto L_0x0010
            java.lang.String r9 = "MediaStoreScannerHelper"
            java.lang.String r10 = "scanFileByMediaStoreSingle filePath is null !"
            com.oplus.aiunit.vision.kg8.n(r9, r10)
            return r1
        L_0x0010:
            long r2 = java.lang.System.currentTimeMillis()
            java.lang.String r10 = com.oplus.aiunit.vision.tad.b(r10)
            java.lang.String[] r10 = new java.lang.String[]{r10}
            r0 = 1
            boolean[] r4 = new boolean[r0]
            r5 = 0
            r4[r5] = r5
            android.net.Uri[] r6 = new android.net.Uri[r0]
            com.oplus.aiunit.vision.vnc r7 = new com.oplus.aiunit.vision.vnc
            r7.<init>(r10, r4, r6)
            android.media.MediaScannerConnection.scanFile(r9, r10, r1, r7)
            monitor-enter(r10)     // Catch: Exception -> 0x0055
        L_0x002d:
            boolean r9 = r4[r5]     // Catch: all -> 0x0052
            if (r9 != 0) goto L_0x0050
            r7 = -1
            int r9 = (r11 > r7 ? 1 : (r11 == r7 ? 0 : -1))
            if (r9 != 0) goto L_0x0038
            goto L_0x0043
        L_0x0038:
            long r7 = java.lang.System.currentTimeMillis()     // Catch: all -> 0x0052
            long r7 = r7 - r2
            int r1 = (r7 > r11 ? 1 : (r7 == r11 ? 0 : -1))
            if (r1 < 0) goto L_0x0043
            r1 = r0
            goto L_0x0044
        L_0x0043:
            r1 = r5
        L_0x0044:
            if (r1 != 0) goto L_0x0050
            if (r9 != 0) goto L_0x004c
            r10.wait()     // Catch: all -> 0x0052
            goto L_0x002d
        L_0x004c:
            r10.wait(r11)     // Catch: all -> 0x0052
            goto L_0x002d
        L_0x0050:
            monitor-exit(r10)     // Catch: all -> 0x0052
            goto L_0x006a
        L_0x0052:
            r9 = move-exception
            monitor-exit(r10)     // Catch: all -> 0x0052
            throw r9     // Catch: Exception -> 0x0055
        L_0x0055:
            r9 = move-exception
            java.lang.String r10 = "MediaStoreScannerHelper"
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "scanFileByMediaStoreSingle error:"
            r0.<init>(r1)
            r0.append(r9)
            java.lang.String r9 = r0.toString()
            com.oplus.aiunit.vision.kg8.d(r10, r9)
        L_0x006a:
            java.lang.String r9 = "MediaStoreScannerHelper"
            java.lang.String r10 = "scanFileByMediaStoreSingle finish.timeOut: "
            java.lang.String r0 = " cost time = "
            java.lang.StringBuilder r10 = com.oplus.aiunit.vision.gq.a(r10, r11, r0)
            long r11 = java.lang.System.currentTimeMillis()
            long r11 = r11 - r2
            r10.append(r11)
            java.lang.String r10 = r10.toString()
            com.oplus.aiunit.vision.kg8.I(r9, r10)
            r9 = r6[r5]
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.foundation.util.media.MediaStoreScannerHelper.f(android.content.Context, java.lang.String, long):android.net.Uri");
    }

    public static void g(Context context, String str, d dVar) {
        String[] strArr = {tad.b(str)};
        MediaScannerConnection.scanFile(context, strArr, null, new a(strArr, dVar));
    }

    public static void h(Context context, @Nullable String str, boolean z, c cVar) {
        if (s6o.j()) {
            kg8.n("MediaStoreScannerHelper", "scanFileByMediaStoreSingle block is should not use in Main Thread !");
        } else if (TextUtils.isEmpty(str)) {
            kg8.n("MediaStoreScannerHelper", "scanFileByMediaStoreSingle filePath is null !");
        } else {
            String[] strArr = {tad.b(str)};
            if (z) {
                boolean[] zArr = {false};
                MediaScannerConnection.scanFile(context, strArr, null, new MediaScannerConnection.OnScanCompletedListener(strArr, zArr, cVar) { // from class: com.oplus.aiunit.vision.tnc

                    /* renamed from: a  reason: collision with root package name */
                    public final /* synthetic */ String[] f10432a;
                    public final /* synthetic */ boolean[] b;
                    public final /* synthetic */ MediaStoreScannerHelper.c c;

                    {
                        this.f10432a = r1;
                        this.b = r2;
                        this.c = r3;
                    }

                    @Override // android.media.MediaScannerConnection.OnScanCompletedListener
                    public final void onScanCompleted(String str2, Uri uri) {
                        String[] strArr2 = this.f10432a;
                        boolean[] zArr2 = this.b;
                        MediaStoreScannerHelper.c cVar2 = this.c;
                        synchronized (strArr2) {
                            zArr2[0] = true;
                            if (cVar2 != null) {
                                cVar2.onScanCompleted(str2, uri);
                            } else {
                                kg8.I("MediaStoreScannerHelper", "scanFileByMediaStoreSingle no OnScanCompletedListener.");
                            }
                            strArr2.notify();
                        }
                    }
                });
                try {
                    synchronized (strArr) {
                        while (!zArr[0]) {
                            strArr.wait();
                        }
                    }
                } catch (Exception e) {
                    kg8.d("MediaStoreScannerHelper", "scanFileByMediaStoreSingle error:" + e);
                }
            } else {
                MediaScannerConnection.scanFile(context, strArr, null, null);
            }
        }
    }
}
