package com.meicam.sdk;

import android.graphics.RectF;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes6.dex */
public class NvsARSceneManipulate {
    public static final int CheckedFunctionType_Count = 1;
    public static final int CheckedFunctionType_Matte = 0;
    NvsARSceneManipulateCallback m_callback = null;
    private long m_contextInterface;

    /* loaded from: classes6.dex */
    public interface NvsARSceneManipulateCallback {
        void notifyCustomAvatarRealtimeResourcesPreloaded(boolean z);

        void notifyDetectionTimeCost(float f);

        void notifyFaceBoundingRect(List<NvsFaceBoundingRectInfo> list);

        void notifyFaceFeatureInfos(List<NvsFaceFeatureInfo> list);

        void notifyTotalTimeCost(float f);
    }

    /* loaded from: classes6.dex */
    public static class NvsFaceBoundingRectInfo {
        public RectF faceBoundingRect;
        public int faceId;

        public NvsFaceBoundingRectInfo(int i, float f, float f2, float f3, float f4) {
            this.faceId = i;
            this.faceBoundingRect = new RectF(f, f2, f3, f4);
        }
    }

    /* loaded from: classes6.dex */
    public static class NvsFaceFeatureInfo {
        private List<Float> actions;
        private List<Float> avatarExpressions;
        public RectF boundingBox;
        public List<Float> extraPoints;
        public List<NvsPosition3D> extraVertices;
        public List<Float> extraVisibilities;
        public int faceId;
        public List<NvsPosition2D> landmarks;
        public float pitch;
        public float roll;
        public NvsPosition3D rotation;
        public NvsPosition3D translation;
        public List<NvsPosition3D> vertices;
        public List<Float> visibilities;
        public float yaw;
        private int gender = -1;
        private int faceShape = -1;

        public List<Float> getActions() {
            return this.actions;
        }

        public List<Float> getAvatarExpressions() {
            return this.avatarExpressions;
        }

        public List<Float> getExtraPoints() {
            return this.extraPoints;
        }

        public List<NvsPosition3D> getExtraVertices() {
            return this.extraVertices;
        }

        public List<Float> getExtraVisibilities() {
            return this.extraVisibilities;
        }

        public int getFaceShape() {
            return this.faceShape;
        }

        public int getGender() {
            return this.gender;
        }

        public void setActions(ArrayList<Float> arrayList) {
            new ArrayList();
            this.actions = arrayList;
        }

        public void setAvatarExpressions(ArrayList<Float> arrayList) {
            new ArrayList();
            this.avatarExpressions = arrayList;
        }

        public void setBoundingBox(float f, float f2, float f3, float f4) {
            this.boundingBox = new RectF(f, f2, f3, f4);
        }

        public void setExtraPoints(ArrayList<Float> arrayList) {
            new ArrayList();
            this.extraPoints = arrayList;
        }

        public void setExtraVertices(ArrayList<NvsPosition3D> arrayList) {
            new ArrayList();
            this.extraVertices = arrayList;
        }

        public void setExtraVisibilities(ArrayList<Float> arrayList) {
            new ArrayList();
            this.extraVisibilities = arrayList;
        }

        public void setFaceId(int i) {
            this.faceId = i;
        }

        public void setFaceShape(int i) {
            this.faceShape = i;
        }

        public void setGender(int i) {
            this.gender = i;
        }

        public void setLandmarks(ArrayList<NvsPosition2D> arrayList) {
            new ArrayList();
            this.landmarks = arrayList;
        }

        public void setPitch(float f) {
            this.pitch = f;
        }

        public void setRoll(float f) {
            this.roll = f;
        }

        public void setRotation(NvsPosition3D nvsPosition3D) {
            this.rotation = nvsPosition3D;
        }

        public void setTranslation(NvsPosition3D nvsPosition3D) {
            this.translation = nvsPosition3D;
        }

        public void setVertices(ArrayList<NvsPosition3D> arrayList) {
            new ArrayList();
            this.vertices = arrayList;
        }

        public void setVisibilities(ArrayList<Float> arrayList) {
            new ArrayList();
            this.visibilities = arrayList;
        }

        public void setYaw(float f) {
            this.yaw = f;
        }
    }

    private native void nativeCleanup(long j);

    private native float nativeGetMusicVolumeGain(long j);

    private native float nativeGetSoundVolumeGain(long j);

    private native boolean nativeIsFunctionAvailable(long j, int i);

    private native void nativeResetSkinColor(long j);

    private native void nativeResetTracking(long j);

    private native void nativeSetARSceneManipulateCallback(long j, NvsARSceneManipulateCallback nvsARSceneManipulateCallback);

    private native void nativeSetDetectionAutoProbe(long j, boolean z);

    private native void nativeSetDetectionForceInterval(long j, int i);

    private native void nativeSetDetectionInterval(long j, int i);

    private native void nativeSetDetectionMode(long j, int i);

    private native void nativeSetFaceConfidenceThresh(long j, float f);

    private native void nativeSetFaceLandmarkConfidenceThresh(long j, float f);

    private native void nativeSetMusicVolumeGain(long j, float f);

    private native void nativeSetSoundVolumeGain(long j, float f);

    public void finalize() {
        release();
        super.finalize();
    }

    public float getMusicVolumeGain() {
        return nativeGetMusicVolumeGain(this.m_contextInterface);
    }

    public float getSoundVolumeGain() {
        return nativeGetSoundVolumeGain(this.m_contextInterface);
    }

    public boolean isFunctionAvailable(int i) {
        return nativeIsFunctionAvailable(this.m_contextInterface, i);
    }

    public void release() {
        this.m_callback = null;
        long j = this.m_contextInterface;
        if (j != 0) {
            nativeCleanup(j);
            this.m_contextInterface = 0;
        }
    }

    public void resetSkinColor() {
        nativeResetSkinColor(this.m_contextInterface);
    }

    public void resetTracking() {
        nativeResetTracking(this.m_contextInterface);
    }

    public void setARSceneCallback(NvsARSceneManipulateCallback nvsARSceneManipulateCallback) {
        this.m_callback = nvsARSceneManipulateCallback;
        nativeSetARSceneManipulateCallback(this.m_contextInterface, nvsARSceneManipulateCallback);
    }

    public void setContextInterface(long j) {
        this.m_contextInterface = j;
    }

    public void setDetectionAutoProbe(boolean z) {
        nativeSetDetectionAutoProbe(this.m_contextInterface, z);
    }

    public void setDetectionForceInterval(int i) {
        nativeSetDetectionForceInterval(this.m_contextInterface, i);
    }

    public void setDetectionInterval(int i) {
        nativeSetDetectionInterval(this.m_contextInterface, i);
    }

    public void setDetectionMode(int i) {
        nativeSetDetectionMode(this.m_contextInterface, i);
    }

    public void setFaceConfidenceThresh(float f) {
        nativeSetFaceConfidenceThresh(this.m_contextInterface, f);
    }

    public void setFaceLandmarkConfidenceThresh(float f) {
        nativeSetFaceLandmarkConfidenceThresh(this.m_contextInterface, f);
    }

    public void setMusicVolumeGain(float f) {
        nativeSetMusicVolumeGain(this.m_contextInterface, f);
    }

    public void setSoundVolumeGain(float f) {
        nativeSetSoundVolumeGain(this.m_contextInterface, f);
    }
}
