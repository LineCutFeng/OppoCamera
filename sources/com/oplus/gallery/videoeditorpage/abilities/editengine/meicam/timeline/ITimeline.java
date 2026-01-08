package com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline;

import android.graphics.Bitmap;
import android.util.Size;
import androidx.annotation.NonNull;
import com.meicam.sdk.NvsTimelineCaption;
import com.meishe.libait.AitInfo;
import com.oplus.aiunit.vision.dfi;
import com.oplus.aiunit.vision.m13;
import com.oplus.aiunit.vision.o89;
import com.oplus.aiunit.vision.poa;
import com.oplus.aiunit.vision.spa;
import com.oplus.aiunit.vision.u3a;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.base.BaseVideoFx;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.BaseCaption;
import com.oplus.gallery.videoeditorpage.video.business.cover.EditorCoverHelper;
import java.util.List;

/* loaded from: classes11.dex */
public interface ITimeline extends Cloneable {
    BaseCaption addCaption(@NonNull m13 m13);

    void addCaptionInAndOutTime(int i, long j);

    u3a appendAudioTrack();

    BaseCaption appendCaption(@NonNull m13 m13);

    spa appendVideoTrack();

    @Override // java.lang.Object
    ITimeline clone();

    String getAiCaptionStyleId();

    u3a getAudioTrack(int i);

    int getAudioTrackCount();

    List<? extends u3a> getAudioTrackList();

    AitInfo getAutoEnhanceValueMap(Bitmap bitmap);

    float getCaptionFontSizeFromTimelineSize(int i, int i2);

    List<BaseCaption> getCaptionList();

    String getCoverFilePath();

    EditorCoverHelper.CoverMode getCoverMode();

    Long getCoverTimestamp();

    long getDuration();

    List<BaseVideoFx> getFilterVideoFxs();

    int getFps();

    int getHeight();

    float getMaxSpeederValue();

    int getMusicId();

    int getMusicPointType();

    List<List<BaseVideoFx>> getNeedSyncSpeederEffectList();

    boolean getNeedTrimMusic();

    float getNodeFps();

    String getNodeResolution();

    Size getOriginalSize();

    dfi getRatioOption();

    boolean getSkipAudio();

    int getSrcFileFps();

    int getTrackIndex(poa poa);

    List<BaseVideoFx> getVideoFxs();

    spa getVideoTrack(int i);

    int getVideoTrackCount();

    List<? extends spa> getVideoTrackList();

    int getWidth();

    Bitmap grabImageFromTimeline(long j, int i);

    boolean grabImageFromTimelineAsync(@NonNull o89 o89, @NonNull IImageGrabListener iImageGrabListener);

    boolean isMainTrack(spa spa);

    boolean isNeedPicMove();

    NvsTimelineCaption rebuildCaption(@NonNull m13 m13);

    void reduceCaptionInAndOutTime(int i, long j);

    void removeAudioTrack(int i);

    boolean removeCaption(BaseCaption baseCaption);

    void removeEmptyAudioTrack();

    void removeFilterVideoFx(BaseVideoFx baseVideoFx);

    boolean removeFromCaptionList(BaseCaption baseCaption);

    void removeVideoFx(BaseVideoFx baseVideoFx);

    void setCoverBitmap(EditorCoverHelper.CoverMode coverMode, Long l, String str);

    void setFps(int i);

    void setMaxSpeederValue(float f);

    void setMusicId(int i);

    void setMusicPath(String str);

    void setMusicPointType(int i);

    void setNeedPicMove(boolean z);

    void setNeedTrimMusic(boolean z);

    void setNodeFps(float f);

    void setNodeResolution(String str);

    void setOriginalSize(Size size);

    void setRatioOption(dfi dfi);

    void setSrcFileFps(int i);

    boolean setVideoSize(int i, int i2);

    void sortCaption();

    boolean trimAudioToVideo();
}
