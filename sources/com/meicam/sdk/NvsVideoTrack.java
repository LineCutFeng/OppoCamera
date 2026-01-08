package com.meicam.sdk;

import com.meicam.sdk.NvsCustomVideoFx;
import com.meicam.sdk.NvsCustomVideoTransition;
import java.util.List;

/* loaded from: classes6.dex */
public class NvsVideoTrack extends NvsTrack {
    public static final int TRACK_ADD_VIDEO_FX_FLAGS_RENDER_AT_CLIP_RAW_FILTER = 1;

    private native NvsTrackAnimatedSticker nativeAddAnimatedSticker(long j, long j2, long j3, String str, boolean z, boolean z2, String str2);

    private native NvsTrackVideoFx nativeAddBuiltinTrackVideoFx(long j, long j2, long j3, String str, int i);

    private native NvsTrackCaption nativeAddCaption(long j, String str, long j2, long j3, String str2, boolean z);

    private native NvsVideoClip nativeAddClip(long j, String str, long j2);

    private native NvsVideoClip nativeAddClip(long j, String str, long j2, long j3, long j4);

    private native NvsTrackCompoundCaption nativeAddCompoundCaption(long j, long j2, long j3, String str);

    private native NvsTrackVideoFx nativeAddCustomTrackVideoFx(long j, long j2, long j3, NvsCustomVideoFx.Renderer renderer);

    private native NvsTrackCaption nativeAddModularCaption(long j, String str, long j2, long j3);

    private native NvsTrackVideoFx nativeAddPackagedTrackVideoFx(long j, long j2, long j3, String str, int i);

    private native NvsVideoClip nativeAddTimelineClip(long j, NvsTimeline nvsTimeline, long j2);

    private native NvsVideoClip nativeAddTimelineClip(long j, NvsTimeline nvsTimeline, long j2, long j3, long j4);

    private native List<NvsTrackAnimatedSticker> nativeGetAnimatedStickersByTimelinePosition(long j, long j2);

    private native List<NvsTrackCaption> nativeGetCaptionsByTimelinePosition(long j, long j2);

    private native NvsVideoClip nativeGetClipByIndex(long j, int i);

    private native NvsVideoClip nativeGetClipByTimelinePosition(long j, long j2);

    private native List<NvsTrackCompoundCaption> nativeGetCompoundCaptionsByTimelinePosition(long j, long j2);

    private native NvsTrackAnimatedSticker nativeGetFirstAnimatedSticker(long j);

    private native NvsTrackCaption nativeGetFirstCaption(long j);

    private native NvsTrackCompoundCaption nativeGetFirstCompoundCaption(long j);

    private native NvsTrackVideoFx nativeGetFirstTrackVideoFx(long j);

    private native NvsTrackAnimatedSticker nativeGetLastAnimatedSticker(long j);

    private native NvsTrackCaption nativeGetLastCaption(long j);

    private native NvsTrackCompoundCaption nativeGetLastCompoundCaption(long j);

    private native NvsTrackVideoFx nativeGetLastTrackVideoFx(long j);

    private native NvsTrackAnimatedSticker nativeGetNextAnimatedSticker(long j, NvsTrackAnimatedSticker nvsTrackAnimatedSticker);

    private native NvsTrackCaption nativeGetNextCaption(long j, NvsTrackCaption nvsTrackCaption);

    private native NvsTrackCompoundCaption nativeGetNextCompoundCaption(long j, NvsTrackCompoundCaption nvsTrackCompoundCaption);

    private native NvsTrackVideoFx nativeGetNextTrackVideoFx(long j, NvsTrackVideoFx nvsTrackVideoFx);

    private native NvsTrackAnimatedSticker nativeGetPrevAnimatedSticker(long j, NvsTrackAnimatedSticker nvsTrackAnimatedSticker);

    private native NvsTrackCaption nativeGetPrevCaption(long j, NvsTrackCaption nvsTrackCaption);

    private native NvsTrackCompoundCaption nativeGetPrevCompoundCaption(long j, NvsTrackCompoundCaption nvsTrackCompoundCaption);

    private native NvsTrackVideoFx nativeGetPrevTrackVideoFx(long j, NvsTrackVideoFx nvsTrackVideoFx);

    private native NvsRational nativeGetProxyScale(long j);

    private native List<NvsTrackVideoFx> nativeGetTrackVideoFxByPosition(long j, long j2);

    private native NvsVideoTransition nativeGetTransitionBySourceClipIndex(long j, int i);

