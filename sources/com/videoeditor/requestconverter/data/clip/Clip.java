package com.videoeditor.requestconverter.data.clip;

import com.videoeditor.requestconverter.data.Resource;
import com.videoeditor.requestconverter.data.Volume;
import java.util.HashMap;

/* loaded from: classes4.dex */
public class Clip<T> {
    protected ClipType mClipType = null;
    protected int mTrackIndex = 0;
    protected int mClipIndexInTrack = 0;
    protected long mFileDuration = 0;
    protected long mStartTimeInFile = 0;
    protected long mEndTimeInFile = 0;
    protected long mStartTimeInTimeLine = 0;
    protected Resource<T> mResource = null;
    private Volume mVolume = new Volume();
    private HashMap<String, Object> mAttachments = new HashMap<>();

    /* loaded from: classes4.dex */
    public enum ClipType {
        VIDEO,
        AUDIO,
        EFFECT
    }

    public static <ClipT extends Clip, T> ClipT initClip(ClipT clipt, int i, int i2, Resource<T> resource, long j, long j2, long j3, long j4, Volume volume) {
        if (clipt == null) {
            return null;
        }
        clipt.setTrackIndex(i);
        clipt.setClipIndexInTrack(i2);
        clipt.setResource(resource);
        clipt.setStartTimeInFile(j);
        clipt.setEndTimeInFile(j2);
        clipt.setStartTimeInTimeLine(j3);
        clipt.setFileDuration(j4);
        if (volume != null) {
            clipt.setLeftVolume(volume.getLeftVolume());
            clipt.setRightVolume(volume.getRightVolume());
        }
        return clipt;
    }

    public Object getAttachment(String str) {
        return this.mAttachments.get(str);
    }

    public int getClipIndexInTrack() {
        return this.mClipIndexInTrack;
    }

    public T getDetail() {
        Resource<T> resource = this.mResource;
        if (resource != null) {
            return resource.getDetail();
        }
        return null;
    }

    public long getDuration() {
        return this.mEndTimeInFile - this.mStartTimeInFile;
    }

    public long getEndTimeInFile() {
        return this.mEndTimeInFile;
    }

    public long getEndTimeInTimeLine() {
        return this.mStartTimeInTimeLine + this.mFileDuration;
    }

    public long getFileDuration() {
        return this.mFileDuration;
    }

    public float getLeftVolume() {
        return this.mVolume.getLeftVolume();
    }

    public Resource<T> getResource() {
        return this.mResource;
    }

    public float getRightVolume() {
        return this.mVolume.getRightVolume();
    }

    public long getStartTimeInFile() {
        return this.mStartTimeInFile;
    }

    public long getStartTimeInTimeLine() {
        return this.mStartTimeInTimeLine;
    }

    public int getTrackIndex() {
        return this.mTrackIndex;
    }

    public Volume getVolume() {
        return this.mVolume;
    }

    public void setAttachment(String str, Object obj) {
        this.mAttachments.put(str, obj);
    }

    public void setClipIndexInTrack(int i) {
        this.mClipIndexInTrack = i;
    }

    public void setEndTimeInFile(long j) {
        this.mEndTimeInFile = j;
    }

    public void setFileDuration(long j) {
        this.mFileDuration = j;
    }

    public void setLeftVolume(float f) {
        this.mVolume.setLeftVolume(f);
    }

    public void setResource(Resource<T> resource) {
        this.mResource = resource;
    }

    public void setRightVolume(float f) {
        this.mVolume.setRightVolume(f);
    }

    public void setStartTimeInFile(long j) {
        this.mStartTimeInFile = j;
    }

    public void setStartTimeInTimeLine(long j) {
        this.mStartTimeInTimeLine = j;
    }

    public void setTrackIndex(int i) {
        this.mTrackIndex = i;
    }

    public void setVolume(float f, float f2) {
        this.mVolume.setLeftVolume(f);
        this.mVolume.setRightVolume(f2);
    }

    public String toString() {
        return "Clip{mClipType=" + this.mClipType + ", mTrackIndex=" + this.mTrackIndex + ", mClipIndexInTrack=" + this.mClipIndexInTrack + ", mTrimInTime=" + this.mStartTimeInFile + ", mTrimOutTime=" + this.mEndTimeInFile + ", mInPoint=" + this.mStartTimeInTimeLine + ", mResource=" + this.mResource + ", mVolume=" + this.mVolume + ", mAttachments=" + this.mAttachments + '}';
    }
}
