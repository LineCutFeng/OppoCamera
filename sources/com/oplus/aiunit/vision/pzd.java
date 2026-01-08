package com.oplus.aiunit.vision;

import com.meicam.sdk.NvsAudioClip;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.apache.commons.codec.language.Soundex;

/* compiled from: OliveEditorImpl.kt */
/* loaded from: classes10.dex */
public final class pzd extends Lambda implements Function0<String> {
    final /* synthetic */ int $audioClipIndex;
    final /* synthetic */ NvsAudioClip $clip;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pzd(int i, NvsAudioClip nvsAudioClip) {
        super(0);
        this.$audioClipIndex = i;
        this.$clip = nvsAudioClip;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "dumpTimeline, audioClipIndex=" + this.$audioClipIndex + ", trim=(" + this.$clip.getTrimIn() + Soundex.SILENT_MARKER + this.$clip.getTrimOut() + "), point=(" + this.$clip.getInPoint() + Soundex.SILENT_MARKER + this.$clip.getOutPoint() + "), path=" + this.$clip.getFilePath() + ", curvesString=(" + this.$clip.getClipVariableSpeedCurvesString() + ')';
    }
}
