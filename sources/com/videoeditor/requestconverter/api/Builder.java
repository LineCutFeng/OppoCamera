package com.videoeditor.requestconverter.api;

import android.content.Intent;
import com.google.gson.Gson;
import com.oplus.aiunit.vision.bl2;
import com.oplus.aiunit.vision.l73;
import com.oplus.aiunit.vision.ogc;
import com.oplus.aiunit.vision.u61;
import com.videoeditor.requestconverter.data.Constant;
import com.videoeditor.requestconverter.data.Resource;
import com.videoeditor.requestconverter.data.TimeLine;
import com.videoeditor.requestconverter.data.Transition;
import com.videoeditor.requestconverter.data.VideoAspectRatio;
import com.videoeditor.requestconverter.data.VideoTransform;
import com.videoeditor.requestconverter.data.Volume;
import com.videoeditor.requestconverter.data.clip.AudioClip;
import com.videoeditor.requestconverter.data.clip.CaptionClip;
import com.videoeditor.requestconverter.data.clip.Clip;
import com.videoeditor.requestconverter.data.clip.FilterClip;
import com.videoeditor.requestconverter.data.clip.FxClip;
import com.videoeditor.requestconverter.data.clip.MainVideoClip;
import com.videoeditor.requestconverter.data.clip.VideoClip;
import com.videoeditor.requestconverter.data.clip.Watermark;
import com.videoeditor.requestconverter.data.networkdata.CaptionStyleItemBean;
import com.videoeditor.requestconverter.data.networkdata.FilterItemOfCategoryBean;
import com.videoeditor.requestconverter.data.networkdata.FxItemOfCategoryBean;
import com.videoeditor.requestconverter.data.networkdata.SongListBean;
import com.videoeditor.requestconverter.data.networkdata.TemplateResponseBean;
import com.videoeditor.requestconverter.data.track.AudioTrack;
import com.videoeditor.requestconverter.data.track.MainVideoTrack;
import com.videoeditor.requestconverter.data.track.VideoTrack;
import com.videoeditor.requestconverter.utils.Debugger;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes4.dex */
public class Builder {
    private static final String TAG = "Builder";
    private boolean mDebug = true;
    private Gson mGson = new Gson();
    private TimeLine mTimeLine = null;
    private Resource<TemplateResponseBean.TemplateListBean> mTemplateResource = null;
    private List<VideoTrack> mVideoTrackList = new ArrayList();
    private List<AudioTrack> mAudioTrackList = new ArrayList();
    private List<FxClip> mFxList = new ArrayList();
    private List<CaptionClip> mCaptionList = new ArrayList();
    private List<Watermark> mWatermarkList = new ArrayList();
    private List<FilterClip> mFilterList = new ArrayList();
    private int mWidth = 0;
    private int mHeight = 0;
    private VideoAspectRatio mVideoAspectRatio = null;
    private String mOutputPath = null;
    private Long mLastModifiedTimeInMillis = null;
    private boolean mAddOutputTimeInOutputFileName = false;

    private long getDuration() {
        List<VideoClip> videoClipList;
        List<VideoTrack> list = this.mVideoTrackList;
        long j = 0;
        if (list != null && !list.isEmpty()) {
            for (VideoTrack videoTrack : this.mVideoTrackList) {
                if (!(videoTrack == null || (videoClipList = videoTrack.getVideoClipList()) == null || !videoClipList.isEmpty())) {
                    for (VideoClip videoClip : videoClipList) {
                        if (videoClip != null) {
                            j += videoClip.getDuration();
                        }
                    }
                }
            }
        }
        return j;
    }

    private VideoClip getVideoClip(int i, int i2) {
        List<VideoClip> videoClipList;
        List<VideoTrack> list = this.mVideoTrackList;
        if (list == null || list.isEmpty() || this.mVideoTrackList.size() <= i || this.mVideoTrackList.get(i) == null || (videoClipList = this.mVideoTrackList.get(i).getVideoClipList()) == null || videoClipList.isEmpty() || videoClipList.size() <= i2) {
            return null;
        }
        return videoClipList.get(i2);
    }

