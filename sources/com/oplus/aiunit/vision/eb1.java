package com.oplus.aiunit.vision;

import com.meicam.sdk.NvsAudioClip;
import com.oplus.gallery.photoeditor.editingvvm.olive.edit.engine.timeline.clip.ClipType;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AudioClip.kt */
/* loaded from: classes10.dex */
public final class eb1 extends kc3<NvsAudioClip> {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public eb1(NvsAudioClip nvsAudioClip, ClipType clipType, String str) {
        super(nvsAudioClip, clipType, str, 1.0f);
        Intrinsics.checkNotNullParameter(nvsAudioClip, "nvsAudioClip");
        Intrinsics.checkNotNullParameter(clipType, "type");
        Intrinsics.checkNotNullParameter(str, "filePath");
    }
}
