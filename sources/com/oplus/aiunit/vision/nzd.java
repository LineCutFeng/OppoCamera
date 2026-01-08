package com.oplus.aiunit.vision;

import com.meicam.sdk.NvsVideoClip;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.apache.commons.codec.language.Soundex;

/* compiled from: OliveEditorImpl.kt */
/* loaded from: classes10.dex */
public final class nzd extends Lambda implements Function0<String> {
    final /* synthetic */ NvsVideoClip $clip;
    final /* synthetic */ int $videoClipIndex;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public nzd(int i, NvsVideoClip nvsVideoClip) {
        super(0);
        this.$videoClipIndex = i;
        this.$clip = nvsVideoClip;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "dumpTimeline, videoClipIndex=" + this.$videoClipIndex + ", trim=(" + this.$clip.getTrimIn() + Soundex.SILENT_MARKER + this.$clip.getTrimOut() + "), point=(" + this.$clip.getInPoint() + Soundex.SILENT_MARKER + this.$clip.getOutPoint() + "), path=" + this.$clip.getFilePath() + ", curvesString=(" + this.$clip.getClipVariableSpeedCurvesString() + ')';
    }
}
