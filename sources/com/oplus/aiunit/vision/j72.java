package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.core.data.DetectName;
import com.oplus.aiunit.core.data.SceneName;
import com.oplus.aiunit.filllight.client.CloudFillLightClient;
import com.oplus.aiunit.open.aiface.plugin.AIFaceConstant;
import com.oplus.aiunit.open.aipets.plugin.AIPetsConstant;
import com.oplus.aiunit.toolkits.AISettings;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: BlockingConfigWriter.kt */
@SourceDebugExtension({"SMAP\nBlockingConfigWriter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BlockingConfigWriter.kt\ncom/oplus/gallery/framework/abilities/config/configWriter/BlockingConfigWriter\n+ 2 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,306:1\n988#2:307\n1017#2,3:308\n1020#2,3:318\n372#3,7:311\n1855#4:321\n1855#4,2:322\n1856#4:324\n*S KotlinDebug\n*F\n+ 1 BlockingConfigWriter.kt\ncom/oplus/gallery/framework/abilities/config/configWriter/BlockingConfigWriter\n*L\n216#1:307\n216#1:308,3\n216#1:318,3\n216#1:311,7\n218#1:321\n220#1:322,2\n218#1:324\n*E\n"})
/* loaded from: classes9.dex */
public final class j72 {

    /* renamed from: a  reason: collision with root package name */
    public final Context f5786a;
    public final m7a b;
    public final List<k7a<?>> c = CollectionsKt.listOf((Object[]) new k7a[]{new zg(), new fi(), new dm4(), new px2()});
    public final Lazy d = LazyKt.lazy(new a(this));
    public final Lazy e = LazyKt.lazy(new b(this));

    /* compiled from: BlockingConfigWriter.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<List<? extends yp4<? extends Object>>> {
        final /* synthetic */ j72 this$0;

        /* compiled from: BlockingConfigWriter.kt */
        /* renamed from: com.oplus.aiunit.vision.j72$a$a  reason: collision with other inner class name */
        /* loaded from: classes9.dex */
        public static final class C0268a extends Lambda implements Function1<Context, Boolean> {
            public static final C0268a INSTANCE = new C0268a();

            public C0268a() {
                super(1);
            }

            public final Boolean invoke(Context context) {
                Intrinsics.checkNotNullParameter(context, "it");
                return Boolean.valueOf(AISettings.isPrivacyAvailable(context));
            }
        }

        /* compiled from: BlockingConfigWriter.kt */
        /* loaded from: classes9.dex */
        public static final class b extends Lambda implements Function1<Context, Boolean> {
            public static final b INSTANCE = new b();

            public b() {
                super(1);
            }

            public final Boolean invoke(Context context) {
                Intrinsics.checkNotNullParameter(context, "it");
                return Boolean.valueOf(AISettings.getAuthorizeStatus(context, "aigc_sdinpainting") != 0);
            }
        }

        /* compiled from: BlockingConfigWriter.kt */
        /* loaded from: classes9.dex */
        public static final class c extends Lambda implements Function1<Context, Boolean> {
            public static final c INSTANCE = new c();

            public c() {
                super(1);
            }

            public final Boolean invoke(Context context) {
                Intrinsics.checkNotNullParameter(context, "it");
                return Boolean.valueOf(AISettings.getAuthorizeStatus(context, DetectName.VISION_IMAGE_DEBLUR) != 0);
            }
        }

        /* compiled from: BlockingConfigWriter.kt */
        /* loaded from: classes9.dex */
        public static final class d extends Lambda implements Function1<Context, Boolean> {
            public static final d INSTANCE = new d();

            public d() {
                super(1);
            }

            public final Boolean invoke(Context context) {
                Intrinsics.checkNotNullParameter(context, "it");
                return Boolean.valueOf(AISettings.getAuthorizeStatus(context, DetectName.VISION_IMAGE_QUALITY_ENHANCEMENT) != 0);
            }
        }

        /* compiled from: BlockingConfigWriter.kt */
        /* loaded from: classes9.dex */
        public static final class e extends Lambda implements Function1<Context, Boolean> {
            final /* synthetic */ j72 this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public e(j72 j72) {
                super(1);
                this.this$0 = j72;
            }

            public final Boolean invoke(Context context) {
                Intrinsics.checkNotNullParameter(context, "it");
                boolean z = false;
                Boolean l6 = this.this$0.b.l6("get_super_text_v2_supported_suspend", false);
                if (l6 != null) {
                    z = l6.booleanValue();
                }
                return Boolean.valueOf(z);
            }
        }

