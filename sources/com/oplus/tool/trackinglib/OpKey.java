package com.oplus.tool.trackinglib;

import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.opmerge.OpMergeEffect;
import kotlin.Metadata;

/* compiled from: OpTracker.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lcom/oplus/tool/trackinglib/OpKey;", "", "key", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "OP", "OP_TIME", "OP_PATH", "DIR_PATH", "TGT_DIR_PATH", "ALL_NUM", "IMAGE_NUM", "AUDIO_NUM", "VIDEO_NUM", "trackinglib_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes4.dex */
public enum OpKey {
    OP(OpMergeEffect.EFFECT_NAME),
    OP_TIME("op_time"),
    OP_PATH("op_path"),
    DIR_PATH("dir_path"),
    TGT_DIR_PATH("tgt_dir_path"),
    ALL_NUM("all_num"),
    IMAGE_NUM("image_num"),
    AUDIO_NUM("audio_num"),
    VIDEO_NUM("video_num");
    
    private final String key;

    OpKey(String str) {
        this.key = str;
    }

    public final String getKey() {
        return this.key;
    }
}
