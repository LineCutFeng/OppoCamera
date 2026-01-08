package com.oplus.aiunit.vision;

import android.content.Context;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.baidu.platform.comapi.map.MapController;
import com.google.gson.Gson;
import com.google.gson.JsonIOException;
import com.oplus.aiuint.open.bestface.plugin.GroupPhotoDetectorConstant;
import com.oplus.aiunit.core.data.DetectData;
import com.oplus.aiunit.toolkits.AISettings;
import com.oplus.appability.impl.AppAbilityBrokerImpl;
import com.oplus.gallery.framework.abilities.cloudsync.CloudStorageSpaceInfo;
import com.oplus.gallery.framework.abilities.config.SensitiveFuncBanItem;
import com.oplus.tblplayer.monitor.ErrorCode;
import com.oplus.tbluniformeditor.plugins.aigraffiti.Constant;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: SettingsAbilityImpl.kt */
@SourceDebugExtension({"SMAP\nSettingsAbilityImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SettingsAbilityImpl.kt\ncom/oplus/gallery/framework/abilities/config/SettingsAbilityImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,996:1\n1#2:997\n766#3:998\n857#3,2:999\n1747#3,3:1001\n*S KotlinDebug\n*F\n+ 1 SettingsAbilityImpl.kt\ncom/oplus/gallery/framework/abilities/config/SettingsAbilityImpl\n*L\n965#1:998\n965#1:999,2\n966#1:1001,3\n*E\n"})
/* loaded from: classes9.dex */
public final class q2k extends fl implements yla {
    public final q2k b = this;
    public m7a c;

