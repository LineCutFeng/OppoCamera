package com.oplus.aiunit.vision;

import android.content.Context;
import android.mtp.MtpDevice;
import android.mtp.MtpObjectInfo;
import android.mtp.MtpStorageInfo;
import android.os.Handler;
import androidx.annotation.WorkerThread;
import com.oplus.aiunit.vision.lad;
import com.oplus.aiunit.vision.r0m;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;

/* compiled from: MtpAlbum.java */
/* loaded from: classes8.dex */
public final class gad extends shc implements vd8<List<MtpObjectInfo>> {
    public final Handler A;
    public String B;
    public String C;
    public List<MtpObjectInfo> D = new ArrayList();
    public List<MtpObjectInfo> E;
    public Deferred<List<MtpObjectInfo>> F;
    public volatile int G;
    public final int y;
    public final lad z;

    /* compiled from: MtpAlbum.java */
    /* loaded from: classes8.dex */
    public class a implements r0m.b<List<MtpObjectInfo>> {
        public a() {
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.oplus.aiunit.vision.r0m.b
        public final List<MtpObjectInfo> a(r0m.c cVar) {
            ArrayList<MtpStorageInfo> arrayList;
            int[] storageIds;
            gad gad = gad.this;
            gad.getClass();
            ArrayList<MtpObjectInfo> arrayList2 = new ArrayList<>();
            MtpDevice b = gad.z.c().b(gad.B);
            if (b == null || (storageIds = b.getStorageIds()) == null) {
                arrayList = null;
            } else {
                int length = storageIds.length;
                ArrayList arrayList3 = new ArrayList(length);
                for (int i : storageIds) {
                    MtpStorageInfo storageInfo = b.getStorageInfo(i);
                    if (storageInfo == null) {
                        kg8.I("MtpClient", "getStorageInfo failed");
                    } else {
                        arrayList3.add(storageInfo);
                    }
                }
                arrayList = arrayList3;
            }
            if (arrayList != null) {
                for (MtpStorageInfo mtpStorageInfo : arrayList) {
                    gad.G0(mtpStorageInfo.getStorageId(), 0, arrayList2);
                }
            }
            return arrayList2;
        }
    }

