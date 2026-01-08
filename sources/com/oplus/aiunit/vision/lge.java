package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import com.oplus.gallery.videoeditorpage.R$string;
import com.oplus.gallery.videoeditorpage.video.business.output.OperationType;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OperationTipsConfig.kt */
/* loaded from: classes11.dex */
public final class lge {
    public static final ArrayList<OperationType> b = CollectionsKt.arrayListOf(OperationType.FILTER_DELETE, OperationType.FILTER_EDIT, OperationType.FILTER_ADD, OperationType.FILTER_COPY);

    /* renamed from: a  reason: collision with root package name */
    public final LinkedHashMap f6757a;

    public lge(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Resources resources = context.getResources();
        OperationType operationType = OperationType.IMPORT_CLIP;
        Intrinsics.checkNotNull(resources);
        linkedHashMap.put(operationType, a(R$string.videoeditor_import_clip, resources));
        linkedHashMap.put(OperationType.SORT, a(R$string.videoeditor_text_menu_sort, resources));
        linkedHashMap.put(OperationType.TRANSITION_SETTING, a(R$string.videoeditor_setting_transition, resources));
        linkedHashMap.put(OperationType.SILENCE, a(R$string.videoeditor_mute, resources));
        linkedHashMap.put(OperationType.ORIGINAL_AUDIO, a(R$string.videoeditor_text_music_icon_original, resources));
        linkedHashMap.put(OperationType.COVER, a(R$string.videoeditor_set_cover, resources));
        linkedHashMap.put(OperationType.CLIP_REPLACE, a(R$string.videoeditor_clip_replace, resources));
        linkedHashMap.put(OperationType.ROTATION, a(R$string.videoeditor_editor_text_rotate, resources));
        linkedHashMap.put(OperationType.CLIP_SEGMENT, a(R$string.videoeditor_clip_segment, resources));
        linkedHashMap.put(OperationType.DELETE_MATERIAL, a(R$string.videoeditor_delete_material, resources));
        linkedHashMap.put(OperationType.TAILOR, a(R$string.videoeditor_text_editor_init_trim, resources));
        linkedHashMap.put(OperationType.CANVAS_DRAG, a(R$string.videoeditor_canvas_drag, resources));
        linkedHashMap.put(OperationType.CANVAS_ROTATE_ZOOM, a(R$string.videoeditor_canvas_rotate_zoom, resources));
        linkedHashMap.put(OperationType.TRANSFORM, a(R$string.videoeditor_video_tailor, resources));
        linkedHashMap.put(OperationType.SPEEDER, a(R$string.videoeditor_change_speed, resources));
        linkedHashMap.put(OperationType.MUSIC_ADD, a(R$string.videoeditor_text_add_music, resources));
        linkedHashMap.put(OperationType.MUSIC_CUT, a(R$string.videoeditor_cut_music, resources));
        linkedHashMap.put(OperationType.MUSIC_DELETE, a(R$string.videoeditor_delete_music, resources));
        linkedHashMap.put(OperationType.MUSIC_VOLUME, a(R$string.videoeditor_volume_adjust, resources));
        linkedHashMap.put(OperationType.MUSIC_TRIM, a(R$string.videoeditor_music_trim, resources));
        linkedHashMap.put(OperationType.MUSIC_FADE, a(R$string.videoeditor_fade, resources));
        linkedHashMap.put(OperationType.MUSIC_BEAT, a(R$string.videoeditor_music_point, resources));
        linkedHashMap.put(OperationType.CAPTION_ADD, a(R$string.videoeditor_text_add_caption, resources));
        linkedHashMap.put(OperationType.CAPTION_UPDATE, a(R$string.videoeditor_text_adjust, resources));
        linkedHashMap.put(OperationType.ADJUST, a(R$string.videoeditor_adjust, resources));
        OperationType operationType2 = OperationType.FILTER_ADD;
        int i = R$string.videoeditor_undo_filter_effect;
        int i2 = R$string.videoeditor_redo_filter_effect;
        String string = resources.getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = resources.getString(i2);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        linkedHashMap.put(operationType2, new Pair(string, string2));
        OperationType operationType3 = OperationType.FILTER_EDIT;
        int i3 = R$string.videoeditor_undo_filter_effect_strength;
        int i4 = R$string.videoeditor_redo_filter_effect_strength;
        String string3 = resources.getString(i3);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        String string4 = resources.getString(i4);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        linkedHashMap.put(operationType3, new Pair(string3, string4));
        OperationType operationType4 = OperationType.FILTER_DELETE;
        int i5 = R$string.videoeditor_filter_adjust;
        linkedHashMap.put(operationType4, a(i5, resources));
        linkedHashMap.put(OperationType.FILTER_COPY, a(i5, resources));
        linkedHashMap.put(OperationType.CANVAS_ADJUST, a(R$string.videoeditor_canvas_adjust, resources));
        linkedHashMap.put(OperationType.APPLY_ALL, a(R$string.videoeditor_bottom_title_chip_text, resources));
        linkedHashMap.put(OperationType.REPLACE, a(R$string.videoeditor_ai_extract_replace, resources));
        this.f6757a = linkedHashMap;
    }

    public static Pair a(int i, Resources resources) {
        String string = resources.getString(i);
        return new Pair(resources.getString(R$string.videoeditor_undo_effect, string), resources.getString(R$string.videoeditor_redo_effect, string));
    }
}
