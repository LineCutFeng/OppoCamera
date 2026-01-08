package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.text.TextUtils;
import com.oplus.aiunit.vision.ebi;
import com.oplus.aiunit.vision.h6n;
import com.oplus.aiunit.vision.ld5;
import com.oplus.aiunit.vision.nz1;
import com.oplus.gallery.framework.abilities.album.FullSyncFrom;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.oplus.gallery.standard_lib.file.utils.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* compiled from: MediaScanner.java */
/* loaded from: classes9.dex */
public final class pmc extends vm8 {
    public static ArrayList a(List list, Boolean bool) {
        String str;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            String m = a.m(str2);
            if (TextUtils.isEmpty(m)) {
                StringBuilder sb = new StringBuilder("createDisplayNameUpdateReqs getDisplayName fail, data=");
                xr4.c(que.b, str2, sb, ", displayName=");
                sb.append(gm5.f4648a.a(m));
                kg8.o("GalleryScan.MediaScanner", sb.toString(), null);
            } else {
                ContentValues a2 = xn.a(GalleryOpenProvider.COLUMN_ITEM_OPEN_DISPLAY_NAME, m);
                h6n.a aVar = new h6n.a();
                aVar.f6623a = 0;
                aVar.b = 0;
                if (bool.booleanValue()) {
                    str = "1";
                } else {
                    str = "0";
                }
                aVar.e.put("no-notify", str);
                aVar.f = new ut4(a2);
                aVar.g = "_data = ? ";
                aVar.h = new String[]{str2};
                arrayList.add(new h6n(aVar));
            }
        }
        return arrayList;
    }

    public static List b() {
        ebi.a aVar = new ebi.a();
        aVar.f6623a = 0;
        aVar.b = 0;
        aVar.f = new String[]{"_data"};
        aVar.g = "_data not like '%'||'/'||_display_name and invalid is not null";
        aVar.m = new vv7();
        return (List) qci.a(aVar);
    }

    @Override // com.oplus.aiunit.vision.vm8
    public final int getScanType() {
        return 128;
    }

    @Override // com.oplus.aiunit.vision.vm8
    public final String getSceneName() {
        return "MediaScanner";
    }

    @Override // com.oplus.aiunit.vision.vm8
    public final void onScan(int i, aej aej) {
        boolean z;
        Object obj;
        mq.b("onScan  triggerType =", i, "GalleryScan.MediaScanner", 3);
        super.onScan(i, aej);
        fk0 fk0 = fk0.f4173a;
        FullSyncFrom fullSyncFrom = FullSyncFrom.FROM_SCAN;
        fk0.getClass();
        fk0.l(fullSyncFrom);
        if (!z7j.d(this.mContext)) {
            kg8.l("GalleryScan.MediaScanner", 3, "deltaScan error: Important permissions denied!", null);
            return;
        }
        boolean z2 = false;
        try {
            List b = b();
            if (b != null && !b.isEmpty()) {
                ArrayList a2 = a(b, Boolean.TRUE);
                if (!a2.isEmpty()) {
                    nz1.a aVar = new nz1.a();
                    aVar.f6623a = 0;
                    aVar.b(a2);
                    oz1[] a3 = new nz1(aVar).a();
                    u7n.b(null, 0, 0);
                    StringBuilder sb = new StringBuilder("correctDisplayName correct count=");
                    if (a3 == null) {
                        obj = "-1";
                    } else {
                        obj = Integer.valueOf(a3.length);
                    }
                    sb.append(obj);
                    kg8.b("GalleryScan.MediaScanner", 3, sb.toString());
                }
            }
        } catch (Exception e) {
            kg8.e("GalleryScan.MediaScanner", "correctDisplayName error:", e);
        }
        long g = bq4.g("insert_schedule_current_time", 0);
        kg8.e("GalleryScan.MediaScanner", "lastUpdateTime = " + g, null);
        if (System.currentTimeMillis() - g >= 259200000) {
            long currentTimeMillis = System.currentTimeMillis();
            ld5.a aVar2 = new ld5.a();
            aVar2.f6623a = 0;
            aVar2.b = 4;
            aVar2.f = "_data NOT IN ( SELECT _data FROM local_media)";
            int intValue = new ld5(aVar2).a().intValue();
            ld5.a aVar3 = new ld5.a();
            aVar3.f6623a = 0;
            aVar3.b = 6;
            aVar3.f = "_data NOT IN ( SELECT _data FROM local_media)";
            int intValue2 = new ld5(aVar3).a().intValue();
            ld5.a aVar4 = new ld5.a();
            aVar4.f6623a = 0;
            aVar4.b = 10;
            aVar4.f = "_data NOT IN ( SELECT _data FROM local_media)";
            int intValue3 = new ld5(aVar4).a().intValue();
            ld5.a aVar5 = new ld5.a();
            aVar5.f6623a = 0;
            aVar5.b = 15;
            aVar5.f = "_data NOT IN ( SELECT _data FROM local_media)";
            int intValue4 = new ld5(aVar5).a().intValue();
            ld5.a aVar6 = new ld5.a();
            aVar6.f6623a = 0;
            aVar6.b = 27;
            aVar6.f = "_data NOT IN ( SELECT _data FROM local_media)";
            int intValue5 = new ld5(aVar6).a().intValue();
            ld5.a aVar7 = new ld5.a();
            aVar7.f6623a = 0;
            aVar7.b = 40;
            aVar7.f = "_data NOT IN ( SELECT _data FROM local_media)";
            int intValue6 = new ld5(aVar7).a().intValue();
            ld5.a aVar8 = new ld5.a();
            aVar8.f6623a = 0;
            aVar8.b = 52;
            aVar8.f = "_data NOT IN ( SELECT _data FROM local_media)";
            int intValue7 = new ld5(aVar8).a().intValue();
            if (intValue > 0 || intValue2 > 0 || intValue3 > 0 || intValue4 > 0 || intValue6 > 0 || intValue7 > 0) {
                z = true;
            } else {
                z = false;
            }
            if (intValue5 > 0) {
                z2 = true;
            }
            if (z || z2) {
                String format = String.format(Locale.ENGLISH, "clearRedundantData memoriesSetmapCount:%d, scanFaceCount:%d,scanLabelCount:%d, ocrPagesCount:%d, fileInfoCount:%d, travelCount:%d, captionPagesCount:%dcostTime:%d", Integer.valueOf(intValue), Integer.valueOf(intValue2), Integer.valueOf(intValue3), Integer.valueOf(intValue4), Integer.valueOf(intValue5), Integer.valueOf(intValue6), Integer.valueOf(intValue7), yj3.a(currentTimeMillis));
                kg8.K("GalleryScan.MediaScanner", format, null);
                e01.f().a(format);
                return;
            }
            return;
        }
        kg8.e("GalleryScan.MediaScanner", "Less than three days", null);
    }

    @Override // com.oplus.aiunit.vision.vm8
    public final boolean runTaskIsNeedCharging() {
        return false;
    }
}
