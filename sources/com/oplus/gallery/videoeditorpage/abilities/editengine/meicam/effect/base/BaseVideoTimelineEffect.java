package com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.base;

import androidx.annotation.NonNull;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes11.dex */
public class BaseVideoTimelineEffect extends BaseVideoEffect implements IBaseClip {
    protected HashMap<String, Object> mAttachment;
    protected long mInTime;
    private boolean mIsFromAiTemplate;
    private boolean mIsNeedFixTimeline;
    protected boolean mIsUseAllClipExceptTail;
    protected long mOutTime;
    protected Map<String, String> mSatisticsMaps;
    protected int mTrackIndex;

    public BaseVideoTimelineEffect(String str) {
        super(str);
        this.mInTime = 0;
        this.mOutTime = 0;
        this.mTrackIndex = 0;
        this.mIsUseAllClipExceptTail = false;
        this.mSatisticsMaps = new HashMap();
        this.mAttachment = new HashMap<>();
        this.mIsFromAiTemplate = false;
        this.mIsNeedFixTimeline = false;
    }

    public Object getAttachment(String str) {
        return this.mAttachment.get(str);
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.base.IBaseClip
    public long getInPoint() {
        return this.mInTime;
    }

    public long getInTime() {
        return this.mInTime;
    }

    public boolean getIsUseAllClipExceptTail() {
        return this.mIsUseAllClipExceptTail;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.base.IBaseClip
    public long getOutPoint() {
        return this.mOutTime;
    }

    public long getOutTime() {
        return this.mOutTime;
    }

    @NonNull
    public Map<String, String> getSatisticsMaps() {
        if (this.mSatisticsMaps == null) {
            this.mSatisticsMaps = new HashMap();
        }
        return this.mSatisticsMaps;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.base.IBaseClip
    public int getTrackIndex() {
        return this.mTrackIndex;
    }

    public boolean isFromAiTemplate() {
        return this.mIsFromAiTemplate;
    }

    public boolean isNeedFixTimeline() {
        return this.mIsNeedFixTimeline;
    }

    public void setAttachment(String str, Object obj) {
        this.mAttachment.put(str, obj);
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.base.IBaseClip
    public void setInTime(long j) {
        this.mInTime = j;
    }

    public void setIsFromAiTemplate(boolean z) {
        this.mIsFromAiTemplate = z;
    }

    public void setIsUseAllClipExceptTail(boolean z) {
        this.mIsUseAllClipExceptTail = z;
    }

    public void setNeedFixTimeline(boolean z) {
        this.mIsNeedFixTimeline = z;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.base.IBaseClip
    public void setOutTime(long j) {
        this.mOutTime = j;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.base.IBaseClip
    public void setTrackIndex(int i) {
        this.mTrackIndex = i;
    }

    public BaseVideoTimelineEffect(String str, long j, long j2, int i, boolean z) {
        super(str);
        this.mInTime = 0;
        this.mOutTime = 0;
        this.mTrackIndex = 0;
        this.mIsUseAllClipExceptTail = false;
        this.mSatisticsMaps = new HashMap();
        this.mAttachment = new HashMap<>();
        this.mIsFromAiTemplate = false;
        this.mIsNeedFixTimeline = false;
        this.mInTime = j;
        this.mOutTime = j2;
        this.mTrackIndex = i;
        this.mIsUseAllClipExceptTail = z;
    }
}
