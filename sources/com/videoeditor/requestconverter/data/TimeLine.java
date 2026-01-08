package com.videoeditor.requestconverter.data;

import com.videoeditor.requestconverter.data.clip.CaptionClip;
import com.videoeditor.requestconverter.data.clip.FilterClip;
import com.videoeditor.requestconverter.data.clip.FxClip;
import com.videoeditor.requestconverter.data.clip.VideoClip;
import com.videoeditor.requestconverter.data.clip.Watermark;
import com.videoeditor.requestconverter.data.networkdata.TemplateResponseBean;
import com.videoeditor.requestconverter.data.track.AudioTrack;
import com.videoeditor.requestconverter.data.track.VideoTrack;
import java.util.List;

/* loaded from: classes4.dex */
public class TimeLine {
    private Resource<TemplateResponseBean.TemplateListBean> mTemplateResource = null;
    private List<VideoTrack> mVideoTrackList = null;
    private List<AudioTrack> mAudioTrackList = null;
    private List<FxClip> mFxList = null;
    private List<CaptionClip> mCaptionList = null;
    private List<Watermark> mWatermarkList = null;
    private List<FilterClip> mFilterList = null;
    private int mWidth = 0;
    private int mHeight = 0;
    private VideoAspectRatio mVideoAspectRatio = null;
    private String mOutputPath = null;
    private Long mLastModifiedTimeInMillis = null;
    private boolean mAddOutputTimeInOutputFileName = false;

    public List<AudioTrack> getAudioTrackList() {
        return this.mAudioTrackList;
    }

    public List<CaptionClip> getCaptionList() {
        return this.mCaptionList;
    }

    public long getDuration() {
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

    public List<FilterClip> getFilterList() {
        return this.mFilterList;
    }

    public List<FxClip> getFxList() {
        return this.mFxList;
    }

    public int getHeight() {
        return this.mHeight;
    }

    public Long getLastModifiedTimeInMillis() {
        return this.mLastModifiedTimeInMillis;
    }

    public String getOutputPath() {
        return this.mOutputPath;
    }

    public Resource<TemplateResponseBean.TemplateListBean> getTemplateResource() {
        return this.mTemplateResource;
    }

    public VideoAspectRatio getVideoAspectRatio() {
        return this.mVideoAspectRatio;
    }

    public VideoClip getVideoClip(int i, int i2) {
        List<VideoClip> videoClipList;
        List<VideoTrack> list = this.mVideoTrackList;
        if (list == null || list.isEmpty() || this.mVideoTrackList.size() <= i || this.mVideoTrackList.get(i) == null || (videoClipList = this.mVideoTrackList.get(i).getVideoClipList()) == null || videoClipList.isEmpty() || videoClipList.size() <= i2) {
            return null;
        }
        return videoClipList.get(i2);
    }

    public VideoTrack getVideoTrack(int i) {
        List<VideoTrack> list;
        if (i < 0 || (list = this.mVideoTrackList) == null || i >= list.size()) {
            return null;
        }
        return this.mVideoTrackList.get(i);
    }

    public List<VideoTrack> getVideoTrackList() {
        return this.mVideoTrackList;
    }

    public List<Watermark> getWatermarkList() {
        return this.mWatermarkList;
    }

    public int getWidth() {
        return this.mWidth;
    }

    public boolean isAddOutputTimeInOutputFileName() {
        return this.mAddOutputTimeInOutputFileName;
    }

    public void setAddOutputTimeInOutputFileName(boolean z) {
        this.mAddOutputTimeInOutputFileName = z;
    }

    public void setAudioTrackList(List<AudioTrack> list) {
        this.mAudioTrackList = list;
    }

    public void setCaptionList(List<CaptionClip> list) {
        this.mCaptionList = list;
    }

    public void setFilterList(List<FilterClip> list) {
        this.mFilterList = list;
    }

    public void setFxList(List<FxClip> list) {
        this.mFxList = list;
    }

    public void setHeight(int i) {
        this.mHeight = i;
    }

    public void setLastModifiedTimeInMillis(Long l) {
        this.mLastModifiedTimeInMillis = l;
    }

    public void setOutputPath(String str) {
        this.mOutputPath = str;
    }

    public void setTemplateResource(Resource<TemplateResponseBean.TemplateListBean> resource) {
        this.mTemplateResource = resource;
    }

    public void setVideoAspectRatio(VideoAspectRatio videoAspectRatio) {
        this.mVideoAspectRatio = videoAspectRatio;
    }

    public void setVideoTrackList(List<VideoTrack> list) {
        this.mVideoTrackList = list;
    }

    public void setWatermarkList(List<Watermark> list) {
        this.mWatermarkList = list;
    }

    public void setWidth(int i) {
        this.mWidth = i;
    }
}
