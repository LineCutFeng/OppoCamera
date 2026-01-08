package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import android.database.Cursor;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import androidx.webkit.ProxyConfig;
import com.oplus.aiunit.core.data.DetectData;
import com.oplus.aiunit.core.data.DetectName;
import com.oplus.aiunit.toolkits.AISettings;
import com.oplus.aiunit.vision.dg2;
import com.oplus.aiunit.vision.ebi;
import com.oplus.aiunit.vision.gfi;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.business_lib.model.data.local.set.e;
import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import com.oplus.gallery.foundation.util.storage.StorageLimitHelper;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.openabilitypage.SmartOpenProvider;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.base.BaseVideoFx;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import com.videoeditor.requestconverter.utils.TextUtil;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.io.CloseableKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.Typography;

/* compiled from: UserAssetsTrackHelper.kt */
@SourceDebugExtension({"SMAP\nUserAssetsTrackHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UserAssetsTrackHelper.kt\ncom/oplus/gallery/business_lib/helper/UserAssetsTrackHelper\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 7 SparseArray.kt\nandroidx/core/util/SparseArrayKt\n*L\n1#1,1770:1\n29#2:1771\n29#2:1773\n29#2:1775\n29#2:1786\n81#3:1772\n81#3:1774\n81#3:1776\n81#3:1787\n215#4,2:1777\n215#4,2:1801\n1864#5,2:1779\n1866#5:1782\n1864#5,3:1783\n1864#5,3:1788\n1864#5,3:1791\n1864#5,3:1794\n1855#5,2:1803\n1#6:1781\n76#7,4:1797\n*S KotlinDebug\n*F\n+ 1 UserAssetsTrackHelper.kt\ncom/oplus/gallery/business_lib/helper/UserAssetsTrackHelper\n*L\n472#1:1771\n515#1:1773\n1001#1:1775\n1283#1:1786\n472#1:1772\n515#1:1774\n1001#1:1776\n1283#1:1787\n1038#1:1777,2\n1678#1:1801,2\n1206#1:1779,2\n1206#1:1782\n1245#1:1783,3\n1295#1:1788,3\n1348#1:1791,3\n1359#1:1794,3\n1697#1:1803,2\n1380#1:1797,4\n*E\n"})
/* loaded from: classes8.dex */
public final class v8n {
    public static final b[] d;
    public static final b[] e;

    /* renamed from: a  reason: collision with root package name */
    public static final v8n f11143a = new v8n();
    public static final String b = "(cshot_id != 0 )";
    public static final String[] c = {"count(_id)", "sum(_size)"};
    public static final a[] f = {a.JPEG, a.PNG, a.WEBP, a.GIF, a.HEIC, a.DNG, a.ICON, a.BMP, a.TIFF, a.AVIF, a.SLO_MO, a.FAST_VIDEO, a.LOG_VIDEO, a.PORTRAIT_BLUR, a.CSHOT, a.ALLPANORAMA};

    /* compiled from: UserAssetsTrackHelper.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    /* loaded from: classes8.dex */
    public static final class a extends Enum<a> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        private final String type;
        public static final a JPEG = new a("JPEG", 0, "1");
        public static final a PNG = new a("PNG", 1, "2");
        public static final a WEBP = new a("WEBP", 2, "3");
        public static final a GIF = new a(SmartOpenProvider.SEARCH_RESULT_TYPE_SPECIAL, 3, "4");
        public static final a HEIC = new a("HEIC", 4, TrackHelper.VALUE_SOURCE_QQ_0);
        public static final a DNG = new a("DNG", 5, TrackHelper.VALUE_SOURCE_QQ_1);
        public static final a ICON = new a("ICON", 6, "7");
        public static final a BMP = new a("BMP", 7, "8");
        public static final a TIFF = new a("TIFF", 8, TrackHelper.VALUE_SOURCE_DD);
        public static final a AVIF = new a("AVIF", 9, TrackHelper.VALUE_SOURCE_WHATSAPP);
        public static final a SLO_MO = new a("SLO_MO", 10, TrackHelper.VALUE_SOURCE_MESSENGER_0);
        public static final a FAST_VIDEO = new a("FAST_VIDEO", 11, TrackHelper.VALUE_SOURCE_MESSENGER_1);
        public static final a LOG_VIDEO = new a("LOG_VIDEO", 12, TrackHelper.VALUE_SOURCE_MESSENGER_2);
        public static final a PORTRAIT_BLUR = new a("PORTRAIT_BLUR", 13, "14");
        public static final a CSHOT = new a("CSHOT", 14, TrackHelper.VALUE_SOURCE_IS_IM);
        public static final a ALLPANORAMA = new a("ALLPANORAMA", 15, "16");

        private static final /* synthetic */ a[] $values() {
            return new a[]{JPEG, PNG, WEBP, GIF, HEIC, DNG, ICON, BMP, TIFF, AVIF, SLO_MO, FAST_VIDEO, LOG_VIDEO, PORTRAIT_BLUR, CSHOT, ALLPANORAMA};
        }

