package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.content.Context;
import android.os.StatFs;
import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import com.oplus.gallery.foundation.util.systemcore.TemperatureThreshold;
import com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function1;

/* compiled from: SlimmingUtils.java */
/* loaded from: classes9.dex */
public final class rvk {
    public static String a(boolean z) {
        String str = "_global_id IS NOT NULL AND media_type = 1  AND local_file_status = 8 AND (_file_download_status = 2 OR _file_upload_status = 2) AND _size >= " + (((long) ht8.b().n) * 1024) + " AND _data NOT LIKE \"%.Gif\" AND _data NOT LIKE \"%.Bmp\" AND _is_support_compressed = 1";
        if (bi8.p() || z) {
            return str;
        }
        long currentTimeMillis = System.currentTimeMillis() - ((Number) LazyKt.lazy(gvk.INSTANCE).getValue()).longValue();
        kg8.b("SlimmingUtils", 3, "getSlimmingSelectionForRarelyUsedFiles, currentTimeMillis: " + System.currentTimeMillis() + ",lastUseTime = " + currentTimeMillis);
        return str + " AND _latest_file_usage_time<" + currentTimeMillis;
    }

    public static boolean b(Context context) {
        if (!uul.b(TemperatureThreshold.TEMPERATURE_ALLOW_CONTINUE_LEVEL)) {
            kg8.l("SlimmingUtils", 3, "isAllowStartSlimming, isAllowSlimmingRun=false", null);
            return false;
        }
        int a2 = (int) (qz1.a(context) * 100.0f);
        if (a2 >= ht8.b().k || (qz1.c(false) && a2 >= ht8.b().l)) {
            return true;
        }
        return false;
    }