        /* compiled from: BlockingConfigWriter.kt */
        /* loaded from: classes9.dex */
        public static final class f extends Lambda implements Function1<Context, Boolean> {
            final /* synthetic */ j72 this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public f(j72 j72) {
                super(1);
                this.this$0 = j72;
            }

            public final Boolean invoke(Context context) {
                Intrinsics.checkNotNullParameter(context, "it");
                boolean z = false;
                Boolean l6 = this.this$0.b.l6("get_super_text_v1_ocr_supported_suspend", false);
                if (l6 != null) {
                    z = l6.booleanValue();
                }
                return Boolean.valueOf(z);
            }
        }

        /* compiled from: BlockingConfigWriter.kt */
        /* loaded from: classes9.dex */
        public static final class g extends Lambda implements Function1<Context, Boolean> {
            final /* synthetic */ j72 this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public g(j72 j72) {
                super(1);
                this.this$0 = j72;
            }

            public final Boolean invoke(Context context) {
                Intrinsics.checkNotNullParameter(context, "it");
                boolean z = false;
                Boolean l6 = this.this$0.b.l6("get_media_store_camera_quick_uri", false);
                if (l6 != null) {
                    z = l6.booleanValue();
                }
                return Boolean.valueOf(z);
            }
        }

        /* compiled from: BlockingConfigWriter.kt */
        /* loaded from: classes9.dex */
        public static final class h extends Lambda implements Function1<Context, Boolean> {
            final /* synthetic */ j72 this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public h(j72 j72) {
                super(1);
                this.this$0 = j72;
            }

