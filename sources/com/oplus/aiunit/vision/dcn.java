package com.oplus.aiunit.vision;

import android.util.Size;
import com.meicam.sdk.NvsVideoClip;
import com.oplus.gallery.photoeditor.editingvvm.olive.edit.engine.timeline.clip.ClipType;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: VideoClip.kt */
/* loaded from: classes10.dex */
public final class dcn extends kc3<NvsVideoClip> {
    public final Size e;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dcn(NvsVideoClip nvsVideoClip, ClipType clipType, String str, Size size, float f) {
        super(nvsVideoClip, clipType, str, f);
        Intrinsics.checkNotNullParameter(nvsVideoClip, "nvsVideoClip");
        Intrinsics.checkNotNullParameter(clipType, "type");
        Intrinsics.checkNotNullParameter(str, "filePath");
        Intrinsics.checkNotNullParameter(size, "size");
        this.e = size;
    }
}
