package com.oplus.gallery.basebiz.uiflowinterceptor.aiunit;

import com.oplus.aiunit.core.data.DetectName;
import com.oplus.aiunit.core.data.SceneName;
import com.oplus.aiunit.filllight.client.CloudFillLightClient;
import com.oplus.aiunit.open.aiface.plugin.AIFaceConstant;
import com.oplus.aiunit.open.aipets.plugin.AIPetsConstant;
import com.oplus.aiunit.vision.ai;
import com.oplus.aiunit.vision.jg5;
import com.oplus.aiunit.vision.nfj;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: AIUnitModelDownloadInterceptor.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u001b\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001c¨\u0006\u001d"}, d2 = {"Lcom/oplus/gallery/basebiz/uiflowinterceptor/aiunit/AIUnitPlugin;", "", "Lcom/oplus/aiunit/vision/ai;", "downloadPlugin", "Lcom/oplus/aiunit/vision/ai;", "getDownloadPlugin", "()Lcom/oplus/aiunit/vision/ai;", "<init>", "(Ljava/lang/String;ILcom/oplus/aiunit/vision/ai;)V", "INTELLI_FUNC", "RM_AI_DEBLUR_LOCAL", "AI_DEBLUR", "AI_DEREFLECTION", "AI_GRAFFITI", "AI_COMPOSITION", "AI_LIGHTING", "AI_BEST_TAKE", "IMAGE_QUALITY_ENHANCE", "AUTO_MOSAIC", "AI_DEGLARE", "ANDES_SEARCH", "TRAVEL_COVER_SELECT", "AI_PETS", "AI_CAPTION", "OLIVE_SLOW_MOTION", "STUDY_ALBUM", "AI_POPOUT", "HEALTH_CLASSIFY", "AUTO_CORRECTION", "basebiz_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class AIUnitPlugin extends Enum<AIUnitPlugin> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AIUnitPlugin[] $VALUES;
    private final ai downloadPlugin;
    public static final AIUnitPlugin INTELLI_FUNC = new AIUnitPlugin("INTELLI_FUNC", 0, jg5.a.a(DetectName.VISION_IMAGE_DEFECT_RECOGNITION));
    public static final AIUnitPlugin RM_AI_DEBLUR_LOCAL = new AIUnitPlugin("RM_AI_DEBLUR_LOCAL", 1, jg5.a.a(com.oplus.aiunit.meowai.detector.DetectName.VISION_IMAGE_SHARPEN));
    public static final AIUnitPlugin AI_DEBLUR = new AIUnitPlugin("AI_DEBLUR", 2, jg5.a.a(DetectName.VISION_IMAGE_DEBLUR, DetectName.VISION_IMAGE_IMPLICIT_WATER_MASK));
    public static final AIUnitPlugin AI_DEREFLECTION = new AIUnitPlugin("AI_DEREFLECTION", 3, jg5.a.a(DetectName.VISION_IMAGE_DEREFLECTION, DetectName.VISION_IMAGE_IMPLICIT_WATER_MASK));
    public static final AIUnitPlugin AI_GRAFFITI = new AIUnitPlugin("AI_GRAFFITI", 4, jg5.a.a(com.oplus.aiunit.meowai.detector.DetectName.CLOUD_IMAGE_AI_GRAFFITI, DetectName.VISION_IMAGE_IMPLICIT_WATER_MASK));
    public static final AIUnitPlugin AI_COMPOSITION = new AIUnitPlugin("AI_COMPOSITION", 5, jg5.a.a(DetectName.VISION_IMAGE_AI_COMPOSITION));
    public static final AIUnitPlugin AI_LIGHTING = new AIUnitPlugin("AI_LIGHTING", 6, jg5.a.a(CloudFillLightClient.DETECTOR_NAME_KEY));
    public static final AIUnitPlugin AI_BEST_TAKE = new AIUnitPlugin("AI_BEST_TAKE", 7, jg5.a.a(AIFaceConstant.DETECT_NAME));
    public static final AIUnitPlugin IMAGE_QUALITY_ENHANCE = new AIUnitPlugin("IMAGE_QUALITY_ENHANCE", 8, new nfj(SceneName.CLOUD_PICTURE_QUALITY_ENHANCEMENT));
    public static final AIUnitPlugin AUTO_MOSAIC = new AIUnitPlugin("AUTO_MOSAIC", 9, new nfj(SceneName.AI_PRIVACY_MOSAIC));
    public static final AIUnitPlugin AI_DEGLARE = new AIUnitPlugin("AI_DEGLARE", 10, jg5.a.a(com.oplus.aiunit.meowai.detector.DetectName.CLOUD_IMAGE_DEGLARE, DetectName.VISION_IMAGE_IMPLICIT_WATER_MASK));
    public static final AIUnitPlugin ANDES_SEARCH = new AIUnitPlugin("ANDES_SEARCH", 11, new nfj("gallery_search"));
    public static final AIUnitPlugin TRAVEL_COVER_SELECT = new AIUnitPlugin("TRAVEL_COVER_SELECT", 12, new nfj("travel_album"));
    public static final AIUnitPlugin AI_PETS = new AIUnitPlugin("AI_PETS", 13, new nfj(AIPetsConstant.DETECT_NAME));
    public static final AIUnitPlugin AI_CAPTION = new AIUnitPlugin("AI_CAPTION", 14, new nfj("ai_caption"));
    public static final AIUnitPlugin OLIVE_SLOW_MOTION = new AIUnitPlugin("OLIVE_SLOW_MOTION", 15, jg5.a.a("cloud_slow_motion"));
    public static final AIUnitPlugin STUDY_ALBUM = new AIUnitPlugin("STUDY_ALBUM", 16, new nfj("study_album"));
    public static final AIUnitPlugin AI_POPOUT = new AIUnitPlugin("AI_POPOUT", 17, jg5.a.a("cloud_break_frame"));
    public static final AIUnitPlugin HEALTH_CLASSIFY = new AIUnitPlugin("HEALTH_CLASSIFY", 18, new nfj("health_file_classify"));
    public static final AIUnitPlugin AUTO_CORRECTION = new AIUnitPlugin("AUTO_CORRECTION", 19, jg5.a.a(DetectName.VISION_IMAGE_AUTO_CORRECTION));

    private static final /* synthetic */ AIUnitPlugin[] $values() {
        return new AIUnitPlugin[]{INTELLI_FUNC, RM_AI_DEBLUR_LOCAL, AI_DEBLUR, AI_DEREFLECTION, AI_GRAFFITI, AI_COMPOSITION, AI_LIGHTING, AI_BEST_TAKE, IMAGE_QUALITY_ENHANCE, AUTO_MOSAIC, AI_DEGLARE, ANDES_SEARCH, TRAVEL_COVER_SELECT, AI_PETS, AI_CAPTION, OLIVE_SLOW_MOTION, STUDY_ALBUM, AI_POPOUT, HEALTH_CLASSIFY, AUTO_CORRECTION};
    }

    static {
        AIUnitPlugin[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private AIUnitPlugin(String str, int i, ai aiVar) {
        this.downloadPlugin = aiVar;
    }

    public static EnumEntries<AIUnitPlugin> getEntries() {
        return $ENTRIES;
    }

    public static AIUnitPlugin valueOf(String str) {
        return (AIUnitPlugin) Enum.valueOf(AIUnitPlugin.class, str);
    }

    public static AIUnitPlugin[] values() {
        return (AIUnitPlugin[]) $VALUES.clone();
    }

    public final ai getDownloadPlugin() {
        return this.downloadPlugin;
    }
}