    /* JADX WARNING: Removed duplicated region for block: B:32:0x0072  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x007f  */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x0152  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean c(android.content.Context r14, com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a r15) {
        /*
        // Method dump skipped, instructions count: 411
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.rvk.c(android.content.Context, com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a):boolean");
    }

    public static boolean d() {
        boolean z;
        if (!v1c.b()) {
            return false;
        }
        try {
            StatFs statFs = new StatFs(OplusEnvironment.g());
            float availableBlocksLong = (((float) statFs.getAvailableBlocksLong()) / 1.0737418E9f) * ((float) statFs.getBlockSizeLong());
            if (availableBlocksLong < ht8.b().o) {
                z = true;
            } else {
                z = false;
            }
            kg8.b("SlimmingUtils", 3, "isLowStorage, available=" + availableBlocksLong + ", low=" + z);
            return z;
        } catch (Exception e) {
            kg8.l("SlimmingUtils", 3, "isLowStorage", e);
            return false;
        }
    }

    public static boolean e(tt7 tt7, a aVar, ArrayList arrayList, HashMap hashMap) {
        if (Math.abs(tt7.t() - aVar.x) < 10240) {
            kg8.b("SlimmingUtils", 3, "processSlimming, original file, continue.");
            return false;
        }
        tt7 tt72 = new tt7(aVar.F);
        bw7 e = nf3.e(tt7, tt72, aVar.p(), aVar.q(), aVar.f, aVar.D);
        if (e == null || !e.f2552a) {
            kg8.l("SlimmingUtils", 3, "processSlimming, rename failed.", null);
            return false;
        }
        String b = e.b();
        aVar.F = b;
        arrayList.add(b);
        ContentValues contentValues = new ContentValues();
        contentValues.put(GalleryOpenProvider.COLUMN_ITEM_OPEN_SIZE, Long.valueOf(tt72.t()));
        contentValues.put("local_file_status", (Integer) 4);
        hashMap.put(aVar, contentValues);
        return true;
    }

    public static void f(Context context, int i, Function1<Integer, Boolean> function1) {
        long j;
        String str;
        int i2;
        tt7 tt7;
        int i3 = i;
        long currentTimeMillis = System.currentTimeMillis();
        String a2 = a(d());
        int i4 = 0;
        int i5 = 0;
        while (true) {
            ArrayList o = ixb.o(i4, i3 + i4, a2, "_data COLLATE NOCASE", null);
            if (!o.isEmpty()) {
                if (o.isEmpty()) {
                    kg8.w("SlimmingUtils", 3, "processSlimming, nothing to do.");
                    i2 = 0;
                    j = currentTimeMillis;
                    str = a2;
                } else {
                    r8j.k(context, tr3.f10479a, "key_gallery_last_slim_time", System.currentTimeMillis());
                    long currentTimeMillis2 = System.currentTimeMillis();
                    ArrayList arrayList = new ArrayList();
                    HashMap hashMap = new HashMap();
                    try {
                        Iterator it = o.iterator();
                        int i6 = 0;
                        str = a2;
                        Context context2 = context;
                        while (true) {
                            if (!it.hasNext()) {
                                j = currentTimeMillis;
                                break;
                            }
                            a aVar = (a) it.next();
                            long currentTimeMillis3 = System.currentTimeMillis();
                            j = currentTimeMillis;
                            if (!function1.invoke(Integer.valueOf(Integer.valueOf(i6).intValue() + i5)).booleanValue()) {
                                kg8.b("SlimmingUtils", 3, "processSlimming, function interrupted");
                                break;
                            }
                            if (c(context2, aVar)) {
                                long currentTimeMillis4 = System.currentTimeMillis();
                                if (bi8.p()) {
                                    kg8.E("SlimmingUtils", "processSlimming, after md5, local_file_status:" + aVar.S);
                                }
                                if (aVar.S == 8) {
                                    tt7 = ev3.c(aVar);
                                } else {
                                    tt7 = null;
                                }
                                if (bi8.p()) {
                                    StringBuilder sb = new StringBuilder();
                                    sb.append("processSlimming, after get thumb. processThumbImage time = ");
                                    kg8 kg8 = kg8.f6299a;
                                    sb.append(System.currentTimeMillis() - currentTimeMillis4);
                                    kg8.E("SlimmingUtils", sb.toString());
                                }
                                long currentTimeMillis5 = System.currentTimeMillis();
                                if (tt7 == null || !tt7.e()) {
                                    kg8.G(3, "SlimmingUtils", "processSlimming, thumb not exist.");
                                } else if (e(tt7, aVar, arrayList, hashMap)) {
                                    i6++;
                                }
                                if (bi8.p()) {
                                    StringBuilder sb2 = new StringBuilder();
                                    sb2.append("processSlimming, replaceOrigFile time = ");
                                    kg8 kg82 = kg8.f6299a;
                                    sb2.append(System.currentTimeMillis() - currentTimeMillis5);
                                    sb2.append(" time total = ");
                                    sb2.append(System.currentTimeMillis() - currentTimeMillis3);
                                    kg8.E("SlimmingUtils", sb2.toString());
                                }
                                context2 = context;
                            }
                            it = it;
                            currentTimeMillis = j;
                        }
                        ixb.e(hashMap);
                        StringBuilder sb3 = new StringBuilder("processSlimming, slim count=");
                        u4c.b(arrayList, sb3, ", slim cost time=");
                        kg8 kg83 = kg8.f6299a;
                        sb3.append(System.currentTimeMillis() - currentTimeMillis2);
                        kg8.b("SlimmingUtils", 3, sb3.toString());
                        i2 = arrayList.size();
                    } catch (Throwable th) {
                        ixb.e(hashMap);
                        StringBuilder sb4 = new StringBuilder("processSlimming, slim count=");
                        u4c.b(arrayList, sb4, ", slim cost time=");
                        kg8 kg84 = kg8.f6299a;
                        d61.b(currentTimeMillis2, sb4, "SlimmingUtils", 3);
                        throw th;
                    }
                }
                kg8.b("SlimmingUtils", 3, "slimmingRarelyUsedFiles, expect slim count=" + o.size() + ", actual slim count=" + i2);
                i5 += i2;
                i4 += o.size() - i2;
                if (o.size() < i || o.isEmpty()) {
                    break;
                }
                i3 = i;
                a2 = str;
                currentTimeMillis = j;
            } else {
                j = currentTimeMillis;
                break;
            }
        }
        StringBuilder a3 = be8.a("slimmingRarelyUsedFiles, total slim count=", i5, ", slim uncommon usage cost time=");
        a3.append(System.currentTimeMillis() - j);
        a3.append(", failedCount=");
        a3.append(i4);
        kg8.b("SlimmingUtils", 3, a3.toString());
    }
}