    public gad(fue fue, Context context, int i, lad lad) {
        super(context);
        this.c = context;
        this.A = new Handler(context.getMainLooper());
        this.y = i;
        this.z = lad;
        fue.j(this);
        this.b = fue;
        this.o = new u93(this, lad.f);
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final String E() {
        return this.C;
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x0043  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x009e A[LOOP:2: B:32:0x009c->B:33:0x009e, LOOP_END] */
    @androidx.annotation.WorkerThread
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void G0(int r10, int r11, java.util.ArrayList<android.mtp.MtpObjectInfo> r12) {
        /*
            r9 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            com.oplus.aiunit.vision.lad r1 = r9.z
            com.oplus.aiunit.vision.kad r1 = r1.c()
            java.lang.String r2 = r9.B
            android.mtp.MtpDevice r1 = r1.b(r2)
            r2 = 0
            r3 = 0
            if (r1 != 0) goto L_0x0016
            goto L_0x001f
        L_0x0016:
            if (r11 != 0) goto L_0x0019
            r11 = -1
        L_0x0019:
            int[] r11 = r1.getObjectHandles(r10, r3, r11)
            if (r11 != 0) goto L_0x0021
        L_0x001f:
            r5 = r2
            goto L_0x0040
        L_0x0021:
            int r4 = r11.length
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>(r4)
            r6 = r3
        L_0x0028:
            if (r6 >= r4) goto L_0x0040
            r7 = r11[r6]
            android.mtp.MtpObjectInfo r7 = r1.getObjectInfo(r7)
            if (r7 != 0) goto L_0x003a
            java.lang.String r7 = "MtpClient"
            java.lang.String r8 = "getObjectInfo failed"
            com.oplus.aiunit.vision.kg8.K(r7, r8, r2)
            goto L_0x003d
        L_0x003a:
            r5.add(r7)
        L_0x003d:
            int r6 = r6 + 1
            goto L_0x0028
        L_0x0040:
            if (r5 != 0) goto L_0x0043
            goto L_0x0098
        L_0x0043:
            java.util.Iterator r11 = r5.iterator()
        L_0x0047:
            boolean r1 = r11.hasNext()
            if (r1 == 0) goto L_0x0098
            java.lang.Object r1 = r11.next()
            android.mtp.MtpObjectInfo r1 = (android.mtp.MtpObjectInfo) r1
            int r4 = r1.getFormat()
            r5 = 12289(0x3001, float:1.722E-41)
            if (r4 == r5) goto L_0x0088
            r5 = 14337(0x3801, float:2.009E-41)
            if (r4 == r5) goto L_0x0084
            r5 = 14344(0x3808, float:2.01E-41)
            if (r4 == r5) goto L_0x0084
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "other type: name = "
            r5.<init>(r6)
            java.lang.String r1 = r1.getName()
            r5.append(r1)
            java.lang.String r1 = ", format = "
            r5.append(r1)
            r5.append(r4)
            java.lang.String r1 = r5.toString()
            java.lang.String r4 = "MtpAlbum"
            com.oplus.aiunit.vision.kg8.K(r4, r1, r2)
            goto L_0x0047
        L_0x0084:
            r12.add(r1)
            goto L_0x0047
        L_0x0088:
            java.lang.String r4 = r1.getName()
            java.lang.String r5 = "."
            boolean r4 = r4.startsWith(r5)
            if (r4 != 0) goto L_0x0047
            r0.add(r1)
            goto L_0x0047
        L_0x0098:
            int r11 = r0.size()
        L_0x009c:
            if (r3 >= r11) goto L_0x00ae
            java.lang.Object r1 = r0.get(r3)
            android.mtp.MtpObjectInfo r1 = (android.mtp.MtpObjectInfo) r1
            int r1 = r1.getObjectHandle()
            r9.G0(r10, r1, r12)
            int r3 = r3 + 1
            goto L_0x009c
        L_0x00ae:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.gad.G0(int, int, java.util.ArrayList):void");
    }

    /* renamed from: H0 */
    public final ArrayList<qlc> M(int i, int i2) {
        ArrayList<qlc> arrayList = new ArrayList<>();
        int i3 = i;
        while (true) {
            int i4 = i + i2;
            if (i3 < Math.min(i4, this.G)) {
                MtpObjectInfo mtpObjectInfo = this.D.get(i3);
                pad pad = (pad) j45.g(u1l.c.a(String.valueOf(this.y), String.valueOf(mtpObjectInfo.getObjectHandle())));
                if (pad != null) {
                    if (pad.Y == mtpObjectInfo && pad.a0 == mtpObjectInfo.getObjectHandle() && pad.Z == mtpObjectInfo.getDateCreated()) {
                        pad.b0 = 0;
                        pad.c0 = 0;
                    } else {
                        pad.Y = mtpObjectInfo;
                        pad.a0 = mtpObjectInfo.getObjectHandle();
                        pad.d0 = pad.Y.getCompressedSize();
                        pad.Z = pad.Y.getDateCreated();
                        pad.e0 = pad.Y.getName();
                        pad.b0 = pad.Y.getImagePixWidth();
                        pad.c0 = pad.Y.getImagePixHeight();
                        pad.f13572a = MediaObject.k();
                    }
                    arrayList.add(pad);
                }
                i3++;
            } else {
                kg8.d("MtpAlbum", "getSubMediaItem result.size()=" + arrayList.size() + " begin=" + i + " end=" + Math.min(i4, this.G) + " mJpegChildren.size()=" + this.G);
                return arrayList;
            }
        }
    }

    @Override // com.oplus.aiunit.vision.shc, com.oplus.aiunit.vision.wmc
    public final List<fue> I(int i, int i2) {
        ArrayList arrayList = new ArrayList();
        int min = Math.min(i2 + i, this.D.size());
        while (i < min) {
            arrayList.add(u1l.c.a(String.valueOf(this.y), String.valueOf(this.D.get(i).getObjectHandle())));
            i++;
        }
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final String Q() {
        return "MtpAlbum";
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final boolean V() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.shc, com.oplus.aiunit.vision.wmc
    public final synchronized long a0() {
        if (S()) {
            Deferred<List<MtpObjectInfo>> deferred = this.F;
            if (deferred != null) {
                deferred.cancel((CancellationException) null);
            }
            this.F = ew4.a(y41.f12395a, Dispatchers.getIO(), CoroutineStart.DEFAULT, new a(), this);
        }
        List<MtpObjectInfo> list = this.E;
        if (list != null) {
            this.D = list;
            this.G = list.size();
            E0(-1, this.G, 0);
            this.f13572a = MediaObject.k();
            this.E = null;
        }
        return this.f13572a;
    }

    @Override // com.oplus.aiunit.vision.vd8
    public final void c(qd8<List<MtpObjectInfo>> qd8) {
        if (this.F != qd8.b()) {
            kg8.n("MtpAlbum", "onFutureDone ! mLoadTask=" + this.F + " future.getJob()=" + qd8.b());
            return;
        }
        List<MtpObjectInfo> list = qd8.get();
        this.E = list;
        if (list == null) {
            this.E = new ArrayList();
        }
        this.A.post(new lu7(this, 1));
    }

    @Override // com.oplus.aiunit.vision.shc, com.oplus.aiunit.vision.wmc, com.oplus.gallery.business_lib.model.data.base.MediaObject
    public final long h() {
        return 2048;
    }

    @Override // com.oplus.gallery.business_lib.model.data.base.MediaObject
    @WorkerThread
    public final boolean j(MediaObject.ImportPosition importPosition) {
        boolean z;
        lad lad = this.z;
        String str = this.B;
        String str2 = this.C;
        List<MtpObjectInfo> list = this.D;
        lad.getClass();
        tt7 tt7 = new tt7(OplusEnvironment.h().b, str2);
        pv7.r(tt7);
        int i = 0;
        for (MtpObjectInfo mtpObjectInfo : list) {
            if (OplusEnvironment.k((long) mtpObjectInfo.getCompressedSize())) {
                String f = new tt7(tt7.b, mtpObjectInfo.getName()).f();
                kad c = lad.c();
                int objectHandle = mtpObjectInfo.getObjectHandle();
                MtpDevice b = c.b(str);
                if (b == null) {
                    z = false;
                } else {
                    z = b.importFile(objectHandle, f);
                }
                if (z) {
                    lad.b bVar = lad.f6682a;
                    synchronized (bVar.d) {
                        if (bVar.c) {
                            bVar.b.scanFile(f, null);
                        } else {
                            bVar.f6684a.add(f);
                            bVar.b.connect();
                        }
                    }
                    i++;
                } else {
                    continue;
                }
            }
        }
        if (i == list.size()) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.shc
    public final int n0(boolean z) {
        return this.G;
    }

    @Override // com.oplus.aiunit.vision.shc, com.oplus.aiunit.vision.wmc
    public final List<qlc> s() {
        ArrayList<qlc> H0 = M(0, 1);
        kg8.d("MtpAlbum", "getCoverItems items.size()" + H0.size());
        return H0;
    }
}