    private native NvsVideoClip nativeInsertClip(long j, String str, int i);

    private native NvsVideoClip nativeInsertClip(long j, String str, long j2, long j3, int i);

    private native NvsVideoClip nativeInsertTimelineClip(long j, NvsTimeline nvsTimeline, int i);

    private native NvsVideoClip nativeInsertTimelineClip(long j, NvsTimeline nvsTimeline, long j2, long j3, int i);

    private native boolean nativeIsOriginalRender(long j);

    private native NvsTrackAnimatedSticker nativeRemoveAnimatedSticker(long j, NvsTrackAnimatedSticker nvsTrackAnimatedSticker);

    private native NvsTrackCaption nativeRemoveCaption(long j, NvsTrackCaption nvsTrackCaption);

    private native NvsTrackCompoundCaption nativeRemoveCompoundCaption(long j, NvsTrackCompoundCaption nvsTrackCompoundCaption);

    private native NvsTrackVideoFx nativeRemoveTrackVideoFx(long j, NvsTrackVideoFx nvsTrackVideoFx);

    private native NvsVideoTransition nativeSetBuiltinTransition(long j, int i, String str);

    private native NvsVideoTransition nativeSetCustomVideoTransition(long j, int i, NvsCustomVideoTransition.Renderer renderer);

    private native void nativeSetEnableOriginalRender(long j, boolean z);

    private native NvsVideoTransition nativeSetPackagedTransition(long j, int i, String str);

    private native void nativeSetProxyScale(long j, NvsRational nvsRational);

    private native void nativeUpdateAudioForTrackVideoFx(long j);

    public NvsTrackAnimatedSticker addAnimatedSticker(long j, long j2, String str) {
        NvsUtils.checkFunctionInMainThread();
        return nativeAddAnimatedSticker(this.m_internalObject, j, j2, str, false, false, new String());
    }

    public NvsTrackVideoFx addBuiltinTrackVideoFx(long j, long j2, String str) {
        NvsUtils.checkFunctionInMainThread();
        return nativeAddBuiltinTrackVideoFx(this.m_internalObject, j, j2, str, 0);
    }

    public NvsTrackCaption addCaption(String str, long j, long j2, String str2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeAddCaption(this.m_internalObject, str, j, j2, str2, false);
    }

    public NvsVideoClip addClip(String str, long j) {
        NvsUtils.checkFunctionInMainThread();
        return nativeAddClip(this.m_internalObject, str, j);
    }

    public NvsTrackCompoundCaption addCompoundCaption(long j, long j2, String str) {
        NvsUtils.checkFunctionInMainThread();
        return nativeAddCompoundCaption(this.m_internalObject, j, j2, str);
    }

    public NvsTrackAnimatedSticker addCustomAnimatedSticker(long j, long j2, String str, String str2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeAddAnimatedSticker(this.m_internalObject, j, j2, str, false, true, str2);
    }

    public NvsTrackAnimatedSticker addCustomPanoramicAnimatedSticker(long j, long j2, String str, String str2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeAddAnimatedSticker(this.m_internalObject, j, j2, str, true, true, str2);
    }

    public NvsTrackVideoFx addCustomTrackVideoFx(long j, long j2, NvsCustomVideoFx.Renderer renderer) {
        NvsUtils.checkFunctionInMainThread();
        return nativeAddCustomTrackVideoFx(this.m_internalObject, j, j2, renderer);
    }

    public NvsTrackCaption addModularCaption(String str, long j, long j2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeAddModularCaption(this.m_internalObject, str, j, j2);
    }

    public NvsTrackVideoFx addPackagedTrackVideoFx(long j, long j2, String str) {
        NvsUtils.checkFunctionInMainThread();
        return nativeAddPackagedTrackVideoFx(this.m_internalObject, j, j2, str, 0);
    }

    public NvsTrackAnimatedSticker addPanoramicAnimatedSticker(long j, long j2, String str) {
        NvsUtils.checkFunctionInMainThread();
        return nativeAddAnimatedSticker(this.m_internalObject, j, j2, str, true, false, new String());
    }

    public NvsTrackCaption addPanoramicCaption(String str, long j, long j2, String str2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeAddCaption(this.m_internalObject, str, j, j2, str2, true);
    }

    public NvsVideoClip addTimelineClip(NvsTimeline nvsTimeline, long j) {
        NvsUtils.checkFunctionInMainThread();
        return nativeAddTimelineClip(this.m_internalObject, nvsTimeline, j);
    }

