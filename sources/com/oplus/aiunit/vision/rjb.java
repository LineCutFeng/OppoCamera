package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.cv.imageapi.CvImageClassify;
import com.cv.imageapi.model.CvClassifyLabel;
import com.oplus.aiunit.vision.ld5;
import com.oplus.aiunit.vision.tg2;
import com.oplus.gallery.standard_lib.file.utils.a;
import com.oua.albumclassifier.AlbumClassifier;
import com.videoeditor.requestconverter.utils.TextUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LabelScanner.java */
/* loaded from: classes9.dex */
public final class rjb extends vm8 {

    /* renamed from: a  reason: collision with root package name */
    public final khb f9507a;
    public final lnd b;
    public final HashMap<Integer, Integer> c = new HashMap<>();
    public final HashMap<Integer, Integer> d = new HashMap<>();
    public ArrayList<qlc> e = new ArrayList<>();
    public ArrayList<qlc> f = new ArrayList<>();
    public int g = 0;
    public int h = 0;
    public int i = 0;
    public boolean j = false;
    public boolean k = true;
    public long l = -1;
    public boolean m = false;
    public boolean n = false;

    public rjb(Context context) {
        super(context);
        this.f9507a = new khb(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = new lnd(context);
    }

    public static sib b(qlc qlc) {
        uvb uvb = (uvb) qlc;
        sib sib = new sib();
        sib.b = (long) uvb.g;
        sib.e = uvb.n;
        sib.d = uvb.m;
        sib.f = uvb.j;
        sib.h = uvb.h0;
        sib.r = 0.0f;
        sib.q = 0;
        sib.c = 1;
        return sib;
    }

    /* JADX INFO: finally extract failed */
    public static boolean i() {
        long currentTimeMillis;
        StringBuilder sb;
        try {
            kg8.E("GalleryScan.LabelScanner", "updateLabelsDB");
            currentTimeMillis = System.currentTimeMillis();
            try {
            } catch (Exception e) {
                kg8.l("GalleryScan.LabelScanner", 3, "updateLabelsDB, Exception = " + e, null);
                sb = new StringBuilder("updateLabelsDB, queryTime :");
            }
            if (!ws8.A()) {
                kg8.l("GalleryScan.LabelScanner", 3, "updateLabelsDB error, so interrupt updateLabelsDB", null);
                sb = new StringBuilder("updateLabelsDB, queryTime :");
                sb.append(System.currentTimeMillis() - currentTimeMillis);
                sb.append("ms");
                kg8.G(3, "GalleryScan.LabelScanner", sb.toString());
                return false;
            }
            ld5.a aVar = new ld5.a();
            aVar.f6623a = 0;
            aVar.b = 10;
            aVar.e.put("no-notify", "1");
            new ld5(aVar).a();
            tg2.a aVar2 = new tg2.a();
            aVar2.f6623a = 0;
            aVar2.b = 10;
            aVar2.e.put("no-notify", "1");
            aVar2.f = new ij8();
            new tg2(aVar2).a();
            u7n.b(null, 10, 0);
            ld5.a aVar3 = new ld5.a();
            aVar3.f6623a = 0;
            aVar3.b = 11;
            new ld5(aVar3).a();
            kg8.G(3, "GalleryScan.LabelScanner", "updateLabelsDB, queryTime :" + (System.currentTimeMillis() - currentTimeMillis) + "ms");
            return true;
        } catch (Throwable th) {
            kg8.G(3, "GalleryScan.LabelScanner", "updateLabelsDB, queryTime :" + (System.currentTimeMillis() - currentTimeMillis) + "ms");
            throw th;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:81:0x02e8  */
    /* JADX WARNING: Removed duplicated region for block: B:82:0x02f8  */
    /* JADX WARNING: Removed duplicated region for block: B:98:0x0395  */
    /* JADX WARNING: Removed duplicated region for block: B:99:0x039e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int a(java.util.ArrayList r28, boolean r29) {
        /*
        // Method dump skipped, instructions count: 1410
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.rjb.a(java.util.ArrayList, boolean):int");
    }

    public final ArrayList c(Bitmap bitmap, qlc qlc) {
        if (!this.f9507a.b()) {
            kg8.l("GalleryScan.LabelScanner", 3, "classifyPhoto. initCurrentEngine fail.", null);
            return null;
        } else if (qlc == null) {
            kg8.G(3, "GalleryScan.LabelScanner", "classifyPhoto, mediaItem is null");
            return null;
        } else if (bitmap == null) {
            kg8.G(3, "GalleryScan.LabelScanner", "classifyPhoto, thumbnail is null, media id is " + qlc.F());
            return null;
        } else {
            ArrayList d = d(bitmap, qlc);
            ArrayList arrayList = new ArrayList();
            if (d != null) {
                Iterator it = d.iterator();
                while (it.hasNext()) {
                    arrayList.add(Integer.valueOf(((sib) it.next()).q));
                }
            }
            e(d);
            f();
            return arrayList;
        }
    }

    public final ArrayList d(Bitmap bitmap, qlc qlc) {
        if (qlc == null || qlc.G() != 1) {
            kg8.l("GalleryScan.LabelScanner", 3, "getLabelInfoByLocalImage, mediaItem is not localImage", null);
            return null;
        }
        try {
            uvb uvb = (uvb) qlc;
            Bitmap C = w52.C(bitmap, uvb.q, true);
            CvClassifyLabel[] a2 = this.f9507a.a(C);
            if (C != bitmap) {
                w52.r(C);
            }
            this.mScanImageCount++;
            calculateScanFormatCount(qlc);
            if (a2 == null) {
                kg8.G(3, "GalleryScan.LabelScanner", "getLabelInfoByLocalImage, imageClassify is null! , media id is " + uvb.g);
                return new ArrayList();
            }
            ArrayList arrayList = new ArrayList();
            if (a2.length == 0) {
                arrayList = new ArrayList();
                arrayList.add(b(qlc));
            }
            kg8.E("GalleryScan.LabelScanner", "getLabelInfoByLocalImage, media id is " + uvb.g + ", classifyLabels mSize is " + a2.length);
            for (CvClassifyLabel cvClassifyLabel : a2) {
                sib sib = new sib();
                sib.b = (long) uvb.g;
                sib.e = uvb.n;
                sib.d = uvb.m;
                sib.f = uvb.j;
                sib.h = uvb.h0;
                sib.r = cvClassifyLabel.mScore;
                sib.q = cvClassifyLabel.mId;
                sib.c = 1;
                arrayList.add(sib);
            }
            return arrayList;
        } catch (Exception e) {
            kg8.l("GalleryScan.LabelScanner", 3, "getLabelInfoByLocalImage, Exception = " + e, null);
            return new ArrayList();
        }
    }

    /* JADX INFO: finally extract failed */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:24:0x0059 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1, types: [int] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.util.LinkedHashMap] */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void e(java.util.ArrayList<com.oplus.aiunit.vision.sib> r17) {
        /*
            r16 = this;
            r0 = r17
            r1 = 3
            java.lang.String r2 = "GalleryScan.LabelScanner"
            if (r0 == 0) goto L_0x00c1
            boolean r3 = r17.isEmpty()
            if (r3 == 0) goto L_0x000f
            goto L_0x00c1
        L_0x000f:
            long r3 = java.lang.System.currentTimeMillis()
            r5 = r16
            boolean r6 = r5.k
            if (r6 == 0) goto L_0x001c
            r6 = 10
            goto L_0x001e
        L_0x001c:
            r6 = 11
        L_0x001e:
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            int r9 = r17.size()
            r10 = 0
            r11 = r10
        L_0x0029:
            if (r11 >= r9) goto L_0x0059
            java.lang.Object r12 = r0.get(r11)
            com.oplus.aiunit.vision.sib r12 = (com.oplus.aiunit.vision.sib) r12
            android.content.ContentValues r12 = com.oplus.aiunit.vision.sib.d(r12)
            com.oplus.aiunit.vision.x2b$a r13 = new com.oplus.aiunit.vision.x2b$a
            r13.<init>()
            r13.f6623a = r10
            r13.b = r6
            java.util.LinkedHashMap<java.lang.String, java.lang.String> r14 = r13.e
            java.lang.String r15 = "no-notify"
            java.lang.String r7 = "1"
            r14.put(r15, r7)
            com.oplus.aiunit.vision.ojb r7 = new com.oplus.aiunit.vision.ojb
            r7.<init>(r10, r12)
            r13.f = r7
            com.oplus.aiunit.vision.x2b r7 = new com.oplus.aiunit.vision.x2b
            r7.<init>(r13)
            r8.add(r7)
            int r11 = r11 + 1
            goto L_0x0029
        L_0x0059:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "insertClassifyData, operations.size: "
            r6.<init>(r7)
            int r7 = r8.size()
            r6.append(r7)
            java.lang.String r7 = ", insertSize: "
            r6.append(r7)
            int r7 = r17.size()
            r6.append(r7)
            java.lang.String r6 = r6.toString()
            com.oplus.aiunit.vision.kg8.b(r2, r1, r6)
            r6 = 0
            com.oplus.aiunit.vision.nz1$a r7 = new com.oplus.aiunit.vision.nz1$a     // Catch: Exception -> 0x0091, all -> 0x0093
            r7.<init>()     // Catch: Exception -> 0x0091, all -> 0x0093
            r7.f6623a = r10     // Catch: Exception -> 0x0091, all -> 0x0093
            r7.b(r8)     // Catch: Exception -> 0x0091, all -> 0x0093
            com.oplus.aiunit.vision.nz1 r8 = new com.oplus.aiunit.vision.nz1     // Catch: Exception -> 0x0091, all -> 0x0093
            r8.<init>(r7)     // Catch: Exception -> 0x0091, all -> 0x0093
            r8.a()     // Catch: Exception -> 0x0091, all -> 0x0093
            r16.g(r17)     // Catch: Exception -> 0x0091, all -> 0x0093
            goto L_0x009a
        L_0x0091:
            r0 = move-exception
            goto L_0x0095
        L_0x0093:
            r0 = move-exception
            goto L_0x00bb
        L_0x0095:
            java.lang.String r5 = "insertClassifyData"
            com.oplus.aiunit.vision.kg8.l(r2, r1, r5, r0)     // Catch: all -> 0x0093
        L_0x009a:
            r5 = 10
            com.oplus.aiunit.vision.u7n.b(r6, r5, r10)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r5 = "insertClassifyData, cost time: "
            r0.<init>(r5)
            long r5 = java.lang.System.currentTimeMillis()
            long r5 = r5 - r3
            r0.append(r5)
            java.lang.String r3 = "ms"
            r0.append(r3)
            java.lang.String r0 = r0.toString()
            com.oplus.aiunit.vision.kg8.b(r2, r1, r0)
            return
        L_0x00bb:
            r1 = 10
            com.oplus.aiunit.vision.u7n.b(r6, r1, r10)
            throw r0
        L_0x00c1:
            java.lang.String r0 = "insertClassifyData, insetList is empty!"
            com.oplus.aiunit.vision.kg8.G(r1, r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.rjb.e(java.util.ArrayList):void");
    }

    public final void f() {
        khb khb = this.f9507a;
        khb.getClass();
        kg8.e("LabelClassifyEngine", "release", null);
        CvImageClassify cvImageClassify = khb.f6317a;
        if (cvImageClassify != null) {
            cvImageClassify.release();
            khb.f6317a = null;
        }
        AlbumClassifier albumClassifier = this.b.d;
        if (albumClassifier != null) {
            albumClassifier.close();
        }
        this.j = false;
        this.k = true;
        this.m = false;
        this.n = false;
    }

    public final void g(ArrayList<sib> arrayList) {
        sib next;
        boolean z;
        boolean z2;
        if (!ps7.j()) {
            kg8.b("GalleryScan.LabelScanner", 3, "setNewCardCaseDataScannedStatus no isSupportCardCase");
        } else if (arrayList == null || arrayList.isEmpty()) {
            kg8.b("GalleryScan.LabelScanner", 3, "setNewCardCaseDataScannedStatus insertList is nullOrEmpty");
        } else {
            Iterator<sib> it = arrayList.iterator();
            while (it.hasNext() && (next = it.next()) != null) {
                int i = next.c;
                String str = next.f;
                int i2 = next.q;
                Intrinsics.checkNotNullParameter(str, "filePath");
                boolean z3 = false;
                if (i != 1) {
                    kg8.e("CardCaseUtils", "isMovableCardCaseFile mediaType != GalleryStore.GalleryColumns.LocalColumns.MEDIA_TYPE_IMAGE)", null);
                } else if (TextUtils.isEmpty(str)) {
                    kg8.e("CardCaseUtils", "isMovableCardCaseFile filePath is null ", null);
                } else {
                    if (!w63.d(str)) {
                        Intrinsics.checkNotNullParameter(str, "filePath");
                        if (str.length() == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            z2 = false;
                        } else {
                            z2 = a.G(a.t(str, true));
                        }
                        if (!z2) {
                            j63.f5769a.b();
                            if (j63.i.contains(Integer.valueOf(i2))) {
                                sum.a("isMovableCardCaseFile getAllCardCaseSceneIdSet().contains(sceneId) sceneId = ", i2, "CardCaseUtils", null);
                                z3 = true;
                            }
                        }
                    }
                    kg8.e("CardCaseUtils", "isMovableCardCaseFile isCardCaseAlbumByFilePath or  isScreenShotAlbumByFilePath filePath = " + que.b.a(str) + ' ', null);
                }
                if (z3) {
                    kg8.b("GalleryScan.LabelScanner", 3, "setNewCardCaseDataScannedStatus mDeleteLastMediaId = " + this.l + ", labelInfo.mMediaId = " + next.b + ", labelInfo.mFilePath = " + que.b.a(next.f));
                    if (this.l != next.b) {
                        b63.f2224a.getClass();
                        b63.i(true);
                        if (ps7.j() && w63.f(zt4.f13129a)) {
                            zt4.f13129a.getContentResolver().notifyChange(j45.b, null);
                            return;
                        }
                        return;
                    }
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.vm8
    public final int getScanType() {
        return 4;
    }

    @Override // com.oplus.aiunit.vision.vm8
    public final String getSceneName() {
        return "LabelScanner";
    }

    public final void h(v3d v3d, boolean z) {
        int reasonType = getReasonType(false, this.i, 1000);
        StringBuilder sb = new StringBuilder();
        HashMap<Integer, Integer> hashMap = this.c;
        for (Integer num : hashMap.keySet()) {
            if (sb.length() > 400) {
                break;
            } else if (num.intValue() != -1) {
                sb.append(num);
                sb.append("-");
                sb.append(hashMap.get(num));
                sb.append("|");
            }
        }
        if (sb.length() > 0) {
            k35.b(sb, -1);
        }
        String sb2 = sb.toString();
        sb.setLength(0);
        HashMap<Integer, Integer> hashMap2 = this.d;
        for (Integer num2 : hashMap2.keySet()) {
            if (sb.length() > 400) {
                break;
            } else if (num2.intValue() != -1) {
                sb.append(num2);
                sb.append("-");
                sb.append(hashMap2.get(num2));
                sb.append("|");
            }
        }
        if (sb.length() > 0) {
            k35.b(sb, -1);
        }
        String sb3 = sb.toString();
        long endNativeHeapSize = getEndNativeHeapSize(v3d);
        HashMap hashMap3 = new HashMap();
        hashMap3.put("image_label_count", sb2);
        hashMap3.put("video_label_count", sb3);
        hashMap3.put("scan_format_count", this.mScanFormatCount.toString());
        hashMap3.put("is_monitor", String.valueOf(z));
        vej generateScanTrackItem = generateScanTrackItem("LabelScanner", endNativeHeapSize, reasonType, hashMap3);
        kg8.b("GalleryScan.LabelScanner", 3, "trackLabelScan, recordItem = " + generateScanTrackItem.toString());
        sej.b(generateScanTrackItem);
    }

    @Override // com.oplus.aiunit.vision.vm8
    public final boolean isScanWentWell() {
        float f;
        if (this.mRemainedNewCount == 0) {
            return true;
        }
        if (System.currentTimeMillis() - this.mStartTime > TextUtil.ONE_HOUR) {
            kg8.G(3, "GalleryScan.LabelScanner", "isScanWentWell return true, because it has scanned over 1 hour");
            return true;
        }
        int i = this.mNewCount - this.mRemainedNewCount;
        long currentTimeMillis = System.currentTimeMillis() - this.mStartScanTime;
        if (i > 0) {
            f = ((float) currentTimeMillis) / ((float) i);
        } else {
            f = 0.0f;
        }
        StringBuilder sb = new StringBuilder("isScanWentWell, mNewCount=");
        sb.append(this.mNewCount);
        sb.append(" mRemainedNewCount=");
        u61.b(sb, this.mRemainedNewCount, ",scanCount=", i, ", totalScanTime:");
        sb.append(currentTimeMillis);
        sb.append(", labelScan costTime avgScanTimePerMediaItem:");
        sb.append(f);
        kg8.b("GalleryScan.LabelScanner", 3, sb.toString());
        if (i > 1000 || i * 3 > this.mNewCount) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.vm8, com.oplus.aiunit.vision.rda
    public final void onMonitorRecord(@NonNull v3d v3d, boolean z) {
        super.onMonitorRecord(v3d, z);
        markConditionsOnStartScan();
        kg8.b("GalleryScan.LabelScanner", 3, "onMonitorRecord, event = " + v3d + ", reachThreshold = " + z);
        h(v3d, true);
    }

    /* JADX WARNING: Removed duplicated region for block: B:113:0x038e  */
    /* JADX WARNING: Removed duplicated region for block: B:115:0x03a2  */
    /* JADX WARNING: Removed duplicated region for block: B:171:0x05cd  */
    /* JADX WARNING: Removed duplicated region for block: B:172:0x05e3  */
    /* JADX WARNING: Removed duplicated region for block: B:211:0x077a  */
    /* JADX WARNING: Removed duplicated region for block: B:212:0x0785  */
    /* JADX WARNING: Removed duplicated region for block: B:237:0x08d2  */
    /* JADX WARNING: Removed duplicated region for block: B:240:0x090c  */
    @Override // com.oplus.aiunit.vision.vm8
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onScan(int r27, com.oplus.aiunit.vision.aej r28) {
        /*
        // Method dump skipped, instructions count: 2565
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.rjb.onScan(int, com.oplus.aiunit.vision.aej):void");
    }

    @Override // com.oplus.aiunit.vision.vm8
    public final boolean runTaskIsNeedCharging() {
        return false;
    }
}
