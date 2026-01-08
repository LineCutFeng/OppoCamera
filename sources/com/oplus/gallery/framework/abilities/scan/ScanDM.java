package com.oplus.gallery.framework.abilities.scan;

import android.app.Application;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Pair;
import com.baidu.platform.comapi.map.MapController;
import com.oplus.aiunit.vision.aej;
import com.oplus.aiunit.vision.an8;
import com.oplus.aiunit.vision.at8;
import com.oplus.aiunit.vision.bej;
import com.oplus.aiunit.vision.bel;
import com.oplus.aiunit.vision.bp8;
import com.oplus.aiunit.vision.cp8;
import com.oplus.aiunit.vision.cq1;
import com.oplus.aiunit.vision.e93;
import com.oplus.aiunit.vision.ebi;
import com.oplus.aiunit.vision.f26;
import com.oplus.aiunit.vision.fn7;
import com.oplus.aiunit.vision.fp8;
import com.oplus.aiunit.vision.gfi;
import com.oplus.aiunit.vision.h6n;
import com.oplus.aiunit.vision.ign;
import com.oplus.aiunit.vision.j35;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kub;
import com.oplus.aiunit.vision.kv1;
import com.oplus.aiunit.vision.kxj;
import com.oplus.aiunit.vision.m65;
import com.oplus.aiunit.vision.m99;
import com.oplus.aiunit.vision.mp8;
import com.oplus.aiunit.vision.oz1;
import com.oplus.aiunit.vision.pn8;
import com.oplus.aiunit.vision.qci;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.qse;
import com.oplus.aiunit.vision.qwb;
import com.oplus.aiunit.vision.qxj;
import com.oplus.aiunit.vision.r8j;
import com.oplus.aiunit.vision.rf1;
import com.oplus.aiunit.vision.rjb;
import com.oplus.aiunit.vision.s7a;
import com.oplus.aiunit.vision.sud;
import com.oplus.aiunit.vision.to8;
import com.oplus.aiunit.vision.u4c;
import com.oplus.aiunit.vision.us8;
import com.oplus.aiunit.vision.vk4;
import com.oplus.aiunit.vision.vm8;
import com.oplus.aiunit.vision.vnm;
import com.oplus.aiunit.vision.vs8;
import com.oplus.aiunit.vision.w07;
import com.oplus.aiunit.vision.w15;
import com.oplus.aiunit.vision.wel;
import com.oplus.aiunit.vision.wlc;
import com.oplus.aiunit.vision.ws8;
import com.oplus.aiunit.vision.xej;
import com.oplus.aiunit.vision.xm8;
import com.oplus.aiunit.vision.xp8;
import com.oplus.aiunit.vision.ym8;
import com.oplus.aiunit.vision.yn8;
import com.oplus.aiunit.vision.ywj;
import com.oplus.aiunit.vision.zhb;
import com.oplus.aiunit.vision.zt4;
import com.oplus.gallery.business_lib.api.IScanDM;
import com.oplus.gallery.foundation.cvimageprocess.autocrop.CropRatio;
import com.oplus.gallery.framework.abilities.scan.component.AlarmReceiver;
import com.oplus.gallery.framework.abilities.scan.manager.GalleryScanService;
import com.oplus.gallery.framework.abilities.scan.manager.GalleryScanSyncTaskManager;
import com.oplus.gallery.framework.abilities.scan.memories.Memories;
import com.videoeditor.requestconverter.utils.TextUtil;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;

/* compiled from: ScanDM.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/framework/abilities/scan/ScanDM;", "Lcom/oplus/gallery/business_lib/api/IScanDM;", "<init>", "()V", "scanability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nScanDM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScanDM.kt\ncom/oplus/gallery/framework/abilities/scan/ScanDM\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,403:1\n1855#2,2:404\n*S KotlinDebug\n*F\n+ 1 ScanDM.kt\ncom/oplus/gallery/framework/abilities/scan/ScanDM\n*L\n257#1:404,2\n*E\n"})
/* loaded from: classes9.dex */
public final class ScanDM implements IScanDM {
    @Override // com.oplus.gallery.business_lib.api.IScanDM
    public final ArrayList A(Bitmap bitmap, qlc qlc) {
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        return new rjb(context).c(bitmap, qlc);
    }