    public NvsVideoClip appendClip(String str) {
        NvsUtils.checkFunctionInMainThread();
        return insertClip(str, getClipCount());
    }

    public NvsVideoClip appendTimelineClip(NvsTimeline nvsTimeline) {
        NvsUtils.checkFunctionInMainThread();
        return insertTimelineClip(nvsTimeline, getClipCount());
    }

    public List<NvsTrackAnimatedSticker> getAnimatedStickersByTimelinePosition(long j) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetAnimatedStickersByTimelinePosition(this.m_internalObject, j);
    }

    public List<NvsTrackCaption> getCaptionsByTimelinePosition(long j) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetCaptionsByTimelinePosition(this.m_internalObject, j);
    }

    public NvsVideoClip getClipByIndex(int i) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetClipByIndex(this.m_internalObject, i);
    }

    public NvsVideoClip getClipByTimelinePosition(long j) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetClipByTimelinePosition(this.m_internalObject, j);
    }

    public List<NvsTrackCompoundCaption> getCompoundCaptionsByTimelinePosition(long j) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetCompoundCaptionsByTimelinePosition(this.m_internalObject, j);
    }

    public NvsTrackAnimatedSticker getFirstAnimatedSticker() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetFirstAnimatedSticker(this.m_internalObject);
    }

    public NvsTrackCaption getFirstCaption() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetFirstCaption(this.m_internalObject);
    }

    public NvsTrackCompoundCaption getFirstCompoundCaption() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetFirstCompoundCaption(this.m_internalObject);
    }

    public NvsTrackVideoFx getFirstTrackVideoFx() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetFirstTrackVideoFx(this.m_internalObject);
    }

    public NvsTrackAnimatedSticker getLastAnimatedSticker() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetLastAnimatedSticker(this.m_internalObject);
    }

    public NvsTrackCaption getLastCaption() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetLastCaption(this.m_internalObject);
    }

    public NvsTrackCompoundCaption getLastCompoundCaption() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetLastCompoundCaption(this.m_internalObject);
    }

    public NvsTrackVideoFx getLastTrackVideoFx() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetLastTrackVideoFx(this.m_internalObject);
    }

    public NvsTrackAnimatedSticker getNextAnimatedSticker(NvsTrackAnimatedSticker nvsTrackAnimatedSticker) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetNextAnimatedSticker(this.m_internalObject, nvsTrackAnimatedSticker);
    }

    public NvsTrackCaption getNextCaption(NvsTrackCaption nvsTrackCaption) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetNextCaption(this.m_internalObject, nvsTrackCaption);
    }

    public NvsTrackVideoFx getNextTrackVideoFx(NvsTrackVideoFx nvsTrackVideoFx) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetNextTrackVideoFx(this.m_internalObject, nvsTrackVideoFx);
    }

    public NvsTrackAnimatedSticker getPrevAnimatedSticker(NvsTrackAnimatedSticker nvsTrackAnimatedSticker) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetPrevAnimatedSticker(this.m_internalObject, nvsTrackAnimatedSticker);
    }

    public NvsTrackCaption getPrevCaption(NvsTrackCaption nvsTrackCaption) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetPrevCaption(this.m_internalObject, nvsTrackCaption);
    }

    public NvsTrackVideoFx getPrevTrackVideoFx(NvsTrackVideoFx nvsTrackVideoFx) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetPrevTrackVideoFx(this.m_internalObject, nvsTrackVideoFx);
    }

    public NvsRational getProxyScale() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetProxyScale(this.m_internalObject);
    }

    public List<NvsTrackVideoFx> getTrackVideoFxByPosition(long j) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetTrackVideoFxByPosition(this.m_internalObject, j);
    }

    public NvsVideoTransition getTransitionBySourceClipIndex(int i) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetTransitionBySourceClipIndex(this.m_internalObject, i);
    }

    public NvsVideoClip insertClip(String str, int i) {
        NvsUtils.checkFunctionInMainThread();
        return nativeInsertClip(this.m_internalObject, str, i);
    }

    public NvsVideoClip insertTimelineClip(NvsTimeline nvsTimeline, int i) {
        NvsUtils.checkFunctionInMainThread();
        return nativeInsertTimelineClip(this.m_internalObject, nvsTimeline, i);
    }

    public boolean isOriginalRender() {
        NvsUtils.checkFunctionInMainThread();
        return nativeIsOriginalRender(this.m_internalObject);
    }

    public NvsTrackAnimatedSticker removeAnimatedSticker(NvsTrackAnimatedSticker nvsTrackAnimatedSticker) {
        NvsUtils.checkFunctionInMainThread();
        return nativeRemoveAnimatedSticker(this.m_internalObject, nvsTrackAnimatedSticker);
    }

    public NvsTrackCaption removeCaption(NvsTrackCaption nvsTrackCaption) {
        NvsUtils.checkFunctionInMainThread();
        return nativeRemoveCaption(this.m_internalObject, nvsTrackCaption);
    }

    public NvsTrackCompoundCaption removeCompoundCaption(NvsTrackCompoundCaption nvsTrackCompoundCaption) {
        NvsUtils.checkFunctionInMainThread();
        return nativeRemoveCompoundCaption(this.m_internalObject, nvsTrackCompoundCaption);
    }

    public NvsTrackVideoFx removeTrackVideoFx(NvsTrackVideoFx nvsTrackVideoFx) {
        NvsUtils.checkFunctionInMainThread();
        return nativeRemoveTrackVideoFx(this.m_internalObject, nvsTrackVideoFx);
    }

    public NvsVideoTransition setBuiltinTransition(int i, String str) {
        NvsUtils.checkFunctionInMainThread();
        return nativeSetBuiltinTransition(this.m_internalObject, i, str);
    }

    public NvsVideoTransition setCustomVideoTransition(int i, NvsCustomVideoTransition.Renderer renderer) {
        NvsUtils.checkFunctionInMainThread();
        return nativeSetCustomVideoTransition(this.m_internalObject, i, renderer);
    }

    public void setEnableOriginalRender(boolean z) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetEnableOriginalRender(this.m_internalObject, z);
    }

    public NvsVideoTransition setPackagedTransition(int i, String str) {
        NvsUtils.checkFunctionInMainThread();
        return nativeSetPackagedTransition(this.m_internalObject, i, str);
    }

    public void setProxyScale(NvsRational nvsRational) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetProxyScale(this.m_internalObject, nvsRational);
    }

    public void updateAudioForTrackVideoFx() {
        NvsUtils.checkFunctionInMainThread();
        nativeUpdateAudioForTrackVideoFx(this.m_internalObject);
    }

    public NvsTrackVideoFx addBuiltinTrackVideoFx(long j, long j2, String str, int i) {
        NvsUtils.checkFunctionInMainThread();
        return nativeAddBuiltinTrackVideoFx(this.m_internalObject, j, j2, str, i);
    }

    public NvsVideoClip addClip(String str, long j, long j2, long j3) {
        NvsUtils.checkFunctionInMainThread();
        return nativeAddClip(this.m_internalObject, str, j, j2, j3);
    }

    public NvsTrackVideoFx addPackagedTrackVideoFx(long j, long j2, String str, int i) {
        NvsUtils.checkFunctionInMainThread();
        return nativeAddPackagedTrackVideoFx(this.m_internalObject, j, j2, str, i);
    }

    public NvsVideoClip addTimelineClip(NvsTimeline nvsTimeline, long j, long j2, long j3) {
        NvsUtils.checkFunctionInMainThread();
        return nativeAddTimelineClip(this.m_internalObject, nvsTimeline, j, j2, j3);
    }

    public NvsVideoClip appendClip(String str, long j, long j2) {
        NvsUtils.checkFunctionInMainThread();
        return insertClip(str, j, j2, getClipCount());
    }

    public NvsVideoClip appendTimelineClip(NvsTimeline nvsTimeline, long j, long j2) {
        NvsUtils.checkFunctionInMainThread();
        return insertTimelineClip(nvsTimeline, j, j2, getClipCount());
    }

    public NvsTrackCompoundCaption getNextCaption(NvsTrackCompoundCaption nvsTrackCompoundCaption) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetNextCompoundCaption(this.m_internalObject, nvsTrackCompoundCaption);
    }

    public NvsTrackCompoundCaption getPrevCaption(NvsTrackCompoundCaption nvsTrackCompoundCaption) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetPrevCompoundCaption(this.m_internalObject, nvsTrackCompoundCaption);
    }

    public NvsVideoClip insertClip(String str, long j, long j2, int i) {
        NvsUtils.checkFunctionInMainThread();
        return nativeInsertClip(this.m_internalObject, str, j, j2, i);
    }

    public NvsVideoClip insertTimelineClip(NvsTimeline nvsTimeline, long j, long j2, int i) {
        NvsUtils.checkFunctionInMainThread();
        return nativeInsertTimelineClip(this.m_internalObject, nvsTimeline, j, j2, i);
    }
}