    /* compiled from: SettingsAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ int $mediaId;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i) {
            super(0);
            this.$mediaId = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "updateMediaIdToMultiScan, mediaId = " + this.$mediaId;
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void A3(String str) {
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.d0("watermark_custom_info_key", str);
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void A4(String str) {
        Intrinsics.checkNotNullParameter(str, Constant.PHOTO_USED);
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.d0("ai_graffiti_used_time", str);
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void A5() {
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.w2("is_first_update_recycle_time", true);
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void A8() {
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.w2("first_using_color_watermark", false);
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void B6() {
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.w2("first_using_privacy_password_head", false);
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void C0() {
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.w2("is_authorize_access_aihd", true);
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void C4(boolean z) {
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.w2("is_need_update_auto_mosaic_model", z);
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void C5(int i) {
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.z1(i, "gallery_camera_config_version");
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void D() {
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.p6(System.currentTimeMillis(), "key_query_recycle_config_time");
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void D0(int i) {
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.z1(i, "key_cloud_config_id_exposed");
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x002a A[Catch: JsonIOException -> 0x004a, TryCatch #0 {JsonIOException -> 0x004a, blocks: (B:5:0x0017, B:7:0x001e, B:13:0x002a, B:14:0x0030, B:15:0x0038, B:17:0x0042), top: B:21:0x0017 }] */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0030 A[Catch: JsonIOException -> 0x004a, TryCatch #0 {JsonIOException -> 0x004a, blocks: (B:5:0x0017, B:7:0x001e, B:13:0x002a, B:14:0x0030, B:15:0x0038, B:17:0x0042), top: B:21:0x0017 }] */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0042 A[Catch: JsonIOException -> 0x004a, TRY_LEAVE, TryCatch #0 {JsonIOException -> 0x004a, blocks: (B:5:0x0017, B:7:0x001e, B:13:0x002a, B:14:0x0030, B:15:0x0038, B:17:0x0042), top: B:21:0x0017 }] */
    /* JADX WARNING: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    @Override // com.oplus.aiunit.vision.yla
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void D4(java.lang.String r5, java.lang.String r6) {
        /*
            r4 = this;
            java.lang.String r0 = "metadataId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "willDownloadTime"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            com.oplus.aiunit.vision.m7a r0 = r4.c
            java.lang.String r1 = "restrict_watermark_metadata_download_time"
            r2 = 0
            if (r0 == 0) goto L_0x0017
            java.lang.String r2 = r0.R6(r1, r2)
        L_0x0017:
            com.google.gson.Gson r0 = new com.google.gson.Gson     // Catch: JsonIOException -> 0x004a
            r0.<init>()     // Catch: JsonIOException -> 0x004a
            if (r2 == 0) goto L_0x0027
            int r3 = r2.length()     // Catch: JsonIOException -> 0x004a
            if (r3 != 0) goto L_0x0025
            goto L_0x0027
        L_0x0025:
            r3 = 0
            goto L_0x0028
        L_0x0027:
            r3 = 1
        L_0x0028:
            if (r3 == 0) goto L_0x0030
            java.util.HashMap r2 = new java.util.HashMap     // Catch: JsonIOException -> 0x004a
            r2.<init>()     // Catch: JsonIOException -> 0x004a
            goto L_0x0038
        L_0x0030:
            java.lang.Class<java.util.HashMap> r3 = java.util.HashMap.class
            java.lang.Object r2 = r0.fromJson(r2, r3)     // Catch: JsonIOException -> 0x004a
            java.util.HashMap r2 = (java.util.HashMap) r2     // Catch: JsonIOException -> 0x004a
        L_0x0038:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)     // Catch: JsonIOException -> 0x004a
            r2.put(r5, r6)     // Catch: JsonIOException -> 0x004a
            com.oplus.aiunit.vision.m7a r4 = r4.c     // Catch: JsonIOException -> 0x004a
            if (r4 == 0) goto L_0x0054
            java.lang.String r5 = r0.toJson(r2)     // Catch: JsonIOException -> 0x004a
            r4.d0(r1, r5)     // Catch: JsonIOException -> 0x004a
            goto L_0x0054
        L_0x004a:
            r4 = move-exception
            java.lang.String r5 = "setCDNResourceWillDownloadTime"
            java.lang.String r6 = "SettingsAbilityImpl"
            r0 = 3
            com.oplus.aiunit.vision.kg8.l(r6, r0, r5, r4)
        L_0x0054:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.q2k.D4(java.lang.String, java.lang.String):void");
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void D5(String str) {
        Intrinsics.checkNotNullParameter(str, "definitionType");
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.d0("last_chosen_save_definition_type", str);
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void D7(int i) {
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.z1(i, "eliminate_pen_component_version_v2");
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void E3() {
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.p6(System.currentTimeMillis(), "key_cloud_operation_time");
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void E4(int i) {
        boolean z;
        String R6;
        m7a m7a = this.c;
        String str = "";
        if (!(m7a == null || (R6 = m7a.R6("big_picture_preview_items", str)) == null)) {
            str = R6;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = StringsKt__StringsKt.split$default(str, new String[]{"|"}, false, 0, 6, (Object) null).iterator();
        while (true) {
            z = true;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((String) next).length() <= 0) {
                z = false;
            }
            if (z) {
                arrayList.add(next);
            }
        }
        if (!arrayList.isEmpty()) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                if (Intrinsics.areEqual((String) it2.next(), String.valueOf(i))) {
                    break;
                }
            }
        }
        z = false;
        if (!z && arrayList.size() < 100) {
            String str2 = str + '|' + i;
            m7a m7a2 = this.c;
            if (m7a2 != null) {
                m7a2.d0("big_picture_preview_items", str2);
            }
            kg8.c("SettingsAbilityImpl", 3, new a(i));
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void E8(boolean z) {
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.w2("allow_show_original_downloading", z);
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void F4(long j) {
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.p6(j, "insert_schedule_current_time");
        }
    }

    @Override // com.oplus.aiunit.vision.fl, com.oplus.aiunit.vision.m3a
    public final void G0(z1a z1a, a2a a2a) {
        Intrinsics.checkNotNullParameter(z1a, "abilityBus");
        Intrinsics.checkNotNullParameter(a2a, "abilityConfig");
        super.G0(z1a, a2a);
        this.c = (m7a) ((AppAbilityBrokerImpl) z1a).c(m7a.class);
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void G4() {
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.w2("olive_cover_proxdr_component_allow_background_download", true);
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void H(long j) {
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.p6(j, "last_show_cloud_space_not_enough_tips_time");
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void H6(boolean z) {
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.w2("need_delete_sticker_file_lower_than_version3", z);
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void H7() {
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.w2("first_using_border", false);
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void I0() {
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.w2("is_first_use_ai_graffiti", false);
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void I1() {
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.w2("first_using_privacy_password_red_dot", false);
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void I2() {
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.w2("had_show_album_dir_open_guide", true);
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void I3(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "key");
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.d0(str, str2);
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void I5() {
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.w2("google_downloading_origin_manually", false);
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void J(boolean z) {
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.w2("show_safe_box_album", z);
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void J1() {
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.w2("first_using_group_photo_introduce", false);
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void J2() {
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.w2("is_authorize_access_auto_mosaic", true);
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void K1() {
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.w2("recently_delete_tips_as_first_show", true);
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void K3() {
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.w2("recycle_tips_as_first_show", true);
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void L(int i) {
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.z1(i, "feature_intelligent_editing_recommendation_count");
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void L0(int i) {
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.z1(i, "travel_locate_status");
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void M0(int i) {
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.z1(i, "local_gl_max_texture_size");
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void N(boolean z) {
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.w2("eliminate_ai_has_shown_offline", z);
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void N3(boolean z) {
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.w2("video_auto_play", z);
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void N4(long j, String str) {
        Intrinsics.checkNotNullParameter(str, "configId");
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.p6(j, str);
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void O0(String str) {
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.d0("privacy_watermark_custom_info_key", str);
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void O5(String str) {
        Intrinsics.checkNotNullParameter(str, "value");
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.d0("key_recycle_config_data", str);
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void P(boolean z) {
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.w2("is_ai_logo_enable", z);
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void P0(boolean z) {
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.w2("authorize_access_media", z);
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void P2(boolean z) {
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.w2("safe_box_confirm_not_remind_again", z);
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void Q0(int i) {
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.z1(i, "ai_group_photo_detect_state");
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void Q3() {
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.w2("feature_olive_slow_motion_recommend_popup_shown", true);
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void R2(int i) {
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.z1(i, "photo_view_present_type");
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void R4() {
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.w2("is_ai_best_take_used", true);
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void R7(long j) {
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.p6(j, "eliminate_banned_count");
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void S(String str) {
        Intrinsics.checkNotNullParameter(str, "collectionId");
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.d0("photopicker_collection_id", str);
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final String S0(String str) {
        String str2;
        boolean z;
        Intrinsics.checkNotNullParameter(str, "metadataId");
        m7a m7a = this.c;
        if (m7a != null) {
            str2 = m7a.R6("restrict_watermark_metadata_download_time", null);
        } else {
            str2 = null;
        }
        if (str2 == null || str2.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return null;
        }
        try {
            return (String) ((Map) new Gson().fromJson(str2, (Type) Map.class)).get(str);
        } catch (JsonIOException e) {
            kg8.l("SettingsAbilityImpl", 3, "getCDNResourceWillDownloadTime", e);
            return null;
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void S5() {
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.w2("first_using_group_photo", false);
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void T() {
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.w2("is_authorize_access_ai_eliminate", true);
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void U1(long j) {
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.p6(j, "last_time_track_sys_version_invalid");
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void U6(Context context, String... strArr) {
        Object obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(strArr, "configIds");
        long currentTimeMillis = System.currentTimeMillis();
        m7a m7a = this.c;
        if (m7a != null) {
            j72 j72 = new j72(context, m7a);
            String[] strArr2 = (String[]) Arrays.copyOf(strArr, strArr.length);
            Intrinsics.checkNotNullParameter(strArr2, "configNames");
            Sequence mapNotNull = SequencesKt.mapNotNull(ArraysKt.asSequence(strArr2), new k72(j72));
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj2 : mapNotNull) {
                Class<?> cls = ((yp4) obj2).getClass();
                Object obj3 = linkedHashMap.get(cls);
                if (obj3 == null) {
                    obj3 = new ArrayList();
                    linkedHashMap.put(cls, obj3);
                }
                ((List) obj3).add(obj2);
            }
            Map map = MapsKt.toMap(linkedHashMap);
            try {
                Result.Companion companion = Result.Companion;
                Iterator<T> it = j72.c.iterator();
                while (it.hasNext()) {
                    k7a k7a = (k7a) it.next();
                    ArrayList arrayList = new ArrayList();
                    for (Class cls2 : k7a.a()) {
                        List list = (List) map.get(cls2);
                        if (list != null) {
                            arrayList.addAll(list);
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        k7a.b(j72.f5786a, j72.b, arrayList);
                    }
                }
                obj = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r7 = Result.m102exceptionOrNullimpl(obj);
            if (r7 != null) {
                kg8.o("BlockingConfigWriter", "[updateConfig] error", r7);
            }
        }
        StringBuilder sb = new StringBuilder("[updateBlockingConfig] cost time:");
        kg8 kg8 = kg8.f6299a;
        edo.a(currentTimeMillis, sb, " ms, size:");
        d3c.a(sb, strArr.length, "SettingsAbilityImpl", null);
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void V1() {
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.w2("share_page_as_first_enter", true);
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void V2() {
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.w2("is_passerby_eliminate_tips_used", true);
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void V6() {
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.w2("first_using_ai_eliminate_introduction", false);
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void V7() {
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.w2("no_more_show_photo_view_present_type_guide", true);
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void W6() {
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.w2("is_authorize_access_ai_group_photo", true);
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void X1(String str) {
        Intrinsics.checkNotNullParameter(str, "language");
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.d0("last_language", str);
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void X3() {
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.w2("photo_clean_is_support_show_red_dot_local", false);
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void X4(long j) {
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.p6(j, "last_time_track_camera_dir_switch_state");
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void X6(boolean z) {
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.w2("heytap_downloading_origin_manually", z);
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void Z1(long j) {
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.p6(j, "last_time_track_sys_record_id_invalid");
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void Z5() {
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.w2("first_using_passerby_eliminate_introduction", false);
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void Z6(long j) {
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.p6(j, "ocs_auth_time_millis");
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void Z7() {
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.w2("intelligent_editing_recommend_tracked", true);
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void b0() {
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.w2("share_delete_tips_as_first_show", true);
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void b2() {
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.w2("first_using_aihd_introduce", false);
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void b4(long j) {
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.p6(j, "feature_close_guide_time");
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void b8(Context context) {
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        long currentTimeMillis = System.currentTimeMillis();
        DetectData detectData$default = AISettings.getDetectData$default(context, GroupPhotoDetectorConstant.DETECT_NAME, null, 4, null);
        boolean isSupport = detectData$default.isSupport();
        boolean isAvailable = detectData$default.isAvailable();
        m7a m7a = this.c;
        if (m7a != null) {
            if (isSupport || isAvailable) {
                z = true;
            } else {
                z = false;
            }
            m7a.w2("feature_is_device_support_ai_expression_opt", z);
        }
        StringBuilder b = nx9.b("[writeAIGroupPhotoSupportConfig] isExpressionSupport:", isSupport, ", isExpressionAvailable=", isAvailable, "  cost time:");
        kg8 kg8 = kg8.f6299a;
        wy5.a(currentTimeMillis, b, "ms", "SettingsAbilityImpl", null);
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void c5(long j) {
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.p6(j, "update_auto_mosaic_model_show_timestamp");
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void c8(boolean z) {
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.w2("is_support_passers_eliminate", z);
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void d3() {
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.p6(System.currentTimeMillis(), "resource_load_last_time");
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void d6(int i) {
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.z1(i, "eliminate_refuse_count");
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void d8(long j) {
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.p6(j, "feature_ai_lighting_recomend_popup_banned_time");
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void e1() {
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.w2("use_ai_hd_functional_experience", true);
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void e4(long j, long j2, long j3, long j4) {
        CloudStorageSpaceInfo.b bVar = CloudStorageSpaceInfo.Companion;
        CloudStorageSpaceInfo cloudStorageSpaceInfo = new CloudStorageSpaceInfo((int) j, j2, j3, j4, 0, 16, null);
        bVar.getClass();
        Intrinsics.checkNotNullParameter(cloudStorageSpaceInfo, "<this>");
        String json = new Gson().toJson(cloudStorageSpaceInfo);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        w8k.a("setCloudSpaceInfo cloudSpaceInfoStr:", json, "SettingsAbilityImpl", 3);
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.d0("cloud_storage_space_info", json);
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void e5(boolean z) {
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.w2("allow_share_delete", z);
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void e8() {
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.w2("is_collage_guide_used", true);
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void f1(int i) {
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.z1(i, "beauty_component_version");
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void f4(String str) {
        Intrinsics.checkNotNullParameter(str, "ignoreVersionCount");
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.d0("eliminate_pen_component_refuse_count_v2", str);
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void f7(boolean z) {
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.w2("is_need_download_auto_mosaic_model", z);
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void g0(String str) {
        Intrinsics.checkNotNullParameter(str, "funcConfigId");
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.w2(str, true);
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void g1(String str) {
        Intrinsics.checkNotNullParameter(str, "configId");
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.w2(str, false);
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void h2(long j, String str) {
        Intrinsics.checkNotNullParameter(str, "pluginConfigId");
        kg8.e("SettingsAbilityImpl", "[setPluginSize] config:" + str + ", size:" + j, null);
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.p6(j, str);
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void h5(String str) {
        Intrinsics.checkNotNullParameter(str, "applicationName");
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.d0("package_label_un_tips", str);
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void i0(boolean z) {
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.w2("brighten_compare_switch", z);
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void k0(boolean z) {
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.w2("is_support_auto_mosaic", z);
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void k3(int i) {
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.z1(i, "image_editor_save_status");
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void k7(long j) {
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.p6(j, "update_passers_eliminate_show_timestamp");
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void l4(boolean z) {
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.w2("intelligent_editing_recommendation", z);
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void m3() {
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.w2("first_using_image_quality_enhance", false);
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void m7(boolean z) {
        String str;
        if (z) {
            str = "olive_cover_proxdr_plugins_network_install_agreed";
        } else {
            str = "olive_cover_proxdr_plugins_normal_install_agreed";
        }
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.w2(str, true);
        }
    }

    @Override // com.oplus.aiunit.vision.m3a
    public final AutoCloseable n0() {
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void n4(int i) {
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.z1(i, "ai_eliminate_detect_state");
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void o0() {
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.w2("no_more_remind_when_edit_olive_group_photo", true);
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void o3(boolean z) {
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.w2("is_need_download_ai_eliminate", z);
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void o5() {
        Integer d4;
        m7a m7a = this.c;
        int i = 0;
        if (!(m7a == null || (d4 = m7a.d4(0, "request_notification_permission_count_for_recycle")) == null)) {
            i = d4.intValue();
        }
        m7a m7a2 = this.c;
        if (m7a2 != null) {
            m7a2.z1(i + 1, "request_notification_permission_count_for_recycle");
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void p1(String str) {
        Intrinsics.checkNotNullParameter(str, "savePath");
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.d0("eliminate_pen_component_current_component_dir_v2", str);
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void p2() {
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.w2("ai_eliminate_has_used", true);
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void p3(boolean z) {
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.w2("key_cloud_config_data_exposed", z);
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void p4(boolean z) {
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.w2("is_need_download_ai_group_photo", z);
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void p8(boolean z) {
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.w2("is_need_update_passers_eliminate", z);
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void r7() {
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.w2("is_eliminate_all_passerby_used", true);
        }
    }

    @Override // com.oplus.aiunit.vision.fl, com.oplus.aiunit.vision.m3a
    public final void s(z1a z1a, a2a a2a) {
        Intrinsics.checkNotNullParameter(z1a, "abilityBus");
        Intrinsics.checkNotNullParameter(a2a, "abilityConfig");
        super.s(z1a, a2a);
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.close();
        }
        this.c = null;
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void s2(String str) {
        Intrinsics.checkNotNullParameter(str, "json");
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.d0("key_cloud_config_data", str);
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void s4(int i) {
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.z1(i, "olive_cover_proxdr_component_version");
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void s5() {
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.w2("first_using_ai_logo_introduction", false);
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void s7(SensitiveFuncBanItem sensitiveFuncBanItem) {
        boolean z;
        m7a m7a;
        long j;
        int i;
        long j2;
        Intrinsics.checkNotNullParameter(sensitiveFuncBanItem, MapController.ITEM_LAYER_TAG);
        m7a m7a2 = this.c;
        int i2 = 0;
        if (m7a2 != null) {
            z = Intrinsics.areEqual(m7a2.l6("is_region_cn", false), Boolean.FALSE);
        } else {
            z = false;
        }
        if (!z && (m7a = this.c) != null) {
            long j3 = 0;
            Long n7 = m7a.n7(0, sensitiveFuncBanItem.getRefuseTimeConfigId());
            if (n7 != null) {
                j = n7.longValue();
            } else {
                j = 0;
            }
            if (System.currentTimeMillis() > uam.f(j) && j != 0) {
                m7a.z1(0, sensitiveFuncBanItem.getRefuseCountConfigId());
            }
            Integer d4 = m7a.d4(0, sensitiveFuncBanItem.getRefuseCountConfigId());
            if (d4 != null) {
                i2 = d4.intValue();
            }
            int i3 = i2 + 1;
            m7a.z1(i3, sensitiveFuncBanItem.getRefuseCountConfigId());
            m7a.p6(System.currentTimeMillis(), sensitiveFuncBanItem.getRefuseTimeConfigId());
            String bannedTimeConfigId = sensitiveFuncBanItem.getBannedTimeConfigId();
            if (i3 == 50) {
                j2 = System.currentTimeMillis();
                i = ErrorCode.REASON_RD_NONE;
            } else if (i3 != 100) {
                if (i3 == 150) {
                    j2 = System.currentTimeMillis();
                    i = 604800000;
                }
                m7a.p6(j3, bannedTimeConfigId);
            } else {
                j2 = System.currentTimeMillis();
                i = 3600000;
            }
            j3 = ((long) i) + j2;
            m7a.p6(j3, bannedTimeConfigId);
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void s8(boolean z) {
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.w2("global_enabled", z);
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void t3(String str) {
        Intrinsics.checkNotNullParameter(str, "saveFilePath");
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.d0("olive_cover_proxdr_component_current_component_dir", str);
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void t5(long j) {
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.p6(j, "beauty_upgrade_dialog_show_time");
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void t6(long j) {
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.p6(j, "eliminate_refuse_time");
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void u5(boolean z) {
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.w2("is_agree_user_agreement", z);
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void v6(int i) {
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.z1(i, "available_Amount");
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void w4(String str) {
        Intrinsics.checkNotNullParameter(str, MapBundleKey.MapObjKey.OBJ_DIR);
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.d0("external_cache_dir", str);
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void x1() {
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.w2("feature_ai_lighting_recomend_popup_shown", true);
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void x2(boolean z) {
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.w2("local_hdr_switch", z);
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void x4() {
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.w2("no_more_remind_in_photo_edit", true);
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void y0(boolean z) {
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.w2("track_sync_start", z);
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void y4(int i) {
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.z1(i, "cloud_data_version");
        }
    }

    @Override // com.oplus.aiunit.vision.yla
    public final void z2(String str) {
        Intrinsics.checkNotNullParameter(str, "timeZone");
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.d0("time_zone", str);
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
    }
}