    /* JADX INFO: finally extract failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.util.HashSet, T] */
    /* JADX WARN: Type inference failed for: r0v103, types: [java.util.HashSet, T] */
    /* JADX WARNING: Code restructure failed: missing block: B:110:0x02ed, code lost:
        if (r2 == null) goto L_0x02f8;
     */
    /* JADX WARNING: Removed duplicated region for block: B:139:0x03f3  */
    /* JADX WARNING: Removed duplicated region for block: B:140:0x0401  */
    /* JADX WARNING: Removed duplicated region for block: B:144:0x040c A[Catch: all -> 0x0421, TryCatch #1 {all -> 0x0421, blocks: (B:142:0x0407, B:144:0x040c, B:146:0x0412, B:147:0x0415), top: B:242:0x0407 }] */
    /* JADX WARNING: Removed duplicated region for block: B:164:0x0454  */
    /* JADX WARNING: Removed duplicated region for block: B:182:0x050d A[Catch: all -> 0x052b, TRY_LEAVE, TryCatch #9 {all -> 0x0534, blocks: (B:167:0x048a, B:184:0x0514, B:188:0x0521, B:168:0x04d3, B:170:0x04d8, B:172:0x04df, B:174:0x04e5, B:176:0x0501, B:182:0x050d, B:185:0x0518, B:186:0x051e), top: B:253:0x048a }] */
    /* JADX WARNING: Removed duplicated region for block: B:197:0x055c  */
    /* JADX WARNING: Removed duplicated region for block: B:198:0x0568  */
    /* JADX WARNING: Removed duplicated region for block: B:238:0x0688  */
    /* JADX WARNING: Removed duplicated region for block: B:295:0x0473 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x01e4  */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x01f0  */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x01fb  */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x0205  */
    @Override // com.oplus.gallery.business_lib.api.IScanDM
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.util.Pair B(android.content.ContextWrapper r25, java.util.LinkedHashMap r26) {
        /*
        // Method dump skipped, instructions count: 1690
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.framework.abilities.scan.ScanDM.B(android.content.ContextWrapper, java.util.LinkedHashMap):android.util.Pair");
    }

    @Override // com.oplus.gallery.business_lib.api.IScanDM
    public final String C(int i, long j) {
        String str;
        ym8.a().getClass();
        String c = m99.c(i);
        if (i == 0 || i == 1 || i != 2) {
            str = "group_name";
        } else {
            str = "merge_group_name";
        }
        j35 j35 = j35.b;
        ebi.a aVar = new ebi.a();
        aVar.f6623a = 0;
        aVar.b = m99.h(i);
        aVar.f = new String[]{str};
        aVar.g = c + " = " + j;
        Intrinsics.checkNotNull(str);
        aVar.m = new bel(str);
        return (String) j35.c(new ebi(aVar));
    }

    @Override // com.oplus.gallery.business_lib.api.IScanDM
    public final void D(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        GalleryScanService.b(context);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v4, resolved type: java.lang.Integer */
    /* JADX DEBUG: Multi-variable search result rejected for r0v5, resolved type: java.lang.Integer */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.oplus.gallery.business_lib.api.IScanDM
    public final Integer E() {
        Integer num;
        xej.f12081a.getClass();
        ebi.a aVar = new ebi.a();
        int i = 0;
        aVar.f6623a = 0;
        aVar.b = 15;
        aVar.f = new String[]{"count(_data)"};
        aVar.g = "invalid != 1 AND is_recycled != 1";
        aVar.m = new e93();
        Cursor cursor = (Cursor) aVar.b().a();
        if (cursor != null) {
            Cursor cursor2 = cursor;
            try {
                Cursor cursor3 = cursor2;
                Throwable th = null;
                if (cursor3.moveToNext()) {
                    num = Integer.valueOf(cursor3.getInt(0));
                } else {
                    num = th;
                }
                if (num != 0) {
                    i = num.intValue();
                }
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        return Integer.valueOf(i);
    }

    @Override // com.oplus.gallery.business_lib.api.IScanDM
    public final List F(Context context, qwb qwb, CropRatio[] cropRatioArr) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(qwb, MapController.ITEM_LAYER_TAG);
        Intrinsics.checkNotNullParameter(cropRatioArr, "targetCropTypes");
        rf1 rf1 = rf1.f9438a;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(qwb, MapController.ITEM_LAYER_TAG);
        Intrinsics.checkNotNullParameter(cropRatioArr, "targetCropTypes");
        return (List) rf1.b(context, CollectionsKt.listOf(qwb), cropRatioArr).get(qwb.w());
    }

    @Override // com.oplus.gallery.business_lib.api.IScanDM
    public final void G() {
        GalleryScanSyncTaskManager.INSTANCE.interruptScan(6);
    }

    @Override // com.oplus.gallery.business_lib.api.IScanDM
    public final int H() {
        return GalleryScanSyncTaskManager.INSTANCE.getScanProgress();
    }

    @Override // com.oplus.gallery.business_lib.api.IScanDM
    public final boolean I(int i, ArrayList arrayList) {
        boolean z;
        int i2;
        Intrinsics.checkNotNullParameter(arrayList, "mediaItems");
        ym8.a().getClass();
        boolean z2 = false;
        if (arrayList.isEmpty()) {
            kg8.K("GalleryScanDataManager", "removeFromLabel, mediaIds is empty!", null);
        } else {
            synchronized (ym8.c) {
                if (i == Integer.MAX_VALUE) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    i2 = wel.e(arrayList);
                } else {
                    i2 = ws8.x(i, arrayList);
                }
                if (i2 > 0) {
                    z2 = true;
                }
            }
        }
        return z2;
    }

    @Override // com.oplus.gallery.business_lib.api.IScanDM
    public final void J(int i, ArrayList arrayList, boolean z) {
        Intrinsics.checkNotNullParameter(arrayList, "groupIdList");
        ym8.a().getClass();
        if (arrayList.isEmpty()) {
            kg8.K("GalleryScanDataManager", "setGroupShowEnable, groupIdList is empty!", null);
            return;
        }
        synchronized (ym8.b) {
            yn8.w(i, arrayList, z, true);
        }
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:45:0x006e */
    /* JADX WARN: Type inference failed for: r3v9, types: [int] */
    /* JADX WARN: Type inference failed for: r3v10, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x00a6  */
    /* JADX WARNING: Unknown variable types count: 1 */
    @Override // com.oplus.gallery.business_lib.api.IScanDM
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String K(android.content.Context r9) {
        /*
        // Method dump skipped, instructions count: 262
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.framework.abilities.scan.ScanDM.K(android.content.Context):java.lang.String");
    }

    @Override // com.oplus.gallery.business_lib.api.IScanDM
    public final Boolean L() {
        return Boolean.valueOf(new ign().o());
    }

    @Override // com.oplus.gallery.business_lib.api.IScanDM
    public final boolean M(ArrayList arrayList, int i, long j, boolean z) {
        boolean x;
        Intrinsics.checkNotNullParameter(arrayList, "groupList");
        ym8.a().getClass();
        if (arrayList.isEmpty()) {
            kg8.K("GalleryScanDataManager", "uniteGroups, groupList is empty!", null);
            return false;
        }
        synchronized (ym8.b) {
            yn8.B(i, j, arrayList);
            x = yn8.x(arrayList, i, j, z);
        }
        return x;
    }

    @Override // com.oplus.gallery.business_lib.api.IScanDM
    public final void N(int i) {
        GalleryScanSyncTaskManager.INSTANCE.doFaceScan(3, new aej(vm8.FACE_AND_HD_FACE_SCAN_TYPE, i, 12));
    }

    @Override // com.oplus.gallery.business_lib.api.IScanDM
    public final boolean O() {
        return GalleryScanSyncTaskManager.INSTANCE.isScannerIdle();
    }

    @Override // com.oplus.gallery.business_lib.api.IScanDM
    public final int P() {
        Integer num;
        int i;
        xej.f12081a.getClass();
        try {
            Result.Companion companion = Result.Companion;
            ebi.a aVar = new ebi.a();
            aVar.f6623a = 0;
            aVar.b = 10;
            aVar.f = xej.b;
            aVar.g = "invalid != 1  AND is_recycled != 1  AND media_type = 3) GROUP BY (scene_id";
            aVar.m = new e93();
            Cursor cursor = (Cursor) aVar.b().a();
            if (cursor != null) {
                Intrinsics.checkNotNull(cursor);
                Cursor cursor2 = cursor;
                Cursor cursor3 = cursor2;
                int columnIndex = cursor3.getColumnIndex("scene_id");
                int columnIndex2 = cursor3.getColumnIndex("count(_id)");
                i = 0;
                while (cursor3.moveToNext()) {
                    long j = cursor3.getLong(columnIndex);
                    long j2 = cursor3.getLong(columnIndex2);
                    if (!TextUtils.isEmpty(zhb.e((int) j))) {
                        i += (int) j2;
                    }
                }
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(cursor2, null);
            } else {
                i = 0;
            }
            num = Result.m99constructorimpl(Integer.valueOf(i));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            num = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r1 = Result.m102exceptionOrNullimpl(num);
        if (r1 != null) {
            kg8.o("ScanHelper", "getVideoLabelCountTrack, get Label query failed!", r1);
        }
        if (Result.m105isFailureimpl(num)) {
            num = 0;
        }
        return ((Number) num).intValue();
    }

    @Override // com.oplus.gallery.business_lib.api.IScanDM
    public final void Q() {
        ym8.a().f12614a = true;
    }

    @Override // com.oplus.gallery.business_lib.api.IScanDM
    public final void R(boolean z) {
        f26.f3932a = z;
    }

    @Override // com.oplus.gallery.business_lib.api.IScanDM
    public final void S(int i) {
        GalleryScanSyncTaskManager.INSTANCE.updateScanProgress(i);
    }

    @Override // com.oplus.gallery.business_lib.api.IScanDM
    public final boolean T(int i, long j, ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "galleryIds");
        ym8.a().getClass();
        boolean z = false;
        if (arrayList.isEmpty()) {
            kg8.K("GalleryScanDataManager", "freeFaceFromGroup, mediaIds is empty!", null);
        } else {
            synchronized (ym8.b) {
                if (yn8.h(i, j, arrayList) > 0) {
                    z = true;
                }
            }
        }
        return z;
    }

    @Override // com.oplus.gallery.business_lib.api.IScanDM
    public final Integer U() {
        Object obj;
        int i = 0;
        try {
            Result.Companion companion = Result.Companion;
            Pattern pattern = m65.f7057a;
            ebi.a aVar = new ebi.a();
            aVar.f6623a = 0;
            aVar.b = 6;
            aVar.f = new String[]{"count(DISTINCT _data)"};
            aVar.g = "no_face != 1  AND (invalid IN (0,4)) AND face_removable != 1  AND is_recycled != 1 ";
            aVar.m = new e93();
            Closeable closeable = (Closeable) j35.b.c(new ebi(aVar));
            Cursor cursor = (Cursor) closeable;
            if (cursor != null && cursor.moveToNext()) {
                i = cursor.getInt(0);
            }
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(closeable, null);
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r1 = Result.m102exceptionOrNullimpl(obj);
        if (r1 != null) {
            kg8.s("GalleryScanPersonPetProviderHelper", 3, null, new to8(r1), 4);
        }
        return Integer.valueOf(i);
    }

    @Override // com.oplus.gallery.business_lib.api.IScanDM
    public final oz1[] V(ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "faceInfoList");
        return ws8.r(arrayList);
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(13:(1:(1:(8:40|110|45|108|46|66|(1:68)|(5:72|(1:74)(6:75|(6:78|(1:80)(1:81)|82|(2:85|114)(1:115)|86|76)|103|87|90|(1:92)(1:93))|(1:95)(1:96)|97|98)(1:116))(1:41))(1:42))(1:43)|110|45|108|46|66|(0)|(1:70)|72|(0)(0)|(0)(0)|97|98) */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x00fa, code lost:
        r0 = th;
     */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0076  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x008c A[Catch: all -> 0x0112, TryCatch #0 {all -> 0x0112, blocks: (B:5:0x0047, B:14:0x0070, B:19:0x007b, B:20:0x007e, B:21:0x0080, B:23:0x008c, B:31:0x009e, B:50:0x0100), top: B:99:0x0047 }] */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0094  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x00c7  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x00e3 A[Catch: all -> 0x0105, TRY_LEAVE, TryCatch #3 {all -> 0x0105, blocks: (B:32:0x00b9, B:34:0x00be, B:41:0x00cd, B:42:0x00d8, B:43:0x00e3), top: B:105:0x00b9 }] */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x0128  */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x0134  */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x0156  */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x015e  */
    /* JADX WARNING: Removed duplicated region for block: B:95:0x0255  */
    /* JADX WARNING: Removed duplicated region for block: B:96:0x025e  */
    @Override // com.oplus.gallery.business_lib.api.IScanDM
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean W(androidx.fragment.app.FragmentActivity r24, long r25, long r27, int r29) {
        /*
        // Method dump skipped, instructions count: 622
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.framework.abilities.scan.ScanDM.W(androidx.fragment.app.FragmentActivity, long, long, int):boolean");
    }

    @Override // com.oplus.gallery.business_lib.api.IScanDM
    public final String X() {
        xej.f12081a.getClass();
        Pattern pattern = m65.f7057a;
        StringBuilder sb = new StringBuilder();
        try {
            ebi.a aVar = new ebi.a();
            int i = 0;
            aVar.f6623a = 0;
            aVar.b = 10;
            aVar.f = xej.b;
            aVar.g = "(invalid IN (0,4)) AND is_recycled != 1 AND media_type == 1 ) GROUP BY (scene_id";
            aVar.m = new e93();
            Cursor cursor = (Cursor) aVar.b().a();
            if (cursor != null) {
                Cursor cursor2 = cursor;
                Cursor cursor3 = cursor2;
                int columnIndex = cursor3.getColumnIndex("scene_id");
                int columnIndex2 = cursor3.getColumnIndex("count(_id)");
                while (cursor3.moveToNext()) {
                    long j = cursor3.getLong(columnIndex);
                    long j2 = cursor3.getLong(columnIndex2);
                    if (!TextUtils.isEmpty(zhb.e((int) j))) {
                        int i2 = i + 1;
                        if (i > 0) {
                            sb.append("|");
                        }
                        sb.append(j);
                        sb.append("-");
                        sb.append(j2);
                        i = i2;
                    }
                }
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(cursor2, null);
            }
        } catch (Exception e) {
            kg8.o("ScanHelper", "statisticsImageLabelMap, get Label query failed!", e);
        }
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        return sb2;
    }

    @Override // com.oplus.gallery.business_lib.api.IScanDM
    public final Boolean Y(int i) {
        boolean z;
        if (i == 4) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override // com.oplus.gallery.business_lib.api.IScanDM
    public final ArrayList Z(String str, long j) {
        StringBuilder sb;
        ArrayList b = vk4.b(str, "filePath");
        try {
            if (str.isEmpty()) {
                kg8.G(3, "GalleryScanProviderHelper", "queryMediaTableData, target filePath is empty");
            } else {
                try {
                    String str2 = " ABS(datetaken - " + j + ")";
                    ebi.a aVar = new ebi.a();
                    aVar.f6623a = 0;
                    aVar.b = 0;
                    aVar.f = qwb.h0();
                    aVar.g = "datetaken BETWEEN " + (j - 31536000000L) + " AND " + (31536000000L + j) + " AND _data != '" + str + "'";
                    aVar.k = str2;
                    aVar.m = new wlc();
                    aVar.l = String.valueOf(5);
                    List list = (List) new ebi(aVar).a();
                    if (list != null) {
                        b.addAll(list);
                    }
                    sb = new StringBuilder("queryMediaTableData end, list: ");
                } catch (Exception e) {
                    kg8.l("GalleryScanProviderHelper", 3, "queryMediaTableData, failed", e);
                    sb = new StringBuilder("queryMediaTableData end, list: ");
                }
                sb.append(b.size());
                kg8.b("GalleryScanProviderHelper", 3, sb.toString());
            }
            Intrinsics.checkNotNullExpressionValue(b, "queryMediaTableData(...)");
            return b;
        } catch (Throwable th) {
            kg8.b("GalleryScanProviderHelper", 3, "queryMediaTableData end, list: " + b.size());
            throw th;
        }
    }

    @Override // com.oplus.gallery.business_lib.api.IScanDM
    public final ArrayList a(int i, String... strArr) {
        Intrinsics.checkNotNullParameter(strArr, "parameters");
        ArrayList t = ws8.t(i, ArraysKt.toList(strArr));
        Intrinsics.checkNotNullExpressionValue(t, "queryFaceInfoList(...)");
        return t;
    }

    @Override // com.oplus.gallery.business_lib.api.IScanDM
    public final StringBuilder a0(Context context, qlc qlc) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        StringBuilder sb = new StringBuilder();
        qxj qxj = qxj.f9206a;
        List listOf = CollectionsKt.listOf(qlc);
        qxj.getClass();
        ArrayList<kv1> v = ws8.v(qxj.b(listOf));
        if (v != null) {
            for (kv1 kv1 : v) {
                String e = zhb.e(kv1.g);
                sb.append(context.getString(R$string.scan_label_desc));
                sb.append(kv1.g);
                sb.append(context.getString(R$string.scan_label_separator));
                sb.append(e);
            }
        }
        return sb;
    }

    @Override // com.oplus.gallery.business_lib.api.IScanDM
    public final List b(List list, ArrayList arrayList, boolean z) {
        Intrinsics.checkNotNullParameter(list, "queryFaceInfoList");
        Intrinsics.checkNotNullParameter(arrayList, "newCvFaceClusters");
        if (!z) {
            return fn7.b(list, arrayList);
        }
        w15 w15 = (w15) list.get(0);
        fn7.c(w15, (w15) arrayList.get(0));
        return CollectionsKt.listOf(w15);
    }

    @Override // com.oplus.gallery.business_lib.api.IScanDM
    public final void c(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ym8.a().getClass();
        new Handler(context.getMainLooper()).postDelayed(new xm8(), 1000);
    }

    /* JADX WARNING: Removed duplicated region for block: B:22:0x010b  */
    @Override // com.oplus.gallery.business_lib.api.IScanDM
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int d(java.util.List r19, android.content.Context r20) {
        /*
        // Method dump skipped, instructions count: 280
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.framework.abilities.scan.ScanDM.d(java.util.List, android.content.Context):int");
    }

    @Override // com.oplus.gallery.business_lib.api.IScanDM
    public final Object e(qlc qlc) {
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        qxj.f9206a.getClass();
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        ebi.a aVar = new ebi.a();
        aVar.f6623a = 0;
        aVar.b = 24;
        aVar.f = new String[]{" * "};
        aVar.g = m65.G(1, "_data");
        aVar.h = m65.C(CollectionsKt.listOf(qlc.w()));
        aVar.m = new e93();
        Closeable closeable = (Cursor) qci.a(aVar);
        th = null;
        if (closeable == null) {
            return th;
        }
        closeable = closeable;
        try {
            Cursor cursor = (Cursor) closeable;
            if (cursor.getCount() > 0) {
                ywj.k.getClass();
                ArrayList a2 = ywj.a.a(cursor);
                if (true ^ a2.isEmpty()) {
                    return a2.get(0);
                }
            }
            Unit unit = Unit.INSTANCE;
            return th;
        } catch (Throwable th) {
            throw th;
        }
        try {
            throw th;
        } finally {
            CloseableKt.closeFinally(closeable, th);
        }
    }

    @Override // com.oplus.gallery.business_lib.api.IScanDM
    public final List f(ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "imageList");
        List<qlc> newListIfTooMany = Memories.getNewListIfTooMany(arrayList);
        Intrinsics.checkNotNullExpressionValue(newListIfTooMany, "getNewListIfTooMany(...)");
        return newListIfTooMany;
    }

    @Override // com.oplus.gallery.business_lib.api.IScanDM
    public final void g(Application application) {
        Intrinsics.checkNotNullParameter(application, "context");
        kg8.o("ScanDM", "ScanDM: initScanModule", null);
        int i = AlarmReceiver.f14231a;
        if (an8.a(application)) {
            long currentTimeMillis = System.currentTimeMillis();
            long a2 = AlarmReceiver.a();
            if (currentTimeMillis > a2) {
                a2 += TextUtil.ONE_DAY;
            }
            AlarmReceiver.c(a2, application);
        }
        GalleryScanService.b(application);
        Job unused = BuildersKt__Builders_commonKt.launch$default(vnm.f11351a, null, null, new bej(application, null), 3, null);
    }

    @Override // com.oplus.gallery.business_lib.api.IScanDM
    public final String h(int i) {
        Object obj;
        xej.f12081a.getClass();
        StringBuilder sb = new StringBuilder("(invalid IN (0,4)) AND is_recycled != 1 AND ");
        Pattern pattern = m65.f7057a;
        sb.append("media_type == " + i);
        sb.append(" ) GROUP BY (scene_id");
        StringBuilder sb2 = new StringBuilder();
        try {
            Result.Companion companion = Result.Companion;
            ebi.a aVar = new ebi.a();
            int i2 = 0;
            aVar.f6623a = 0;
            aVar.b = 10;
            aVar.f = xej.b;
            aVar.g = sb.toString();
            aVar.l = "30";
            aVar.m = new e93();
            Cursor cursor = (Cursor) new ebi(aVar).a();
            Unit unit = null;
            if (cursor != null) {
                Intrinsics.checkNotNull(cursor);
                Cursor cursor2 = cursor;
                Cursor cursor3 = cursor2;
                int columnIndex = cursor3.getColumnIndex("scene_id");
                while (cursor3.moveToNext()) {
                    String e = zhb.e((int) cursor3.getLong(columnIndex));
                    if (!TextUtils.isEmpty(e)) {
                        int i3 = i2 + 1;
                        if (i2 > 0) {
                            sb2.append(",");
                        }
                        sb2.append(e);
                        i2 = i3;
                    }
                }
                Unit unit2 = Unit.INSTANCE;
                CloseableKt.closeFinally(cursor2, null);
                unit = Unit.INSTANCE;
            }
            obj = Result.m99constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r6 = Result.m102exceptionOrNullimpl(obj);
        if (r6 != null) {
            kg8.l("ScanHelper", 3, "getLabelsByMediaTypeTrack, get Label query failed!", r6);
        }
        String sb3 = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(sb3, "toString(...)");
        return sb3;
    }

    @Override // com.oplus.gallery.business_lib.api.IScanDM
    public final void i() {
        GalleryScanSyncTaskManager.INSTANCE.interruptScan(12);
    }

    @Override // com.oplus.gallery.business_lib.api.IScanDM
    public final String j() {
        xej.f12081a.getClass();
        StringBuilder sb = new StringBuilder();
        try {
            ebi.a aVar = new ebi.a();
            int i = 0;
            aVar.f6623a = 0;
            aVar.b = 10;
            aVar.f = xej.b;
            aVar.g = "invalid != 1 AND is_recycled != 1 AND media_type == 3 ) GROUP BY (scene_id";
            aVar.m = new e93();
            Cursor cursor = (Cursor) aVar.b().a();
            if (cursor != null) {
                Cursor cursor2 = cursor;
                Cursor cursor3 = cursor2;
                int columnIndex = cursor3.getColumnIndex("scene_id");
                int columnIndex2 = cursor3.getColumnIndex("count(_id)");
                while (cursor3.moveToNext()) {
                    int i2 = i + 1;
                    if (i > 0) {
                        sb.append("|");
                    }
                    long j = cursor3.getLong(columnIndex);
                    long j2 = cursor3.getLong(columnIndex2);
                    if (!TextUtils.isEmpty(zhb.e((int) j))) {
                        sb.append(j);
                        sb.append("-");
                        sb.append(j2);
                    }
                    i = i2;
                }
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(cursor2, null);
            }
        } catch (Exception e) {
            kg8.o("ScanHelper", "getVideoLabelTrack, get Label query failed!", e);
        }
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        return sb2;
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x00a4  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x00b2 A[ORIG_RETURN, RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    @Override // com.oplus.gallery.business_lib.api.IScanDM
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean k(int r6, int r7, long r8, java.lang.String r10) {
        /*
            r5 = this;
            java.lang.String r5 = "relationName"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r5)
            com.oplus.aiunit.vision.ym8 r0 = com.oplus.aiunit.vision.ym8.a()
            java.lang.Long r8 = java.lang.Long.valueOf(r8)
            r0.getClass()
            long r8 = r8.longValue()
            java.lang.String r0 = " = "
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r5)
            r5 = 3
            r1 = 0
            kotlin.Result$Companion r2 = kotlin.Result.Companion     // Catch: all -> 0x0091
            android.content.ContentValues r2 = new android.content.ContentValues     // Catch: all -> 0x0091
            r2.<init>()     // Catch: all -> 0x0091
            java.lang.String r3 = "relation_type"
            java.lang.Integer r4 = java.lang.Integer.valueOf(r6)     // Catch: all -> 0x0091
            r2.put(r3, r4)     // Catch: all -> 0x0091
            com.oplus.gallery.business_lib.model.data.pet.RelationShipType r3 = com.oplus.gallery.business_lib.model.data.pet.RelationShipType.CUSTOM     // Catch: all -> 0x0091
            int r3 = r3.ordinal()     // Catch: all -> 0x0091
            java.lang.String r4 = "custom_relation"
            if (r6 != r3) goto L_0x003b
            r2.put(r4, r10)     // Catch: all -> 0x0091
            goto L_0x0040
        L_0x003b:
            java.lang.String r6 = ""
            r2.put(r4, r6)     // Catch: all -> 0x0091
        L_0x0040:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: all -> 0x0091
            r6.<init>()     // Catch: all -> 0x0091
            java.lang.String r10 = com.oplus.aiunit.vision.m99.c(r7)     // Catch: all -> 0x0091
            java.lang.String r10 = r10.concat(r0)     // Catch: all -> 0x0091
            r6.append(r10)     // Catch: all -> 0x0091
            r6.append(r8)     // Catch: all -> 0x0091
            com.oplus.aiunit.vision.h6n$a r8 = new com.oplus.aiunit.vision.h6n$a     // Catch: all -> 0x0091
            r8.<init>()     // Catch: all -> 0x0091
            r8.f6623a = r1     // Catch: all -> 0x0091
            int r7 = com.oplus.aiunit.vision.m99.i(r7)     // Catch: all -> 0x0091
            r8.b = r7     // Catch: all -> 0x0091
            java.lang.String r7 = "no-notify"
            java.lang.String r9 = "1"
            java.util.LinkedHashMap<java.lang.String, java.lang.String> r10 = r8.e     // Catch: all -> 0x0091
            r10.put(r7, r9)     // Catch: all -> 0x0091
            java.lang.String r6 = r6.toString()     // Catch: all -> 0x0091
            r8.g = r6     // Catch: all -> 0x0091
            com.oplus.aiunit.vision.gxj r6 = new com.oplus.aiunit.vision.gxj     // Catch: all -> 0x0091
            r6.<init>(r2, r5)     // Catch: all -> 0x0091
            r8.f = r6     // Catch: all -> 0x0091
            com.oplus.aiunit.vision.h6n r6 = new com.oplus.aiunit.vision.h6n     // Catch: all -> 0x0091
            r6.<init>(r8)     // Catch: all -> 0x0091
            java.lang.Integer r6 = r6.a()     // Catch: all -> 0x0091
            java.lang.String r7 = "exec(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r7)     // Catch: all -> 0x0091
            int r6 = r6.intValue()     // Catch: all -> 0x0091
            kotlin.Unit r7 = kotlin.Unit.INSTANCE     // Catch: all -> 0x008f
            java.lang.Object r7 = kotlin.Result.m99constructorimpl(r7)     // Catch: all -> 0x008f
            goto L_0x009e
        L_0x008f:
            r7 = move-exception
            goto L_0x0094
        L_0x0091:
            r6 = move-exception
            r7 = r6
            r6 = r1
        L_0x0094:
            kotlin.Result$Companion r8 = kotlin.Result.Companion
            java.lang.Object r7 = kotlin.ResultKt.createFailure(r7)
            java.lang.Object r7 = kotlin.Result.m99constructorimpl(r7)
        L_0x009e:
            java.lang.Throwable r7 = kotlin.Result.m102exceptionOrNullimpl(r7)
            if (r7 == 0) goto L_0x00b0
            com.oplus.aiunit.vision.hq8 r8 = new com.oplus.aiunit.vision.hq8
            r8.<init>(r7)
            r7 = 4
            java.lang.String r9 = "GalleryScanPersonPetProviderHelper"
            r10 = 0
            com.oplus.aiunit.vision.kg8.s(r9, r5, r10, r8, r7)
        L_0x00b0:
            if (r6 <= 0) goto L_0x00b3
            r1 = 1
        L_0x00b3:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.framework.abilities.scan.ScanDM.k(int, int, long, java.lang.String):boolean");
    }

    @Override // com.oplus.gallery.business_lib.api.IScanDM
    public final Pair l(Context context, String str, long j, int i) {
        long j2;
        Object obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "name");
        ym8.a().getClass();
        if (j > LockFreeTaskQueueCore.HEAD_MASK) {
            j2 = yn8.l(i);
        } else {
            j2 = j;
        }
        int i2 = 0;
        try {
            Result.Companion companion = Result.Companion;
            long currentTimeMillis = System.currentTimeMillis();
            h6n.a aVar = new h6n.a();
            aVar.f6623a = 0;
            aVar.b = m99.i(i);
            aVar.g = m99.c(i) + " = " + j;
            aVar.f = new s7a(j2, currentTimeMillis, i, str) { // from class: com.oplus.aiunit.vision.tn8

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ int f10429a;
                public final /* synthetic */ String b;
                public final /* synthetic */ long c;
                public final /* synthetic */ long d;

                {
                    this.f10429a = r5;
                    this.b = r6;
                    this.c = r1;
                    this.d = r3;
                }

                @Override // com.oplus.aiunit.vision.s7a
                public final Object convert(Object obj2) {
                    Void r6 = (Void) obj2;
                    ContentValues contentValues = new ContentValues();
                    int i3 = this.f10429a;
                    String str2 = this.b;
                    long j3 = this.c;
                    if (i3 == 0 || i3 == 1) {
                        contentValues.put("group_name", str2);
                        contentValues.put("is_manual", (Integer) 1);
                        contentValues.put("group_id", Long.valueOf(j3));
                        contentValues.put("manual_date", Long.valueOf(this.d));
                    } else if (i3 == 2) {
                        contentValues.put("merge_group_name", str2);
                        contentValues.put("merge_group_id", Long.valueOf(j3));
                    }
                    return contentValues;
                }
            };
            Integer a2 = new h6n(aVar).a();
            Intrinsics.checkNotNullExpressionValue(a2, "exec(...)");
            i2 = a2.intValue();
            int i3 = at8.f2072a;
            r8j.k(context, null, "pref_last_manual_group_time_key", currentTimeMillis);
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r0 = Result.m102exceptionOrNullimpl(obj);
        if (r0 != null) {
            kg8.s("GalleryScanPersonPetProviderHelper", 3, null, new xp8(r0), 4);
        }
        Pair pair = new Pair(Long.valueOf(j2), Integer.valueOf(i2));
        Intrinsics.checkNotNullExpressionValue(pair, "renameGroup(...)");
        return pair;
    }

    @Override // com.oplus.gallery.business_lib.api.IScanDM
    public final ArrayList m(ArrayList arrayList) {
        String str;
        String str2;
        String str3;
        Intrinsics.checkNotNullParameter(arrayList, "list");
        ym8.a().getClass();
        Intrinsics.checkNotNullParameter(arrayList, "imageList");
        ArrayList arrayList2 = new ArrayList();
        if (arrayList.isEmpty()) {
            kg8.H("GalleryScanPersonPetProviderHelper", 3, bp8.INSTANCE);
        } else {
            kg8.c("GalleryScanPersonPetProviderHelper", 3, new cp8(arrayList.size()));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                cq1 cq1 = (cq1) it.next();
                ContentValues contentValues = new ContentValues();
                String str4 = cq1.f;
                if (!(str4 == null || (str3 = cq1.i) == null || (StringsKt__StringsJVMKt.equals(str4, str3, true)))) {
                    contentValues.put("_data", cq1.i);
                }
                contentValues.put("is_recycled", Boolean.FALSE);
                h6n.a aVar = new h6n.a();
                aVar.f6623a = 0;
                aVar.b = 6;
                aVar.f = new pn8(0, contentValues);
                aVar.g = "_data = ? ";
                aVar.h = new String[]{cq1.f};
                h6n h6n = new h6n(aVar);
                Intrinsics.checkNotNull(h6n);
                arrayList2.add(h6n);
                h6n.a aVar2 = new h6n.a();
                aVar2.f6623a = 0;
                aVar2.b = 47;
                aVar2.f = new s7a(contentValues) { // from class: com.oplus.aiunit.vision.qn8

                    /* renamed from: a  reason: collision with root package name */
                    public final /* synthetic */ ContentValues f9070a;

                    {
                        this.f9070a = r1;
                    }

                    @Override // com.oplus.aiunit.vision.s7a
                    public final Object convert(Object obj) {
                        Void r1 = (Void) obj;
                        ContentValues contentValues2 = this.f9070a;
                        Intrinsics.checkNotNullParameter(contentValues2, "$value");
                        return contentValues2;
                    }
                };
                aVar2.g = "_data = ? ";
                aVar2.h = new String[]{cq1.f};
                h6n h6n2 = new h6n(aVar2);
                Intrinsics.checkNotNull(h6n2);
                arrayList2.add(h6n2);
                h6n.a aVar3 = new h6n.a();
                aVar3.f6623a = 0;
                aVar3.b = 42;
                aVar3.f = new qse(1, contentValues);
                aVar3.g = "_data = ? ";
                aVar3.h = new String[]{cq1.f};
                h6n h6n3 = new h6n(aVar3);
                Intrinsics.checkNotNull(h6n3);
                arrayList2.add(h6n3);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        if (arrayList.isEmpty()) {
            kg8.K("GalleryScanProviderHelper", "changedLabelsImage, imageList is empty!", null);
        } else {
            int size = arrayList.size();
            kg8.e("GalleryScanProviderHelper", "changedLabelsImage, imageList.mSize: " + size, null);
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                cq1 cq12 = (cq1) it2.next();
                ContentValues contentValues2 = new ContentValues();
                String str5 = cq12.f;
                if (!(str5 == null || (str2 = cq12.i) == null || str5.equalsIgnoreCase(str2))) {
                    contentValues2.put("_data", cq12.i);
                }
                contentValues2.put("is_recycled", Boolean.FALSE);
                h6n.a aVar4 = new h6n.a();
                aVar4.f6623a = 0;
                aVar4.b = 10;
                aVar4.f = new vs8(contentValues2);
                aVar4.g = "_data = ?";
                aVar4.h = new String[]{cq12.f};
                arrayList3.add(new h6n(aVar4));
            }
        }
        sud sud = sud.f10084a;
        Intrinsics.checkNotNullParameter(arrayList, "imageList");
        ArrayList arrayList4 = new ArrayList();
        if (arrayList.isEmpty()) {
            kg8.K("OcrPagesDBHelper", "getOcrPagesUpdateReqList, imageList is empty!", null);
        } else {
            int size2 = arrayList.size();
            kg8.e("OcrPagesDBHelper", "getOcrPagesUpdateReqList, imageList.mSize: " + size2, null);
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                cq1 cq13 = (cq1) it3.next();
                ContentValues contentValues3 = new ContentValues();
                String str6 = cq13.f;
                if (!(str6 == null || (str = cq13.i) == null || (StringsKt__StringsJVMKt.equals(str6, str, true)))) {
                    contentValues3.put("_data", cq13.i);
                }
                contentValues3.put("is_recycled", Boolean.FALSE);
                h6n.a aVar5 = new h6n.a();
                aVar5.f6623a = 0;
                aVar5.b = 15;
                aVar5.f = new kub(contentValues3, 1);
                aVar5.g = "_data = ?";
                aVar5.h = new String[]{cq13.f};
                arrayList4.add(new h6n(aVar5));
            }
        }
        ArrayList arrayList5 = new ArrayList();
        if (arrayList.isEmpty()) {
            kg8.K("GalleryScanProviderHelper", "getSeniorMediaUpdateReqList, imageList is empty!", null);
        } else {
            int size3 = arrayList.size();
            kg8.e("GalleryScanProviderHelper", "getSeniorMediaUpdateReqList, imageList.mSize: " + size3, null);
            Iterator it4 = arrayList.iterator();
            while (it4.hasNext()) {
                cq1 cq14 = (cq1) it4.next();
                ContentValues contentValues4 = new ContentValues();
                if (!TextUtils.isEmpty(cq14.f) && !TextUtils.isEmpty(cq14.i) && !cq14.f.equalsIgnoreCase(cq14.i)) {
                    contentValues4.put("_data", cq14.i);
                }
                h6n.a aVar6 = new h6n.a();
                aVar6.f6623a = 0;
                aVar6.b = 24;
                aVar6.f = new us8(contentValues4);
                aVar6.g = "_data = ?";
                aVar6.h = new String[]{cq14.f};
                arrayList5.add(new h6n(aVar6));
            }
        }
        ArrayList arrayList6 = new ArrayList();
        arrayList6.addAll(arrayList2);
        arrayList6.addAll(arrayList3);
        arrayList6.addAll(arrayList4);
        arrayList6.addAll(arrayList5);
        Intrinsics.checkNotNullExpressionValue(arrayList6, "getScanUpdateReqList(...)");
        return arrayList6;
    }

    @Override // com.oplus.gallery.business_lib.api.IScanDM
    public final Integer n() {
        Object obj;
        int i = 0;
        try {
            Result.Companion companion = Result.Companion;
            gfi.a aVar = new gfi.a();
            aVar.f6623a = 0;
            aVar.b = 20;
            aVar.h = new e93();
            aVar.f = "SELECT count(local_media._id) FROM local_media INNER JOIN scan_face ON local_media._data=scan_face._data WHERE " + ("no_face != 1  AND " + m65.m("scan_face") + " AND is_recycled != 1  AND local_media.media_type = 1");
            aVar.g = null;
            Closeable closeable = (Closeable) j35.b.d(new gfi(aVar));
            Cursor cursor = (Cursor) closeable;
            if (cursor != null && cursor.moveToNext()) {
                i = cursor.getInt(0);
            }
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(closeable, null);
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r5 = Result.m102exceptionOrNullimpl(obj);
        if (r5 != null) {
            kg8.s("GalleryScanPersonPetProviderHelper", 3, null, new fp8(r5), 4);
        }
        return Integer.valueOf(i);
    }

    @Override // com.oplus.gallery.business_lib.api.IScanDM
    public final Integer o() {
        Object obj;
        int i = 0;
        try {
            Result.Companion companion = Result.Companion;
            gfi.a aVar = new gfi.a();
            aVar.f6623a = 0;
            aVar.b = 20;
            aVar.h = new e93();
            aVar.f = "SELECT count(local_media._id) FROM local_media INNER JOIN scan_face ON local_media._data=scan_face._data WHERE no_face != 1  AND scan_face.invalid != 1  AND is_recycled != 1  AND local_media.media_type = 3";
            aVar.g = null;
            Closeable closeable = (Closeable) j35.b.d(new gfi(aVar));
            Cursor cursor = (Cursor) closeable;
            if (cursor != null && cursor.moveToNext()) {
                i = cursor.getInt(0);
            }
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(closeable, null);
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r1 = Result.m102exceptionOrNullimpl(obj);
        if (r1 != null) {
            kg8.s("GalleryScanPersonPetProviderHelper", 3, null, new mp8(r1), 4);
        }
        return Integer.valueOf(i);
    }

    @Override // com.oplus.gallery.business_lib.api.IScanDM
    public final String p() {
        qxj.f9206a.getClass();
        return w07.e(kxj.INSTANCE);
    }

    @Override // com.oplus.gallery.business_lib.api.IScanDM
    public final String q() {
        Object obj;
        xej.f12081a.getClass();
        StringBuilder sb = new StringBuilder();
        gfi.a aVar = new gfi.a();
        int i = 0;
        aVar.f6623a = 0;
        aVar.b = 20;
        aVar.h = new e93();
        aVar.f = " SELECT local_media._id, local_media.media_type, local_media._data, local_media.tagflags, scan_label.scene_id, scan_label.invalid, scan_label.is_recycled FROM local_media INNER JOIN scan_label ON local_media._data=scan_label._data WHERE (scan_label.invalid IN (0,4)) AND is_recycled != 1  AND (tagflags > 0  AND local_media.media_type = 1 AND tagflags&8388608 = 8388608) GROUP BY scene_id LIMIT 30";
        Unit unit = null;
        aVar.g = null;
        gfi a2 = aVar.a();
        try {
            Result.Companion companion = Result.Companion;
            Cursor cursor = (Cursor) j35.b.d(a2);
            if (cursor != null) {
                Intrinsics.checkNotNull(cursor);
                Cursor cursor2 = cursor;
                Cursor cursor3 = cursor2;
                int columnIndex = cursor3.getColumnIndex("scene_id");
                while (cursor3.moveToNext()) {
                    String e = zhb.e((int) cursor3.getLong(columnIndex));
                    if (!TextUtils.isEmpty(e)) {
                        int i2 = i + 1;
                        if (i > 0) {
                            sb.append(",");
                        }
                        sb.append(e);
                        i = i2;
                    }
                }
                Unit unit2 = Unit.INSTANCE;
                CloseableKt.closeFinally(cursor2, null);
                unit = Unit.INSTANCE;
            }
            obj = Result.m99constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r0 = Result.m102exceptionOrNullimpl(obj);
        if (r0 != null) {
            kg8.l("ScanHelper", 3, "getOliveLabelsTrack, get Label query failed!", r0);
        }
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        return sb2;
    }

    @Override // com.oplus.gallery.business_lib.api.IScanDM
    public final boolean r(Context context) {
        StringBuilder sb;
        Intrinsics.checkNotNullParameter(context, "context");
        boolean z = r8j.f(context, "pref_component").getBoolean("has_hd_face_foreground_scan_over", false);
        u4c.a("needFaceScan: scannedOnForeground = ", z, "GalleryScanProviderHelper", 3);
        if (!z) {
            return true;
        }
        long e = r8j.e(context, "pref_component", "last_foreground_scan_over_time_key", 0);
        ArrayList arrayList = new ArrayList();
        try {
            try {
                ebi.a aVar = new ebi.a();
                aVar.f6623a = 0;
                aVar.b = 0;
                aVar.f = qwb.h0();
                aVar.g = "datetaken BETWEEN " + e + " AND " + System.currentTimeMillis();
                aVar.m = new wlc();
                aVar.l = String.valueOf(1);
                List list = (List) aVar.b().a();
                if (list != null) {
                    arrayList.addAll(list);
                }
                sb = new StringBuilder("hasLocalMediaIncreased end, list: ");
            } catch (Exception e2) {
                kg8.l("GalleryScanProviderHelper", 3, "hasLocalMediaIncreased, failed", e2);
                sb = new StringBuilder("hasLocalMediaIncreased end, list: ");
            }
            sb.append(arrayList.size());
            kg8.b("GalleryScanProviderHelper", 3, sb.toString());
            return true ^ arrayList.isEmpty();
        } catch (Throwable th) {
            kg8.b("GalleryScanProviderHelper", 3, "hasLocalMediaIncreased end, list: " + arrayList.size());
            throw th;
        }
    }

    @Override // com.oplus.gallery.business_lib.api.IScanDM
    public final void s(List<w15> list) {
        Intrinsics.checkNotNullParameter(list, "faceInfoList");
        ws8.z(list);
    }

    @Override // com.oplus.gallery.business_lib.api.IScanDM
    public final ArrayList t(qlc qlc, boolean z) {
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        rjb rjb = new rjb(context);
        return rjb.c(rjb.getThumbnail(qlc, z), qlc);
    }

    @Override // com.oplus.gallery.business_lib.api.IScanDM
    public final int u() {
        Integer num;
        int i;
        xej.f12081a.getClass();
        Pattern pattern = m65.f7057a;
        try {
            Result.Companion companion = Result.Companion;
            ebi.a aVar = new ebi.a();
            aVar.f6623a = 0;
            aVar.b = 10;
            aVar.f = xej.b;
            aVar.g = "(invalid IN (0,4)) AND is_recycled != 1  AND media_type = 1) GROUP BY (scene_id";
            aVar.m = new e93();
            Cursor cursor = (Cursor) aVar.b().a();
            if (cursor != null) {
                Intrinsics.checkNotNull(cursor);
                Cursor cursor2 = cursor;
                Cursor cursor3 = cursor2;
                int columnIndex = cursor3.getColumnIndex("scene_id");
                int columnIndex2 = cursor3.getColumnIndex("count(_id)");
                i = 0;
                while (cursor3.moveToNext()) {
                    long j = cursor3.getLong(columnIndex);
                    long j2 = cursor3.getLong(columnIndex2);
                    if (!TextUtils.isEmpty(zhb.e((int) j))) {
                        i += (int) j2;
                    }
                }
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(cursor2, null);
            } else {
                i = 0;
            }
            num = Result.m99constructorimpl(Integer.valueOf(i));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            num = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r1 = Result.m102exceptionOrNullimpl(num);
        if (r1 != null) {
            kg8.o("ScanHelper", "getVideoLabelCountTrack, get Label query failed!", r1);
        }
        if (Result.m105isFailureimpl(num)) {
            num = 0;
        }
        return ((Number) num).intValue();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v4, resolved type: java.lang.Integer */
    /* JADX DEBUG: Multi-variable search result rejected for r0v5, resolved type: java.lang.Integer */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.oplus.gallery.business_lib.api.IScanDM
    public final Integer v() {
        Integer num;
        xej.f12081a.getClass();
        ebi.a aVar = new ebi.a();
        int i = 0;
        aVar.f6623a = 0;
        aVar.b = 15;
        aVar.f = new String[]{"count(_data)"};
        aVar.g = "invalid != 1 AND is_recycled != 1 AND is_sync = 1";
        aVar.m = new e93();
        Cursor cursor = (Cursor) aVar.b().a();
        if (cursor != null) {
            Cursor cursor2 = cursor;
            try {
                Cursor cursor3 = cursor2;
                Throwable th = null;
                if (cursor3.moveToNext()) {
                    num = Integer.valueOf(cursor3.getInt(0));
                } else {
                    num = th;
                }
                if (num != 0) {
                    i = num.intValue();
                }
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        return Integer.valueOf(i);
    }

    @Override // com.oplus.gallery.business_lib.api.IScanDM
    public final void w(ArrayList arrayList, boolean z) {
        Intrinsics.checkNotNullParameter(arrayList, "updateList");
        ws8.b(arrayList, z);
    }

    @Override // com.oplus.gallery.business_lib.api.IScanDM
    public final Rect[] x(Context context, Bitmap bitmap, String str, float[] fArr) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(str, "imageFilePath");
        Intrinsics.checkNotNullParameter(fArr, "ratios");
        rf1 rf1 = rf1.f9438a;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(str, "imageFilePath");
        Intrinsics.checkNotNullParameter(fArr, "targetAspectRatios");
        rf1.d(context);
        ArrayList arrayList = new ArrayList(fArr.length);
        for (float f : fArr) {
            CropRatio.Companion.getClass();
            arrayList.add(CropRatio.b.a(f));
        }
        return rf1.c(bitmap, str, (CropRatio[]) arrayList.toArray(new CropRatio[0]), MapsKt.emptyMap(), rf1.a(rf1.e(CollectionsKt.mutableListOf(str)), str, bitmap));
    }

    @Override // com.oplus.gallery.business_lib.api.IScanDM
    public final ArrayList y(int i, String str, int... iArr) {
        Intrinsics.checkNotNullParameter(iArr, "expressionDetails");
        ArrayList u = ws8.u(i, str, iArr, true);
        Intrinsics.checkNotNullExpressionValue(u, "queryFaceInfoListByGroupId(...)");
        return u;
    }

    @Override // com.oplus.gallery.business_lib.api.IScanDM
    public final int z() {
        return ws8.w();
    }
}
