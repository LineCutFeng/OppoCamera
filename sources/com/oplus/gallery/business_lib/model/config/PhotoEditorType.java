package com.oplus.gallery.business_lib.model.config;

/* loaded from: classes8.dex */
public enum PhotoEditorType {
    NORMAL("oplus.normal"),
    TRANSFORM("oplus.transform"),
    ENHANCE_TEXT("oplus.enhance_text"),
    AI_ID_PHOTO("oplus.aiidphoto"),
    SUPER_TEXT("oplus.super_text"),
    PORTRAIT_BLUR("oplus.portrait_blur"),
    GIF_SYNTHESIS("oplus.gif_synthesis"),
    PRIVACY_WATERMARK("oplus.privacy_watermark"),
    IMAGE_QUALITY_ENHANCE("oplus.image_quality_enhance"),
    GROUP_PHOTO("oplus.group_photo"),
    AI_ELIMINATE("oplus.ai_eliminate"),
    PASSERBY_ELIMINATE("oplus_passerby_eliminate"),
    AI_REPAIR_DEBLUR("oplus.ai_repair.deblur"),
    AI_REPAIR_DEREFLECTION("oplus.ai_repair.dereflection"),
    AI_COMPOSITION("oplus.ai_composition"),
    DROP_PICTURE("oplus.drop_picture"),
    AI_SCENERY("oplus.ai_scenery"),
    WATERMARK_CAMERA("oplus.watermark.camera"),
    AI_BESTTAKE("oplus.ai_besttake"),
    AI_LIGHTING("oplus.ai_lighting"),
    EXPORT_OLIVE("oplus.export_olive"),
    OLIVE_SLOW_MOTION("oplus.olive_slow_motion");
    
    private final String mTag;

    PhotoEditorType(String str) {
        this.mTag = str;
    }

    public static boolean isAiIDPhotoEditor(String str) {
        return AI_ID_PHOTO.mTag.equals(str);
    }

    public static boolean isDropPictureEditor(String str) {
        return DROP_PICTURE.mTag.equals(str);
    }

    public static boolean isEnhanceTextEditor(String str) {
        return ENHANCE_TEXT.mTag.equals(str);
    }

    public static boolean isGifSynthesisEditor(String str) {
        return GIF_SYNTHESIS.mTag.equals(str);
    }

    public static boolean isGroupPhotoEditor(String str) {
        return GROUP_PHOTO.mTag.equals(str);
    }

    public static boolean isPortraitBlurEditor(String str) {
        return PORTRAIT_BLUR.mTag.equals(str);
    }

    public static boolean isPrivacyWatermarkEditor(String str) {
        return PRIVACY_WATERMARK.mTag.equals(str);
    }

    public static boolean isSuperTextEditor(String str) {
        return SUPER_TEXT.mTag.equals(str);
    }

    public static boolean isTransformEditor(String str) {
        return TRANSFORM.mTag.equals(str);
    }

    public String getTag() {
        return this.mTag;
    }
}