    public Builder addCaption(long j, long j2, Resource<CaptionStyleItemBean> resource, String str) {
        return addCaption(j, j2, resource, str, new VideoTransform());
    }

    public Builder addFilterToTimeline(Resource<FilterItemOfCategoryBean> resource) {
        return addFilterToTimeline(0, 0, resource);
    }

    public Builder addSpecialEffect(long j, long j2, Resource<FxItemOfCategoryBean> resource) {
        return addSpecialEffect(0, 0, j, j2, resource);
    }

    public Builder addWatermark(Resource<CaptionStyleItemBean> resource, String str) {
        return addWatermark(resource, str, new VideoTransform());
    }

    public Builder appendAudio(Resource<SongListBean> resource, long j, long j2) {
        return appendAudio(resource, 0, j, 0, j2);
    }

    public Builder appendVideo(Resource resource, long j, long j2, int i, int i2, float f) {
        return appendVideo(resource, 0, j, 0, j2, i, i2, f);
    }

    public TimeLine build() {
        TimeLine timeLine = new TimeLine();
        this.mTimeLine = timeLine;
        timeLine.setTemplateResource(this.mTemplateResource);
        this.mTimeLine.setVideoTrackList(this.mVideoTrackList);
        this.mTimeLine.setAudioTrackList(this.mAudioTrackList);
        this.mTimeLine.setFxList(this.mFxList);
        this.mTimeLine.setCaptionList(this.mCaptionList);
        this.mTimeLine.setWatermarkList(this.mWatermarkList);
        this.mTimeLine.setFilterList(this.mFilterList);
        this.mTimeLine.setOutputPath(this.mOutputPath);
        this.mTimeLine.setWidth(this.mWidth);
        this.mTimeLine.setHeight(this.mHeight);
        this.mTimeLine.setVideoAspectRatio(this.mVideoAspectRatio);
        this.mTimeLine.setLastModifiedTimeInMillis(this.mLastModifiedTimeInMillis);
        this.mTimeLine.setAddOutputTimeInOutputFileName(this.mAddOutputTimeInOutputFileName);
        return this.mTimeLine;
    }

    public Intent getRequireIntent(boolean z) {
        if (this.mTimeLine == null) {
            build();
        }
        Intent intent = new Intent(Constant.ACTION_SOLOOP_VIDEO_EDITOR);
        intent.putExtra(Constant.THIRD_APP_AI_EDIT_DATA_TIMELINE, this.mGson.toJson(this.mTimeLine));
        intent.putExtra(Constant.KEY_IS_ACTIVITY_START_FROM_WEB, false);
        intent.putExtra(Constant.EDITOR_HAS_CONVERT_FILE, true);
        intent.putExtra(Constant.IMPORT_ADD_IS_NORMAL_COMPILE, true);
        intent.putExtra(Constant.EDITOR_IS_AI_EDITOR, z);
        intent.putExtra(Constant.EDITOR_MUSIC_ID, -1);
        return intent;
    }

    public boolean isDebug() {
        return this.mDebug;
    }

    public Builder setAddOutputTimeInOutputFileName(boolean z) {
        this.mAddOutputTimeInOutputFileName = z;
        return this;
    }

    public void setDebug(boolean z) {
        this.mDebug = z;
    }

    public Builder setFilterToClip(Resource<FilterItemOfCategoryBean> resource) {
        return setFilterToClip(0, 0, resource);
    }

    public Builder setLastModified(Long l) {
        this.mLastModifiedTimeInMillis = l;
        return this;
    }

    public Builder setOutputPath(String str) {
        this.mOutputPath = str;
        return this;
    }

    public Builder setResolution(int i, int i2, VideoAspectRatio videoAspectRatio) {
        this.mWidth = i;
        this.mHeight = i2;
        this.mVideoAspectRatio = videoAspectRatio;
        return this;
    }

