package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.customer.feedback.sdk.model.RequestData;
import com.google.gson.reflect.TypeToken;
import com.heytap.mcssdk.utils.c;
import com.heytap.msp.push.encrypt.AESEncrypt;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.core.utils.AILog;
import com.oplus.aiunit.eraser.data.AutoCorrectionResult;
import com.oplus.aiunit.filllight.client.CloudFillLightClient;
import com.oplus.aiunit.vision.pdo;
import com.oplus.backup.sdk.component.plugin.AbstractPlugin;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import com.oplus.dmp.sdk.BusinessConstants;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.MeicamVideoClipEffect;
import com.oplus.tbluniformeditor.meicam.effect.NveFxParam;
import java.io.FileDescriptor;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import okhttp3.Response;
import org.apache.commons.codec.binary.StringUtils;

/* compiled from: EditInfoBRUtils.kt */
@SourceDebugExtension({"SMAP\nEditInfoBRUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditInfoBRUtils.kt\ncom/oplus/gallery/phoneclonepage/br/editinfo/EditInfoBRUtils\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,214:1\n766#2:215\n857#2,2:216\n*S KotlinDebug\n*F\n+ 1 EditInfoBRUtils.kt\ncom/oplus/gallery/phoneclonepage/br/editinfo/EditInfoBRUtils\n*L\n124#1:215\n124#1:216,2\n*E\n"})
/* loaded from: classes9.dex */
public final class x16 {

    /* renamed from: a  reason: collision with root package name */
    public static String f11931a = null;
    public static String b = "";

    public static String b() {
        byte[] bArr;
        if (TextUtils.isEmpty(b)) {
            b = new String(new mbo().decode(StringUtils.getBytesUtf8("Y29tLm5lYXJtZS5tY3M=")));
        }
        try {
            bArr = b.getBytes("UTF-8");
        } catch (UnsupportedEncodingException unused) {
            bArr = new byte[0];
        }
        int length = bArr.length % 2 == 0 ? bArr.length : bArr.length - 1;
        for (int i = 0; i < length; i += 2) {
            byte b2 = bArr[i];
            int i2 = i + 1;
            bArr[i] = bArr[i2];
            bArr[i2] = b2;
        }
        return new String(bArr, Charset.forName("UTF-8"));
    }