            public final Boolean invoke(Context context) {
                Intrinsics.checkNotNullParameter(context, "it");
                long lastProvisionTimestamp = AISettings.getLastProvisionTimestamp(this.this$0.f5786a);
                db1.a("[CommonConfig] lastProvisionTimestamp:", lastProvisionTimestamp, "BlockingConfigWriter", null);
                return Boolean.valueOf(lastProvisionTimestamp != -1);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(j72 j72) {
            super(0);
            this.this$0 = j72;
        }

        /* Return type fixed from 'java.util.List<com.oplus.aiunit.vision.yp4<? extends java.lang.Object>>' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public final List<? extends yp4<? extends Object>> invoke() {
            return CollectionsKt.listOf((Object[]) new yp4[]{new ii("is_support_ai_eliminate_segmentation", "aigc_segmentation"), new ii("is_support_ai_eliminate_inpainting", "aigc_sdinpainting"), new ii("is_support_passers_eliminate", DetectName.VISION_IMAGE_PASSERBY_RECOGNITION), new ii("is_support_ai_emplicit_watermark", DetectName.VISION_IMAGE_IMPLICIT_WATER_MASK), new kg5("ai_eliminate_inpainting_state", "aigc_sdinpainting"), new kg5("ai_eliminate_detect_state", "aigc_segmentation"), new kg5("ai_repair_de_reflection_detect_state", DetectName.VISION_IMAGE_DEREFLECTION), new kg5("ai_repair_de_blur_detect_state", DetectName.VISION_IMAGE_DEBLUR), new kg5("ai_lighting_detect_state", CloudFillLightClient.DETECTOR_NAME_KEY), new kg5("slow_motion_detect_state", "cloud_slow_motion"), new kg5("ai_composition_detect_state", DetectName.VISION_IMAGE_AI_COMPOSITION), new kg5("ai_best_take_detect_state", AIFaceConstant.DETECT_NAME), new kg5("ai_popout_detect_state", "cloud_break_frame"), new kg5("image_quality_enhance_detect_state", DetectName.VISION_IMAGE_QUALITY_ENHANCEMENT), new kg5("flaw_recognize_detect_state", DetectName.VISION_IMAGE_DEFECT_RECOGNITION), new kg5("passerby_eliminate_detect_state", DetectName.VISION_IMAGE_PASSERBY_RECOGNITION), new kg5("auto_correction_detect_state", DetectName.VISION_IMAGE_AUTO_CORRECTION), new au5("is_need_download_ai_eliminate", SceneName.CLOUD_AI_REMOVE), new au5("is_need_download_passerby_eliminate", SceneName.AI_INTERACT_SEGMENT), new au5("is_need_download_image_quality_enhance", SceneName.CLOUD_PICTURE_QUALITY_ENHANCEMENT), new au5("is_need_download_image_composition", SceneName.CLOUD_PICTURE_AI_COMPOSITION), new au5("is_need_download_ai_lighting", CloudFillLightClient.DETECTOR_NAME_KEY), new w5n("is_need_update_passers_eliminate", SceneName.AI_INTERACT_SEGMENT), new w5n("is_need_update_ai_eliminate", SceneName.CLOUD_AI_REMOVE), new w5n("is_need_update_auto_mosaic_model", SceneName.AI_PRIVACY_MOSAIC), new w5n("is_need_update_image_quality_enhance", SceneName.CLOUD_PICTURE_QUALITY_ENHANCEMENT), new w5n("is_need_update_image_composition", SceneName.CLOUD_PICTURE_AI_COMPOSITION), new kfj("flaw_recognize_download_state", SceneName.CLOUD_PICTURE_DEFECT_RECOGNITION), new kfj("ai_dereflection_download_state", SceneName.CLOUD_PICTURE_DEREFLECTION), new kfj("ai_de_blur_download_state", SceneName.CLOUD_PICTURE_DEBLUR), new kfj("rm_ai_de_blur_download_state", com.oplus.aiunit.meowai.detector.DetectName.VISION_IMAGE_SHARPEN), new kfj("ai_graffiti_download_state", com.oplus.aiunit.meowai.detector.DetectName.CLOUD_IMAGE_AI_GRAFFITI), new kfj("ai_composition_download_state", SceneName.CLOUD_PICTURE_AI_COMPOSITION), new kfj("clip_and_text_embedding_plugin_search_download_state", "gallery_search"), new kfj("flash_pic_select_plugin_search_download_state", "flash_pic_select"), new kfj("ai_pets_plugin_download_state", AIPetsConstant.DETECT_NAME), new kfj("health_classify_plugin_search_download_state", "health_file_classify"), new kfj("ai_caption_plugin_download_state", "ai_caption"), new kfj("study_classify_plugin_search_download_state", "study_album"), new kfj("ai_lighting_download_state", CloudFillLightClient.DETECTOR_NAME_KEY), new kfj("slow_motion_download_state", "cloud_slow_motion"), new eg5("ai_best_take_download_state", AIFaceConstant.DETECT_NAME), new eg5("auto_correction_download_state", DetectName.VISION_IMAGE_AUTO_CORRECTION), new eg5("ai_popout_download_state", "cloud_break_frame"), new kfj("ai_deglare_download_state", com.oplus.aiunit.meowai.detector.DetectName.CLOUD_IMAGE_DEGLARE), new cm4("is_agree_ai_unit_privacy", C0268a.INSTANCE), new cm4("is_ai_eliminate_authorized", b.INSTANCE), new cm4("is_ai_repair_authorized", c.INSTANCE), new cm4("is_image_quality_enhance_authorized", d.INSTANCE), new cm4("feature_is_support_super_text_v2", new e(this.this$0)), new cm4("feature_is_support_super_text_v1_ocr", new f(this.this$0)), new cm4("is_support_media_store_camera_quick_uri", new g(this.this$0)), new cm4("is_aiunit_config_available", new h(this.this$0)), new nx2()});
        }
    }

    /* compiled from: BlockingConfigWriter.kt */
    @SourceDebugExtension({"SMAP\nBlockingConfigWriter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BlockingConfigWriter.kt\ncom/oplus/gallery/framework/abilities/config/configWriter/BlockingConfigWriter$configMap$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,306:1\n1855#2,2:307\n*S KotlinDebug\n*F\n+ 1 BlockingConfigWriter.kt\ncom/oplus/gallery/framework/abilities/config/configWriter/BlockingConfigWriter$configMap$2\n*L\n205#1:307,2\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<HashMap<String, yp4<?>>> {
        final /* synthetic */ j72 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(j72 j72) {
            super(0);
            this.this$0 = j72;
        }

        @Override // kotlin.jvm.functions.Function0
        public final HashMap<String, yp4<?>> invoke() {
            HashMap<String, yp4<?>> hashMap = new HashMap<>();
            for (yp4<?> yp4 : (List) this.this$0.d.getValue()) {
                hashMap.put(yp4.getConfigName(), yp4);
            }
            return hashMap;
        }
    }

    public j72(Context context, m7a m7a) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(m7a, "configAbility");
        this.f5786a = context;
        this.b = m7a;
    }
}