    public Builder setSpeed(int i, double d) {
        VideoClip videoClip = getVideoClip(0, i);
        if (videoClip instanceof MainVideoClip) {
            ((MainVideoClip) videoClip).setSpeed(d);
        }
        return this;
    }

    public Builder setTemplate(Resource<TemplateResponseBean.TemplateListBean> resource) {
        this.mTemplateResource = resource;
        return this;
    }

    public Builder setTransition(int i, String str) {
        if (getVideoClip(0, i) != null) {
            new Transition().setName(str);
        }
        return this;
    }

    public Builder setVideoTransform2D(float f, float f2, float f3, float f4) {
        return setVideoTransform2D(0, 0, f, f2, f3, f4);
    }

    public Builder addCaption(long j, long j2, Resource<CaptionStyleItemBean> resource, String str, VideoTransform videoTransform) {
        return addCaption(this.mCaptionList.size() + 1, 0, j, j2, resource, str, videoTransform);
    }

    public Builder addFilterToTimeline(long j, long j2, Resource<FilterItemOfCategoryBean> resource) {
        return addFilterToTimeline(0, 0, j, j2, resource);
    }

    public Builder addSpecialEffect(int i, int i2, long j, long j2, Resource<FxItemOfCategoryBean> resource) {
        FxItemOfCategoryBean detail = resource.getDetail() != null ? resource.getDetail() : null;
        FxClip fxClip = new FxClip();
        Clip.initClip(fxClip, i, i2, resource, 0, j, j2, detail != null ? detail.getDuration() : 0, null);
        this.mFxList.add(fxClip);
        return this;
    }

    public Builder addWatermark(Resource<CaptionStyleItemBean> resource, String str, VideoTransform videoTransform) {
        Watermark watermark = new Watermark();
        Clip.initClip(watermark, watermark.getTrackIndex(), watermark.getClipIndexInTrack(), resource, 0, 0, 0, 0, null);
        watermark.setText(str);
        watermark.setVideoTransform(videoTransform);
        this.mWatermarkList.add(watermark);
        return this;
    }

    public Builder appendAudio(Resource<SongListBean> resource, long j, long j2, long j3, long j4) {
        return appendAudio(resource, j, j2, j3, j4, new Volume());
    }

    public Builder appendVideo(Resource resource, long j, long j2, long j3, long j4, int i, int i2, float f) {
        return appendVideo(resource, j, j2, j3, j4, i, i2, f, new VideoTransform());
    }

    public Builder setFilterToClip(int i, int i2, Resource<FilterItemOfCategoryBean> resource) {
        VideoClip videoClip = getVideoClip(i, i2);
        if (videoClip != null) {
            videoClip.setFilter(resource != null ? resource.getDetail() : null);
        }
        return this;
    }

    public Builder setVideoTransform2D(int i, int i2, float f, float f2, float f3, float f4) {
        VideoClip videoClip = getVideoClip(i, i2);
        if (videoClip != null) {
            videoClip.setVideoTransform(new VideoTransform(f, f2, f3, f4));
        }
        return this;
    }

    public Builder addCaption(int i, int i2, long j, long j2, Resource<CaptionStyleItemBean> resource, String str, VideoTransform videoTransform) {
        CaptionClip captionClip = new CaptionClip();
        Clip.initClip(captionClip, i, i2, resource, 0, j, j2, 0, null);
        captionClip.setText(str);
        captionClip.setVideoTransform(videoTransform);
        this.mCaptionList.add(captionClip);
        return this;
    }

    public Builder addFilterToTimeline(int i, int i2, long j, long j2, Resource<FilterItemOfCategoryBean> resource) {
        FilterClip filterClip = new FilterClip();
        Clip.initClip(filterClip, i, i2, resource, 0, j, j2, 0, null);
        this.mFilterList.add(filterClip);
        return this;
    }

    public Builder appendAudio(Resource<SongListBean> resource, long j, long j2, long j3, long j4, Volume volume) {
        return appendAudio(false, resource, j, j2, j3, j4, volume);
    }