        static {
            a[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private a(String str, int i, String str2) {
            this.type = str2;
        }

        public static EnumEntries<a> getEntries() {
            return $ENTRIES;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }

        public final String getType() {
            return this.type;
        }
    }

    /* compiled from: UserAssetsTrackHelper.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    /* loaded from: classes8.dex */
    public static final class b extends Enum<b> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ b[] $VALUES;
        private final String number;
        private final String size;
        public static final b ALL_PIC = new b("ALL_PIC", 0, "all_pic_count", "all_pic_size");
        public static final b ALL_VIDEO = new b("ALL_VIDEO", 1, "all_video_count", "all_video_size");
        public static final b GIF = new b(SmartOpenProvider.SEARCH_RESULT_TYPE_SPECIAL, 2, "all_gif_count", "all_gif_size");
        public static final b HEIF = new b("HEIF", 3, "all_heif_count", "all_heif_size");
        public static final b RECYCLE_IMAGE_INTERNAL = new b("RECYCLE_IMAGE_INTERNAL", 4, "inner_recycle_pic_count", "inner_recycle_pic_size");
        public static final b RECYCLE_VIDEO_INTERNAL = new b("RECYCLE_VIDEO_INTERNAL", 5, "inner_recycle_video_count", "inner_recycle_video_size");
        public static final b RECYCLE_IMAGE_EXTERNAL = new b("RECYCLE_IMAGE_EXTERNAL", 6, "outer_recycle_pic_count", "outer_recycle_pic_size");
        public static final b RECYCLE_VIDEO_EXTERNAL = new b("RECYCLE_VIDEO_EXTERNAL", 7, "outer_recycle_vedio_count", "outer_recycle_video_size");
        public static final b EXTERNAL_IMAGE = new b("EXTERNAL_IMAGE", 8, "outer_pic_count", "outer_pic_size");
        public static final b EXTERNAL_VIDEO = new b("EXTERNAL_VIDEO", 9, "outer_video_count", "outer_video_size");
        public static final b INTERNAL_DCIM_IMAGE = new b("INTERNAL_DCIM_IMAGE", 10, "all_indcim_pic_count", "all_indcim_pic_size");
        public static final b INTERNAL_DCIM_VIDEO = new b("INTERNAL_DCIM_VIDEO", 11, "all_indcim_video_count", "all_indcim_video_size");
        public static final b EXTERNAL_DCIM_IMAGE = new b("EXTERNAL_DCIM_IMAGE", 12, "all_outdcim_pic_count", "all_outdcim_pic_size");
        public static final b EXTERNAL_DCIM_VIDEO = new b("EXTERNAL_DCIM_VIDEO", 13, "all_outdcim_video_count", "all_outdcim_video_size");
        public static final b RAW = new b("RAW", 14, "all_raw_count", "all_raw_size");
        public static final b DOLBY = new b("DOLBY", 15, "all_dolby_count", "all_dolby_size");
        public static final b OLIVE_JPG = new b("OLIVE_JPG", 16, "all_jpg_olive_count", "all_jpg_olive_size");

        private static final /* synthetic */ b[] $values() {
            return new b[]{ALL_PIC, ALL_VIDEO, GIF, HEIF, RECYCLE_IMAGE_INTERNAL, RECYCLE_VIDEO_INTERNAL, RECYCLE_IMAGE_EXTERNAL, RECYCLE_VIDEO_EXTERNAL, EXTERNAL_IMAGE, EXTERNAL_VIDEO, INTERNAL_DCIM_IMAGE, INTERNAL_DCIM_VIDEO, EXTERNAL_DCIM_IMAGE, EXTERNAL_DCIM_VIDEO, RAW, DOLBY, OLIVE_JPG};
        }

        static {
            b[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private b(String str, int i, String str2, String str3) {
            this.number = str2;
            this.size = str3;
        }

        public static EnumEntries<b> getEntries() {
            return $ENTRIES;
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) $VALUES.clone();
        }

        public final String getNumber() {
            return this.number;
        }

        public final String getSize() {
            return this.size;
        }
    }

    /* compiled from: UserAssetsTrackHelper.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class c {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f11144a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[b.values().length];
            try {
                iArr[b.ALL_PIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[b.ALL_VIDEO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[b.OLIVE_JPG.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[b.GIF.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[b.RECYCLE_IMAGE_INTERNAL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[b.RECYCLE_VIDEO_INTERNAL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[b.RECYCLE_IMAGE_EXTERNAL.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[b.RECYCLE_VIDEO_EXTERNAL.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[b.HEIF.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[b.RAW.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[b.DOLBY.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[b.EXTERNAL_IMAGE.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[b.EXTERNAL_VIDEO.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[b.EXTERNAL_DCIM_IMAGE.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[b.EXTERNAL_DCIM_VIDEO.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[b.INTERNAL_DCIM_IMAGE.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[b.INTERNAL_DCIM_VIDEO.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            f11144a = iArr;
            int[] iArr2 = new int[a.values().length];
            try {
                iArr2[a.JPEG.ordinal()] = 1;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr2[a.PNG.ordinal()] = 2;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr2[a.WEBP.ordinal()] = 3;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr2[a.GIF.ordinal()] = 4;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr2[a.HEIC.ordinal()] = 5;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr2[a.DNG.ordinal()] = 6;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr2[a.ICON.ordinal()] = 7;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr2[a.BMP.ordinal()] = 8;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr2[a.TIFF.ordinal()] = 9;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr2[a.AVIF.ordinal()] = 10;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr2[a.SLO_MO.ordinal()] = 11;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr2[a.FAST_VIDEO.ordinal()] = 12;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                iArr2[a.LOG_VIDEO.ordinal()] = 13;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                iArr2[a.PORTRAIT_BLUR.ordinal()] = 14;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                iArr2[a.CSHOT.ordinal()] = 15;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                iArr2[a.ALLPANORAMA.ordinal()] = 16;
            } catch (NoSuchFieldError unused33) {
            }
            b = iArr2;
        }
    }

    static {
        Pattern pattern = m65.f7057a;
        b bVar = b.ALL_PIC;
        b bVar2 = b.ALL_VIDEO;
        b bVar3 = b.GIF;
        b bVar4 = b.HEIF;
        b bVar5 = b.RECYCLE_IMAGE_INTERNAL;
        b bVar6 = b.RECYCLE_IMAGE_EXTERNAL;
        b bVar7 = b.RECYCLE_VIDEO_INTERNAL;
        b bVar8 = b.RECYCLE_VIDEO_EXTERNAL;
        b bVar9 = b.EXTERNAL_IMAGE;
        b bVar10 = b.EXTERNAL_VIDEO;
        b bVar11 = b.INTERNAL_DCIM_IMAGE;
        b bVar12 = b.INTERNAL_DCIM_VIDEO;
        b bVar13 = b.EXTERNAL_DCIM_IMAGE;
        b bVar14 = b.EXTERNAL_DCIM_VIDEO;
        b bVar15 = b.RAW;
        b bVar16 = b.DOLBY;
        b bVar17 = b.OLIVE_JPG;
        d = new b[]{bVar, bVar2, bVar3, bVar4, bVar5, bVar6, bVar7, bVar8, bVar9, bVar10, bVar11, bVar12, bVar13, bVar14, bVar15, bVar16, bVar17};
        e = new b[]{bVar, bVar2, bVar3, bVar17};
    }

    public static SingleTrack A(v8n v8n, String str) {
        v8n.getClass();
        return ynm.c(kom.b, str, "2006009", null, false, null, 12);
    }

    public static void B(SingleTrack singleTrack, h7a h7a) {
        String str;
        Boolean l6 = h7a.l6("feature_is_support_local_hdr", false);
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(l6, bool)) {
            String str2 = "1";
            if (Intrinsics.areEqual(h7a.l6("local_hdr_switch_read", true), bool)) {
                str = str2;
            } else {
                str = "0";
            }
            singleTrack.putProperty("local_hdr_view", str);
            if (!Intrinsics.areEqual(h7a.l6("brighten_compare_switch", true), bool)) {
                str2 = "0";
            }
            singleTrack.putProperty("local_hdr_compare", str2);
        }
    }

    public static String D(String str, boolean z) {
        int i;
        StringBuilder sb = new StringBuilder("(media_type = ");
        if (z) {
            i = 1;
        } else {
            i = 3;
        }
        sb.append(i);
        sb.append(") AND (");
        sb.append(str);
        sb.append(')');
        return sb.toString();
    }

    public static final void a(v8n v8n) {
        v8n.getClass();
        if (!y(259200000, "pref_last_ai_info_key") && csd.b(30)) {
            SingleTrack A = A(v8n, "2006009003");
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            A.putProperty("ver", Long.valueOf(m51.c(context, "com.oplus.aiunit")));
            A.putProperty("sdk_ver", "1.4.5-alphab3a4eba-SNAPSHOT");
            A.putProperty("loc", bq4.i("region", null));
            f11143a.getClass();
            ArrayList<String> arrayList = new ArrayList<>(CollectionsKt.arrayListOf("aigc_segmentation", "aigc_sdinpainting", DetectName.VISION_IMAGE_PASSERBY_RECOGNITION, DetectName.VISION_IMAGE_DEBLUR, DetectName.VISION_IMAGE_DEREFLECTION, DetectName.VISION_IMAGE_QUALITY_ENHANCEMENT));
            AISettings aISettings = AISettings.INSTANCE;
            Context context2 = zt4.f13129a;
            if (context2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context2 = null;
            }
            List<DetectData> detectDataList = aISettings.getDetectDataList(context2, arrayList, null);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (DetectData detectData : detectDataList) {
                String detectName = detectData.getDetectName();
                switch (detectName.hashCode()) {
                    case -1994234648:
                        if (!detectName.equals(DetectName.VISION_IMAGE_QUALITY_ENHANCEMENT)) {
                            break;
                        } else {
                            linkedHashMap.put("enh", Integer.valueOf(detectData.getState()));
                            break;
                        }
                    case -1526392880:
                        if (!detectName.equals(DetectName.VISION_IMAGE_DEREFLECTION)) {
                            break;
                        } else {
                            linkedHashMap.put("ref", Integer.valueOf(detectData.getState()));
                            break;
                        }
                    case -726085291:
                        if (!detectName.equals("aigc_sdinpainting")) {
                            break;
                        } else {
                            linkedHashMap.put("com", Integer.valueOf(detectData.getState()));
                            break;
                        }
                    case 306330572:
                        if (!detectName.equals(DetectName.VISION_IMAGE_DEBLUR)) {
                            break;
                        } else {
                            linkedHashMap.put("blur", Integer.valueOf(detectData.getState()));
                            break;
                        }
                    case 423396401:
                        if (!detectName.equals(DetectName.VISION_IMAGE_PASSERBY_RECOGNITION)) {
                            break;
                        } else {
                            linkedHashMap.put(BaseVideoFx.SHADER_PASS_DIR, Integer.valueOf(detectData.getState()));
                            break;
                        }
                    case 936928509:
                        if (!detectName.equals("aigc_segmentation")) {
                            break;
                        } else {
                            linkedHashMap.put("seg", Integer.valueOf(detectData.getState()));
                            break;
                        }
                }
            }
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                A.putProperty((String) entry.getKey(), entry.getValue());
            }
            A.save();
            v("pref_last_ai_info_key");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v7, types: [java.lang.Throwable] */
    public static final void b(v8n v8n) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        String str13;
        String str14;
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        v8n.getClass();
        if (!y(TextUtil.ONE_DAY, "pref_last_user_status_static_key")) {
            SingleTrack A = A(v8n, "2006009002");
            long currentTimeMillis = System.currentTimeMillis();
            String str15 = "0";
            if (zbn.b()) {
                str = "1";
            } else {
                str = str15;
            }
            A.putProperty("video_auto", str);
            A.putProperty("label_download", "none");
            if (e01.c().u()) {
                str2 = "1";
            } else {
                str2 = str15;
            }
            A.putProperty("account_login_status", str2);
            if (e01.j().f()) {
                str3 = "1";
            } else {
                str3 = str15;
            }
            A.putProperty("heif_status", str3);
            if (e01.j().a()) {
                str4 = "1";
            } else {
                str4 = str15;
            }
            A.putProperty("hdr_status", str4);
            Boolean L = e01.i().L();
            Boolean bool = Boolean.TRUE;
            if (Intrinsics.areEqual(L, bool)) {
                str5 = "1";
            } else {
                str5 = str15;
            }
            A.putProperty("label_video_download", str5);
            if (e01.c().b1()) {
                str6 = "1";
            } else {
                str6 = str15;
            }
            A.putProperty("auto_upload_status", str6);
            A.putProperty("big_file_upload_status", "1");
            if (e01.c().e()) {
                str7 = "1";
            } else {
                str7 = str15;
            }
            A.putProperty("mobile_data_sync", str7);
            if (Intrinsics.areEqual(e01.c().z(), bool)) {
                str8 = "1";
            } else {
                str8 = str15;
            }
            A.putProperty("slim_status", str8);
            if (vid.d()) {
                str9 = "1";
            } else {
                str9 = str15;
            }
            A.putProperty("net_status", str9);
            if (e01.j().e()) {
                str10 = str15;
            } else {
                str10 = "1";
            }
            A.putProperty("sort_order", str10);
            if (e01.l().b()) {
                str11 = "1";
            } else {
                str11 = str15;
            }
            A.putProperty("share_album", str11);
            Context context = zt4.f13129a;
            th = 0;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = th;
            }
            if (w63.f(context)) {
                str12 = "1";
            } else {
                str12 = str15;
            }
            A.putProperty("cardcase", str12);
            f11143a.getClass();
            Context context2 = zt4.f13129a;
            if (context2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context2 = th;
            }
            if (r8j.b(context2, "pref_component", "pref_security_share_send_erase_location", false)) {
                str13 = str15;
            } else {
                str13 = "1";
            }
            A.putProperty("share_location_state", str13);
            Context context3 = zt4.f13129a;
            if (context3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context3 = th;
            }
            if (r8j.b(context3, "pref_component", "pref_security_share_send_erase_take_photo", false)) {
                str14 = str15;
            } else {
                str14 = "1";
            }
            A.putProperty("share_shot_state", str14);
            Context context4 = zt4.f13129a;
            if (context4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context4 = th;
            }
            Context applicationContext = context4.getApplicationContext();
            if (applicationContext instanceof GalleryApplication) {
                galleryApplication = (GalleryApplication) applicationContext;
            } else {
                galleryApplication = th;
            }
            if (galleryApplication != null) {
                autoCloseable = galleryApplication.a(h7a.class);
            } else {
                autoCloseable = th;
            }
            h7a h7a = (h7a) autoCloseable;
            if (h7a != null) {
                try {
                    B(A, h7a);
                    if (Intrinsics.areEqual(h7a.l6("show_safe_box_album", true), bool)) {
                        str15 = "1";
                    }
                    A.putProperty("safe_box_album", str15);
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } finally {
                        AutoCloseableKt.closeFinally(h7a, th);
                    }
                }
            }
            A.save();
            kg8.b("UserAssetsTrackHelper", 3, "trackStatus: use " + (System.currentTimeMillis() - currentTimeMillis) + "ms");
            v("pref_last_user_status_static_key");
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:113:0x027f  */
    /* JADX WARNING: Removed duplicated region for block: B:114:0x0286  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x011e  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x0125  */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x0131  */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x0173  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void c(com.oplus.aiunit.vision.v8n r27) {
        /*
        // Method dump skipped, instructions count: 785
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.v8n.c(com.oplus.aiunit.vision.v8n):void");
    }

    public static void d(SingleTrack singleTrack) {
        String str;
        ebi.a aVar = new ebi.a();
        aVar.f6623a = 0;
        aVar.b = 0;
        aVar.f = new String[]{"group_concat(duration) as durations"};
        aVar.g = "media_type = 3";
        aVar.m = new bel("durations");
        String str2 = (String) qci.a(aVar);
        if (str2 != null) {
            str = StringsKt__StringsJVMKt.replace$default(str2, ",", "-", false, 4, (Object) null);
        } else {
            str = null;
        }
        singleTrack.putProperty("all_video_duration", str);
    }

    public static void e(SingleTrack singleTrack) {
        Context context = zt4.f13129a;
        Context context2 = null;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        if (!w63.f(context)) {
            kg8.b("UserAssetsTrackHelper", 3, "trackUserAssets addCarsCaseLabelMap isCardCaseSwitchOn=false");
            return;
        }
        s6o.b();
        r63 r63 = r63.INSTANCE;
        int a2 = t63.a("card_case_card_type_certificates", r63);
        int a3 = t63.a("card_case_card_type_bank_card", r63);
        int a4 = t63.a("card_case_card_type_bill", r63);
        b63.f2224a.getClass();
        y53 f2 = b63.f();
        s6o.b();
        s63 s63 = s63.INSTANCE;
        int a5 = t63.a("card_case_card_type_certificates", s63);
        int a6 = t63.a("card_case_card_type_bank_card", s63);
        int a7 = t63.a("card_case_card_type_bill", s63);
        int i = a2 + a3 + a4 + 0;
        int size = b63.c().size() - i;
        Context context3 = zt4.f13129a;
        if (context3 != null) {
            context2 = context3;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("context");
        }
        Resources resources = context2.getResources();
        StringBuilder sb = new StringBuilder();
        sb.append(resources.getString(R$string.base_card_case_moved_certificate_count));
        sb.append(a2);
        sb.append("|");
        sb.append(resources.getString(R$string.base_card_case_movable_certificate_count));
        sb.append(f2.f12409a);
        sb.append("|");
        sb.append(resources.getString(R$string.base_card_case_removed_certificate_count));
        sb.append(a5);
        sb.append("|");
        sb.append(resources.getString(R$string.base_card_case_moved_bank_card_count));
        sb.append(a3);
        sb.append("|");
        sb.append(resources.getString(R$string.base_card_case_movable_bank_card_count));
        sb.append(f2.b);
        sb.append("|");
        sb.append(resources.getString(R$string.base_card_case_removed_bank_card_count));
        sb.append(a6);
        sb.append("|");
        sb.append(resources.getString(R$string.base_card_case_moved_bill_count));
        sb.append(a4);
        sb.append("|");
        sb.append(resources.getString(R$string.base_card_case_movable_bill_count));
        sb.append(f2.c);
        sb.append("|");
        sb.append(resources.getString(R$string.base_card_case_removed_bill_count));
        sb.append(a7);
        Unit unit = Unit.INSTANCE;
        singleTrack.putProperty("cardcase_label_num", i + "|" + size);
        singleTrack.putProperty("cardcase_label", sb.toString());
    }

    public static void f(SingleTrack singleTrack) {
        long l = fwb.l(1);
        long l2 = fwb.l(3);
        long d2 = StorageLimitHelper.d(OplusEnvironment.StorageType.PHONE_STORAGE);
        singleTrack.putProperty("image_storage", Long.valueOf(l));
        singleTrack.putProperty("video_storage", Long.valueOf(l2));
        singleTrack.putProperty("remain_storage", Long.valueOf(d2));
    }

    public static void g(SingleTrack singleTrack) {
        StringBuilder sb = new StringBuilder();
        try {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            SparseArray q = dg2.q(context, true);
            Intrinsics.checkNotNull(q);
            int size = q.size();
            int i = 0;
            int i2 = 0;
            while (i < size) {
                q.keyAt(i);
                dg2.a aVar = (dg2.a) q.valueAt(i);
                int i3 = i2 + 1;
                if (i2 > 0) {
                    sb.append("|");
                }
                String str = aVar.c;
                if (str != null) {
                    Intrinsics.checkNotNull(str);
                    sb.append(que.b.a(str));
                }
                i++;
                i2 = i3;
            }
        } catch (Exception e2) {
            kg8.l("UserAssetsTrackHelper", 3, "addExternalAlbumPath, found exception: ", e2);
        }
        singleTrack.putProperty("outer_pic_set", sb.toString());
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:146:0x01a0 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:72:0x01b8 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r14v11, types: [com.oplus.aiunit.vision.ebi$a, com.oplus.aiunit.vision.l55$a] */
    /* JADX WARN: Type inference failed for: r8v23, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r12v16, types: [java.lang.String] */
    /* JADX DEBUG: TODO: convert one arg to string using `String.valueOf()`, args: [(r6v9 int), ('*' char), (r8v22 int)] */
    /* JADX DEBUG: TODO: convert one arg to string using `String.valueOf()`, args: [(wrap: int : ?: TERNARY(r12v19 int A[REMOVE]) = ((r12v1 int) == (1 int)) ? (1 int) : (0 int)), ('*' char), (r13v1 int)] */
    /* JADX DEBUG: TODO: convert one arg to string using `String.valueOf()`, args: [(r14v1 int), ('*' char), (r8v3 int)] */
    /* JADX WARNING: Removed duplicated region for block: B:105:0x0228  */
    /* JADX WARNING: Removed duplicated region for block: B:79:0x01e8 A[Catch: Exception -> 0x022a, TRY_LEAVE, TryCatch #15 {Exception -> 0x022a, blocks: (B:77:0x01c4, B:79:0x01e8), top: B:134:0x01c4 }] */
    /* JADX WARNING: Unknown variable types count: 4 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void h(com.oplus.gallery.foundation.tracing.track.SingleTrack r17) {
        /*
        // Method dump skipped, instructions count: 620
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.v8n.h(com.oplus.gallery.foundation.tracing.track.SingleTrack):void");
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:18:0x006a */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.lang.String[]] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void i(com.oplus.gallery.foundation.tracing.track.SingleTrack r10) {
        /*
            r0 = 0
            java.lang.String r2 = "totalCount"
            java.lang.String r3 = "totalSize"
            com.oplus.aiunit.vision.ebi$a r4 = new com.oplus.aiunit.vision.ebi$a     // Catch: Exception -> 0x006e
            r4.<init>()     // Catch: Exception -> 0x006e
            r5 = 0
            r4.f6623a = r5     // Catch: Exception -> 0x006e
            r4.b = r5     // Catch: Exception -> 0x006e
            r6 = 2
            java.lang.String[] r6 = new java.lang.String[r6]     // Catch: Exception -> 0x006e
            java.lang.String r7 = "count(_id) as totalCount"
            r6[r5] = r7     // Catch: Exception -> 0x006e
            java.lang.String r5 = "sum(_size) as totalSize"
            r7 = 1
            r6[r7] = r5     // Catch: Exception -> 0x006e
            r4.f = r6     // Catch: Exception -> 0x006e
            java.lang.String r5 = "tagflags & 4194304 = 4194304"
            r4.g = r5     // Catch: Exception -> 0x006e
            com.oplus.aiunit.vision.e93 r5 = new com.oplus.aiunit.vision.e93     // Catch: Exception -> 0x006e
            r5.<init>()     // Catch: Exception -> 0x006e
            r4.m = r5     // Catch: Exception -> 0x006e
            com.oplus.aiunit.vision.ebi r5 = new com.oplus.aiunit.vision.ebi     // Catch: Exception -> 0x006e
            r5.<init>(r4)     // Catch: Exception -> 0x006e
            java.lang.Object r4 = r5.a()     // Catch: Exception -> 0x006e
            android.database.Cursor r4 = (android.database.Cursor) r4     // Catch: Exception -> 0x006e
            if (r4 == 0) goto L_0x006c
            java.io.Closeable r4 = (java.io.Closeable) r4     // Catch: Exception -> 0x006e
            r5 = r4
            android.database.Cursor r5 = (android.database.Cursor) r5     // Catch: all -> 0x0062
            int r2 = r5.getColumnIndex(r2)     // Catch: all -> 0x0062
            int r3 = r5.getColumnIndex(r3)     // Catch: all -> 0x0062
            r6 = r0
        L_0x0048:
            boolean r8 = r5.moveToNext()     // Catch: all -> 0x0060
            if (r8 == 0) goto L_0x0059
            long r8 = r5.getLong(r2)     // Catch: all -> 0x0060
            long r0 = r0 + r8
            long r8 = r5.getLong(r3)     // Catch: all -> 0x0060
            long r6 = r6 + r8
            goto L_0x0048
        L_0x0059:
            kotlin.Unit r2 = kotlin.Unit.INSTANCE     // Catch: all -> 0x0060
            r2 = 0
            kotlin.io.CloseableKt.closeFinally(r4, r2)     // Catch: Exception -> 0x006a
            goto L_0x0078
        L_0x0060:
            r2 = move-exception
            goto L_0x0064
        L_0x0062:
            r2 = move-exception
            r6 = r0
        L_0x0064:
            throw r2     // Catch: all -> 0x0065
        L_0x0065:
            r3 = move-exception
            kotlin.io.CloseableKt.closeFinally(r4, r2)     // Catch: Exception -> 0x006a
            throw r3     // Catch: Exception -> 0x006a
        L_0x006a:
            r2 = move-exception
            goto L_0x0070
        L_0x006c:
            r6 = r0
            goto L_0x0078
        L_0x006e:
            r2 = move-exception
            r6 = r0
        L_0x0070:
            java.lang.String r3 = "addGroupPhotoMap: "
            java.lang.String r4 = "UserAssetsTrackHelper"
            r5 = 3
            com.oplus.aiunit.vision.kg8.l(r4, r5, r3, r2)
        L_0x0078:
            java.lang.String r2 = "all_gp_count"
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r10.putProperty(r2, r0)
            java.lang.String r0 = "all_gp_size"
            java.lang.Long r1 = java.lang.Long.valueOf(r6)
            r10.putProperty(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.v8n.i(com.oplus.gallery.foundation.tracing.track.SingleTrack):void");
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:18:0x006a */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void j(com.oplus.gallery.foundation.tracing.track.SingleTrack r10) {
        /*
            r0 = 0
            java.lang.String r2 = "totalCount"
            java.lang.String r3 = "totalSize"
            r4 = 2
            java.lang.String[] r4 = new java.lang.String[r4]     // Catch: Exception -> 0x006e
            java.lang.String r5 = "count(_id) as totalCount"
            r6 = 0
            r4[r6] = r5     // Catch: Exception -> 0x006e
            java.lang.String r5 = "sum(_size) as totalSize"
            r7 = 1
            r4[r7] = r5     // Catch: Exception -> 0x006e
            com.oplus.aiunit.vision.ebi$a r5 = new com.oplus.aiunit.vision.ebi$a     // Catch: Exception -> 0x006e
            r5.<init>()     // Catch: Exception -> 0x006e
            r5.f6623a = r6     // Catch: Exception -> 0x006e
            r5.b = r6     // Catch: Exception -> 0x006e
            r5.f = r4     // Catch: Exception -> 0x006e
            java.lang.String r4 = "tagflags & 262144 = 262144"
            r5.g = r4     // Catch: Exception -> 0x006e
            com.oplus.aiunit.vision.e93 r4 = new com.oplus.aiunit.vision.e93     // Catch: Exception -> 0x006e
            r4.<init>()     // Catch: Exception -> 0x006e
            r5.m = r4     // Catch: Exception -> 0x006e
            com.oplus.aiunit.vision.ebi r4 = new com.oplus.aiunit.vision.ebi     // Catch: Exception -> 0x006e
            r4.<init>(r5)     // Catch: Exception -> 0x006e
            java.lang.Object r4 = r4.a()     // Catch: Exception -> 0x006e
            android.database.Cursor r4 = (android.database.Cursor) r4     // Catch: Exception -> 0x006e
            if (r4 == 0) goto L_0x006c
            java.io.Closeable r4 = (java.io.Closeable) r4     // Catch: Exception -> 0x006e
            r5 = r4
            android.database.Cursor r5 = (android.database.Cursor) r5     // Catch: all -> 0x0062
            int r2 = r5.getColumnIndex(r2)     // Catch: all -> 0x0062
            int r3 = r5.getColumnIndex(r3)     // Catch: all -> 0x0062
            r6 = r0
        L_0x0048:
            boolean r8 = r5.moveToNext()     // Catch: all -> 0x0060
            if (r8 == 0) goto L_0x0059
            long r8 = r5.getLong(r2)     // Catch: all -> 0x0060
            long r0 = r0 + r8
            long r8 = r5.getLong(r3)     // Catch: all -> 0x0060
            long r6 = r6 + r8
            goto L_0x0048
        L_0x0059:
            kotlin.Unit r2 = kotlin.Unit.INSTANCE     // Catch: all -> 0x0060
            r2 = 0
            kotlin.io.CloseableKt.closeFinally(r4, r2)     // Catch: Exception -> 0x006a
            goto L_0x0078
        L_0x0060:
            r2 = move-exception
            goto L_0x0064
        L_0x0062:
            r2 = move-exception
            r6 = r0
        L_0x0064:
            throw r2     // Catch: all -> 0x0065
        L_0x0065:
            r3 = move-exception
            kotlin.io.CloseableKt.closeFinally(r4, r2)     // Catch: Exception -> 0x006a
            throw r3     // Catch: Exception -> 0x006a
        L_0x006a:
            r2 = move-exception
            goto L_0x0070
        L_0x006c:
            r6 = r0
            goto L_0x0078
        L_0x006e:
            r2 = move-exception
            r6 = r0
        L_0x0070:
            java.lang.String r3 = "addLocalHdrPhotoMap: "
            java.lang.String r4 = "UserAssetsTrackHelper"
            r5 = 3
            com.oplus.aiunit.vision.kg8.l(r4, r5, r3, r2)
        L_0x0078:
            java.lang.String r2 = "all_local_hdr_count"
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r10.putProperty(r2, r0)
            java.lang.String r0 = "all_local_hdr_size"
            java.lang.Long r1 = java.lang.Long.valueOf(r6)
            r10.putProperty(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.v8n.j(com.oplus.gallery.foundation.tracing.track.SingleTrack):void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:32:0x0096  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void k(com.oplus.aiunit.vision.v8n.b r12, com.oplus.gallery.foundation.tracing.track.SingleTrack r13) {
        /*
            java.lang.String r0 = "UserAssetsTrackHelper"
            java.lang.String r1 = "addMediaInfo, num:"
            r2 = 3
            r3 = 0
            kotlin.Result$Companion r4 = kotlin.Result.Companion     // Catch: all -> 0x0084
            android.database.Cursor r4 = w(r12)     // Catch: all -> 0x0084
            r5 = 0
            if (r4 == 0) goto L_0x007c
            java.io.Closeable r4 = (java.io.Closeable) r4     // Catch: all -> 0x0084
            r6 = r4
            android.database.Cursor r6 = (android.database.Cursor) r6     // Catch: all -> 0x0074
            boolean r7 = r6.moveToFirst()     // Catch: all -> 0x0074
            if (r7 == 0) goto L_0x002e
            int r7 = r6.getInt(r3)     // Catch: all -> 0x0074
            r8 = 1
            long r8 = r6.getLong(r8)     // Catch: all -> 0x002a
            r10 = 1024(0x400, double:5.06E-321)
            long r8 = r8 / r10
            int r3 = (int) r8
            r6 = r3
            r3 = r7
            goto L_0x002f
        L_0x002a:
            r1 = move-exception
            r6 = r3
            r3 = r7
            goto L_0x0076
        L_0x002e:
            r6 = r3
        L_0x002f:
            boolean r7 = com.oplus.aiunit.vision.bi8.f2380a     // Catch: all -> 0x0072
            if (r7 == 0) goto L_0x006a
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: all -> 0x0072
            r7.<init>(r1)     // Catch: all -> 0x0072
            r7.append(r3)     // Catch: all -> 0x0072
            java.lang.String r1 = ", mSize:"
            r7.append(r1)     // Catch: all -> 0x0072
            r7.append(r6)     // Catch: all -> 0x0072
            java.lang.String r1 = ", type:"
            r7.append(r1)     // Catch: all -> 0x0072
            r7.append(r12)     // Catch: all -> 0x0072
            java.lang.String r1 = ", type.number:"
            r7.append(r1)     // Catch: all -> 0x0072
            java.lang.String r1 = r12.getNumber()     // Catch: all -> 0x0072
            r7.append(r1)     // Catch: all -> 0x0072
            java.lang.String r1 = ", type.size:"
            r7.append(r1)     // Catch: all -> 0x0072
            java.lang.String r1 = r12.getSize()     // Catch: all -> 0x0072
            r7.append(r1)     // Catch: all -> 0x0072
            java.lang.String r1 = r7.toString()     // Catch: all -> 0x0072
            com.oplus.aiunit.vision.kg8.b(r0, r2, r1)     // Catch: all -> 0x0072
        L_0x006a:
            kotlin.Unit r1 = kotlin.Unit.INSTANCE     // Catch: all -> 0x0072
            kotlin.io.CloseableKt.closeFinally(r4, r5)     // Catch: all -> 0x0082
            kotlin.Unit r5 = kotlin.Unit.INSTANCE     // Catch: all -> 0x0082
            goto L_0x007d
        L_0x0072:
            r1 = move-exception
            goto L_0x0076
        L_0x0074:
            r1 = move-exception
            r6 = r3
        L_0x0076:
            throw r1     // Catch: all -> 0x0077
        L_0x0077:
            r5 = move-exception
            kotlin.io.CloseableKt.closeFinally(r4, r1)     // Catch: all -> 0x0082
            throw r5     // Catch: all -> 0x0082
        L_0x007c:
            r6 = r3
        L_0x007d:
            java.lang.Object r1 = kotlin.Result.m99constructorimpl(r5)     // Catch: all -> 0x0082
            goto L_0x0090
        L_0x0082:
            r1 = move-exception
            goto L_0x0086
        L_0x0084:
            r1 = move-exception
            r6 = r3
        L_0x0086:
            kotlin.Result$Companion r4 = kotlin.Result.Companion
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r1)
            java.lang.Object r1 = kotlin.Result.m99constructorimpl(r1)
        L_0x0090:
            java.lang.Throwable r1 = kotlin.Result.m102exceptionOrNullimpl(r1)
            if (r1 == 0) goto L_0x009b
            java.lang.String r4 = "addMediaInfo failed: "
            com.oplus.aiunit.vision.kg8.l(r0, r2, r4, r1)
        L_0x009b:
            java.lang.String r0 = r12.getNumber()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r3)
            r13.putProperty(r0, r1)
            java.lang.String r12 = r12.getSize()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r6)
            r13.putProperty(r12, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.v8n.k(com.oplus.aiunit.vision.v8n$b, com.oplus.gallery.foundation.tracing.track.SingleTrack):void");
    }

    public static void l(SingleTrack singleTrack) {
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        try {
            ebi.a aVar = new ebi.a();
            int i = 0;
            aVar.f6623a = 0;
            aVar.b = 0;
            aVar.f = new String[]{"day", "count(_id) as countId"};
            aVar.g = "media_type = 1";
            aVar.i = "day";
            aVar.m = new e93();
            Closeable closeable = (Closeable) new ebi(aVar).a();
            Cursor cursor = (Cursor) closeable;
            int columnIndex = cursor.getColumnIndex("day");
            int columnIndex2 = cursor.getColumnIndex("countId");
            int i2 = 0;
            while (cursor.moveToNext()) {
                int i3 = i2 + 1;
                if (i2 > 0) {
                    sb.append("|");
                }
                sb.append(cursor.getString(columnIndex));
                sb.append(ProxyConfig.MATCH_ALL_SCHEMES);
                sb.append(cursor.getString(columnIndex2));
                i2 = i3;
            }
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(closeable, null);
            ebi.a aVar2 = new ebi.a();
            aVar2.f6623a = 0;
            aVar2.b = 0;
            aVar2.f = new String[]{"day", "count(_id) as countId"};
            aVar2.g = "media_type = 3";
            aVar2.i = "day";
            aVar2.m = new e93();
            Closeable closeable2 = (Closeable) new ebi(aVar2).a();
            Cursor cursor2 = (Cursor) closeable2;
            int columnIndex3 = cursor2.getColumnIndex("day");
            int columnIndex4 = cursor2.getColumnIndex("countId");
            while (cursor2.moveToNext()) {
                int i4 = i + 1;
                if (i > 0) {
                    sb2.append("|");
                }
                sb2.append(cursor2.getString(columnIndex3));
                sb2.append(ProxyConfig.MATCH_ALL_SCHEMES);
                sb2.append(cursor2.getString(columnIndex4));
                i = i4;
            }
            Unit unit2 = Unit.INSTANCE;
            CloseableKt.closeFinally(closeable2, null);
        } catch (Exception e2) {
            kg8.l("UserAssetsTrackHelper", 3, "addMediaItemGroupByDate: ", e2);
        }
        singleTrack.putProperty("pic_times", sb.toString());
        singleTrack.putProperty("video_times", sb2.toString());
    }

    public static void m(SingleTrack singleTrack) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            ebi.a aVar = new ebi.a();
            aVar.f6623a = 0;
            aVar.b = 0;
            aVar.f = new String[]{"count(*)"};
            aVar.g = "(tagflags > 0  AND media_type = 1 AND tagflags&65536 = 65536 AND ext_tag_flags&2 = 2)";
            aVar.m = new e93();
            Cursor cursor = (Cursor) new ebi(aVar).a();
            Unit unit = null;
            if (cursor != null) {
                Intrinsics.checkNotNull(cursor);
                Cursor cursor2 = cursor;
                Cursor cursor3 = cursor2;
                if (cursor3.moveToNext() && cursor3.getCount() != 0) {
                    singleTrack.putProperty("dof_pic_num", Integer.valueOf(cursor3.getInt(0)));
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
        Throwable r5 = Result.m102exceptionOrNullimpl(obj);
        if (r5 != null) {
            kg8.G(3, "UserAssetsTrackHelper", "addPortraitPicCount, fail: " + r5);
        }
    }

    public static void n(SingleTrack singleTrack) {
        Lazy lazy = aaj.f1841a;
        int[] iArr = new int[2];
        try {
            Cursor a2 = k9j.a(new String[]{"mime_type"}, "(image_deleted != 1 AND ( media_type = 2 OR media_type  = 1)) AND (cshot_id  = 0 OR  cshot_id  IS NULL  OR ( _id  IN ( SELECT _id FROM file WHERE cshot_id  != 0 GROUP BY cshot_id  HAVING  orignal_path = MIN(orignal_path))))", null);
            if (a2 != null) {
                int i = 0;
                int i2 = 0;
                while (a2.moveToNext()) {
                    String string = a2.getString(0);
                    if (!TextUtils.isEmpty(string)) {
                        if (string.startsWith("image")) {
                            i++;
                        } else if (string.startsWith("video")) {
                            i2++;
                        }
                    }
                }
                iArr[0] = i;
                iArr[1] = i2;
            }
            if (a2 != null) {
                a2.close();
            }
        } catch (Exception e2) {
            kg8.K("SafeBoxDBHelper", "queryImageAndVideoSize Exception: ", e2);
        }
        Intrinsics.checkNotNullExpressionValue(iArr, "queryImageAndVideoSize(...)");
        singleTrack.putProperty("secret_pic_num", Integer.valueOf(iArr[0]));
        singleTrack.putProperty("secret_video_num", Integer.valueOf(iArr[1]));
    }

    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.Throwable, java.lang.String[]] */
    public static void o(SingleTrack singleTrack) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        singleTrack.putProperty("aesthetics_score_image", ixj.d(1));
        singleTrack.putProperty("aesthetics_score_video", ixj.d(3));
        singleTrack.putProperty("label_aesthetics_score_image", ixj.e(1));
        singleTrack.putProperty("label_aesthetics_score_video", ixj.e(3));
        StringBuilder sb = new StringBuilder(" SELECT media_type,count(*)");
        sb.append((CharSequence) vxb.j());
        sb.append(" WHERE " + ((Object) vxb.a()));
        sb.append(" GROUP BY media_type");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        th = 0;
        try {
            gfi.a aVar = new gfi.a();
            aVar.f6623a = 0;
            aVar.b = 20;
            aVar.h = new e93();
            aVar.f = sb.toString();
            aVar.g = th;
            Cursor cursor = (Cursor) new gfi(aVar).a();
            if (cursor != null) {
                Cursor cursor2 = cursor;
                ixj.a(cursor2, linkedHashMap);
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(cursor2, th);
            }
        } catch (Exception e2) {
            r6o.a("queryMediaCountWithScoreLimit, Exception = ", e2, "SeniorPickedTrackManager", th);
        }
        Integer num = (Integer) linkedHashMap.get(1);
        if (num != null) {
            i = num.intValue();
        } else {
            i = 0;
        }
        Integer num2 = (Integer) linkedHashMap.get(3);
        if (num2 != null) {
            i2 = num2.intValue();
        } else {
            i2 = 0;
        }
        singleTrack.putProperty("featured_image", Integer.valueOf(i));
        singleTrack.putProperty("featured_video", Integer.valueOf(i2));
        y45 y45 = y45.f12397a;
        Bundle specifiedCount = y45.c(new Bundle(), "/Local/AllPicture").getSpecifiedCount();
        int i8 = specifiedCount.getInt("key_image_count");
        int i9 = specifiedCount.getInt("key_video_count");
        if (i8 > 0) {
            i3 = (int) ((((float) i) / ((float) i8)) * ((float) 100));
        } else {
            i3 = 0;
        }
        singleTrack.putProperty("senior_image_percent", Integer.valueOf(i3));
        if (i9 > 0) {
            i4 = (int) ((((float) i2) / ((float) i9)) * ((float) 100));
        } else {
            i4 = 0;
        }
        singleTrack.putProperty("senior_video_percent", Integer.valueOf(i4));
        StringBuilder sb2 = new StringBuilder(" SELECT media_type,count(*) FROM local_media");
        sb2.append(" WHERE " + e01.i().p());
        sb2.append(" AND ");
        sb2.append((CharSequence) y4h.a(false, th, 0, 7));
        sb2.append(" GROUP BY media_type");
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        try {
            gfi.a aVar2 = new gfi.a();
            aVar2.f6623a = 0;
            aVar2.b = 20;
            aVar2.h = new e93();
            aVar2.f = sb2.toString();
            aVar2.g = th;
            Cursor cursor3 = (Cursor) new gfi(aVar2).a();
            if (cursor3 != null) {
                Cursor cursor4 = cursor3;
                ixj.a(cursor4, linkedHashMap2);
                Unit unit2 = Unit.INSTANCE;
                CloseableKt.closeFinally(cursor4, th);
            }
        } catch (Exception e3) {
            r6o.a("queryMediaCountWithNotScanned, Exception = ", e3, "SeniorPickedTrackManager", th);
        }
        Integer num3 = (Integer) linkedHashMap2.get(1);
        if (num3 != null) {
            i5 = num3.intValue();
        } else {
            i5 = 0;
        }
        singleTrack.putProperty("unscaned_image_cnt", Integer.valueOf(i5));
        Integer num4 = (Integer) linkedHashMap2.get(3);
        if (num4 != null) {
            i6 = num4.intValue();
        } else {
            i6 = 0;
        }
        singleTrack.putProperty("unscaned_video_cnt", Integer.valueOf(i6));
        Integer num5 = (Integer) linkedHashMap.get(1);
        if (num5 != null) {
            i7 = num5.intValue();
        } else {
            i7 = 0;
        }
        if (i7 > 0) {
            StringBuilder sb3 = new StringBuilder(" SELECT count,count(*) FROM (");
            StringBuilder a2 = wdo.a(" SELECT day,count(*) AS count");
            a2.append((CharSequence) y4h.b());
            a2.append(" GROUP BY day");
            Intrinsics.checkNotNullExpressionValue(a2, "append(...)");
            sb3.append((CharSequence) a2);
            sb3.append(") GROUP BY count");
            StringBuilder sb4 = new StringBuilder();
            try {
                gfi.a aVar3 = new gfi.a();
                aVar3.f6623a = 0;
                aVar3.b = 20;
                aVar3.h = new e93();
                aVar3.f = sb3.toString();
                aVar3.g = th;
                Cursor cursor5 = (Cursor) new gfi(aVar3).a();
                if (cursor5 != null) {
                    Cursor cursor6 = cursor5;
                    Cursor cursor7 = cursor6;
                    while (cursor7.moveToNext()) {
                        int i10 = cursor7.getInt(0);
                        int i11 = cursor7.getInt(1);
                        sb4.append(i10);
                        sb4.append("-");
                        sb4.append(i11);
                        sb4.append(",");
                    }
                    Unit unit3 = Unit.INSTANCE;
                    CloseableKt.closeFinally(cursor6, th);
                }
            } catch (Exception e4) {
                r6o.a("queryDailyCount, Exception = ", e4, "SeniorPickedTrackManager", th);
            }
            String sb5 = sb4.toString();
            Intrinsics.checkNotNullExpressionValue(sb5, "toString(...)");
            singleTrack.putProperty("featured_daily_distribution", sb5);
        }
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = th;
        }
        Context applicationContext = context.getApplicationContext();
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = th;
        }
        if (galleryApplication != null) {
            autoCloseable = galleryApplication.a(m7a.class);
        } else {
            autoCloseable = th;
        }
        m7a m7a = (m7a) autoCloseable;
        if (m7a != null) {
            try {
                m7a.z1(i8 + i9, "gallery_media_count");
                Unit unit4 = Unit.INSTANCE;
            } catch (Throwable th) {
                try {
                    throw th;
                } finally {
                    AutoCloseableKt.closeFinally(m7a, th);
                }
            }
        }
    }

    public static void p(SingleTrack singleTrack) {
        ux1 ux1;
        boolean e2 = e01.j().e();
        Bundle bundle = new Bundle();
        bundle.putBoolean("is_positive_order", e2);
        com.oplus.gallery.framework.abilities.data.model.a c2 = y45.c(bundle, "/Local/TimelineAlbum");
        if (c2 instanceof ux1) {
            ux1 = (ux1) c2;
        } else {
            ux1 = null;
        }
        if (ux1 != null) {
            ux1.reload();
            Bundle specifiedCount = ux1.getSpecifiedCount();
            Object obj = specifiedCount.get("key_image_count");
            Object obj2 = specifiedCount.get("key_video_count");
            singleTrack.putProperty("timeline_media_count", obj + "-" + obj2);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:28:0x0098  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void q(com.oplus.gallery.foundation.tracing.track.SingleTrack r11) {
        /*
            r0 = 0
            kotlin.Result$Companion r2 = kotlin.Result.Companion     // Catch: all -> 0x0084
            java.lang.String r2 = "totalCount"
            java.lang.String r3 = "totalSize"
            r4 = 2
            java.lang.String[] r4 = new java.lang.String[r4]     // Catch: all -> 0x0084
            java.lang.String r5 = "count(_id) as totalCount"
            r6 = 0
            r4[r6] = r5     // Catch: all -> 0x0084
            java.lang.String r5 = "sum(_size) as totalSize"
            r7 = 1
            r4[r7] = r5     // Catch: all -> 0x0084
            com.oplus.aiunit.vision.ebi$a r5 = new com.oplus.aiunit.vision.ebi$a     // Catch: all -> 0x0084
            r5.<init>()     // Catch: all -> 0x0084
            r5.f6623a = r6     // Catch: all -> 0x0084
            r5.b = r6     // Catch: all -> 0x0084
            r5.f = r4     // Catch: all -> 0x0084
            java.lang.String r4 = "tagflags & 2097152 = 2097152 or tagflags & 536870912 = 536870912"
            r5.g = r4     // Catch: all -> 0x0084
            com.oplus.aiunit.vision.e93 r4 = new com.oplus.aiunit.vision.e93     // Catch: all -> 0x0084
            r4.<init>()     // Catch: all -> 0x0084
            r5.m = r4     // Catch: all -> 0x0084
            com.oplus.aiunit.vision.ebi r4 = new com.oplus.aiunit.vision.ebi     // Catch: all -> 0x0084
            r4.<init>(r5)     // Catch: all -> 0x0084
            java.lang.Object r4 = r4.a()     // Catch: all -> 0x0084
            android.database.Cursor r4 = (android.database.Cursor) r4     // Catch: all -> 0x0084
            r5 = 0
            if (r4 == 0) goto L_0x0079
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)     // Catch: all -> 0x0084
            java.io.Closeable r4 = (java.io.Closeable) r4     // Catch: all -> 0x0084
            r6 = r4
            android.database.Cursor r6 = (android.database.Cursor) r6     // Catch: all -> 0x0070
            int r2 = r6.getColumnIndex(r2)     // Catch: all -> 0x0070
            int r3 = r6.getColumnIndex(r3)     // Catch: all -> 0x0070
            r7 = r0
        L_0x004e:
            boolean r9 = r6.moveToNext()     // Catch: all -> 0x006b
            if (r9 == 0) goto L_0x005f
            long r9 = r6.getLong(r2)     // Catch: all -> 0x006b
            long r0 = r0 + r9
            long r9 = r6.getLong(r3)     // Catch: all -> 0x006b
            long r7 = r7 + r9
            goto L_0x004e
        L_0x005f:
            kotlin.Unit r2 = kotlin.Unit.INSTANCE     // Catch: all -> 0x006b
            kotlin.io.CloseableKt.closeFinally(r4, r5)     // Catch: all -> 0x0069
            kotlin.Unit r5 = kotlin.Unit.INSTANCE     // Catch: all -> 0x0069
            r2 = r0
            r0 = r7
            goto L_0x007a
        L_0x0069:
            r2 = move-exception
            goto L_0x0086
        L_0x006b:
            r2 = move-exception
            r5 = r2
            r2 = r0
            r0 = r7
            goto L_0x0073
        L_0x0070:
            r2 = move-exception
            r5 = r2
            r2 = r0
        L_0x0073:
            throw r5     // Catch: all -> 0x0074
        L_0x0074:
            r6 = move-exception
            kotlin.io.CloseableKt.closeFinally(r4, r5)     // Catch: all -> 0x007f
            throw r6     // Catch: all -> 0x007f
        L_0x0079:
            r2 = r0
        L_0x007a:
            java.lang.Object r4 = kotlin.Result.m99constructorimpl(r5)     // Catch: all -> 0x007f
            goto L_0x0092
        L_0x007f:
            r4 = move-exception
            r7 = r0
            r0 = r2
            r2 = r4
            goto L_0x0086
        L_0x0084:
            r2 = move-exception
            r7 = r0
        L_0x0086:
            kotlin.Result$Companion r3 = kotlin.Result.Companion
            java.lang.Object r2 = kotlin.ResultKt.createFailure(r2)
            java.lang.Object r4 = kotlin.Result.m99constructorimpl(r2)
            r2 = r0
            r0 = r7
        L_0x0092:
            java.lang.Throwable r4 = kotlin.Result.m102exceptionOrNullimpl(r4)
            if (r4 == 0) goto L_0x00a0
            java.lang.String r5 = "addUltraHdrPhotoMap: "
            java.lang.String r6 = "UserAssetsTrackHelper"
            r7 = 3
            com.oplus.aiunit.vision.kg8.l(r6, r7, r5, r4)
        L_0x00a0:
            java.lang.String r4 = "all_ultra_hdr_count"
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            r11.putProperty(r4, r2)
            java.lang.String r2 = "all_ultra_hdr_size"
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r11.putProperty(r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.v8n.q(com.oplus.gallery.foundation.tracing.track.SingleTrack):void");
    }

    public static void r(SingleTrack singleTrack) {
        String str;
        singleTrack.putProperty("feeded_photo_widget", Integer.valueOf(e01.o().o(1)));
        singleTrack.putProperty("customed_photo_widget", Integer.valueOf(e01.o().o(2)));
        List r = e01.o().r();
        String str2 = null;
        if (r != null) {
            str = CollectionsKt___CollectionsKt.joinToString$default(r, "|", null, null, 0, null, null, 62, null);
        } else {
            str = null;
        }
        singleTrack.putProperty("widget_refresh_times", str);
        List<Integer> h = e01.o().h();
        if (h != null) {
            str2 = CollectionsKt___CollectionsKt.joinToString$default(h, "|", null, null, 0, null, null, 62, null);
        }
        singleTrack.putProperty("customed_widget_list_cnt", str2);
        singleTrack.putProperty("moved_featured_photo", Integer.valueOf(e01.o().i()));
    }

    public static String s(String str) {
        return D("mime_type = \"" + str + "\" OR mime_type = \"" + str + Typography.quote, true);
    }

    public static String t(Cursor cursor) {
        return gg8.b(new Object[]{Double.valueOf(cursor.getDouble(1) / 1048576.0d)}, 1, "%.2f", "format(...)");
    }

    public static String u(boolean z) {
        String str;
        StringBuilder sb = new StringBuilder("_data LIKE '");
        if (z) {
            str = OplusEnvironment.g();
        } else {
            str = OplusEnvironment.e();
        }
        sb.append(str);
        String str2 = tt7.c;
        return fu.a(sb, str2, "Dcim", str2, "%'");
    }

    public static void v(String str) {
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        r8j.k(context, null, str, System.currentTimeMillis());
    }

    public static Cursor w(b bVar) {
        String str;
        int i;
        boolean z;
        boolean z2;
        boolean z3 = true;
        switch (c.f11144a[bVar.ordinal()]) {
            case 2:
                str = "media_type = 3";
                i = 0;
                break;
            case 3:
                str = "(" + D("mime_type = \"image/jpeg\"", true) + ") AND (tagflags & 8388608 = 8388608)";
                i = 0;
                break;
            case 4:
                str = D("mime_type = \"image/gif\"", true);
                i = 0;
                break;
            case 5:
                str = D("volume_name = 'external_primary'", true);
                i = 1;
                break;
            case 6:
                str = D("volume_name = 'external_primary'", false);
                i = 1;
                break;
            case 7:
            case 8:
                z = OplusEnvironment.n();
                if (z) {
                    if (bVar == b.RECYCLE_IMAGE_EXTERNAL) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    str = D("volume_name != 'external_primary'", z2);
                    z3 = z;
                    i = 1;
                    break;
                }
                z3 = z;
                i = 0;
                str = null;
                break;
            case 9:
                str = D("mime_type = \"image/heif\" OR mime_type = \"image/heic\"", true);
                i = 0;
                break;
            case 10:
                str = D("(mime_type = 'image/x-adobe-dng' OR _data like '%.dng')", true);
                i = 0;
                break;
            case 11:
                str = D("(codec_type = 'video/dolby-vision')", false);
                i = 0;
                break;
            case 12:
            case 13:
                z = OplusEnvironment.n();
                if (z) {
                    if (bVar != b.EXTERNAL_IMAGE) {
                        z3 = false;
                    }
                    str = D("volume_name != 'external_primary'", z3);
                    z3 = z;
                    i = 0;
                    break;
                }
                z3 = z;
                i = 0;
                str = null;
                break;
            case 14:
            case 15:
                z = OplusEnvironment.n();
                if (z) {
                    if (bVar != b.EXTERNAL_DCIM_IMAGE) {
                        z3 = false;
                    }
                    str = D(u(false), z3);
                    z3 = z;
                    i = 0;
                    break;
                }
                z3 = z;
                i = 0;
                str = null;
                break;
            case 16:
                str = D(u(true), true);
                i = 0;
                break;
            case 17:
                str = D(u(true), false);
                i = 0;
                break;
            default:
                i = 0;
                str = null;
                break;
        }
        if (!z3) {
            return null;
        }
        ebi.a aVar = new ebi.a();
        aVar.f6623a = 0;
        aVar.b = i;
        aVar.f = c;
        aVar.m = new e93();
        aVar.g = str;
        return (Cursor) qci.a(aVar);
    }

    public static Cursor x(a aVar) {
        String str;
        switch (c.b[aVar.ordinal()]) {
            case 1:
                str = s("image/jpeg");
                break;
            case 2:
                str = s("image/png");
                break;
            case 3:
                str = s("image/webp");
                break;
            case 4:
                str = D("mime_type = \"image/gif\"", true);
                break;
            case 5:
                str = s("image/heic");
                break;
            case 6:
                str = D("(mime_type = 'image/x-adobe-dng' OR _data like '%.dng')", true);
                break;
            case 7:
                str = s("image/x-icon");
                break;
            case 8:
                str = "(media_type = 1) AND (mime_type = \"image/bmp\" OR mime_type = \"image/x-ms-bmp\")";
                break;
            case 9:
                str = s("image/tiff");
                break;
            case 10:
                str = s("image/avif");
                break;
            case 11:
                str = D("(media_type = 3 AND title LIKE '%0slow_motion_%')", false);
                break;
            case 12:
                str = D("(media_type = 3 AND tagflags&8=8)", false);
                break;
            case 13:
                str = D("(media_type = 3 AND title LIKE '%0master_video_log_%')", false);
                break;
            case 14:
                str = D("(tagflags > 0  AND media_type = 1 AND tagflags&65536 = 65536 AND ext_tag_flags&2 = 2)", true);
                break;
            case 15:
                int i = e.G;
                str = D((String) pr4.F.getValue(), true);
                break;
            case 16:
                str = D("(tagflags > 0  AND media_type = 1 AND tagflags&4=4)", true);
                break;
            default:
                kg8.b("UserAssetsTrackHelper", 3, "queryMediaInfoNew type = " + aVar);
                str = null;
                break;
        }
        ebi.a aVar2 = new ebi.a();
        aVar2.f6623a = 0;
        aVar2.b = 0;
        aVar2.f = c;
        aVar2.m = new e93();
        aVar2.g = str;
        return (Cursor) qci.a(aVar2);
    }

    public static boolean y(long j, String str) {
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        if (System.currentTimeMillis() - r8j.e(context, null, str, 0) <= j) {
            return true;
        }
        return false;
    }

    public static void z(SingleTrack singleTrack) {
        try {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            dg2.a[][] r = dg2.r(3, context);
            dg2.a[] aVarArr = r[0];
            dg2.a[] aVarArr2 = r[1];
            singleTrack.putProperty("all_album_count", Integer.valueOf(aVarArr.length + aVarArr2.length));
            singleTrack.putProperty("hide_album_count", Integer.valueOf(aVarArr.length));
            ArrayList arrayList = new ArrayList();
            Intrinsics.checkNotNull(aVarArr);
            for (dg2.a aVar : aVarArr) {
                if (aVar.e == 128) {
                    arrayList.add(aVar);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Intrinsics.checkNotNull(aVarArr2);
            for (dg2.a aVar2 : aVarArr2) {
                if (aVar2.e == 128) {
                    arrayList2.add(aVar2);
                }
            }
            singleTrack.putProperty("self_all_album_count", Integer.valueOf(arrayList.size() + arrayList2.size()));
            singleTrack.putProperty("self_normal_album_count", Integer.valueOf(arrayList.size()));
        } catch (Exception e2) {
            kg8.l("UserAssetsTrackHelper", 3, "submitAlbumSetCountInfo--found exception: ", e2);
        }
    }

    public final void C(int i, String str, String str2, boolean z) {
        String str3;
        String str4;
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        if (i == 0) {
            str3 = "backup";
        } else {
            str3 = "restore";
        }
        if (z) {
            str4 = "1";
        } else {
            str4 = "0";
        }
        SingleTrack A = A(this, "2006009004");
        A.putProperty("phone_clone_op", str3);
        A.putProperty("phone_clone_op_path", str);
        A.putProperty("phone_clone_op_result", str4);
        A.putProperty("phone_clone_op_detail", str2);
        A.save();
    }
}
