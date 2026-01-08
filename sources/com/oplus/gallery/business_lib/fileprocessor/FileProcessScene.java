package com.oplus.gallery.business_lib.fileprocessor;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: FileProcessScene.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b*\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,¨\u0006-"}, d2 = {"Lcom/oplus/gallery/business_lib/fileprocessor/FileProcessScene;", "", "sceneName", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getSceneName", "()Ljava/lang/String;", "DOWNLOAD_ORIGIN_SCENE_PHOTO_VIEW", "DOWNLOAD_ORIGIN_SCENE_EDIT", "DOWNLOAD_ORIGIN_SCENE_TRANSFORM_EDIT", "DOWNLOAD_ORIGIN_SCENE_AI_ID_PHOTO_EDIT", "DOWNLOAD_ORIGIN_SCENE_ENHANCE_TEXT_EDIT", "DOWNLOAD_ORIGIN_SCENE_SHARE", "DOWNLOAD_ORIGIN_SCENE_COLLAGE", "DOWNLOAD_ORIGIN_SCENE_FILM", "DOWNLOAD_ORIGIN_SCENE_SINGLE_SELECT", "DOWNLOAD_ORIGIN_SCENE_MULTI_SELECT", "DOWNLOAD_ORIGIN_SCENE_CONTACT_AVATAR", "DOWNLOAD_ORIGIN_SCENE_WALLPAPER", "DOWNLOAD_ORIGIN_SCENE_MOVE_TO_SAFE_BOX", "DOWNLOAD_ORIGIN_SCENE_MOVE_TO_SAFE_BOX_BY_OP_HIDDEN_COLLECTION", "DOWNLOAD_ORIGIN_SCENE_ENTER_SUPER_TEXT_EDIT", "DOWNLOAD_ORIGIN_SCENE_ENTER_PIC_CORRECTION", "DOWNLOAD_ORIGIN_SCENE_PLAY_VIDEO", "DOWNLOAD_ORIGIN_SCENE_MULTIPLE_VIDEO_EDIT", "DOWNLOAD_ORIGIN_SCENE_VIDEO_EDIT", "DOWNLOAD_ORIGIN_SCENE_GET_VIDEO_FRAME", "DOWNLOAD_ORIGIN_SCENE_HDR_TO_SDR", "DOWNLOAD_ORIGIN_SCENE_HEIF_TO_JPEG", "DOWNLOAD_ORIGIN_SCENE_GIF_SYNTHESIS", "DOWNLOAD_ORIGIN_SCENE_ENTER_PRIVACY_WATERMARK_EDIT", "DOWNLOAD_ORIGIN_SCENE_ENTER_IMAGE_QUALITY_ENHANCE_EDIT", "DOWNLOAD_ORIGIN_SCENE_MOVE_TO", "DOWNLOAD_ORIGIN_SCENE_COPY_TO", "DOWNLOAD_ORIGIN_SCENE_GROUP_PHOTO", "DOWNLOAD_ORIGIN_SCENE_OLIVE", "DOWNLOAD_ORIGIN_SCENE_DROP_PICTURE", "DOWNLOAD_ORIGIN_SCENE_AI_REPAIR_DEBLUR", "DOWNLOAD_ORIGIN_SCENE_AI_REPAIR_DEREFLECTION", "DOWNLOAD_ORIGIN_SCENE_PASSERBY_ELIMINATE", "DOWNLOAD_ORIGIN_SCENE_PDF", "DOWNLOAD_ORIGIN_SCENE_TO_OCR_SCANNER", "DOWNLOAD_ORIGIN_SCENE_AI_BEST_TAKE", "DOWNLOAD_ORIGIN_SCENE_AI_LIGHTING", "DOWNLOAD_ORIGIN_SCENE_OLIVE_SLOW_MOTION", "business_lib_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class FileProcessScene extends Enum<FileProcessScene> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ FileProcessScene[] $VALUES;
    private final String sceneName;
    public static final FileProcessScene DOWNLOAD_ORIGIN_SCENE_PHOTO_VIEW = new FileProcessScene("DOWNLOAD_ORIGIN_SCENE_PHOTO_VIEW", 0, "photo_view");
    public static final FileProcessScene DOWNLOAD_ORIGIN_SCENE_EDIT = new FileProcessScene("DOWNLOAD_ORIGIN_SCENE_EDIT", 1, "edit");
    public static final FileProcessScene DOWNLOAD_ORIGIN_SCENE_TRANSFORM_EDIT = new FileProcessScene("DOWNLOAD_ORIGIN_SCENE_TRANSFORM_EDIT", 2, "transform_edit");
    public static final FileProcessScene DOWNLOAD_ORIGIN_SCENE_AI_ID_PHOTO_EDIT = new FileProcessScene("DOWNLOAD_ORIGIN_SCENE_AI_ID_PHOTO_EDIT", 3, "AI_ID_photo_edit");
    public static final FileProcessScene DOWNLOAD_ORIGIN_SCENE_ENHANCE_TEXT_EDIT = new FileProcessScene("DOWNLOAD_ORIGIN_SCENE_ENHANCE_TEXT_EDIT", 4, "enhance_text_edit");
    public static final FileProcessScene DOWNLOAD_ORIGIN_SCENE_SHARE = new FileProcessScene("DOWNLOAD_ORIGIN_SCENE_SHARE", 5, "share");
    public static final FileProcessScene DOWNLOAD_ORIGIN_SCENE_COLLAGE = new FileProcessScene("DOWNLOAD_ORIGIN_SCENE_COLLAGE", 6, "collage");
    public static final FileProcessScene DOWNLOAD_ORIGIN_SCENE_FILM = new FileProcessScene("DOWNLOAD_ORIGIN_SCENE_FILM", 7, "film");
    public static final FileProcessScene DOWNLOAD_ORIGIN_SCENE_SINGLE_SELECT = new FileProcessScene("DOWNLOAD_ORIGIN_SCENE_SINGLE_SELECT", 8, "single_select");
    public static final FileProcessScene DOWNLOAD_ORIGIN_SCENE_MULTI_SELECT = new FileProcessScene("DOWNLOAD_ORIGIN_SCENE_MULTI_SELECT", 9, "multi_select");
    public static final FileProcessScene DOWNLOAD_ORIGIN_SCENE_CONTACT_AVATAR = new FileProcessScene("DOWNLOAD_ORIGIN_SCENE_CONTACT_AVATAR", 10, "contact_avatar");
    public static final FileProcessScene DOWNLOAD_ORIGIN_SCENE_WALLPAPER = new FileProcessScene("DOWNLOAD_ORIGIN_SCENE_WALLPAPER", 11, "wallpaper");
    public static final FileProcessScene DOWNLOAD_ORIGIN_SCENE_MOVE_TO_SAFE_BOX = new FileProcessScene("DOWNLOAD_ORIGIN_SCENE_MOVE_TO_SAFE_BOX", 12, "set_as_private");
    public static final FileProcessScene DOWNLOAD_ORIGIN_SCENE_MOVE_TO_SAFE_BOX_BY_OP_HIDDEN_COLLECTION = new FileProcessScene("DOWNLOAD_ORIGIN_SCENE_MOVE_TO_SAFE_BOX_BY_OP_HIDDEN_COLLECTION", 13, "set_as_private_by_op_hidden_collection");
    public static final FileProcessScene DOWNLOAD_ORIGIN_SCENE_ENTER_SUPER_TEXT_EDIT = new FileProcessScene("DOWNLOAD_ORIGIN_SCENE_ENTER_SUPER_TEXT_EDIT", 14, "enter_super_text_edit");
    public static final FileProcessScene DOWNLOAD_ORIGIN_SCENE_ENTER_PIC_CORRECTION = new FileProcessScene("DOWNLOAD_ORIGIN_SCENE_ENTER_PIC_CORRECTION", 15, "enter_pic_correction");
    public static final FileProcessScene DOWNLOAD_ORIGIN_SCENE_PLAY_VIDEO = new FileProcessScene("DOWNLOAD_ORIGIN_SCENE_PLAY_VIDEO", 16, "play_video");
    public static final FileProcessScene DOWNLOAD_ORIGIN_SCENE_MULTIPLE_VIDEO_EDIT = new FileProcessScene("DOWNLOAD_ORIGIN_SCENE_MULTIPLE_VIDEO_EDIT", 17, "multiple_video_edit");
    public static final FileProcessScene DOWNLOAD_ORIGIN_SCENE_VIDEO_EDIT = new FileProcessScene("DOWNLOAD_ORIGIN_SCENE_VIDEO_EDIT", 18, "video_edit");
    public static final FileProcessScene DOWNLOAD_ORIGIN_SCENE_GET_VIDEO_FRAME = new FileProcessScene("DOWNLOAD_ORIGIN_SCENE_GET_VIDEO_FRAME", 19, "get_video_frame");
    public static final FileProcessScene DOWNLOAD_ORIGIN_SCENE_HDR_TO_SDR = new FileProcessScene("DOWNLOAD_ORIGIN_SCENE_HDR_TO_SDR", 20, "hdr_to_sdr");
    public static final FileProcessScene DOWNLOAD_ORIGIN_SCENE_HEIF_TO_JPEG = new FileProcessScene("DOWNLOAD_ORIGIN_SCENE_HEIF_TO_JPEG", 21, "heif_to_jpeg");
    public static final FileProcessScene DOWNLOAD_ORIGIN_SCENE_GIF_SYNTHESIS = new FileProcessScene("DOWNLOAD_ORIGIN_SCENE_GIF_SYNTHESIS", 22, "gif_synthesis");
    public static final FileProcessScene DOWNLOAD_ORIGIN_SCENE_ENTER_PRIVACY_WATERMARK_EDIT = new FileProcessScene("DOWNLOAD_ORIGIN_SCENE_ENTER_PRIVACY_WATERMARK_EDIT", 23, "enter_privacy_watermark_edit");
    public static final FileProcessScene DOWNLOAD_ORIGIN_SCENE_ENTER_IMAGE_QUALITY_ENHANCE_EDIT = new FileProcessScene("DOWNLOAD_ORIGIN_SCENE_ENTER_IMAGE_QUALITY_ENHANCE_EDIT", 24, "enter_image_quality_enhance_edit");
    public static final FileProcessScene DOWNLOAD_ORIGIN_SCENE_MOVE_TO = new FileProcessScene("DOWNLOAD_ORIGIN_SCENE_MOVE_TO", 25, "move_to");
    public static final FileProcessScene DOWNLOAD_ORIGIN_SCENE_COPY_TO = new FileProcessScene("DOWNLOAD_ORIGIN_SCENE_COPY_TO", 26, "copy_to");
    public static final FileProcessScene DOWNLOAD_ORIGIN_SCENE_GROUP_PHOTO = new FileProcessScene("DOWNLOAD_ORIGIN_SCENE_GROUP_PHOTO", 27, "group_photo");
    public static final FileProcessScene DOWNLOAD_ORIGIN_SCENE_OLIVE = new FileProcessScene("DOWNLOAD_ORIGIN_SCENE_OLIVE", 28, "olive");
    public static final FileProcessScene DOWNLOAD_ORIGIN_SCENE_DROP_PICTURE = new FileProcessScene("DOWNLOAD_ORIGIN_SCENE_DROP_PICTURE", 29, "drop_picture");
    public static final FileProcessScene DOWNLOAD_ORIGIN_SCENE_AI_REPAIR_DEBLUR = new FileProcessScene("DOWNLOAD_ORIGIN_SCENE_AI_REPAIR_DEBLUR", 30, "ai_repair_deblur");
    public static final FileProcessScene DOWNLOAD_ORIGIN_SCENE_AI_REPAIR_DEREFLECTION = new FileProcessScene("DOWNLOAD_ORIGIN_SCENE_AI_REPAIR_DEREFLECTION", 31, "ai_repair_dereflection");
    public static final FileProcessScene DOWNLOAD_ORIGIN_SCENE_PASSERBY_ELIMINATE = new FileProcessScene("DOWNLOAD_ORIGIN_SCENE_PASSERBY_ELIMINATE", 32, "passerby_eliminate");
    public static final FileProcessScene DOWNLOAD_ORIGIN_SCENE_PDF = new FileProcessScene("DOWNLOAD_ORIGIN_SCENE_PDF", 33, "pdf");
    public static final FileProcessScene DOWNLOAD_ORIGIN_SCENE_TO_OCR_SCANNER = new FileProcessScene("DOWNLOAD_ORIGIN_SCENE_TO_OCR_SCANNER", 34, "to_orc_scanner");
    public static final FileProcessScene DOWNLOAD_ORIGIN_SCENE_AI_BEST_TAKE = new FileProcessScene("DOWNLOAD_ORIGIN_SCENE_AI_BEST_TAKE", 35, "ai_best_take");
    public static final FileProcessScene DOWNLOAD_ORIGIN_SCENE_AI_LIGHTING = new FileProcessScene("DOWNLOAD_ORIGIN_SCENE_AI_LIGHTING", 36, "ai_lighting");
    public static final FileProcessScene DOWNLOAD_ORIGIN_SCENE_OLIVE_SLOW_MOTION = new FileProcessScene("DOWNLOAD_ORIGIN_SCENE_OLIVE_SLOW_MOTION", 37, "olive_slow_motion");

    private static final /* synthetic */ FileProcessScene[] $values() {
        return new FileProcessScene[]{DOWNLOAD_ORIGIN_SCENE_PHOTO_VIEW, DOWNLOAD_ORIGIN_SCENE_EDIT, DOWNLOAD_ORIGIN_SCENE_TRANSFORM_EDIT, DOWNLOAD_ORIGIN_SCENE_AI_ID_PHOTO_EDIT, DOWNLOAD_ORIGIN_SCENE_ENHANCE_TEXT_EDIT, DOWNLOAD_ORIGIN_SCENE_SHARE, DOWNLOAD_ORIGIN_SCENE_COLLAGE, DOWNLOAD_ORIGIN_SCENE_FILM, DOWNLOAD_ORIGIN_SCENE_SINGLE_SELECT, DOWNLOAD_ORIGIN_SCENE_MULTI_SELECT, DOWNLOAD_ORIGIN_SCENE_CONTACT_AVATAR, DOWNLOAD_ORIGIN_SCENE_WALLPAPER, DOWNLOAD_ORIGIN_SCENE_MOVE_TO_SAFE_BOX, DOWNLOAD_ORIGIN_SCENE_MOVE_TO_SAFE_BOX_BY_OP_HIDDEN_COLLECTION, DOWNLOAD_ORIGIN_SCENE_ENTER_SUPER_TEXT_EDIT, DOWNLOAD_ORIGIN_SCENE_ENTER_PIC_CORRECTION, DOWNLOAD_ORIGIN_SCENE_PLAY_VIDEO, DOWNLOAD_ORIGIN_SCENE_MULTIPLE_VIDEO_EDIT, DOWNLOAD_ORIGIN_SCENE_VIDEO_EDIT, DOWNLOAD_ORIGIN_SCENE_GET_VIDEO_FRAME, DOWNLOAD_ORIGIN_SCENE_HDR_TO_SDR, DOWNLOAD_ORIGIN_SCENE_HEIF_TO_JPEG, DOWNLOAD_ORIGIN_SCENE_GIF_SYNTHESIS, DOWNLOAD_ORIGIN_SCENE_ENTER_PRIVACY_WATERMARK_EDIT, DOWNLOAD_ORIGIN_SCENE_ENTER_IMAGE_QUALITY_ENHANCE_EDIT, DOWNLOAD_ORIGIN_SCENE_MOVE_TO, DOWNLOAD_ORIGIN_SCENE_COPY_TO, DOWNLOAD_ORIGIN_SCENE_GROUP_PHOTO, DOWNLOAD_ORIGIN_SCENE_OLIVE, DOWNLOAD_ORIGIN_SCENE_DROP_PICTURE, DOWNLOAD_ORIGIN_SCENE_AI_REPAIR_DEBLUR, DOWNLOAD_ORIGIN_SCENE_AI_REPAIR_DEREFLECTION, DOWNLOAD_ORIGIN_SCENE_PASSERBY_ELIMINATE, DOWNLOAD_ORIGIN_SCENE_PDF, DOWNLOAD_ORIGIN_SCENE_TO_OCR_SCANNER, DOWNLOAD_ORIGIN_SCENE_AI_BEST_TAKE, DOWNLOAD_ORIGIN_SCENE_AI_LIGHTING, DOWNLOAD_ORIGIN_SCENE_OLIVE_SLOW_MOTION};
    }

    static {
        FileProcessScene[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private FileProcessScene(String str, int i, String str2) {
        this.sceneName = str2;
    }

    public static EnumEntries<FileProcessScene> getEntries() {
        return $ENTRIES;
    }

    public static FileProcessScene valueOf(String str) {
        return (FileProcessScene) Enum.valueOf(FileProcessScene.class, str);
    }

    public static FileProcessScene[] values() {
        return (FileProcessScene[]) $VALUES.clone();
    }

    public final String getSceneName() {
        return this.sceneName;
    }
}