    public Builder appendVideo(Resource resource, long j, long j2, long j3, long j4, int i, int i2, float f, VideoTransform videoTransform) {
        return appendVideo(resource, j, j2, j3, j4, i, i2, f, videoTransform, new Volume());
    }

    public Builder appendAudio(boolean z, Resource<SongListBean> resource, long j, long j2, long j3, long j4, Volume volume) {
        AudioTrack audioTrack;
        if (this.mAudioTrackList.isEmpty() || z) {
            audioTrack = new AudioTrack();
            this.mAudioTrackList.add(audioTrack);
        } else {
            audioTrack = (AudioTrack) l73.a(this.mAudioTrackList, -1);
        }
        List<AudioClip> audioClipList = audioTrack.getAudioClipList();
        AudioClip audioClip = new AudioClip();
        audioClipList.add(audioClip);
        int indexOf = this.mAudioTrackList.indexOf(audioTrack);
        int indexOf2 = audioClipList.indexOf(audioClip);
        if (this.mDebug) {
            String str = TAG;
            StringBuilder a2 = bl2.a("appendAudio trackIndex:", indexOf, " clipIndex:", indexOf2, " startTimeInFile:");
            a2.append(j);
            ogc.b(a2, " endTimeInFile:", j2, " startTimeInTimeLine:");
            a2.append(j3);
            ogc.b(a2, " fileDuration:", j4, " targetFilePath:");
            a2.append(resource != null ? resource.getTargetFilePath() : null);
            Debugger.d(str, a2.toString());
        }
        Clip.initClip(audioClip, indexOf, indexOf2, resource, j, j2, j3, j4, volume);
        return this;
    }

    public Builder appendVideo(Resource resource, long j, long j2, long j3, long j4, int i, int i2, float f, VideoTransform videoTransform, Volume volume) {
        return appendVideo(false, resource, j, j2, j3, j4, i, i2, f, videoTransform, volume);
    }

    public Builder appendVideo(boolean z, Resource resource, long j, long j2, long j3, long j4, int i, int i2, float f, VideoTransform videoTransform, Volume volume) {
        VideoTrack videoTrack;
        boolean isEmpty = this.mVideoTrackList.isEmpty();
        if (isEmpty || z) {
            videoTrack = isEmpty ? new MainVideoTrack() : new VideoTrack();
            this.mVideoTrackList.add(videoTrack);
        } else {
            videoTrack = (VideoTrack) l73.a(this.mVideoTrackList, -1);
        }
        List<VideoClip> videoClipList = videoTrack.getVideoClipList();
        VideoClip mainVideoClip = isEmpty ? new MainVideoClip() : new VideoClip();
        mainVideoClip.setRecordVideoRotation(f);
        mainVideoClip.setVideoTransform(videoTransform);
        videoClipList.add(mainVideoClip);
        int indexOf = this.mVideoTrackList.indexOf(videoTrack);
        int indexOf2 = videoClipList.indexOf(mainVideoClip);
        if (this.mDebug) {
            String str = TAG;
            StringBuilder a2 = bl2.a("appendVideo trackIndex:", indexOf, " clipIndex:", indexOf2, " startTimeInFile:");
            a2.append(j);
            ogc.b(a2, " endTimeInFile:", j2, " startTimeInTimeLine:");
            a2.append(j3);
            ogc.b(a2, " fileDuration:", j4, " width:");
            u61.b(a2, i, " height:", i2, " recordVideoRotation:");
            a2.append(f);
            a2.append(" videoTransform:");
            a2.append(videoTransform);
            a2.append("\ntargetFilePath:");
            a2.append(resource != null ? resource.getTargetFilePath() : null);
            Debugger.d(str, a2.toString());
        }
        VideoClip.initClip(mainVideoClip, indexOf, indexOf2, resource, j, j2, j3, j4, i, i2, volume);
        return this;
    }

    public Builder setSpeed(double d) {
        VideoClip videoClip = getVideoClip(0, 0);
        if (videoClip instanceof MainVideoClip) {
            ((MainVideoClip) videoClip).setSpeed(d);
        }
        return this;
    }
}
