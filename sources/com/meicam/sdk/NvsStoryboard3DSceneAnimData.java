package com.meicam.sdk;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes6.dex */
public class NvsStoryboard3DSceneAnimData extends NvsArbitraryData {
    public static final int ANIM_UNFOUND_BEHAVIOR_DEFAULT = 0;
    public static final int ANIM_UNFOUND_BEHAVIOR_DONT_RENDER = 1;
    private int animUnfoundBehavior;
    private List<AnimStateInfo> mAnimStateInfos;

    /* loaded from: classes6.dex */
    public static class AnimStateInfo {
        private String animName;
        private long animOffsetTime;
        private long animStartTime;
        private String lastAnimName;
        private long lastAnimOffsetTime;
        private long lastAnimStartTime;
        private long lastAnimStopTime;
        private String layerId;

        public AnimStateInfo() {
            this.animStartTime = 0;
            this.animOffsetTime = 0;
            this.lastAnimStartTime = 0;
            this.lastAnimStopTime = 0;
            this.lastAnimOffsetTime = 0;
        }

        public String getAnimName() {
            return this.animName;
        }

        public long getAnimOffsetTime() {
            return this.animOffsetTime;
        }

        public long getAnimStartTime() {
            return this.animStartTime;
        }

        public String getLastAnimName() {
            return this.lastAnimName;
        }

        public long getLastAnimOffsetTime() {
            return this.lastAnimOffsetTime;
        }

        public long getLastAnimStartTime() {
            return this.lastAnimStartTime;
        }

        public long getLastAnimStopTime() {
            return this.lastAnimStopTime;
        }

        public String getLayerId() {
            return this.layerId;
        }

        public void setAnimName(String str) {
            this.animName = str;
        }

        public void setAnimOffsetTime(long j) {
            this.animOffsetTime = j;
        }

        public void setAnimStartTime(long j) {
            this.animStartTime = j;
        }

        public void setLastAnimName(String str) {
            this.lastAnimName = str;
        }

        public void setLastAnimOffsetTime(long j) {
            this.lastAnimOffsetTime = j;
        }

        public void setLastAnimStartTime(long j) {
            this.lastAnimStartTime = j;
        }

        public void setLastAnimStopTime(long j) {
            this.lastAnimStopTime = j;
        }

        public void setLayerId(String str) {
            this.layerId = str;
        }

        public AnimStateInfo(String str, String str2, int i) {
            this.animOffsetTime = 0;
            this.lastAnimStartTime = 0;
            this.lastAnimStopTime = 0;
            this.lastAnimOffsetTime = 0;
            this.layerId = str;
            this.animName = str2;
            this.animStartTime = (long) i;
        }

        public AnimStateInfo(String str, String str2, long j, long j2, long j3, String str3) {
            this.animOffsetTime = 0;
            this.lastAnimOffsetTime = 0;
            this.layerId = str;
            this.animName = str2;
            this.animStartTime = j;
            this.lastAnimStartTime = j2;
            this.lastAnimStopTime = j3;
            this.lastAnimName = str3;
        }
    }

    public NvsStoryboard3DSceneAnimData() {
        this.mAnimStateInfos = new ArrayList();
        this.animUnfoundBehavior = 0;
    }

    public List<AnimStateInfo> getAnimStateInfos() {
        return this.mAnimStateInfos;
    }

    public int getAnimUnfoundBehavior() {
        return this.animUnfoundBehavior;
    }

    public void setAnimStateInfos(List<AnimStateInfo> list) {
        this.mAnimStateInfos = list;
    }

    public void setAnimUnfoundBehavior(int i) {
        this.animUnfoundBehavior = i;
    }

    public NvsStoryboard3DSceneAnimData(List<AnimStateInfo> list) {
        new ArrayList();
        this.animUnfoundBehavior = 0;
        this.mAnimStateInfos = list;
    }
}