    @JvmStatic
    public static final void c(String str, LinkedHashMap linkedHashMap, ArrayList arrayList, String str2) {
        rq4 rq4;
        String str3;
        Intrinsics.checkNotNull(linkedHashMap, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, com.oplus.gallery.framework.abilityapt.annotations.ConfigNode>");
        Map asMutableMap = TypeIntrinsics.asMutableMap(linkedHashMap);
        if (asMutableMap.get(str) == null) {
            String str4 = null;
            rq4 rq42 = new rq4(str, str2, null);
            if (str2 == null) {
                rq4 = null;
            } else {
                rq4 = (rq4) asMutableMap.get(str2);
            }
            rq42.g = rq4;
            if (rq4 != null) {
                StringBuilder sb = new StringBuilder();
                rq4 rq43 = rq42.g;
                if (rq43 != null) {
                    str4 = rq43.f;
                }
                str3 = sd5.a(sb, str4, '_', str);
            } else {
                str3 = str;
            }
            rq42.f = str3;
            asMutableMap.put(str, rq42);
            if (arrayList != null) {
                TypeIntrinsics.asMutableList(arrayList).add(rq42);
            }
        }
    }

    @JvmStatic
    public static final void d(LinkedHashMap linkedHashMap, String str, String str2, ArrayList arrayList, int[] iArr, int i) {
        String str3;
        Intrinsics.checkNotNull(linkedHashMap, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, com.oplus.gallery.framework.abilityapt.annotations.ConfigNode>");
        Map asMutableMap = TypeIntrinsics.asMutableMap(linkedHashMap);
        rq4 rq4 = new rq4(str, str2, new mkd(i, iArr));
        rq4.g = (rq4) asMutableMap.get(str2);
        StringBuilder sb = new StringBuilder();
        rq4 rq42 = rq4.g;
        if (rq42 != null) {
            str3 = rq42.f;
        } else {
            str3 = null;
        }
        rq4.f = sd5.a(sb, str3, '_', str);
        asMutableMap.put(str, rq4);
        TypeIntrinsics.asMutableList(arrayList).add(rq4);
    }

    public static String e(String str) {
        String str2;
        x7i.a("sdkDecrypt start data " + str);
        if (TextUtils.isEmpty(f11931a)) {
            SharedPreferences a2 = pdo.a.f8458a.a();
            if (a2 != null) {
                str2 = a2.getString("decryptTag", "DES");
            } else {
                str2 = "DES";
            }
            f11931a = str2;
        }
        boolean z = true;
        boolean z2 = false;
        String str3 = "";
        if ("DES".equals(f11931a)) {
            x7i.a("sdkDecrypt start DES");
            if (!TextUtils.isEmpty(str)) {
                try {
                    str3 = c.a(str, b());
                    x7i.a("sdkDecrypt desDecrypt des data " + str3);
                } catch (Exception e) {
                    x7i.a("sdkDecrypt DES excepiton " + e.toString());
                    z = false;
                }
                if (!TextUtils.isEmpty(str3)) {
                    z2 = z;
                }
                if (!z2) {
                    try {
                        str3 = AESEncrypt.decrypt(AESEncrypt.SDK_APP_SECRET, str);
                        f11931a = "AES";
                        pdo pdo = pdo.a.f8458a;
                        String str4 = f11931a;
                        SharedPreferences a3 = pdo.a();
                        if (a3 != null) {
                            a3.edit().putString("decryptTag", str4).commit();
                        }
                        x7i.a("sdkDecrypt desDecrypt aes data " + str3);
                    } catch (Exception e2) {
                        x7i.a("sdkDecrypt AES excepiton " + e2.toString());
                    }
                }
            }
        } else {
            x7i.a("sdkDecrypt start AES");
            if (!TextUtils.isEmpty(str)) {
                try {
                    str3 = AESEncrypt.decrypt(AESEncrypt.SDK_APP_SECRET, str);
                    x7i.a("sdkDecrypt aesDecrypt aes data " + str3);
                } catch (Exception e3) {
                    x7i.a("sdkDecrypt AES excepiton " + e3.toString());
                    z = false;
                }
                if (!TextUtils.isEmpty(str3)) {
                    z2 = z;
                }
                if (!z2) {
                    try {
                        str3 = c.a(str, b());
                        f11931a = "DES";
                        pdo pdo2 = pdo.a.f8458a;
                        String str5 = f11931a;
                        SharedPreferences a4 = pdo2.a();
                        if (a4 != null) {
                            a4.edit().putString("decryptTag", str5).commit();
                        }
                        x7i.a("sdkDecrypt aesDecrypt des data " + str3);
                    } catch (Exception e4) {
                        x7i.a("sdkDecrypt DES excepiton " + e4.toString());
                    }
                }
            }
        }
        return str3;
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0076 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0077 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean f(android.content.Context r12, com.oplus.aiunit.vision.rc5 r13) {
        /*
            java.lang.String r0 = "[delete] response = "
            java.lang.String r1 = "[delete] result = "
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "[delete] file = "
            r2.<init>(r3)
            com.oplus.aiunit.vision.que r3 = com.oplus.aiunit.vision.que.b
            com.oplus.aiunit.vision.tt7 r4 = r13.f9366a
            java.lang.String r5 = r4.f()
            java.lang.String r3 = r3.a(r5)
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            java.lang.String r3 = "MediaStoreDeleteFileHelper"
            r5 = 5
            com.oplus.aiunit.vision.kg8.b(r3, r5, r2)
            long r6 = java.lang.System.currentTimeMillis()
            r2 = 0
            r8 = 3
            java.lang.String r9 = "MediaStoreUriHelper, MediaStoreAccessImp"
            android.net.Uri r10 = r13.b
            if (r10 != 0) goto L_0x004d
            if (r4 != 0) goto L_0x0039
            java.lang.String r13 = "getUri the file is null "
            com.oplus.aiunit.vision.kg8.b(r9, r8, r13)
            r10 = r2
            goto L_0x005e
        L_0x0039:
            java.lang.String r10 = r4.f()
            java.lang.Boolean r11 = r13.c
            boolean r10 = com.oplus.aiunit.vision.wnc.q(r12, r11, r10)
            java.lang.String r4 = r4.f()
            java.lang.String r13 = r13.d
            android.net.Uri r10 = com.oplus.aiunit.vision.wnc.i(r12, r4, r13, r10)
        L_0x004d:
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            java.lang.String r4 = "getUri DeleteFileRequest uri = "
            r13.<init>(r4)
            r13.append(r10)
            java.lang.String r13 = r13.toString()
            com.oplus.aiunit.vision.kg8.b(r9, r8, r13)
        L_0x005e:
            android.content.ContentResolver r13 = r12.getContentResolver()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r8 = "[delete] uri = "
            r4.<init>(r8)
            r4.append(r10)
            java.lang.String r4 = r4.toString()
            com.oplus.aiunit.vision.kg8.b(r3, r5, r4)
            r4 = 0
            if (r10 != 0) goto L_0x0077
            return r4
        L_0x0077:
            int r13 = r13.delete(r10, r2, r2)     // Catch: RecoverableSecurityException -> 0x00a1, Exception -> 0x009c
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: RecoverableSecurityException -> 0x00a1, Exception -> 0x009c
            r5.<init>(r1)     // Catch: RecoverableSecurityException -> 0x00a1, Exception -> 0x009c
            r5.append(r13)     // Catch: RecoverableSecurityException -> 0x00a1, Exception -> 0x009c
            java.lang.String r1 = ", cost time = "
            r5.append(r1)     // Catch: RecoverableSecurityException -> 0x00a1, Exception -> 0x009c
            long r8 = java.lang.System.currentTimeMillis()     // Catch: RecoverableSecurityException -> 0x00a1, Exception -> 0x009c
            long r8 = r8 - r6
            r5.append(r8)     // Catch: RecoverableSecurityException -> 0x00a1, Exception -> 0x009c
            java.lang.String r1 = r5.toString()     // Catch: RecoverableSecurityException -> 0x00a1, Exception -> 0x009c
            com.oplus.aiunit.vision.kg8.e(r3, r1, r2)     // Catch: RecoverableSecurityException -> 0x00a1, Exception -> 0x009c
            r12 = 1
            if (r13 != r12) goto L_0x009b
            r4 = r12
        L_0x009b:
            return r4
        L_0x009c:
            r12 = move-exception
            com.oplus.aiunit.vision.mq1.b(r0, r12, r3, r2)
            goto L_0x00b6
        L_0x00a1:
            r13 = move-exception
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r0)
            r1.append(r13)
            java.lang.String r0 = r1.toString()
            com.oplus.aiunit.vision.kg8.o(r3, r0, r2)
            r0 = 5798(0x16a6, float:8.125E-42)
            com.oplus.aiunit.vision.qnc.a(r12, r13, r0)
        L_0x00b6:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.x16.f(android.content.Context, com.oplus.aiunit.vision.rc5):boolean");
    }

    @JvmStatic
    public static final LinkedHashMap g() {
        Intrinsics.checkNotNullParameter(new int[]{0}, "storageConfig");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList = new ArrayList();
        c("business", linkedHashMap, null, null);
        c("backupAndRestore", linkedHashMap, arrayList, "business");
        c("brightness", linkedHashMap, arrayList, "business");
        c("classification", linkedHashMap, arrayList, "business");
        c("cloudSync", linkedHashMap, arrayList, "business");
        c("codec", linkedHashMap, arrayList, "business");
        c("colorManagement", linkedHashMap, arrayList, "business");
        c("dataing", linkedHashMap, arrayList, "business");
        c("editor", linkedHashMap, arrayList, "business");
        c("featureSwitch", linkedHashMap, arrayList, "business");
        c("openCapacity", linkedHashMap, arrayList, "business");
        c("pages", linkedHashMap, arrayList, "business");
        c("pushing", linkedHashMap, arrayList, "business");
        c("resourcing", linkedHashMap, arrayList, "business");
        c("rus", linkedHashMap, arrayList, "business");
        c("scanning", linkedHashMap, arrayList, "business");
        c("search", linkedHashMap, arrayList, "business");
        c(RequestData.TYPE_STATISTICS, linkedHashMap, arrayList, "business");
        c("synergy", linkedHashMap, arrayList, "business");
        rq4 rq4 = (rq4) linkedHashMap.get("business");
        if (rq4 != null) {
            rq4.c(arrayList);
        }
        ArrayList b2 = sq4.b("backupAndRestore", linkedHashMap, null, null);
        d(linkedHashMap, "insert_schedule_current_time", "backupAndRestore", b2, new int[]{2}, 2);
        rq4 rq42 = (rq4) linkedHashMap.get("backupAndRestore");
        if (rq42 != null) {
            rq42.c(b2);
        }
        ArrayList b3 = sq4.b("brightness", linkedHashMap, null, null);
        d(linkedHashMap, "video_screen_burn_in_warn_duration", "brightness", b3, new int[]{1, 10}, 2);
        d(linkedHashMap, "image_screen_burn_in_warn_duration", "brightness", b3, new int[]{1, 10}, 2);
        rq4 rq43 = (rq4) linkedHashMap.get("brightness");
        if (rq43 != null) {
            rq43.c(b3);
        }
        ArrayList arrayList2 = new ArrayList();
        c("classification", linkedHashMap, null, null);
        c("aiPets", linkedHashMap, arrayList2, "classification");
        c("cardCase", linkedHashMap, arrayList2, "classification");
        c(GalleryOpenProvider.ALBUM_TAG_FAVORITE, linkedHashMap, arrayList2, "classification");
        c("flashPicSelect", linkedHashMap, arrayList2, "classification");
        c(BusinessConstants.AI_RECALL_RESOURCE_HEALTH, linkedHashMap, arrayList2, "classification");
        c("labeling", linkedHashMap, arrayList2, "classification");
        c("launcherWidget", linkedHashMap, arrayList2, "classification");
        c("location", linkedHashMap, arrayList2, "classification");
        c("memory", linkedHashMap, arrayList2, "classification");
        c("person", linkedHashMap, arrayList2, "classification");
        c("photoClean", linkedHashMap, arrayList2, "classification");
        c("artShow", linkedHashMap, arrayList2, "classification");
        c("recycle", linkedHashMap, arrayList2, "classification");
        c("safeBox", linkedHashMap, arrayList2, "classification");
        c("study", linkedHashMap, arrayList2, "classification");
        rq4 rq44 = (rq4) linkedHashMap.get("classification");
        if (rq44 != null) {
            rq44.c(arrayList2);
        }
        ArrayList b4 = sq4.b("aiPets", linkedHashMap, null, null);
        d(linkedHashMap, "ai_pets_plugin_download_state", "aiPets", b4, new int[]{2}, 1);
        d(linkedHashMap, "ai_pets_plugin_show_timestamp", "aiPets", b4, new int[]{2}, 2);
        rq4 rq45 = (rq4) linkedHashMap.get("aiPets");
        if (rq45 != null) {
            rq45.c(b4);
        }
        ArrayList arrayList3 = new ArrayList();
        c("cardCase", linkedHashMap, null, null);
        c("cardCaseAlbum", linkedHashMap, arrayList3, "cardCase");
        c("cardCaseAlbumSet", linkedHashMap, arrayList3, "cardCase");
        c("cardCasePage", linkedHashMap, arrayList3, "cardCase");
        c("cardCaseScanning", linkedHashMap, arrayList3, "cardCase");
        rq4 rq46 = (rq4) linkedHashMap.get("cardCase");
        if (rq46 != null) {
            rq46.c(arrayList3);
        }
        ArrayList b5 = sq4.b("cardCaseAlbum", linkedHashMap, null, null);
        rq4 rq47 = (rq4) linkedHashMap.get("cardCaseAlbum");
        if (rq47 != null) {
            rq47.c(b5);
        }
        ArrayList b6 = sq4.b("cardCaseAlbumSet", linkedHashMap, null, null);
        rq4 rq48 = (rq4) linkedHashMap.get("cardCaseAlbumSet");
        if (rq48 != null) {
            rq48.c(b6);
        }
        ArrayList b7 = sq4.b("cardCasePage", linkedHashMap, null, null);
        rq4 rq49 = (rq4) linkedHashMap.get("cardCasePage");
        if (rq49 != null) {
            rq49.c(b7);
        }
        ArrayList b8 = sq4.b("cardCaseScanning", linkedHashMap, null, null);
        rq4 rq410 = (rq4) linkedHashMap.get("cardCaseScanning");
        if (rq410 != null) {
            rq410.c(b8);
        }
        ArrayList b9 = sq4.b(GalleryOpenProvider.ALBUM_TAG_FAVORITE, linkedHashMap, null, null);
        rq4 rq411 = (rq4) linkedHashMap.get(GalleryOpenProvider.ALBUM_TAG_FAVORITE);
        if (rq411 != null) {
            rq411.c(b9);
        }
        ArrayList b10 = sq4.b("flashPicSelect", linkedHashMap, null, null);
        d(linkedHashMap, "flash_pic_select_plugin_search_download_state", "flashPicSelect", b10, new int[]{2}, 1);
        d(linkedHashMap, "flash_pic_select_plugin_show_timestamp", "flashPicSelect", b10, new int[]{2}, 2);
        rq4 rq412 = (rq4) linkedHashMap.get("flashPicSelect");
        if (rq412 != null) {
            rq412.c(b10);
        }
        ArrayList b11 = sq4.b(BusinessConstants.AI_RECALL_RESOURCE_HEALTH, linkedHashMap, null, null);
        d(linkedHashMap, "health_classify_plugin_search_download_state", BusinessConstants.AI_RECALL_RESOURCE_HEALTH, b11, new int[]{2}, 1);
        d(linkedHashMap, "health_classify_plugin_show_timestamp", BusinessConstants.AI_RECALL_RESOURCE_HEALTH, b11, new int[]{2}, 2);
        rq4 rq413 = (rq4) linkedHashMap.get(BusinessConstants.AI_RECALL_RESOURCE_HEALTH);
        if (rq413 != null) {
            rq413.c(b11);
        }
        ArrayList arrayList4 = new ArrayList();
        c("labeling", linkedHashMap, null, null);
        c("labelAlbum", linkedHashMap, arrayList4, "labeling");
        c("labelAlbumSet", linkedHashMap, arrayList4, "labeling");
        c("labelPage", linkedHashMap, arrayList4, "labeling");
        c("labelScanning", linkedHashMap, arrayList4, "labeling");
        rq4 rq414 = (rq4) linkedHashMap.get("labeling");
        if (rq414 != null) {
            rq414.c(arrayList4);
        }
        ArrayList b12 = sq4.b("labelAlbum", linkedHashMap, null, null);
        rq4 rq415 = (rq4) linkedHashMap.get("labelAlbum");
        if (rq415 != null) {
            rq415.c(b12);
        }
        ArrayList b13 = sq4.b("labelAlbumSet", linkedHashMap, null, null);
        rq4 rq416 = (rq4) linkedHashMap.get("labelAlbumSet");
        if (rq416 != null) {
            rq416.c(b13);
        }
        ArrayList b14 = sq4.b("labelPage", linkedHashMap, null, null);
        rq4 rq417 = (rq4) linkedHashMap.get("labelPage");
        if (rq417 != null) {
            rq417.c(b14);
        }
        ArrayList b15 = sq4.b("labelScanning", linkedHashMap, null, null);
        rq4 rq418 = (rq4) linkedHashMap.get("labelScanning");
        if (rq418 != null) {
            rq418.c(b15);
        }
        ArrayList b16 = sq4.b("launcherWidget", linkedHashMap, null, null);
        rq4 rq419 = (rq4) linkedHashMap.get("launcherWidget");
        if (rq419 != null) {
            rq419.c(b16);
        }
        ArrayList arrayList5 = new ArrayList();
        c("location", linkedHashMap, null, null);
        c("locationAlbum", linkedHashMap, arrayList5, "location");
        c("locationAlbumSet", linkedHashMap, arrayList5, "location");
        c("locationPage", linkedHashMap, arrayList5, "location");
        c("locationScanning", linkedHashMap, arrayList5, "location");
        rq4 rq420 = (rq4) linkedHashMap.get("location");
        if (rq420 != null) {
            rq420.c(arrayList5);
        }
        ArrayList b17 = sq4.b("locationAlbum", linkedHashMap, null, null);
        rq4 rq421 = (rq4) linkedHashMap.get("locationAlbum");
        if (rq421 != null) {
            rq421.c(b17);
        }
        ArrayList b18 = sq4.b("locationAlbumSet", linkedHashMap, null, null);
        rq4 rq422 = (rq4) linkedHashMap.get("locationAlbumSet");
        if (rq422 != null) {
            rq422.c(b18);
        }
        ArrayList b19 = sq4.b("locationPage", linkedHashMap, null, null);
        rq4 rq423 = (rq4) linkedHashMap.get("locationPage");
        if (rq423 != null) {
            rq423.c(b19);
        }
        ArrayList b20 = sq4.b("locationScanning", linkedHashMap, null, null);
        rq4 rq424 = (rq4) linkedHashMap.get("locationScanning");
        if (rq424 != null) {
            rq424.c(b20);
        }
        ArrayList arrayList6 = new ArrayList();
        c("memory", linkedHashMap, null, null);
        c("memoryAlbum", linkedHashMap, arrayList6, "memory");
        c("memoryAlbumSet", linkedHashMap, arrayList6, "memory");
        c("memoryPage", linkedHashMap, arrayList6, "memory");
        c("memoryScanning", linkedHashMap, arrayList6, "memory");
        rq4 rq425 = (rq4) linkedHashMap.get("memory");
        if (rq425 != null) {
            rq425.c(arrayList6);
        }
        ArrayList b21 = sq4.b("memoryAlbum", linkedHashMap, null, null);
        rq4 rq426 = (rq4) linkedHashMap.get("memoryAlbum");
        if (rq426 != null) {
            rq426.c(b21);
        }
        ArrayList b22 = sq4.b("memoryAlbumSet", linkedHashMap, null, null);
        rq4 rq427 = (rq4) linkedHashMap.get("memoryAlbumSet");
        if (rq427 != null) {
            rq427.c(b22);
        }
        ArrayList b23 = sq4.b("memoryPage", linkedHashMap, null, null);
        rq4 rq428 = (rq4) linkedHashMap.get("memoryPage");
        if (rq428 != null) {
            rq428.c(b23);
        }
        ArrayList b24 = sq4.b("memoryScanning", linkedHashMap, null, null);
        rq4 rq429 = (rq4) linkedHashMap.get("memoryScanning");
        if (rq429 != null) {
            rq429.c(b24);
        }
        ArrayList arrayList7 = new ArrayList();
        c("person", linkedHashMap, null, null);
        c("personAlbum", linkedHashMap, arrayList7, "person");
        c("personAlbumSet", linkedHashMap, arrayList7, "person");
        c("personPage", linkedHashMap, arrayList7, "person");
        c("personScanning", linkedHashMap, arrayList7, "person");
        rq4 rq430 = (rq4) linkedHashMap.get("person");
        if (rq430 != null) {
            rq430.c(arrayList7);
        }
        ArrayList b25 = sq4.b("personAlbum", linkedHashMap, null, null);
        rq4 rq431 = (rq4) linkedHashMap.get("personAlbum");
        if (rq431 != null) {
            rq431.c(b25);
        }
        ArrayList b26 = sq4.b("personAlbumSet", linkedHashMap, null, null);
        rq4 rq432 = (rq4) linkedHashMap.get("personAlbumSet");
        if (rq432 != null) {
            rq432.c(b26);
        }
        ArrayList b27 = sq4.b("personPage", linkedHashMap, null, null);
        rq4 rq433 = (rq4) linkedHashMap.get("personPage");
        if (rq433 != null) {
            rq433.c(b27);
        }
        ArrayList b28 = sq4.b("personScanning", linkedHashMap, null, null);
        rq4 rq434 = (rq4) linkedHashMap.get("personScanning");
        if (rq434 != null) {
            rq434.c(b28);
        }
        ArrayList b29 = sq4.b("photoClean", linkedHashMap, null, null);
        d(linkedHashMap, "photo_clean_is_support_show_red_dot_local", "photoClean", b29, new int[]{2}, 0);
        rq4 rq435 = (rq4) linkedHashMap.get("photoClean");
        if (rq435 != null) {
            rq435.c(b29);
        }
        ArrayList b30 = sq4.b("artShow", linkedHashMap, null, null);
        d(linkedHashMap, "is_support_art_show_local", "artShow", b30, new int[]{1, 2}, 0);
        d(linkedHashMap, "is_support_art_show_cloud", "artShow", b30, new int[]{2}, 0);
        d(linkedHashMap, "support_art_show_api_level", "artShow", b30, new int[]{2}, 4);
        rq4 rq436 = (rq4) linkedHashMap.get("artShow");
        if (rq436 != null) {
            rq436.c(b30);
        }
        ArrayList arrayList8 = new ArrayList();
        c("recycle", linkedHashMap, null, null);
        c("recycleAlbum", linkedHashMap, arrayList8, "recycle");
        c("recyclePage", linkedHashMap, arrayList8, "recycle");
        rq4 rq437 = (rq4) linkedHashMap.get("recycle");
        if (rq437 != null) {
            rq437.c(arrayList8);
        }
        ArrayList b31 = sq4.b("recycleAlbum", linkedHashMap, null, null);
        rq4 rq438 = (rq4) linkedHashMap.get("recycleAlbum");
        if (rq438 != null) {
            rq438.c(b31);
        }
        ArrayList b32 = sq4.b("recyclePage", linkedHashMap, null, null);
        d(linkedHashMap, "package_label_un_tips", "recyclePage", b32, new int[]{2}, 4);
        d(linkedHashMap, "request_notification_permission_count_for_recycle", "recyclePage", b32, new int[]{2}, 1);
        rq4 rq439 = (rq4) linkedHashMap.get("recyclePage");
        if (rq439 != null) {
            rq439.c(b32);
        }
        ArrayList b33 = sq4.b("safeBox", linkedHashMap, null, null);
        d(linkedHashMap, "is_support_show_red_dot_local", "safeBox", b33, new int[]{2}, 0);
        d(linkedHashMap, "safe_box_confirm_not_remind_again", "safeBox", b33, new int[]{2}, 0);
        rq4 rq440 = (rq4) linkedHashMap.get("safeBox");
        if (rq440 != null) {
            rq440.c(b33);
        }
        ArrayList b34 = sq4.b("study", linkedHashMap, null, null);
        d(linkedHashMap, "study_classify_plugin_search_download_state", "study", b34, new int[]{2}, 1);
        d(linkedHashMap, "study_classfiy_plugin_show_timestamp", "study", b34, new int[]{2}, 2);
        rq4 rq441 = (rq4) linkedHashMap.get("study");
        if (rq441 != null) {
            rq441.c(b34);
        }
        ArrayList arrayList9 = new ArrayList();
        c("cloudSync", linkedHashMap, null, null);
        c("albumDelete", linkedHashMap, arrayList9, "cloudSync");
        c("albumSlimming", linkedHashMap, arrayList9, "cloudSync");
        c("albumSyncing", linkedHashMap, arrayList9, "cloudSync");
        c("cloudSpace", linkedHashMap, arrayList9, "cloudSync");
        c("oCloudState", linkedHashMap, arrayList9, "cloudSync");
        c("sharePage", linkedHashMap, arrayList9, "cloudSync");
        c("sharedAlbums", linkedHashMap, arrayList9, "cloudSync");
        rq4 rq442 = (rq4) linkedHashMap.get("cloudSync");
        if (rq442 != null) {
            rq442.c(arrayList9);
        }
        ArrayList b35 = sq4.b("albumDelete", linkedHashMap, null, null);
        d(linkedHashMap, "recently_delete_tips_as_first_show", "albumDelete", b35, new int[]{2}, 0);
        d(linkedHashMap, "recycle_tips_as_first_show", "albumDelete", b35, new int[]{2}, 0);
        d(linkedHashMap, "is_first_update_recycle_time", "albumDelete", b35, new int[]{2}, 0);
        rq4 rq443 = (rq4) linkedHashMap.get("albumDelete");
        if (rq443 != null) {
            rq443.c(b35);
        }
        ArrayList arrayList10 = new ArrayList();
        c("albumSlimming", linkedHashMap, null, null);
        c("imageSlimming", linkedHashMap, arrayList10, "albumSlimming");
        c("videoSlimming", linkedHashMap, arrayList10, "albumSlimming");
        rq4 rq444 = (rq4) linkedHashMap.get("albumSlimming");
        if (rq444 != null) {
            rq444.c(arrayList10);
        }
        ArrayList b36 = sq4.b("imageSlimming", linkedHashMap, null, null);
        rq4 rq445 = (rq4) linkedHashMap.get("imageSlimming");
        if (rq445 != null) {
            rq445.c(b36);
        }
        ArrayList b37 = sq4.b("videoSlimming", linkedHashMap, null, null);
        rq4 rq446 = (rq4) linkedHashMap.get("videoSlimming");
        if (rq446 != null) {
            rq446.c(b37);
        }
        ArrayList b38 = sq4.b("albumSyncing", linkedHashMap, null, null);
        d(linkedHashMap, "need_fetch", "albumSyncing", b38, new int[]{2}, 0);
        d(linkedHashMap, "last_metadata_sync_success_time", "albumSyncing", b38, new int[]{2}, 2);
        d(linkedHashMap, "clear_sys_version_for_config_inconsistent", "albumSyncing", b38, new int[]{2}, 0);
        d(linkedHashMap, "default_album_data_version", "albumSyncing", b38, new int[]{2}, 1);
        d(linkedHashMap, "cloud_data_version", "albumSyncing", b38, new int[]{2}, 1);
        d(linkedHashMap, "allow_show_original_downloading", "albumSyncing", b38, new int[]{2}, 0);
        d(linkedHashMap, "last_time_track_sys_version_invalid", "albumSyncing", b38, new int[]{2}, 2);
        d(linkedHashMap, "last_time_track_sys_record_id_invalid", "albumSyncing", b38, new int[]{2}, 2);
        d(linkedHashMap, "last_time_track_camera_dir_switch_state", "albumSyncing", b38, new int[]{2}, 2);
        d(linkedHashMap, "had_show_album_dir_open_guide", "albumSyncing", b38, new int[]{2}, 0);
        d(linkedHashMap, "g_token", "albumSyncing", b38, new int[]{2}, 4);
        d(linkedHashMap, "g_connection_promo_negative_time", "albumSyncing", b38, new int[]{2}, 2);
        d(linkedHashMap, "google_photos_had_connected", "albumSyncing", b38, new int[]{2}, 0);
        d(linkedHashMap, "google_storage_low_ignore_times", "albumSyncing", b38, new int[]{2}, 4);
        d(linkedHashMap, "google_app_disabled_info_ignore_times", "albumSyncing", b38, new int[]{2}, 4);
        d(linkedHashMap, "google_install_state_info_ignore_times", "albumSyncing", b38, new int[]{2}, 4);
        d(linkedHashMap, "google_update_state_info_ignore_times", "albumSyncing", b38, new int[]{2}, 4);
        d(linkedHashMap, "google_grant_permission_state_info_ignore_times", "albumSyncing", b38, new int[]{2}, 4);
        d(linkedHashMap, "google_photos_account_name", "albumSyncing", b38, new int[]{2}, 4);
        d(linkedHashMap, "google_photos_account_changed", "albumSyncing", b38, new int[]{2}, 0);
        d(linkedHashMap, "google_granted_at_lease_once", "albumSyncing", b38, new int[]{2}, 0);
        d(linkedHashMap, "google_cloud_sync_closed_info_ignore_time", "albumSyncing", b38, new int[]{2}, 4);
        d(linkedHashMap, "track_sync_start", "albumSyncing", b38, new int[]{2}, 0);
        d(linkedHashMap, "track_sync_trace_id", "albumSyncing", b38, new int[]{2}, 4);
        d(linkedHashMap, "key_cloud_config_data", "albumSyncing", b38, new int[]{2}, 4);
        d(linkedHashMap, "key_recycle_config_data", "albumSyncing", b38, new int[]{2}, 4);
        d(linkedHashMap, "key_query_recycle_config_time", "albumSyncing", b38, new int[]{2}, 2);
        d(linkedHashMap, "key_ignore_time_for_sw_new", "albumSyncing", b38, new int[]{2}, 4);
        d(linkedHashMap, "key_ignore_time_for_pay_new", "albumSyncing", b38, new int[]{2}, 4);
        d(linkedHashMap, "key_cloud_operation_time", "albumSyncing", b38, new int[]{2}, 2);
        d(linkedHashMap, "key_cloud_config_data_exposed", "albumSyncing", b38, new int[]{2}, 0);
        d(linkedHashMap, "key_cloud_config_id_exposed", "albumSyncing", b38, new int[]{2}, 1);
        d(linkedHashMap, "cloud_sync_closed_info_ignore_time", "albumSyncing", b38, new int[]{2}, 4);
        d(linkedHashMap, "no_local_space_info_with_guide_ignore_time", "albumSyncing", b38, new int[]{2}, 4);
        d(linkedHashMap, "have_bulk_cloud_files_need_to_download", "albumSyncing", b38, new int[]{2}, 0);
        d(linkedHashMap, "need_clear_and_full_sync", "albumSyncing", b38, new int[]{2}, 0);
        d(linkedHashMap, "need_repair_error_data", "albumSyncing", b38, new int[]{2}, 0);
        rq4 rq447 = (rq4) linkedHashMap.get("albumSyncing");
        if (rq447 != null) {
            rq447.c(b38);
        }
        ArrayList b39 = sq4.b("cloudSpace", linkedHashMap, null, null);
        d(linkedHashMap, "last_show_cloud_space_not_enough_tips_time", "cloudSpace", b39, new int[]{2}, 2);
        d(linkedHashMap, "available_Amount", "cloudSpace", b39, new int[]{2}, 1);
        d(linkedHashMap, "cloud_storage_space_info", "cloudSpace", b39, new int[]{2}, 4);
        rq4 rq448 = (rq4) linkedHashMap.get("cloudSpace");
        if (rq448 != null) {
            rq448.c(b39);
        }
        ArrayList b40 = sq4.b("oCloudState", linkedHashMap, null, null);
        d(linkedHashMap, "global_enabled", "oCloudState", b40, new int[]{2}, 0);
        d(linkedHashMap, "heytap_downloading_origin_manually", "oCloudState", b40, new int[]{2}, 0);
        d(linkedHashMap, "google_downloading_origin_manually", "oCloudState", b40, new int[]{2}, 0);
        rq4 rq449 = (rq4) linkedHashMap.get("oCloudState");
        if (rq449 != null) {
            rq449.c(b40);
        }
        ArrayList b41 = sq4.b("sharePage", linkedHashMap, null, null);
        d(linkedHashMap, "share_page_as_first_enter", "sharePage", b41, new int[]{2}, 0);
        d(linkedHashMap, "allow_share_delete", "sharePage", b41, new int[]{2}, 0);
        d(linkedHashMap, "share_delete_tips_as_first_show", "sharePage", b41, new int[]{2}, 0);
        d(linkedHashMap, "is_use_fold_ptc_nfc_anim", "sharePage", b41, new int[]{10}, 0);
        rq4 rq450 = (rq4) linkedHashMap.get("sharePage");
        if (rq450 != null) {
            rq450.c(b41);
        }
        ArrayList b42 = sq4.b("sharedAlbums", linkedHashMap, null, null);
        rq4 rq451 = (rq4) linkedHashMap.get("sharedAlbums");
        if (rq451 != null) {
            rq451.c(b42);
        }
        ArrayList b43 = sq4.b("codec", linkedHashMap, null, null);
        d(linkedHashMap, "is_single_codec_device", "codec", b43, new int[]{10}, 0);
        d(linkedHashMap, "is_single_4k_dolby_codec_device", "codec", b43, new int[]{10}, 0);
        d(linkedHashMap, "single_dolby_codec_devices", "codec", b43, new int[]{10}, 0);
        d(linkedHashMap, "is_single_4k_codec_device", "codec", b43, new int[]{10}, 0);
        d(linkedHashMap, "is_dolby_encode_device", "codec", b43, new int[]{2}, 0);
        d(linkedHashMap, "is_dolby_decode_device", "codec", b43, new int[]{2}, 0);
        d(linkedHashMap, "is_dolby_gpu_decoder_device", "codec", b43, new int[]{2}, 0);
        d(linkedHashMap, "cloud_hassel_devices", "codec", b43, new int[]{10}, 5);
        d(linkedHashMap, "local_lumo_devices", "codec", b43, new int[]{10}, 5);
        d(linkedHashMap, "is_enable_image_region_decode", "codec", b43, new int[]{10}, 0);
        d(linkedHashMap, "platform_codec_capability_query", "codec", b43, new int[]{1, 10}, 5);
        rq4 rq452 = (rq4) linkedHashMap.get("codec");
        if (rq452 != null) {
            rq452.c(b43);
        }
        ArrayList b44 = sq4.b("colorManagement", linkedHashMap, null, null);
        d(linkedHashMap, "is_wide_color_gamut_enabled", "colorManagement", b44, new int[]{2}, 1);
        d(linkedHashMap, "is_display_support_wcg_v2", "colorManagement", b44, new int[]{10}, 0);
        rq4 rq453 = (rq4) linkedHashMap.get("colorManagement");
        if (rq453 != null) {
            rq453.c(b44);
        }
        ArrayList b45 = sq4.b("dataing", linkedHashMap, null, null);
        rq4 rq454 = (rq4) linkedHashMap.get("dataing");
        if (rq454 != null) {
            rq454.c(b45);
        }
        ArrayList arrayList11 = new ArrayList();
        c("editor", linkedHashMap, null, null);
        c("aigraffiti", linkedHashMap, arrayList11, "editor");
        c("aihd", linkedHashMap, arrayList11, "editor");
        c("collage", linkedHashMap, arrayList11, "editor");
        c("gifSynthesis", linkedHashMap, arrayList11, "editor");
        c("groupPhoto", linkedHashMap, arrayList11, "editor");
        c("oliveEdit", linkedHashMap, arrayList11, "editor");
        c("photoEditor", linkedHashMap, arrayList11, "editor");
        c("screentranslate", linkedHashMap, arrayList11, "editor");
        c("soloop", linkedHashMap, arrayList11, "editor");
        c("supertext", linkedHashMap, arrayList11, "editor");
        c("videoEditor", linkedHashMap, arrayList11, "editor");
        rq4 rq455 = (rq4) linkedHashMap.get("editor");
        if (rq455 != null) {
            rq455.c(arrayList11);
        }
        ArrayList b46 = sq4.b("aigraffiti", linkedHashMap, null, null);
        d(linkedHashMap, "is_first_use_ai_graffiti", "aigraffiti", b46, new int[]{2}, 0);
        d(linkedHashMap, "ai_graffiti_used_time", "aigraffiti", b46, new int[]{2}, 4);
        rq4 rq456 = (rq4) linkedHashMap.get("aigraffiti");
        if (rq456 != null) {
            rq456.c(b46);
        }
        ArrayList b47 = sq4.b("aihd", linkedHashMap, null, null);
        d(linkedHashMap, "first_using_aihd", "aihd", b47, new int[]{2}, 0);
        d(linkedHashMap, "first_using_aihd_introduce", "aihd", b47, new int[]{2}, 0);
        rq4 rq457 = (rq4) linkedHashMap.get("aihd");
        if (rq457 != null) {
            rq457.c(b47);
        }
        ArrayList b48 = sq4.b("collage", linkedHashMap, null, null);
        d(linkedHashMap, "is_collage_guide_used", "collage", b48, new int[]{2}, 0);
        d(linkedHashMap, "popout_photo_size_limit", "collage", b48, new int[]{10}, 1);
        d(linkedHashMap, "popout_photo_ratio_limit", "collage", b48, new int[]{10}, 1);
        d(linkedHashMap, "popout_olive_resolution_limit", "collage", b48, new int[]{10}, 1);
        d(linkedHashMap, "popout_olive_duration_limit", "collage", b48, new int[]{10}, 2);
        d(linkedHashMap, "popout_olive_frame_rate_limit", "collage", b48, new int[]{10}, 1);
        d(linkedHashMap, "popout_photo_count_limit", "collage", b48, new int[]{10}, 1);
        d(linkedHashMap, "collage_support_edit_max_olive_duration", "collage", b48, new int[]{10}, 1);
        d(linkedHashMap, "collage_support_export_limit_resolution_on_12g_memory", "collage", b48, new int[]{10}, 1);
        d(linkedHashMap, "collage_support_export_limit_resolution_on_8g_memory", "collage", b48, new int[]{10}, 1);
        d(linkedHashMap, "collage_support_export_limit_resolution_on_4g_memory", "collage", b48, new int[]{10}, 1);
        d(linkedHashMap, "collage_support_export_limit_resolution_on_other_memory", "collage", b48, new int[]{10}, 1);
        d(linkedHashMap, "collage_export_join_image_resolution_ratio_threshold", "collage", b48, new int[]{10}, 1);
        d(linkedHashMap, "collage_export_join_image_limit_resolution", "collage", b48, new int[]{10}, 1);
        d(linkedHashMap, "popout_over_time_duration", "collage", b48, new int[]{10}, 1);
        d(linkedHashMap, "popout_scale_percentage", "collage", b48, new int[]{10}, 1);
        d(linkedHashMap, "ai_popout_download_state", "collage", b48, new int[]{2}, 1);
        d(linkedHashMap, "ai_popout_detect_state", "collage", b48, new int[]{2}, 1);
        d(linkedHashMap, "update_ai_popout_model_show_timestamp", "collage", b48, new int[]{2}, 2);
        d(linkedHashMap, "collage_popout_refuse_count", "collage", b48, new int[]{2}, 1);
        d(linkedHashMap, "collage_popout_refuse_time", "collage", b48, new int[]{2}, 2);
        d(linkedHashMap, "collage_popout_banned_time", "collage", b48, new int[]{2}, 2);
        rq4 rq458 = (rq4) linkedHashMap.get("collage");
        if (rq458 != null) {
            rq458.c(b48);
        }
        ArrayList b49 = sq4.b("gifSynthesis", linkedHashMap, null, null);
        d(linkedHashMap, "last_chosen_save_definition_type", "gifSynthesis", b49, new int[]{1, 2}, 4);
        d(linkedHashMap, "synthesis_count_olive_threshold_max", "gifSynthesis", b49, new int[]{10}, 1);
        rq4 rq459 = (rq4) linkedHashMap.get("gifSynthesis");
        if (rq459 != null) {
            rq459.c(b49);
        }
        ArrayList b50 = sq4.b("groupPhoto", linkedHashMap, null, null);
        d(linkedHashMap, "first_using_group_photo", "groupPhoto", b50, new int[]{2}, 0);
        d(linkedHashMap, "first_using_group_photo_introduce", "groupPhoto", b50, new int[]{2}, 0);
        rq4 rq460 = (rq4) linkedHashMap.get("groupPhoto");
        if (rq460 != null) {
            rq460.c(b50);
        }
        ArrayList b51 = sq4.b("oliveEdit", linkedHashMap, null, null);
        d(linkedHashMap, "olive_cover_proxdr_component_version", "oliveEdit", b51, new int[]{2}, 1);
        d(linkedHashMap, "olive_cover_proxdr_plugins_network_install_agreed", "oliveEdit", b51, new int[]{2}, 0);
        d(linkedHashMap, "olive_cover_proxdr_plugins_normal_install_agreed", "oliveEdit", b51, new int[]{2}, 0);
        d(linkedHashMap, "olive_cover_proxdr_component_current_component_dir", "oliveEdit", b51, new int[]{2}, 4);
        d(linkedHashMap, "olive_cover_proxdr_component_init_component_dir", "oliveEdit", b51, new int[]{1, 10}, 4);
        d(linkedHashMap, "olive_cover_proxdr_component_allow_background_download", "oliveEdit", b51, new int[]{2}, 0);
        rq4 rq461 = (rq4) linkedHashMap.get("oliveEdit");
        if (rq461 != null) {
            rq461.c(b51);
        }
        ArrayList b52 = sq4.b("photoEditor", linkedHashMap, null, null);
        d(linkedHashMap, "sticker_url", "photoEditor", b52, new int[]{10}, 4);
        d(linkedHashMap, "feature_aihd_url", "photoEditor", b52, new int[]{10}, 4);
        d(linkedHashMap, "is_support_auto_mosaic", "photoEditor", b52, new int[]{2}, 0);
        d(linkedHashMap, "is_need_download_auto_mosaic_model", "photoEditor", b52, new int[]{2}, 0);
        d(linkedHashMap, "is_need_update_auto_mosaic_model", "photoEditor", b52, new int[]{2}, 0);
        d(linkedHashMap, "update_auto_mosaic_model_show_timestamp", "photoEditor", b52, new int[]{2}, 2);
        d(linkedHashMap, "is_need_download_ai_best_take_model", "photoEditor", b52, new int[]{2}, 0);
        d(linkedHashMap, "is_need_update_ai_best_take_model", "photoEditor", b52, new int[]{2}, 0);
        d(linkedHashMap, "update_ai_best_take_model_show_timestamp", "photoEditor", b52, new int[]{2}, 2);
        d(linkedHashMap, "ai_best_take_download_state", "photoEditor", b52, new int[]{2}, 1);
        d(linkedHashMap, "need_delete_sticker_file_lower_than_version3", "photoEditor", b52, new int[]{2}, 0);
        d(linkedHashMap, "mosaic_detect_sensitive_timeout", "photoEditor", b52, new int[]{2}, 2);
        d(linkedHashMap, "mosaic_parse_sensitive_region_timeout", "photoEditor", b52, new int[]{2}, 2);
        d(linkedHashMap, "first_using_restrict_watermark_tag", "photoEditor", b52, new int[]{2}, 0);
        d(linkedHashMap, "first_using_color_watermark", "photoEditor", b52, new int[]{1, 2}, 0);
        d(linkedHashMap, "first_using_ai_logo_introduction", "photoEditor", b52, new int[]{2}, 0);
        d(linkedHashMap, "first_using_border", "photoEditor", b52, new int[]{1, 2}, 0);
        d(linkedHashMap, "beauty_component_version", "photoEditor", b52, new int[]{2}, 1);
        d(linkedHashMap, "beauty_upgrade_dialog_show_time", "photoEditor", b52, new int[]{2}, 2);
        d(linkedHashMap, "eliminate_pen_component_version_v2", "photoEditor", b52, new int[]{2}, 1);
        d(linkedHashMap, "eliminate_pen_component_refuse_count_v2", "photoEditor", b52, new int[]{2}, 4);
        d(linkedHashMap, "eliminate_pen_component_current_component_dir_v2", "photoEditor", b52, new int[]{2}, 4);
        d(linkedHashMap, "watermark_custom_info_key", "photoEditor", b52, new int[]{2}, 4);
        d(linkedHashMap, "privacy_watermark_custom_info_key", "photoEditor", b52, new int[]{2}, 4);
        d(linkedHashMap, "image_editor_save_status", "photoEditor", b52, new int[]{2}, 1);
        d(linkedHashMap, "first_using_ai_eliminate_introduction", "photoEditor", b52, new int[]{2}, 0);
        d(linkedHashMap, "first_using_passerby_eliminate_introduction", "photoEditor", b52, new int[]{2}, 0);
        d(linkedHashMap, "intelligent_plugin_size", "photoEditor", b52, new int[]{2}, 2);
        d(linkedHashMap, "is_eliminate_all_passerby_used", "photoEditor", b52, new int[]{2}, 0);
        d(linkedHashMap, "is_passerby_eliminate_tips_used", "photoEditor", b52, new int[]{2}, 0);
        d(linkedHashMap, "is_ai_best_take_used", "photoEditor", b52, new int[]{2}, 0);
        d(linkedHashMap, "eliminate_refuse_count", "photoEditor", b52, new int[]{2}, 1);
        d(linkedHashMap, "eliminate_refuse_time", "photoEditor", b52, new int[]{2}, 2);
        d(linkedHashMap, "eliminate_banned_count", "photoEditor", b52, new int[]{2}, 2);
        d(linkedHashMap, "ai_eliminate_inpainting_state", "photoEditor", b52, new int[]{2}, 1);
        d(linkedHashMap, "ai_eliminate_detect_state", "photoEditor", b52, new int[]{2}, 1);
        d(linkedHashMap, "passerby_eliminate_detect_state", "photoEditor", b52, new int[]{2}, 1);
        d(linkedHashMap, "is_support_ai_eliminate_segmentation", "photoEditor", b52, new int[]{2}, 0);
        d(linkedHashMap, "is_support_ai_eliminate_inpainting", "photoEditor", b52, new int[]{2}, 0);
        d(linkedHashMap, "is_support_passers_eliminate", "photoEditor", b52, new int[]{2}, 0);
        d(linkedHashMap, "is_support_ai_emplicit_watermark", "photoEditor", b52, new int[]{2}, 0);
        d(linkedHashMap, "is_support_ai_lighting", "photoEditor", b52, new int[]{2}, 0);
        d(linkedHashMap, "is_need_download_ai_eliminate", "photoEditor", b52, new int[]{2}, 0);
        d(linkedHashMap, "is_need_download_ai_lighting", "photoEditor", b52, new int[]{2}, 0);
        d(linkedHashMap, "is_need_download_passerby_eliminate", "photoEditor", b52, new int[]{2}, 0);
        d(linkedHashMap, "is_need_update_passers_eliminate", "photoEditor", b52, new int[]{2}, 0);
        d(linkedHashMap, "is_need_update_ai_eliminate", "photoEditor", b52, new int[]{2}, 0);
        d(linkedHashMap, "update_passers_eliminate_show_timestamp", "photoEditor", b52, new int[]{2}, 2);
        d(linkedHashMap, "sticker_quantity_limit", "photoEditor", b52, new int[]{10}, 1);
        d(linkedHashMap, "is_agree_ai_unit_privacy", "photoEditor", b52, new int[]{2}, 0);
        d(linkedHashMap, "is_ai_eliminate_authorized", "photoEditor", b52, new int[]{2}, 0);
        d(linkedHashMap, "is_ai_repair_authorized", "photoEditor", b52, new int[]{2}, 0);
        d(linkedHashMap, "is_aiunit_config_available", "photoEditor", b52, new int[]{2}, 0);
        d(linkedHashMap, "first_using_ai_dereflection_introduction", "photoEditor", b52, new int[]{2}, 0);
        d(linkedHashMap, "first_using_ai_deblur_introduction", "photoEditor", b52, new int[]{2}, 0);
        d(linkedHashMap, "ai_repair_de_blur_detect_state", "photoEditor", b52, new int[]{2}, 1);
        d(linkedHashMap, "ai_composition_detect_state", "photoEditor", b52, new int[]{2}, 1);
        d(linkedHashMap, "ai_lighting_detect_state", "photoEditor", b52, new int[]{2}, 1);
        d(linkedHashMap, "ai_de_blur_download_state", "photoEditor", b52, new int[]{2}, 1);
        d(linkedHashMap, "ai_composition_download_state", "photoEditor", b52, new int[]{2}, 1);
        d(linkedHashMap, "ai_lighting_download_state", "photoEditor", b52, new int[]{2}, 1);
        d(linkedHashMap, CloudFillLightClient.DETECTOR_NAME_KEY, "photoEditor", b52, new int[]{1}, 4);
        d(linkedHashMap, "edge_cloud_fill_light", "photoEditor", b52, new int[]{1}, 4);
        d(linkedHashMap, "rm_ai_de_blur_download_state", "photoEditor", b52, new int[]{2}, 1);
        d(linkedHashMap, "ai_repair_de_reflection_detect_state", "photoEditor", b52, new int[]{2}, 1);
        d(linkedHashMap, "ai_dereflection_download_state", "photoEditor", b52, new int[]{2}, 1);
        d(linkedHashMap, "ai_graffiti_download_state", "photoEditor", b52, new int[]{2}, 1);
        d(linkedHashMap, "flaw_recognize_detect_state", "photoEditor", b52, new int[]{2}, 1);
        d(linkedHashMap, "flaw_recognize_download_state", "photoEditor", b52, new int[]{2}, 1);
        d(linkedHashMap, "update_ai_deblur_show_timestamp", "photoEditor", b52, new int[]{2}, 2);
        d(linkedHashMap, "update_ai_composition_show_timestamp", "photoEditor", b52, new int[]{2}, 2);
        d(linkedHashMap, "update_ai_lighting_show_timestamp", "photoEditor", b52, new int[]{2}, 2);
        d(linkedHashMap, "ai_composition_refuse_count", "photoEditor", b52, new int[]{2}, 1);
        d(linkedHashMap, "ai_composition_refuse_time", "photoEditor", b52, new int[]{2}, 2);
        d(linkedHashMap, "ai_composition_banned_time", "photoEditor", b52, new int[]{2}, 2);
        d(linkedHashMap, "update_rm_ai_deblur_show_timestamp", "photoEditor", b52, new int[]{2}, 2);
        d(linkedHashMap, "update_ai_dereflection_show_timestamp", "photoEditor", b52, new int[]{2}, 2);
        d(linkedHashMap, "update_ai_graffiti_show_timestamp", "photoEditor", b52, new int[]{2}, 2);
        d(linkedHashMap, "update_flaw_recognize_show_timestamp", "photoEditor", b52, new int[]{2}, 2);
        d(linkedHashMap, "is_need_download_ai_group_photo", "photoEditor", b52, new int[]{2}, 0);
        d(linkedHashMap, "ai_group_photo_detect_state", "photoEditor", b52, new int[]{2}, 1);
        d(linkedHashMap, "ai_repair_refuse_count", "photoEditor", b52, new int[]{2}, 1);
        d(linkedHashMap, "ai_repair_refuse_time", "photoEditor", b52, new int[]{2}, 2);
        d(linkedHashMap, "ai_repair_banned_time", "photoEditor", b52, new int[]{2}, 2);
        d(linkedHashMap, "first_using_image_quality_enhance", "photoEditor", b52, new int[]{2}, 0);
        d(linkedHashMap, "is_image_quality_enhance_authorized", "photoEditor", b52, new int[]{2}, 0);
        d(linkedHashMap, "image_quality_enhance_detect_state", "photoEditor", b52, new int[]{2}, 1);
        d(linkedHashMap, "is_need_download_image_quality_enhance", "photoEditor", b52, new int[]{2}, 0);
        d(linkedHashMap, "is_need_download_image_composition", "photoEditor", b52, new int[]{2}, 0);
        d(linkedHashMap, "is_need_update_image_composition", "photoEditor", b52, new int[]{2}, 0);
        d(linkedHashMap, "is_need_update_image_quality_enhance", "photoEditor", b52, new int[]{2}, 0);
        d(linkedHashMap, "update_image_quality_enhance_show_timestamp", "photoEditor", b52, new int[]{2}, 2);
        d(linkedHashMap, "image_quality_enhance_refuse_count", "photoEditor", b52, new int[]{2}, 1);
        d(linkedHashMap, "image_quality_enhance_refuse_time", "photoEditor", b52, new int[]{2}, 2);
        d(linkedHashMap, "image_quality_enhance_banned_time", "photoEditor", b52, new int[]{2}, 2);
        d(linkedHashMap, "update_intelli_func_show_timestamp", "photoEditor", b52, new int[]{2}, 2);
        d(linkedHashMap, "no_more_remind_with_lose_olive_dialog_enter_sub_edit", "photoEditor", b52, new int[]{2}, 0);
        d(linkedHashMap, "no_more_remind_when_edit_olive_group_photo_enter_sub_edit", "photoEditor", b52, new int[]{2}, 0);
        d(linkedHashMap, "last_language", "photoEditor", b52, new int[]{1}, 4);
        d(linkedHashMap, "first_using_privacy_password_red_dot", "photoEditor", b52, new int[]{2}, 0);
        d(linkedHashMap, "first_using_privacy_password_head", "photoEditor", b52, new int[]{2}, 0);
        d(linkedHashMap, "use_ai_hd_functional_experience", "photoEditor", b52, new int[]{2}, 0);
        d(linkedHashMap, "ai_best_take_detect_state", "photoEditor", b52, new int[]{2}, 1);
        d(linkedHashMap, "ai_best_take_refuse_count", "photoEditor", b52, new int[]{2}, 1);
        d(linkedHashMap, "ai_best_take_refuse_time", "photoEditor", b52, new int[]{2}, 2);
        d(linkedHashMap, "ai_best_take_banned_time", "photoEditor", b52, new int[]{2}, 2);
        d(linkedHashMap, "restrict_watermark_metadata_download_time", "photoEditor", b52, new int[]{2}, 4);
        d(linkedHashMap, "restrict_watermark_popup_show_date", "photoEditor", b52, new int[]{2}, 4);
        d(linkedHashMap, "local_gl_max_texture_size", "photoEditor", b52, new int[]{2}, 1);
        d(linkedHashMap, "ai_lighting_refuse_time", "photoEditor", b52, new int[]{2}, 2);
        d(linkedHashMap, "ai_lighting_refuse_count", "photoEditor", b52, new int[]{2}, 1);
        d(linkedHashMap, "ai_lighting_banned_time", "photoEditor", b52, new int[]{2}, 2);
        d(linkedHashMap, "ai_edit_picture_de_glare_state", "photoEditor", b52, new int[]{2}, 1);
        d(linkedHashMap, "ai_deglare_download_state", "photoEditor", b52, new int[]{2}, 1);
        d(linkedHashMap, "update_ai_deglare_show_timestamp", "photoEditor", b52, new int[]{2}, 2);
        d(linkedHashMap, "ai_edit_picture_de_fog_mongo_state", "photoEditor", b52, new int[]{2}, 1);
        d(linkedHashMap, "ai_realme_edit_pic_refuse_count", "photoEditor", b52, new int[]{2}, 1);
        d(linkedHashMap, "ai_realme_edit_pic_refuse_time", "photoEditor", b52, new int[]{2}, 2);
        d(linkedHashMap, "ai_realme_edit_pic_banned_time", "photoEditor", b52, new int[]{2}, 2);
        d(linkedHashMap, "first_using_ai_deglare_introduction", "photoEditor", b52, new int[]{2}, 0);
        d(linkedHashMap, "first_using_ai_defog_introduction", "photoEditor", b52, new int[]{2}, 0);
        d(linkedHashMap, "cloud_slow_motion", "photoEditor", b52, new int[]{1}, 4);
        d(linkedHashMap, "slow_motion_download_state", "photoEditor", b52, new int[]{2}, 1);
        d(linkedHashMap, "update_slow_motion_show_timestamp", "photoEditor", b52, new int[]{2}, 2);
        d(linkedHashMap, "slow_motion_detect_state", "photoEditor", b52, new int[]{2}, 1);
        d(linkedHashMap, "editor_olive_to_gif_max_duration", "photoEditor", b52, new int[]{10}, 1);
        d(linkedHashMap, "auto_correction_detect_state", "photoEditor", b52, new int[]{2}, 1);
        d(linkedHashMap, "auto_correction_download_state", "photoEditor", b52, new int[]{2}, 1);
        d(linkedHashMap, "update_auto_correction_show_timestamp", "photoEditor", b52, new int[]{2}, 2);
        d(linkedHashMap, "auto_correction_refuse_count", "photoEditor", b52, new int[]{2}, 1);
        d(linkedHashMap, "auto_correction_refuse_time", "photoEditor", b52, new int[]{2}, 2);
        d(linkedHashMap, "auto_correction_banned_time", "photoEditor", b52, new int[]{2}, 2);
        rq4 rq462 = (rq4) linkedHashMap.get("photoEditor");
        if (rq462 != null) {
            rq462.c(b52);
        }
        ArrayList b53 = sq4.b("screentranslate", linkedHashMap, null, null);
        d(linkedHashMap, "get_translate_supported", "screentranslate", b53, new int[]{10}, 0);
        rq4 rq463 = (rq4) linkedHashMap.get("screentranslate");
        if (rq463 != null) {
            rq463.c(b53);
        }
        ArrayList b54 = sq4.b("soloop", linkedHashMap, null, null);
        rq4 rq464 = (rq4) linkedHashMap.get("soloop");
        if (rq464 != null) {
            rq464.c(b54);
        }
        ArrayList b55 = sq4.b("supertext", linkedHashMap, null, null);
        d(linkedHashMap, "get_super_text_v3_jump_ocr_scanner_supported", "supertext", b55, new int[]{10}, 0);
        d(linkedHashMap, "get_super_text_v2_supported_suspend", "supertext", b55, new int[]{10}, 0);
        d(linkedHashMap, "get_super_text_v1_ocr_supported_suspend", "supertext", b55, new int[]{10}, 0);
        rq4 rq465 = (rq4) linkedHashMap.get("supertext");
        if (rq465 != null) {
            rq465.c(b55);
        }
        ArrayList b56 = sq4.b("videoEditor", linkedHashMap, null, null);
        d(linkedHashMap, "video_editor_url", "videoEditor", b56, new int[]{10}, 4);
        d(linkedHashMap, "video_editor_olive_save_max_duration", "videoEditor", b56, new int[]{10}, 1);
        d(linkedHashMap, "resource_load_last_time", "videoEditor", b56, new int[]{2}, 2);
        rq4 rq466 = (rq4) linkedHashMap.get("videoEditor");
        if (rq466 != null) {
            rq466.c(b56);
        }
        ArrayList b57 = sq4.b("featureSwitch", linkedHashMap, null, null);
        d(linkedHashMap, "feature_is_support_backlight_optimize", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_is_support_high_brightness", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_is_support_dolby_video_hardware_decoder", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_is_support_video_classify_run_on_cpu", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_is_support_dealy_100_hide_seamless_transition", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_is_support_dealy_1500_hide_seamless_transition", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_is_phone_clone_disabled", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_is_support_super_text_v2", "featureSwitch", b57, new int[]{2}, 0);
        d(linkedHashMap, "feature_is_support_super_text_v1_ocr", "featureSwitch", b57, new int[]{2}, 0);
        d(linkedHashMap, "feature_is_support_timeline_page_multi_view_switch", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_is_support_eliminate_pen", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_is_support_blurring", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_is_support_multimodal", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_is_support_ocrembedding", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_is_support_caption", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_privacy_is_support_caption", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_is_support_label_graph", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_is_support_english_label_graph", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_is_support_super_text_v1_convert_doc", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_is_support_super_text_v1_convert_ppt_doc", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_is_support_super_text_v1_convert_word_doc", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_is_support_super_text_v1_convert_excel_doc", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_is_support_cast_adaption", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_is_support_cast_presentation", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_is_support_gif_synthesis", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_is_support_map_page", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_is_support_privacy_protection_assistant", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_is_support_ai_id_photo", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_is_support_raw_edit", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_is_support_local_hdr", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_is_support_local_hdr_only", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_is_support_local_hdr_edit", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_is_support_portrait_blur_hdr_edit", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_is_support_local_hdr_on_sub_display", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_is_support_ultra_hdr", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_is_support_uhdr_edit", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_is_support_uhdr_transform", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_is_support_brighten_compare", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_is_support_hdr_combine_display_edit", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_is_support_dolby_brighten", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_is_support_auto_dolby_brighten", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_is_support_hdr_vision_brighten", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_is_support_auto_hdr_vision_brighten", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_is_support_auto_hdr_brighten", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_is_support_edit_video_hdr_brighten", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_is_support_safe_box_album", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_is_support_album_safe_box", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_is_support_user_custom_gallery_share", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_is_support_user_custom_oshare", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_is_support_user_custom_safe_box", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_is_support_hdr", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_is_support_portraitblur", "featureSwitch", b57, new int[]{1, 10}, 0);
        d(linkedHashMap, "feature_is_support_hassel_watermark", "featureSwitch", b57, new int[]{1, 10}, 0);
        d(linkedHashMap, "feature_is_support_hassel_device", "featureSwitch", b57, new int[]{1, 10}, 0);
        d(linkedHashMap, "is_hassel_watermark_supported", "featureSwitch", b57, new int[]{2}, 0);
        d(linkedHashMap, "is_support_hassel_device", "featureSwitch", b57, new int[]{2}, 0);
        d(linkedHashMap, "feature_is_support_lonely_planet_watermark", "featureSwitch", b57, new int[]{1, 10}, 0);
        d(linkedHashMap, "is_lonely_planet_watermark_supported", "featureSwitch", b57, new int[]{2}, 0);
        d(linkedHashMap, "feature_is_camera_config_new_project", "featureSwitch", b57, new int[]{1, 10}, 0);
        d(linkedHashMap, "is_camera_config_watermark_new", "featureSwitch", b57, new int[]{2}, 0);
        d(linkedHashMap, "feature_is_support_photo_editor_watermark", "featureSwitch", b57, new int[]{1, 10}, 0);
        d(linkedHashMap, "feature_is_support_watermark_master", "featureSwitch", b57, new int[]{1, 10}, 0);
        d(linkedHashMap, "feature_is_support_photo_thumb_line", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_is_support_photo_page_light_theme", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_is_support_senior_picked", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_is_support_side_pane", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_is_support_disable_local_hdr_layer", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_is_support_10bit_decode", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_is_support_hdr_image_only_dimming", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_is_support_google_cloud", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_is_support_google_cloud_local", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_is_sell_mode", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_is_support_super_encryption", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_is_support_privacy_watermark", "featureSwitch", b57, new int[]{1, 10}, 0);
        d(linkedHashMap, "feature_is_support_spring_festival_watermark", "featureSwitch", b57, new int[]{1, 10}, 0);
        d(linkedHashMap, "feature_is_support_street_watermark", "featureSwitch", b57, new int[]{1, 10}, 0);
        d(linkedHashMap, "IS_STREET_WATERMARK_SUPPORTED", "featureSwitch", b57, new int[]{2}, 0);
        d(linkedHashMap, "feature_is_support_color_watermark", "featureSwitch", b57, new int[]{1, 10}, 0);
        d(linkedHashMap, "is_color_watermark_supported", "featureSwitch", b57, new int[]{2}, 0);
        d(linkedHashMap, "feature_is_quick_anim_duration_shot", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_is_support_border_caption", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_is_support_cshot_continuation", "featureSwitch", b57, new int[]{1, 10}, 0);
        d(linkedHashMap, "feature_is_support_lns", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_is_support_lns_for_olive", "featureSwitch", b57, new int[]{1, 10}, 0);
        d(linkedHashMap, "feature_is_support_ipu_watermark", "featureSwitch", b57, new int[]{1, 10}, 0);
        d(linkedHashMap, "feature_is_support_ipu_rear_blur", "featureSwitch", b57, new int[]{1, 10}, 0);
        d(linkedHashMap, "feature_is_support_ipu_front_blur", "featureSwitch", b57, new int[]{1, 10}, 0);
        d(linkedHashMap, "feature_is_support_photo_editor_frame_watermark", "featureSwitch", b57, new int[]{1, 10}, 0);
        d(linkedHashMap, "feature_is_support_andes_search", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_is_support_quick_photo_delete", "featureSwitch", b57, new int[]{1, 10}, 0);
        d(linkedHashMap, "camera_config_expiry", "featureSwitch", b57, new int[]{2}, 2);
        d(linkedHashMap, "feature_is_support_quick_photo_public", "featureSwitch", b57, new int[]{1, 10}, 0);
        d(linkedHashMap, "is_quick_photo_public_supported", "featureSwitch", b57, new int[]{2}, 0);
        d(linkedHashMap, "feature_is_camera_review_rotate_supported", "featureSwitch", b57, new int[]{1, 10}, 0);
        d(linkedHashMap, "is_camera_review_rotate_supported", "featureSwitch", b57, new int[]{2}, 0);
        d(linkedHashMap, "is_camera_support_dolby", "featureSwitch", b57, new int[]{2}, 0);
        d(linkedHashMap, "is_camera_support_hlg", "featureSwitch", b57, new int[]{2}, 0);
        d(linkedHashMap, "is_camera_support_8k", "featureSwitch", b57, new int[]{2}, 0);
        d(linkedHashMap, "is_camera_support_hasseblad_super_definition", "featureSwitch", b57, new int[]{2}, 0);
        d(linkedHashMap, "feature_is_support_authorizing_on_secondary_display", "featureSwitch", b57, new int[]{1, 10}, 0);
        d(linkedHashMap, "feature_is_support_group_photo", "featureSwitch", b57, new int[]{1, 10}, 0);
        d(linkedHashMap, "feature_is_support_olive", "featureSwitch", b57, new int[]{1, 10}, 0);
        d(linkedHashMap, "feature_is_support_olive_hdr_video", "featureSwitch", b57, new int[]{1, 10}, 0);
        d(linkedHashMap, "feature_is_support_aihd_page", "featureSwitch", b57, new int[]{1, 10}, 0);
        d(linkedHashMap, "feature_is_support_rm_image_quality_enhance", "featureSwitch", b57, new int[]{1, 10}, 0);
        d(linkedHashMap, "feature_is_support_ai_face_hd", "featureSwitch", b57, new int[]{1, 10}, 0);
        d(linkedHashMap, "feature_is_support_ai_graffiti", "featureSwitch", b57, new int[]{1, 10}, 0);
        d(linkedHashMap, "feature_is_support_ai_deglare", "featureSwitch", b57, new int[]{1, 10}, 0);
        d(linkedHashMap, "feature_is_support_olive_fov", "featureSwitch", b57, new int[]{1, 10}, 0);
        d(linkedHashMap, "feature_is_support_olive_slide_play", "featureSwitch", b57, new int[]{1, 10}, 0);
        d(linkedHashMap, "feature_is_support_olive_frame_fillter", "featureSwitch", b57, new int[]{1, 10}, 0);
        d(linkedHashMap, "feature_is_support_olive_heif", "featureSwitch", b57, new int[]{1, 10}, 0);
        d(linkedHashMap, "feature_is_support_photo_page_hdr_video_olive_transform", "featureSwitch", b57, new int[]{1, 10}, 0);
        d(linkedHashMap, "feature_is_support_photo_page_hdr_video_olive_self_transform", "featureSwitch", b57, new int[]{1, 10}, 0);
        d(linkedHashMap, "feature_is_support_olive_cover_frame_enhancer", "featureSwitch", b57, new int[]{1, 10}, 0);
        d(linkedHashMap, "feature_is_support_save_olive", "featureSwitch", b57, new int[]{1, 10}, 0);
        d(linkedHashMap, "feature_is_support_lumo_watermark", "featureSwitch", b57, new int[]{1, 10}, 0);
        d(linkedHashMap, "feature_is_support_olive_sdr_to_hdr", "featureSwitch", b57, new int[]{1, 10}, 0);
        d(linkedHashMap, "feature_is_support_ai_filter", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_is_support_ai_eliminate", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_is_device_support_ai_eliminate", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_is_support_passerby_recommend", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_is_support_deblur_recommend", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_is_support_dereflection_recommend", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "is_interactive_segment_support", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_is_support_rm_ai_deblur", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_is_support_ai_deblur", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_is_support_ai_dereflection", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_is_support_show_ai_logo", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_is_support_intelli_func_recommend", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_is_support_image_quality_enhance", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_is_support_ai_best_take", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_is_func_decrypt", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_is_support_image_quality_enhance_recommend", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_is_support_ai_best_take_recommend", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_is_support_ai_lighting_recommend", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_is_support_flaw_recommend", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "is_support_use_operate_rate", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_is_support_ocs_auth", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_is_support_edr_listener", "featureSwitch", b57, new int[]{1, 10}, 0);
        d(linkedHashMap, "feature_is_new_date_taken_parse_enabled", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_is_support_expression_opt", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_is_device_support_ai_expression_opt", "featureSwitch", b57, new int[]{2}, 0);
        d(linkedHashMap, "feature_is_open_image_brightness_enhance", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_is_support_lns_sticker", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_intelligent_editing_recommendation_count", "featureSwitch", b57, new int[]{2}, 1);
        d(linkedHashMap, "feature_close_guide_time", "featureSwitch", b57, new int[]{2}, 2);
        d(linkedHashMap, "feature_is_support_system_setting_search", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_is_support_system_settings_display_insertion", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_is_support_show_security_share", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_is_open_edit_25M_level", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_is_p010_model_platform", "featureSwitch", b57, new int[]{1, 10}, 0);
        d(linkedHashMap, "feature_is_support_120fps_encode_platform", "featureSwitch", b57, new int[]{1, 10}, 0);
        d(linkedHashMap, "feature_is_support_camera_jpeg_exif_thumbnail", "featureSwitch", b57, new int[]{1, 10}, 0);
        d(linkedHashMap, "is_camera_jpeg_exif_thumbnail_supported", "featureSwitch", b57, new int[]{2}, 0);
        d(linkedHashMap, "feature_is_support_camera_proxdr", "featureSwitch", b57, new int[]{1, 10, 2}, 0);
        d(linkedHashMap, "is_camera_proxdr_supported", "featureSwitch", b57, new int[]{2}, 0);
        d(linkedHashMap, "feature_is_support_lns_dot_matrix_effect", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_is_support_project_save", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_is_support_ipu_filter", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_is_support_ipu_beauty", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_is_support_beauty_entrance", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_is_support_yuv_uhdr", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_is_support_google_pass_scan", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_is_support_ai_composition", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_is_support_ai_lighting", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_is_support_ai_lighting_recommend_introduction", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_is_support_live_photo_slow_motion", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_is_support_auto_correction", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_is_support_one_touch_share", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_is_enable_menu_inflate_postpone", "featureSwitch", b57, new int[]{1, 10}, 0);
        d(linkedHashMap, "feature_is_support_ac_verify", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_is_support_google_lens", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_is_support_recycle_album_passwd", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_ai_best_take_is_secret", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_is_low_performance_device", "featureSwitch", b57, new int[]{1, 10}, 0);
        d(linkedHashMap, "feature_is_system_support_120_fps_playback", "featureSwitch", b57, new int[]{1, 10}, 0);
        d(linkedHashMap, "feature_is_support_olive_extract_uhdr_frame", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_is_support_video_extract_olive", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_is_support_multi_4k_live_player", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_is_support_multi_4k_video_player", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_is_support_video_wallpaper", "featureSwitch", b57, new int[]{1, 10}, 0);
        d(linkedHashMap, "feature_is_support_portrait_blur_after_os16", "featureSwitch", b57, new int[]{1, 10}, 0);
        d(linkedHashMap, "feature_is_support_portrait_blur_before_os16", "featureSwitch", b57, new int[]{1, 10}, 0);
        d(linkedHashMap, "feature_is_support_theme_classify", "featureSwitch", b57, new int[]{1, 10}, 0);
        d(linkedHashMap, "feature_is_support_study_classify", "featureSwitch", b57, new int[]{1, 10}, 0);
        d(linkedHashMap, "feature_is_support_travel_classify", "featureSwitch", b57, new int[]{1, 10}, 0);
        d(linkedHashMap, "feature_is_support_health_classify", "featureSwitch", b57, new int[]{1, 10}, 0);
        d(linkedHashMap, "feature_is_support_travel_cover_selection", "featureSwitch", b57, new int[]{1, 10}, 0);
        d(linkedHashMap, "feature_is_support_pet_classify", "featureSwitch", b57, new int[]{1, 10}, 0);
        d(linkedHashMap, "feature_is_pre_transition_disabled", "featureSwitch", b57, new int[]{1, 10}, 0);
        d(linkedHashMap, "feature_is_support_ai_eliminate_rm", "featureSwitch", b57, new int[]{1, 10}, 0);
        d(linkedHashMap, "feature_olive_slow_motion_recommend_popup_shown", "featureSwitch", b57, new int[]{2}, 0);
        d(linkedHashMap, "feature_ai_lighting_recomend_popup_shown", "featureSwitch", b57, new int[]{2}, 0);
        d(linkedHashMap, "feature_ai_lighting_recomend_popup_banned_time", "featureSwitch", b57, new int[]{2}, 2);
        d(linkedHashMap, "feature_is_immersive_presentation_supported", "featureSwitch", b57, new int[]{1, 10}, 0);
        d(linkedHashMap, "feature_is_background_blur_supported", "featureSwitch", b57, new int[]{1, 10}, 0);
        d(linkedHashMap, "feature_is_support_local_anti_spam", "featureSwitch", b57, new int[]{10}, 0);
        d(linkedHashMap, "feature_is_tilt_shift_blur_supported", "featureSwitch", b57, new int[]{1, 10}, 0);
        d(linkedHashMap, "feature_is_support_collage_live_photo", "featureSwitch", b57, new int[]{1, 10}, 0);
        d(linkedHashMap, "feature_is_support_collage_popout", "featureSwitch", b57, new int[]{1, 10}, 0);
        d(linkedHashMap, "feature_is_support_200m_edit", "featureSwitch", b57, new int[]{1, 10}, 0);
        rq4 rq467 = (rq4) linkedHashMap.get("featureSwitch");
        if (rq467 != null) {
            rq467.c(b57);
        }
        ArrayList b58 = sq4.b("openCapacity", linkedHashMap, null, null);
        d(linkedHashMap, "photopicker_collection_id", "openCapacity", b58, new int[]{2}, 4);
        rq4 rq468 = (rq4) linkedHashMap.get("openCapacity");
        if (rq468 != null) {
            rq468.c(b58);
        }
        ArrayList arrayList12 = new ArrayList();
        c("pages", linkedHashMap, null, null);
        c("albumPage", linkedHashMap, arrayList12, "pages");
        c("albumSetPage", linkedHashMap, arrayList12, "pages");
        c("albumSetTabPage", linkedHashMap, arrayList12, "pages");
        c("explorerTabPage", linkedHashMap, arrayList12, "pages");
        c("mapPage", linkedHashMap, arrayList12, "pages");
        c("pagesCommon", linkedHashMap, arrayList12, "pages");
        c("photoPage", linkedHashMap, arrayList12, "pages");
        c("tabPage", linkedHashMap, arrayList12, "pages");
        c("timelinePage", linkedHashMap, arrayList12, "pages");
        c("timelineTabPage", linkedHashMap, arrayList12, "pages");
        rq4 rq469 = (rq4) linkedHashMap.get("pages");
        if (rq469 != null) {
            rq469.c(arrayList12);
        }
        ArrayList b59 = sq4.b("albumPage", linkedHashMap, null, null);
        rq4 rq470 = (rq4) linkedHashMap.get("albumPage");
        if (rq470 != null) {
            rq470.c(b59);
        }
        ArrayList b60 = sq4.b("albumSetPage", linkedHashMap, null, null);
        rq4 rq471 = (rq4) linkedHashMap.get("albumSetPage");
        if (rq471 != null) {
            rq471.c(b60);
        }
        ArrayList b61 = sq4.b("albumSetTabPage", linkedHashMap, null, null);
        d(linkedHashMap, "isSyncAlbumToTable", "albumSetTabPage", b61, new int[]{2}, 0);
        rq4 rq472 = (rq4) linkedHashMap.get("albumSetTabPage");
        if (rq472 != null) {
            rq472.c(b61);
        }
        ArrayList b62 = sq4.b("explorerTabPage", linkedHashMap, null, null);
        rq4 rq473 = (rq4) linkedHashMap.get("explorerTabPage");
        if (rq473 != null) {
            rq473.c(b62);
        }
        ArrayList b63 = sq4.b("mapPage", linkedHashMap, null, null);
        rq4 rq474 = (rq4) linkedHashMap.get("mapPage");
        if (rq474 != null) {
            rq474.c(b63);
        }
        ArrayList b64 = sq4.b("pagesCommon", linkedHashMap, null, null);
        d(linkedHashMap, "feature_big_cache_mode_level", "pagesCommon", b64, new int[]{10}, 1);
        rq4 rq475 = (rq4) linkedHashMap.get("pagesCommon");
        if (rq475 != null) {
            rq475.c(b64);
        }
        ArrayList arrayList13 = new ArrayList();
        c("photoPage", linkedHashMap, null, null);
        c("animation", linkedHashMap, arrayList13, "photoPage");
        c("brighten", linkedHashMap, arrayList13, "photoPage");
        c("bubbleWindow", linkedHashMap, arrayList13, "photoPage");
        c("dialogWindow", linkedHashMap, arrayList13, "photoPage");
        c(NveFxParam.NVE_PARAM_TYPE_MENU, linkedHashMap, arrayList13, "photoPage");
        c("motionEvent", linkedHashMap, arrayList13, "photoPage");
        c("olive", linkedHashMap, arrayList13, "photoPage");
        c("preDecodeService", linkedHashMap, arrayList13, "photoPage");
        c("tile", linkedHashMap, arrayList13, "photoPage");
        rq4 rq476 = (rq4) linkedHashMap.get("photoPage");
        if (rq476 != null) {
            rq476.c(arrayList13);
        }
        ArrayList b65 = sq4.b("animation", linkedHashMap, null, null);
        d(linkedHashMap, "anim_quick_short", "animation", b65, new int[]{10, 1}, 0);
        d(linkedHashMap, "is_support_transition_render_anim", "animation", b65, new int[]{1, 10}, 0);
        d(linkedHashMap, "is_support_render_spring_anim", "animation", b65, new int[]{1, 10}, 0);
        rq4 rq477 = (rq4) linkedHashMap.get("animation");
        if (rq477 != null) {
            rq477.c(b65);
        }
        ArrayList b66 = sq4.b("brighten", linkedHashMap, null, null);
        d(linkedHashMap, "first_using_local_hdr_compare", "brighten", b66, new int[]{2}, 0);
        d(linkedHashMap, "is_support_image_edr_rate", "brighten", b66, new int[]{10, 1}, 0);
        d(linkedHashMap, "is_support_olive_edr_rate", "brighten", b66, new int[]{10, 1}, 0);
        rq4 rq478 = (rq4) linkedHashMap.get("brighten");
        if (rq478 != null) {
            rq478.c(b66);
        }
        ArrayList b67 = sq4.b("bubbleWindow", linkedHashMap, null, null);
        d(linkedHashMap, "toast_duration", "bubbleWindow", b67, new int[]{2}, 2);
        rq4 rq479 = (rq4) linkedHashMap.get("bubbleWindow");
        if (rq479 != null) {
            rq479.c(b67);
        }
        ArrayList b68 = sq4.b("dialogWindow", linkedHashMap, null, null);
        d(linkedHashMap, "no_more_remind_when_edit_local_hdr", "dialogWindow", b68, new int[]{2}, 0);
        d(linkedHashMap, "no_more_remind_in_photo_edit", "dialogWindow", b68, new int[]{2}, 0);
        d(linkedHashMap, "no_more_remind_with_lose_olive_dialog", "dialogWindow", b68, new int[]{2}, 0);
        d(linkedHashMap, "no_more_remind_when_edit_olive_group_photo", "dialogWindow", b68, new int[]{2}, 0);
        d(linkedHashMap, "ai_eliminate_has_used", "dialogWindow", b68, new int[]{2}, 0);
        d(linkedHashMap, "eliminate_ai_has_shown_offline", "dialogWindow", b68, new int[]{2}, 0);
        rq4 rq480 = (rq4) linkedHashMap.get("dialogWindow");
        if (rq480 != null) {
            rq480.c(b68);
        }
        ArrayList b69 = sq4.b(NveFxParam.NVE_PARAM_TYPE_MENU, linkedHashMap, null, null);
        rq4 rq481 = (rq4) linkedHashMap.get(NveFxParam.NVE_PARAM_TYPE_MENU);
        if (rq481 != null) {
            rq481.c(b69);
        }
        ArrayList b70 = sq4.b("motionEvent", linkedHashMap, null, null);
        d(linkedHashMap, "lns_short_long_press_time_out_in_ms", "motionEvent", b70, new int[]{10, 1}, 2);
        rq4 rq482 = (rq4) linkedHashMap.get("motionEvent");
        if (rq482 != null) {
            rq482.c(b70);
        }
        ArrayList b71 = sq4.b("olive", linkedHashMap, null, null);
        d(linkedHashMap, "olive_played_threshold_time_for_lns_show_in_ms", "olive", b71, new int[]{10, 1}, 2);
        d(linkedHashMap, "olive_clip_play_position_max_limit_in_ms", "olive", b71, new int[]{10, 1}, 2);
        rq4 rq483 = (rq4) linkedHashMap.get("olive");
        if (rq483 != null) {
            rq483.c(b71);
        }
        ArrayList b72 = sq4.b("preDecodeService", linkedHashMap, null, null);
        d(linkedHashMap, "gallery_camera_config_version", "preDecodeService", b72, new int[]{1, 2}, 1);
        rq4 rq484 = (rq4) linkedHashMap.get("preDecodeService");
        if (rq484 != null) {
            rq484.c(b72);
        }
        ArrayList b73 = sq4.b("tile", linkedHashMap, null, null);
        d(linkedHashMap, "default_tile_max_count", "tile", b73, new int[]{10}, 1);
        rq4 rq485 = (rq4) linkedHashMap.get("tile");
        if (rq485 != null) {
            rq485.c(b73);
        }
        ArrayList b74 = sq4.b("tabPage", linkedHashMap, null, null);
        rq4 rq486 = (rq4) linkedHashMap.get("tabPage");
        if (rq486 != null) {
            rq486.c(b74);
        }
        ArrayList b75 = sq4.b("timelinePage", linkedHashMap, null, null);
        rq4 rq487 = (rq4) linkedHashMap.get("timelinePage");
        if (rq487 != null) {
            rq487.c(b75);
        }
        ArrayList b76 = sq4.b("timelineTabPage", linkedHashMap, null, null);
        rq4 rq488 = (rq4) linkedHashMap.get("timelineTabPage");
        if (rq488 != null) {
            rq488.c(b76);
        }
        ArrayList b77 = sq4.b("pushing", linkedHashMap, null, null);
        rq4 rq489 = (rq4) linkedHashMap.get("pushing");
        if (rq489 != null) {
            rq489.c(b77);
        }
        ArrayList b78 = sq4.b("resourcing", linkedHashMap, null, null);
        rq4 rq490 = (rq4) linkedHashMap.get("resourcing");
        if (rq490 != null) {
            rq490.c(b78);
        }
        ArrayList b79 = sq4.b("rus", linkedHashMap, null, null);
        d(linkedHashMap, "local_hdr_rus_content", "rus", b79, new int[]{1, 2}, 4);
        rq4 rq491 = (rq4) linkedHashMap.get("rus");
        if (rq491 != null) {
            rq491.c(b79);
        }
        ArrayList arrayList14 = new ArrayList();
        c("scanning", linkedHashMap, null, null);
        c("download", linkedHashMap, arrayList14, "scanning");
        c("caption", linkedHashMap, arrayList14, "scanning");
        c("multi_modal", linkedHashMap, arrayList14, "scanning");
        c("ocr_embedding", linkedHashMap, arrayList14, "scanning");
        c("pet", linkedHashMap, arrayList14, "scanning");
        c("travel", linkedHashMap, arrayList14, "scanning");
        rq4 rq492 = (rq4) linkedHashMap.get("scanning");
        if (rq492 != null) {
            rq492.c(arrayList14);
        }
        ArrayList b80 = sq4.b("download", linkedHashMap, null, null);
        d(linkedHashMap, "multi_modal_current_version_path", "download", b80, new int[]{2}, 4);
        d(linkedHashMap, "multi_modal_dict_vulgarisms_path", "download", b80, new int[]{2}, 4);
        d(linkedHashMap, "ocr_embedding_current_version_path", "download", b80, new int[]{2}, 4);
        d(linkedHashMap, "poi_cur_version", "download", b80, new int[]{2}, 1);
        d(linkedHashMap, "poi_scanned_version", "download", b80, new int[]{2}, 1);
        rq4 rq493 = (rq4) linkedHashMap.get("download");
        if (rq493 != null) {
            rq493.c(b80);
        }
        ArrayList b81 = sq4.b("caption", linkedHashMap, null, null);
        d(linkedHashMap, "ability_is_support_caption_embedding", "caption", b81, new int[]{2}, 0);
        d(linkedHashMap, "caption_scan_count_24h", "caption", b81, new int[]{2}, 1);
        d(linkedHashMap, "caption_first_scan", "caption", b81, new int[]{2}, 0);
        d(linkedHashMap, "caption_scan_count_all", "caption", b81, new int[]{2}, 1);
        d(linkedHashMap, "caption_model_user_cancel_download", "caption", b81, new int[]{2}, 0);
        rq4 rq494 = (rq4) linkedHashMap.get("caption");
        if (rq494 != null) {
            rq494.c(b81);
        }
        ArrayList b82 = sq4.b("multi_modal", linkedHashMap, null, null);
        d(linkedHashMap, "ability_is_support_multimodal", "multi_modal", b82, new int[]{2}, 0);
        d(linkedHashMap, "scan_count_24h", "multi_modal", b82, new int[]{2}, 1);
        d(linkedHashMap, "first_scan", "multi_modal", b82, new int[]{2}, 0);
        d(linkedHashMap, "scan_count_all", "multi_modal", b82, new int[]{2}, 1);
        rq4 rq495 = (rq4) linkedHashMap.get("multi_modal");
        if (rq495 != null) {
            rq495.c(b82);
        }
        ArrayList b83 = sq4.b("ocr_embedding", linkedHashMap, null, null);
        d(linkedHashMap, "ability_is_support_ocr_embedding", "ocr_embedding", b83, new int[]{2}, 0);
        d(linkedHashMap, "ocr_embedding_scan_count_24h", "ocr_embedding", b83, new int[]{2}, 1);
        d(linkedHashMap, "ocr_embedding_first_scan", "ocr_embedding", b83, new int[]{2}, 0);
        d(linkedHashMap, "ocr_embedding_scan_count_all", "ocr_embedding", b83, new int[]{2}, 1);
        rq4 rq496 = (rq4) linkedHashMap.get("ocr_embedding");
        if (rq496 != null) {
            rq496.c(b83);
        }
        ArrayList b84 = sq4.b("pet", linkedHashMap, null, null);
        d(linkedHashMap, "pet_version", "pet", b84, new int[]{2}, 4);
        d(linkedHashMap, "pet_sdk_updated", "pet", b84, new int[]{2}, 0);
        rq4 rq497 = (rq4) linkedHashMap.get("pet");
        if (rq497 != null) {
            rq497.c(b84);
        }
        ArrayList b85 = sq4.b("travel", linkedHashMap, null, null);
        d(linkedHashMap, "travel_scan_count_24h", "travel", b85, new int[]{2}, 1);
        d(linkedHashMap, "travel_first_scan", "travel", b85, new int[]{2}, 0);
        d(linkedHashMap, "travel_scan_count_all", "travel", b85, new int[]{2}, 1);
        d(linkedHashMap, "travel_locate_status", "travel", b85, new int[]{2}, 1);
        d(linkedHashMap, "dt_residence_data", "travel", b85, new int[]{2}, 4);
        d(linkedHashMap, "travel_cover_scan_count_24h", "travel", b85, new int[]{2}, 1);
        d(linkedHashMap, "travel_cover_first_scan", "travel", b85, new int[]{2}, 0);
        d(linkedHashMap, "travel_cover_scan_count_all", "travel", b85, new int[]{2}, 1);
        rq4 rq498 = (rq4) linkedHashMap.get("travel");
        if (rq498 != null) {
            rq498.c(b85);
        }
        ArrayList arrayList15 = new ArrayList();
        c("search", linkedHashMap, null, null);
        c("searchAbility", linkedHashMap, arrayList15, "search");
        c("searchPage", linkedHashMap, arrayList15, "search");
        rq4 rq499 = (rq4) linkedHashMap.get("search");
        if (rq499 != null) {
            rq499.c(arrayList15);
        }
        ArrayList b86 = sq4.b("searchAbility", linkedHashMap, null, null);
        d(linkedHashMap, "andes_search_sync_all_completed", "searchAbility", b86, new int[]{2}, 0);
        d(linkedHashMap, "clip_and_text_embedding_plugin_search_download_state", "searchAbility", b86, new int[]{2}, 1);
        d(linkedHashMap, "update_clip_and_text_embedding_plugin_show_timestamp", "searchAbility", b86, new int[]{2}, 2);
        d(linkedHashMap, "ai_caption_plugin_download_state", "searchAbility", b86, new int[]{2}, 1);
        d(linkedHashMap, "update_ai_caption_plugin_show_timestamp", "searchAbility", b86, new int[]{2}, 2);
        d(linkedHashMap, "is_first_andes_search", "searchAbility", b86, new int[]{2}, 0);
        d(linkedHashMap, "is_execute_andes_search", "searchAbility", b86, new int[]{2}, 0);
        d(linkedHashMap, "big_picture_preview_items", "searchAbility", b86, new int[]{2}, 4);
        rq4 rq4100 = (rq4) linkedHashMap.get("searchAbility");
        if (rq4100 != null) {
            rq4100.c(b86);
        }
        ArrayList b87 = sq4.b("searchPage", linkedHashMap, null, null);
        rq4 rq4101 = (rq4) linkedHashMap.get("searchPage");
        if (rq4101 != null) {
            rq4101.c(b87);
        }
        ArrayList b88 = sq4.b(RequestData.TYPE_STATISTICS, linkedHashMap, null, null);
        d(linkedHashMap, "gallery_media_count", RequestData.TYPE_STATISTICS, b88, new int[]{2}, 1);
        rq4 rq4102 = (rq4) linkedHashMap.get(RequestData.TYPE_STATISTICS);
        if (rq4102 != null) {
            rq4102.c(b88);
        }
        ArrayList b89 = sq4.b("synergy", linkedHashMap, null, null);
        rq4 rq4103 = (rq4) linkedHashMap.get("synergy");
        if (rq4103 != null) {
            rq4103.c(b89);
        }
        ArrayList arrayList16 = new ArrayList();
        c(MeicamVideoClipEffect.JSON_TYPE_NAME, linkedHashMap, null, null);
        c("debug", linkedHashMap, arrayList16, MeicamVideoClipEffect.JSON_TYPE_NAME);
        c("permission", linkedHashMap, arrayList16, MeicamVideoClipEffect.JSON_TYPE_NAME);
        c("systemInfo", linkedHashMap, arrayList16, MeicamVideoClipEffect.JSON_TYPE_NAME);
        c("userProfile", linkedHashMap, arrayList16, MeicamVideoClipEffect.JSON_TYPE_NAME);
        rq4 rq4104 = (rq4) linkedHashMap.get(MeicamVideoClipEffect.JSON_TYPE_NAME);
        if (rq4104 != null) {
            rq4104.c(arrayList16);
        }
        ArrayList b90 = sq4.b("debug", linkedHashMap, null, null);
        d(linkedHashMap, "test_environment", "debug", b90, new int[]{2}, 0);
        d(linkedHashMap, "gallery_account_test", "debug", b90, new int[]{4}, 0);
        d(linkedHashMap, "test_aiidphoto_resp_code", "debug", b90, new int[]{4}, 0);
        d(linkedHashMap, "test_gallery_db_wal", "debug", b90, new int[]{4}, 0);
        rq4 rq4105 = (rq4) linkedHashMap.get("debug");
        if (rq4105 != null) {
            rq4105.c(b90);
        }
        ArrayList b91 = sq4.b("permission", linkedHashMap, null, null);
        d(linkedHashMap, "authorize_access_media", "permission", b91, new int[]{2}, 0);
        d(linkedHashMap, "is_authorize_access_image_quality_enhance", "permission", b91, new int[]{2}, 0);
        d(linkedHashMap, "is_authorize_access_ai_eliminate", "permission", b91, new int[]{2}, 0);
        d(linkedHashMap, "is_authorize_access_aihd", "permission", b91, new int[]{2}, 0);
        d(linkedHashMap, "is_authorize_access_auto_mosaic", "permission", b91, new int[]{2}, 0);
        d(linkedHashMap, "is_authorize_access_ai_group_photo", "permission", b91, new int[]{2}, 0);
        d(linkedHashMap, "is_authorize_access_ai_de_blur", "permission", b91, new int[]{2}, 0);
        d(linkedHashMap, "is_authorize_access_ai_popout", "permission", b91, new int[]{2}, 0);
        d(linkedHashMap, "is_authorize_access_ai_de_reflection", "permission", b91, new int[]{2}, 0);
        d(linkedHashMap, "is_agree_user_agreement", "permission", b91, new int[]{2}, 0);
        d(linkedHashMap, "is_authorize_access_ai_graffiti", "permission", b91, new int[]{2}, 0);
        d(linkedHashMap, "is_authorize_access_ai_composition", "permission", b91, new int[]{2}, 0);
        d(linkedHashMap, "is_authorize_access_ai_best_take", "permission", b91, new int[]{2}, 0);
        d(linkedHashMap, "is_authorize_access_ai_lighting", "permission", b91, new int[]{2}, 0);
        d(linkedHashMap, "is_authorize_access_ai_de_glare", "permission", b91, new int[]{2}, 0);
        d(linkedHashMap, "is_authorize_access_slow_motion", "permission", b91, new int[]{2}, 0);
        d(linkedHashMap, "is_authorize_access_auto_correction", "permission", b91, new int[]{2}, 0);
        rq4 rq4106 = (rq4) linkedHashMap.get("permission");
        if (rq4106 != null) {
            rq4106.c(b91);
        }
        ArrayList b92 = sq4.b("systemInfo", linkedHashMap, null, null);
        d(linkedHashMap, "region", "systemInfo", b92, new int[]{4}, 4);
        d(linkedHashMap, "region_mark", "systemInfo", b92, new int[]{4}, 4);
        d(linkedHashMap, "is_region_india", "systemInfo", b92, new int[]{4}, 0);
        d(linkedHashMap, "is_region_us", "systemInfo", b92, new int[]{4}, 0);
        d(linkedHashMap, "is_region_vietnam", "systemInfo", b92, new int[]{4}, 0);
        d(linkedHashMap, "is_region_turkey", "systemInfo", b92, new int[]{4}, 0);
        d(linkedHashMap, "is_region_russia", "systemInfo", b92, new int[]{4}, 0);
        d(linkedHashMap, "is_region_belarus", "systemInfo", b92, new int[]{4}, 0);
        d(linkedHashMap, "is_region_cn", "systemInfo", b92, new int[]{1, 10}, 0);
        d(linkedHashMap, "after_sale_region", "systemInfo", b92, new int[]{4}, 4);
        d(linkedHashMap, "operator", "systemInfo", b92, new int[]{4}, 4);
        d(linkedHashMap, "is_cmcc", "systemInfo", b92, new int[]{10}, 0);
        d(linkedHashMap, "is_softbank", "systemInfo", b92, new int[]{10}, 0);
        d(linkedHashMap, "market_name", "systemInfo", b92, new int[]{1, 4}, 4);
        d(linkedHashMap, "camera_watermark_preview_market_name", "systemInfo", b92, new int[]{1, 4}, 4);
        d(linkedHashMap, "is_mtk_platform", "systemInfo", b92, new int[]{10}, 0);
        d(linkedHashMap, "is_qualcomm_platform", "systemInfo", b92, new int[]{10}, 0);
        d(linkedHashMap, "is_low_performance_platform", "systemInfo", b92, new int[]{4}, 0);
        d(linkedHashMap, "os_version", "systemInfo", b92, new int[]{4}, 4);
        d(linkedHashMap, "ota_version", "systemInfo", b92, new int[]{4}, 4);
        d(linkedHashMap, "rom_version", "systemInfo", b92, new int[]{4}, 4);
        d(linkedHashMap, "android_version", "systemInfo", b92, new int[]{4}, 4);
        d(linkedHashMap, "product_brand", "systemInfo", b92, new int[]{4}, 4);
        d(linkedHashMap, "is_realme_brand", "systemInfo", b92, new int[]{4}, 0);
        d(linkedHashMap, "is_oppo_brand", "systemInfo", b92, new int[]{4}, 0);
        d(linkedHashMap, "is_oneplus_brand", "systemInfo", b92, new int[]{4}, 0);
        d(linkedHashMap, "board_platform", "systemInfo", b92, new int[]{4}, 4);
        d(linkedHashMap, "cpu_info_part_number", "systemInfo", b92, new int[]{4}, 4);
        d(linkedHashMap, "cpu_info", "systemInfo", b92, new int[]{4}, 4);
        d(linkedHashMap, "product_name", "systemInfo", b92, new int[]{4}, 4);
        d(linkedHashMap, "product_series", "systemInfo", b92, new int[]{4}, 4);
        d(linkedHashMap, "build_time", "systemInfo", b92, new int[]{4}, 4);
        d(linkedHashMap, "phone_model", "systemInfo", b92, new int[]{1, 10}, 4);
        d(linkedHashMap, "is_tablet", "systemInfo", b92, new int[]{10}, 0);
        d(linkedHashMap, "is_fold", "systemInfo", b92, new int[]{10}, 0);
        d(linkedHashMap, "is_fold_remap_display_disabled", "systemInfo", b92, new int[]{10}, 0);
        d(linkedHashMap, "is_fold_remap_display_enabled", "systemInfo", b92, new int[]{10}, 0);
        d(linkedHashMap, "is_multi_display", "systemInfo", b92, new int[]{10}, 0);
        d(linkedHashMap, "api_level", "systemInfo", b92, new int[]{10}, 1);
        d(linkedHashMap, "first_api_level", "systemInfo", b92, new int[]{4}, 1);
        d(linkedHashMap, "time_zone", "systemInfo", b92, new int[]{2}, 4);
        d(linkedHashMap, "external_cache_dir", "systemInfo", b92, new int[]{2, 1}, 4);
        d(linkedHashMap, "max_brightness", "systemInfo", b92, new int[]{4}, 1);
        d(linkedHashMap, "is_support_backlight_optimize", "systemInfo", b92, new int[]{10}, 0);
        d(linkedHashMap, "is_support_brighten_uniformity", "systemInfo", b92, new int[]{1, 10}, 0);
        d(linkedHashMap, "is_support_auto_brightness_animation", "systemInfo", b92, new int[]{10}, 0);
        d(linkedHashMap, "is_support_high_brightness", "systemInfo", b92, new int[]{4}, 0);
        d(linkedHashMap, "is_primary_user", "systemInfo", b92, new int[]{10}, 0);
        d(linkedHashMap, "is_container_user", "systemInfo", b92, new int[]{10}, 0);
        d(linkedHashMap, "is_children_mode", "systemInfo", b92, new int[]{10}, 0);
        d(linkedHashMap, "is_fbe_version", "systemInfo", b92, new int[]{4}, 0);
        d(linkedHashMap, "is_user_unlocked", "systemInfo", b92, new int[]{10}, 0);
        d(linkedHashMap, "is_multi_system_user", "systemInfo", b92, new int[]{10}, 0);
        d(linkedHashMap, "display_corner_radius", "systemInfo", b92, new int[]{4}, 4);
        d(linkedHashMap, "secondary_display_corner_radius", "systemInfo", b92, new int[]{4}, 4);
        d(linkedHashMap, "is_show_special_company_name", "systemInfo", b92, new int[]{10}, 0);
        d(linkedHashMap, "brighten_version_local_hdr", "systemInfo", b92, new int[]{10}, 1);
        d(linkedHashMap, "brighten_version_dolby", "systemInfo", b92, new int[]{10}, 1);
        d(linkedHashMap, "is_support_dolby_decode", "systemInfo", b92, new int[]{1, 10}, 0);
        d(linkedHashMap, "is_support_dolby_encode", "systemInfo", b92, new int[]{1, 10}, 0);
        d(linkedHashMap, "is_support_dolby_gpu_decode", "systemInfo", b92, new int[]{1, 10}, 0);
        d(linkedHashMap, "is_support_dolby_encode_accelerate", "systemInfo", b92, new int[]{1, 10}, 0);
        d(linkedHashMap, "is_support_hlg_encode", "systemInfo", b92, new int[]{1, 10}, 0);
        d(linkedHashMap, "is_support_hdr10_encode", "systemInfo", b92, new int[]{1, 10}, 0);
        d(linkedHashMap, "is_support_hdr10plus_encode", "systemInfo", b92, new int[]{1, 10}, 0);
        d(linkedHashMap, "is_support_brightness_enhance", "systemInfo", b92, new int[]{4}, 0);
        d(linkedHashMap, "is_support_velocitytracker_strategy_impulse", "systemInfo", b92, new int[]{10}, 0);
        d(linkedHashMap, "is_support_tile_level_optimization", "systemInfo", b92, new int[]{10}, 0);
        d(linkedHashMap, "is_product_light_low", "systemInfo", b92, new int[]{10}, 0);
        d(linkedHashMap, "is_product_light_high", "systemInfo", b92, new int[]{10}, 0);
        d(linkedHashMap, "is_product_light", "systemInfo", b92, new int[]{10}, 0);
        d(linkedHashMap, "is_light_os_anim_level", "systemInfo", b92, new int[]{10}, 0);
        d(linkedHashMap, "is_support_media_store_camera_quick_uri", "systemInfo", b92, new int[]{2}, 0);
        d(linkedHashMap, "get_media_store_camera_quick_uri", "systemInfo", b92, new int[]{10}, 0);
        d(linkedHashMap, "is_single_surfaceview_device", "systemInfo", b92, new int[]{10, 1}, 0);
        d(linkedHashMap, "ocs_auth_time_millis", "systemInfo", b92, new int[]{2}, 2);
        rq4 rq4107 = (rq4) linkedHashMap.get("systemInfo");
        if (rq4107 != null) {
            rq4107.c(b92);
        }
        ArrayList arrayList17 = new ArrayList();
        c("userProfile", linkedHashMap, null, null);
        c("privacy", linkedHashMap, arrayList17, "userProfile");
        c("viewBehavior", linkedHashMap, arrayList17, "userProfile");
        rq4 rq4108 = (rq4) linkedHashMap.get("userProfile");
        if (rq4108 != null) {
            rq4108.c(arrayList17);
        }
        ArrayList b93 = sq4.b("privacy", linkedHashMap, null, null);
        d(linkedHashMap, "privacy_statement_version", "privacy", b93, new int[]{2}, 1);
        d(linkedHashMap, "authorize_request_server_update_and_download", "privacy", b93, new int[]{2}, 0);
        d(linkedHashMap, "authorize_cloud_editor", "privacy", b93, new int[]{2}, 0);
        d(linkedHashMap, "authorize_location_resolve", "privacy", b93, new int[]{2}, 0);
        d(linkedHashMap, "authorize_ai_repair", "privacy", b93, new int[]{2}, 0);
        d(linkedHashMap, "authorize_aihd", "privacy", b93, new int[]{2}, 0);
        d(linkedHashMap, "authorize_ai_graffiti", "privacy", b93, new int[]{2}, 0);
        d(linkedHashMap, "authorize_ai_id_photo", "privacy", b93, new int[]{2}, 0);
        d(linkedHashMap, "authorize_get_usual_location", "privacy", b93, new int[]{2}, 0);
        d(linkedHashMap, "authorize_share_album", "privacy", b93, new int[]{2}, 0);
        d(linkedHashMap, "authorize_enhance_text", "privacy", b93, new int[]{2}, 0);
        d(linkedHashMap, "authorize_text_ocr_service", "privacy", b93, new int[]{2}, 0);
        d(linkedHashMap, "authorize_face_scan", "privacy", b93, new int[]{2}, 0);
        d(linkedHashMap, "authorize_travel_scan", "privacy", b93, new int[]{2}, 0);
        d(linkedHashMap, "authorize_gallery_map", "privacy", b93, new int[]{2}, 0);
        d(linkedHashMap, "authorize_cloud_sync", "privacy", b93, new int[]{2}, 0);
        d(linkedHashMap, "authorize_ai_deglare", "privacy", b93, new int[]{2}, 0);
        d(linkedHashMap, "authorization_reconfirmed", "privacy", b93, new int[]{2}, 0);
        d(linkedHashMap, "authorize_olive_slow_motion_user_privacy", "privacy", b93, new int[]{2}, 0);
        rq4 rq4109 = (rq4) linkedHashMap.get("privacy");
        if (rq4109 != null) {
            rq4109.c(b93);
        }
        ArrayList b94 = sq4.b("viewBehavior", linkedHashMap, null, null);
        d(linkedHashMap, "local_hdr_switch_read", "viewBehavior", b94, new int[]{10}, 0);
        d(linkedHashMap, "local_hdr_switch", "viewBehavior", b94, new int[]{2}, 0);
        d(linkedHashMap, "brighten_compare_switch", "viewBehavior", b94, new int[]{2}, 0);
        d(linkedHashMap, "video_auto_play", "viewBehavior", b94, new int[]{2}, 0);
        d(linkedHashMap, "video_auto_play_default_value", "viewBehavior", b94, new int[]{10}, 0);
        d(linkedHashMap, "show_safe_box_album", "viewBehavior", b94, new int[]{2}, 0);
        d(linkedHashMap, "is_ai_logo_enable", "viewBehavior", b94, new int[]{2}, 0);
        d(linkedHashMap, "no_more_show_photo_view_present_type_guide", "viewBehavior", b94, new int[]{2}, 0);
        d(linkedHashMap, "photo_view_present_type", "viewBehavior", b94, new int[]{2}, 1);
        d(linkedHashMap, "photo_view_default_present_type", "viewBehavior", b94, new int[]{10}, 1);
        d(linkedHashMap, "default_timeline_day_type", "viewBehavior", b94, new int[]{2}, 4);
        d(linkedHashMap, "intelligent_editing_recommendation", "viewBehavior", b94, new int[]{2}, 0);
        d(linkedHashMap, "intelligent_editing_recommend_tracked", "viewBehavior", b94, new int[]{2}, 0);
        rq4 rq4110 = (rq4) linkedHashMap.get("viewBehavior");
        if (rq4110 != null) {
            rq4110.c(b94);
        }
        return linkedHashMap;
    }

    @JvmStatic
    public static final String h(tt7 tt7, String str) {
        Intrinsics.checkNotNullParameter(str, "rootPath");
        Intrinsics.checkNotNullParameter(tt7, "appFile");
        StringBuilder sb = new StringBuilder();
        sb.append(str + "/GallerySysData/Edit/File/");
        sb.append(tt7.j());
        return sb.toString();
    }

    @JvmStatic
    public static final ContentValues i(lse lse) {
        boolean z;
        Intrinsics.checkNotNullParameter(lse, "<this>");
        ContentValues contentValues = new ContentValues();
        contentValues.put("_data", lse.f6900a);
        contentValues.put("_original_data", lse.b);
        contentValues.put("content_edit_data", lse.c);
        contentValues.put("invalid", Integer.valueOf(lse.d));
        String str = lse.e;
        if (str == null || str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            contentValues.put("origin_res_dir", lse.e);
        }
        return contentValues;
    }

    @JvmStatic
    public static final Object j(AbstractPlugin abstractPlugin, String str, TypeToken typeToken) {
        Object obj;
        FileDescriptor fileDescriptor;
        Intrinsics.checkNotNullParameter(abstractPlugin, "plugin");
        Intrinsics.checkNotNullParameter(str, "path");
        Intrinsics.checkNotNullParameter(typeToken, "typeToken");
        try {
            Result.Companion companion = Result.Companion;
            fileDescriptor = abstractPlugin.getFileDescriptor(str);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (fileDescriptor == null) {
            kg8.o("EditInfoBRUtils", "getObjectFromFile, failed! fd is null", null);
            return null;
        }
        Intrinsics.checkNotNull(fileDescriptor);
        String j = ehc.j(fileDescriptor);
        if (j == null) {
            kg8.o("EditInfoBRUtils", "getObjectFromFile, failed! contentStr is null", null);
            return null;
        }
        Intrinsics.checkNotNull(j);
        obj = Result.m99constructorimpl(ydb.b(j, typeToken));
        Throwable r4 = Result.m102exceptionOrNullimpl(obj);
        if (r4 != null) {
            kg8.o("EditInfoBRUtils", "getObjectFromFile, failed! error=", r4);
        }
        if (Result.m105isFailureimpl(obj)) {
            return null;
        }
        return obj;
    }

    @JvmStatic
    public static final String k(String str, String str2) {
        boolean z;
        String str3;
        boolean z2;
        Intrinsics.checkNotNullParameter(str, "rootPath");
        Intrinsics.checkNotNullParameter(str2, "appPath");
        StringBuilder sb = new StringBuilder();
        sb.append(str + "/GallerySysData/Edit/File/");
        if (str2 == null || str2.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : StringsKt__StringsKt.split$default(str2, new String[]{"/"}, false, 0, 6, (Object) null)) {
                if (((String) obj).length() > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    arrayList.add(obj);
                }
            }
            if (arrayList.size() >= 2) {
                str3 = CollectionsKt___CollectionsKt.joinToString$default(CollectionsKt.takeLast(arrayList, 2), "/", null, null, 0, null, null, 62, null);
                sb.append(str3);
                return sb.toString();
            }
        }
        str3 = "";
        sb.append(str3);
        return sb.toString();
    }

    public static Response l(Response response, String str) {
        List<String> list;
        boolean z;
        List list2;
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(str, "tapCloudHeader");
        ArrayList arrayList = null;
        String header$default = Response.header$default(response, "TAP-APP-CONF-VER", null, 2, null);
        if (header$default == null || (list2 = StringsKt__StringsKt.split$default(header$default, new String[]{","}, false, 0, 6, (Object) null)) == null) {
            list = null;
        } else {
            list = CollectionsKt.toMutableList((Collection) list2);
        }
        boolean z2 = false;
        if (str.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            return response;
        }
        String str2 = (String) CollectionsKt.firstOrNull((List<? extends Object>) StringsKt__StringsKt.split$default(str, new String[]{EventType.EventAssociationExtra.JOINT}, false, 0, 6, (Object) null));
        if (str2 == null || str2.length() == 0) {
            z2 = true;
        }
        if (z2) {
            return response;
        }
        if (list != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list) {
                if (StringsKt__StringsKt.contains$default((String) obj, str2, false, 2, (Object) null)) {
                    arrayList2.add(obj);
                }
            }
            arrayList = arrayList2;
        }
        if (arrayList == null || !(!arrayList.isEmpty())) {
            return response;
        }
        StringBuilder sb = new StringBuilder();
        list.removeAll(arrayList);
        if (!(!list.isEmpty())) {
            return response.newBuilder().removeHeader("TAP-APP-CONF-VER").build();
        }
        for (String str3 : list) {
            sb.append(",");
            sb.append(str3);
        }
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "stringBuilder.toString()");
        return response.newBuilder().header("TAP-APP-CONF-VER", StringsKt__StringsJVMKt.replaceFirst$default(sb2, ",", "", false, 4, (Object) null)).build();
    }

    public static final boolean m(AutoCorrectionResult autoCorrectionResult) {
        Intrinsics.checkNotNullParameter(autoCorrectionResult, "<this>");
        if (autoCorrectionResult.getCode() == ErrorCode.kErrorNone.value()) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final tt7 n(String str) {
        boolean z;
        if (str == null || str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return null;
        }
        return new tt7(str);
    }

    public synchronized mgd a(Context context) {
        kgb kgb;
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        if (kgb.e == null) {
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            Context applicationContext2 = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
            iho iho = new iho(applicationContext2);
            AILog.i("TextEmbeddingClient", "createEmbeddingClient Clip:" + iho);
            kgb.e = new kgb(applicationContext, iho);
        }
        kgb kgb2 = kgb.e;
        Intrinsics.checkNotNull(kgb2);
        if (!kgb2.b()) {
            kgb kgb3 = kgb.e;
            Intrinsics.checkNotNull(kgb3);
            synchronized (kgb3) {
                z = kgb3.c;
            }
            if (z) {
                Context applicationContext3 = context.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext3, "getApplicationContext(...)");
                Context applicationContext4 = context.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext4, "getApplicationContext(...)");
                iho iho2 = new iho(applicationContext4);
                AILog.i("TextEmbeddingClient", "createEmbeddingClient Clip:" + iho2);
                kgb kgb4 = new kgb(applicationContext3, iho2);
                kgb.e = kgb4;
                Intrinsics.checkNotNull(kgb4);
                kgb4.b();
            }
        }
        kgb = kgb.e;
        Intrinsics.checkNotNull(kgb);
        return new mgd(kgb);
    }
}
