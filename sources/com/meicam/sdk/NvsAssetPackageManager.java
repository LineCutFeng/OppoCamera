package com.meicam.sdk;

import java.util.ArrayList;
import java.util.Hashtable;
import java.util.List;

/* loaded from: classes6.dex */
public class NvsAssetPackageManager {
    public static final int ASSET_PACKAGE_ASPECT_RATIO_16v9 = 1;
    public static final int ASSET_PACKAGE_ASPECT_RATIO_18v9 = 32;
    public static final int ASSET_PACKAGE_ASPECT_RATIO_1v1 = 2;
    public static final int ASSET_PACKAGE_ASPECT_RATIO_3v4 = 16;
    public static final int ASSET_PACKAGE_ASPECT_RATIO_4v3 = 8;
    public static final int ASSET_PACKAGE_ASPECT_RATIO_9v16 = 4;
    public static final int ASSET_PACKAGE_ASPECT_RATIO_9v18 = 64;
    public static final int ASSET_PACKAGE_MANAGER_ERROR_ALREADY_INSTALLED = 2;
    public static final int ASSET_PACKAGE_MANAGER_ERROR_ASSET_TYPE = 8;
    public static final int ASSET_PACKAGE_MANAGER_ERROR_DECOMPRESSION = 6;
    public static final int ASSET_PACKAGE_MANAGER_ERROR_IMPROPER_STATUS = 5;
    public static final int ASSET_PACKAGE_MANAGER_ERROR_INVALID_PACKAGE = 7;
    public static final int ASSET_PACKAGE_MANAGER_ERROR_IO = 13;
    public static final int ASSET_PACKAGE_MANAGER_ERROR_META_CONTENT = 10;
    public static final int ASSET_PACKAGE_MANAGER_ERROR_NAME = 1;
    public static final int ASSET_PACKAGE_MANAGER_ERROR_NOT_INSTALLED = 4;
    public static final int ASSET_PACKAGE_MANAGER_ERROR_NO_ERROR = 0;
    public static final int ASSET_PACKAGE_MANAGER_ERROR_PERMISSION = 9;
    public static final int ASSET_PACKAGE_MANAGER_ERROR_RESOURCE = 14;
    public static final int ASSET_PACKAGE_MANAGER_ERROR_SDK_VERSION = 11;
    public static final int ASSET_PACKAGE_MANAGER_ERROR_UPGRADE_VERSION = 12;
    public static final int ASSET_PACKAGE_MANAGER_ERROR_WORKING_INPROGRESS = 3;
    public static final int ASSET_PACKAGE_STATUS_INSTALLING = 1;
    public static final int ASSET_PACKAGE_STATUS_NOTINSTALLED = 0;
    public static final int ASSET_PACKAGE_STATUS_READY = 2;
    public static final int ASSET_PACKAGE_STATUS_UPGRADING = 3;
    public static final int ASSET_PACKAGE_TYPE_ANIMATEDSTICKER = 3;
    public static final int ASSET_PACKAGE_TYPE_ANIMATEDSTICKER_ANIMATION = 16;
    public static final int ASSET_PACKAGE_TYPE_ANIMATEDSTICKER_IN_ANIMATION = 17;
    public static final int ASSET_PACKAGE_TYPE_ANIMATEDSTICKER_OUT_ANIMATION = 18;
    public static final int ASSET_PACKAGE_TYPE_ARSCENE = 6;
    public static final int ASSET_PACKAGE_TYPE_AVATAR_MATERIAL = 15;
    public static final int ASSET_PACKAGE_TYPE_AVATAR_MODEL = 14;
    public static final int ASSET_PACKAGE_TYPE_CAPTIONSTYLE = 2;
    public static final int ASSET_PACKAGE_TYPE_CAPTION_ANIMATION = 10;
    public static final int ASSET_PACKAGE_TYPE_CAPTION_CONTEXT = 8;
    public static final int ASSET_PACKAGE_TYPE_CAPTION_IN_ANIMATION = 11;
    public static final int ASSET_PACKAGE_TYPE_CAPTION_OUT_ANIMATION = 12;
    public static final int ASSET_PACKAGE_TYPE_CAPTION_RENDERER = 9;
    public static final int ASSET_PACKAGE_TYPE_CAPTURESCENE = 5;
    public static final int ASSET_PACKAGE_TYPE_COMPOUND_CAPTION = 7;
    public static final int ASSET_PACKAGE_TYPE_FACE_MESH = 20;
    public static final int ASSET_PACKAGE_TYPE_MAKEUP = 19;
    public static final int ASSET_PACKAGE_TYPE_PROJECT = 22;
    public static final int ASSET_PACKAGE_TYPE_TEMPLATE = 13;
    public static final int ASSET_PACKAGE_TYPE_THEME = 4;
    public static final int ASSET_PACKAGE_TYPE_VIDEOFX = 0;
    public static final int ASSET_PACKAGE_TYPE_VIDEOTRANSITION = 1;
    public static final int ASSET_PACKAGE_TYPE_WARP = 21;
    public static final int TEIMPLATE_FOOTAGE_TYPE_AUDIO = 3;
    public static final int TEIMPLATE_FOOTAGE_TYPE_FREEZE_FRAME = 4;
    public static final int TEIMPLATE_FOOTAGE_TYPE_IMAGE = 2;
    public static final int TEIMPLATE_FOOTAGE_TYPE_VIDEO = 1;
    public static final int TEIMPLATE_FOOTAGE_TYPE_VIDEO_IMAGE = 0;
    long m_internalObject = 0;
    long m_internalCallbackObject = 0;
    long m_internalTemplateCallbackObject = 0;
    AssetPackageManagerCallback m_callback = null;
    GenerateTemplateCallback m_generateTemplateCallback = null;

    /* loaded from: classes6.dex */
    public static class ARSceneBeautyPreset {
        public float amplitude;
        public boolean defaultBeautyEnabled;
        public float defaultBeautyIntensity;
        public boolean enabled;
        public float reddening;
        public boolean sharpenEnabled;
        public float whitening;
    }

    /* loaded from: classes6.dex */
    public static class ARSceneCameraPreset {
        public float fovy;
    }

    /* loaded from: classes6.dex */
    public static class ARSceneShapeBeautificationPreset {
        public float chinWarp;
        public boolean enabled;
        public float eyeCornerStretch;
        public float eyeDistanceWarp;
        public float eyeSizeWarp;
        public float eyebrowWarp;
        public float faceLengthWarp;
        public float faceSizeWarp;
        public float faceWidthWarp;
        public float foreheadWarp;
        public float hairlineWarp;
        public float jawWarp;
        public float malarWarp;
        public float mouthCornerLift;
        public float mouthSizeWarp;
        public float mouthWidthWarp;
        public float noseLengthWarp;
        public float noseWidthWarp;
    }

    /* loaded from: classes6.dex */
    public interface AssetPackageManagerCallback {
        void onFinishAssetPackageInstallation(String str, String str2, int i, int i2);

        void onFinishAssetPackageUpgrading(String str, String str2, int i, int i2);
    }

    /* loaded from: classes6.dex */
    public interface GenerateTemplateCallback {
        void onGenerateTemplatePackageFinished(String str, int i);
    }

    /* loaded from: classes6.dex */
    public static class NvsTemplateCaptionDesc {
        public int clipIndex;
        public String replaceId;
        public ArrayList<NvsTemplateCaptionDesc> subCaptions;
        public String text;
        public int trackIndex;
    }

    /* loaded from: classes6.dex */
    public static class NvsTemplateCompoundCaptionDesc {
        public int clipIndex;
        public ArrayList<NvsTemplateCompoundCaptionItemDesc> itemList;
        public String replaceId;
        public ArrayList<NvsTemplateCompoundCaptionDesc> subCaptions;
        public int trackIndex;
    }

    /* loaded from: classes6.dex */
    public static class NvsTemplateCompoundCaptionItemDesc {
        public int index;
        public String text;
    }

    /* loaded from: classes6.dex */
    public static class NvsTemplateFootageCorrespondingClipInfo {
        public boolean canReplace;
        public int clipIndex;
        public long inpoint;
        public boolean needReverse;
        public long outpoint;
        public int trackIndex;
        public long trimIn;
        public long trimOut;
    }

    /* loaded from: classes6.dex */
    public static class NvsTemplateFootageDesc {
        public boolean canReplace;
        public ArrayList<NvsTemplateFootageCorrespondingClipInfo> correspondingClipInfos;
        public String id;
        public String innerAssetFilePath;
        public ArrayList<String> tags;
        public ArrayList<NvsTemplateFootageDesc> timelineClipFootages;
        public int type;
    }

    public NvsAssetPackageManager(boolean z) {
        nativeSetInternalCallbackObject(z);
        nativeSetTemplateInternalCallbackObject();
    }

    private native boolean nativeChangeTemplateAspectRatio(long j, String str, int i);

    private native String nativeDecodeFile(long j, String str, String str2, boolean z);

    private native ARSceneBeautyPreset nativeGetARSceneAssetPackageBeautyPreset(long j, String str);

    private native ARSceneCameraPreset nativeGetARSceneAssetPackageCameraPreset(long j, String str);

    private native String nativeGetARSceneAssetPackagePrompt(long j, String str);

    private native ARSceneShapeBeautificationPreset nativeGetARSceneAssetPackageShapeBeautificationPreset(long j, String str);

    private native String nativeGetAssetPackageContentType(long j, String str, int i);

    private native String nativeGetAssetPackageIdFromAssetPackageFilePath(long j, String str);

    private native List<String> nativeGetAssetPackageListOfType(long j, int i);

    private native int nativeGetAssetPackageStatus(long j, String str, int i);

    private native int nativeGetAssetPackageSupportedAspectRatio(long j, String str, int i);

    private native int nativeGetAssetPackageVersion(long j, String str, int i);

    private native int nativeGetAssetPackageVersionFromAssetPackageFilePath(long j, String str);

    private native List<NvsTemplateCaptionDesc> nativeGetTemplateCaptions(long j, String str);

    private native List<NvsTemplateCompoundCaptionDesc> nativeGetTemplateCompoundCaptions(long j, String str);

    private native int nativeGetTemplateCurrentAspectRatio(long j, String str);

    private native int nativeGetTemplateDefaultAspectRatio(long j, String str);

    private native List<NvsTemplateFootageDesc> nativeGetTemplateFootages(long j, String str);

    private native String nativeGetVideoFxAssetPackageDescription(long j, String str);

    private native int nativeInstallAssetPackage(long j, String str, String str2, int i, boolean z, StringBuilder sb);

    private native boolean nativeIsARSceneAssetPackageContainFaceMesh(long j, String str);

    private native boolean nativeIsARSceneAssetPackageContainMakeup(long j, String str);

    private native boolean nativeIsARSceneAssetPackageContainWarp(long j, String str);

    private native boolean nativeIsCustomAnimatedSticker(long j, String str);

    private native boolean nativeIsParticleFX(long j, String str);

    private native boolean nativeIsThemeContainMusic(long j, String str);

    private native void nativeSetCallbackInterface(AssetPackageManagerCallback assetPackageManagerCallback);

    private native void nativeSetInternalCallbackObject(boolean z);

    private native void nativeSetTemplateCallbackInterface(GenerateTemplateCallback generateTemplateCallback);

    private native void nativeSetTemplateInternalCallbackObject();

    private native int nativeUninstallAssetPackage(long j, String str, int i);

    private native int nativeUpgradeAssetPackage(long j, String str, String str2, int i, boolean z, StringBuilder sb);

    private native List<NvsExpressionParam> navtiveGetExpValueList(long j, String str, int i);

    private native Hashtable navtiveGetTranslationMap(long j, String str, int i);

    private native boolean navtiveHasAudioInAssetPackage(long j, String str, int i);

    private native boolean navtiveHasDetectionInAssetPackage(long j, String str, int i);

    public boolean changeTemplateAspectRatio(String str, int i) {
        NvsUtils.checkFunctionInMainThread();
        return nativeChangeTemplateAspectRatio(this.m_internalObject, str, i);
    }

    public String decodeFile(String str, String str2, boolean z) {
        NvsUtils.checkFunctionInMainThread();
        return nativeDecodeFile(this.m_internalObject, str, str2, z);
    }

    public ARSceneBeautyPreset getARSceneAssetPackageBeautyPreset(String str) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetARSceneAssetPackageBeautyPreset(this.m_internalObject, str);
    }

    public ARSceneCameraPreset getARSceneAssetPackageCameraPreset(String str) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetARSceneAssetPackageCameraPreset(this.m_internalObject, str);
    }

    public String getARSceneAssetPackagePrompt(String str) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetARSceneAssetPackagePrompt(this.m_internalObject, str);
    }

    public ARSceneShapeBeautificationPreset getARSceneAssetPackageShapeBeautificationPreset(String str) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetARSceneAssetPackageShapeBeautificationPreset(this.m_internalObject, str);
    }

    public String getAssetPackageContentType(String str, int i) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetAssetPackageContentType(this.m_internalObject, str, i);
    }

    public String getAssetPackageIdFromAssetPackageFilePath(String str) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetAssetPackageIdFromAssetPackageFilePath(this.m_internalObject, str);
    }

    public List<String> getAssetPackageListOfType(int i) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetAssetPackageListOfType(this.m_internalObject, i);
    }

    public int getAssetPackageStatus(String str, int i) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetAssetPackageStatus(this.m_internalObject, str, i);
    }

    public int getAssetPackageSupportedAspectRatio(String str, int i) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetAssetPackageSupportedAspectRatio(this.m_internalObject, str, i);
    }

    public int getAssetPackageVersion(String str, int i) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetAssetPackageVersion(this.m_internalObject, str, i);
    }

    public int getAssetPackageVersionFromAssetPackageFilePath(String str) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetAssetPackageVersionFromAssetPackageFilePath(this.m_internalObject, str);
    }

    public List<NvsExpressionParam> getExpValueList(String str, int i) {
        NvsUtils.checkFunctionInMainThread();
        return navtiveGetExpValueList(this.m_internalObject, str, i);
    }

    public List<NvsTemplateCaptionDesc> getTemplateCaptions(String str) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetTemplateCaptions(this.m_internalObject, str);
    }

    public List<NvsTemplateCompoundCaptionDesc> getTemplateCompoundCaptions(String str) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetTemplateCompoundCaptions(this.m_internalObject, str);
    }

    public int getTemplateCurrentAspectRatio(String str) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetTemplateCurrentAspectRatio(this.m_internalObject, str);
    }

    public int getTemplateDefaultAspectRatio(String str) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetTemplateDefaultAspectRatio(this.m_internalObject, str);
    }

    public List<NvsTemplateFootageDesc> getTemplateFootages(String str) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetTemplateFootages(this.m_internalObject, str);
    }

    public Hashtable getTranslationMap(String str, int i) {
        NvsUtils.checkFunctionInMainThread();
        return navtiveGetTranslationMap(this.m_internalObject, str, i);
    }

    public String getVideoFxAssetPackageDescription(String str) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetVideoFxAssetPackageDescription(this.m_internalObject, str);
    }

    public boolean hasAudioInAssetPackage(String str, int i) {
        NvsUtils.checkFunctionInMainThread();
        return navtiveHasAudioInAssetPackage(this.m_internalObject, str, i);
    }

    public boolean hasDetectionInAssetPackage(String str, int i) {
        NvsUtils.checkFunctionInMainThread();
        return navtiveHasDetectionInAssetPackage(this.m_internalObject, str, i);
    }

    public int installAssetPackage(String str, String str2, int i, boolean z, StringBuilder sb) {
        NvsUtils.checkFunctionInMainThread();
        return nativeInstallAssetPackage(this.m_internalObject, str, str2, i, z, sb);
    }

    public boolean isARSceneAssetPackageContainFaceMesh(String str) {
        NvsUtils.checkFunctionInMainThread();
        return nativeIsARSceneAssetPackageContainFaceMesh(this.m_internalObject, str);
    }

    public boolean isARSceneAssetPackageContainMakeup(String str) {
        NvsUtils.checkFunctionInMainThread();
        return nativeIsARSceneAssetPackageContainMakeup(this.m_internalObject, str);
    }

    public boolean isARSceneAssetPackageContainWarp(String str) {
        NvsUtils.checkFunctionInMainThread();
        return nativeIsARSceneAssetPackageContainWarp(this.m_internalObject, str);
    }

    public boolean isCustomAnimatedSticker(String str) {
        NvsUtils.checkFunctionInMainThread();
        return nativeIsCustomAnimatedSticker(this.m_internalObject, str);
    }

    public boolean isParticleFX(String str) {
        NvsUtils.checkFunctionInMainThread();
        return nativeIsParticleFX(this.m_internalObject, str);
    }

    public boolean isThemeContainMusic(String str) {
        NvsUtils.checkFunctionInMainThread();
        return nativeIsThemeContainMusic(this.m_internalObject, str);
    }

    public void setCallbackInterface(AssetPackageManagerCallback assetPackageManagerCallback) {
        NvsUtils.checkFunctionInMainThread();
        this.m_callback = assetPackageManagerCallback;
        nativeSetCallbackInterface(assetPackageManagerCallback);
    }

    public void setGenerateTemplateCallbackInterface(GenerateTemplateCallback generateTemplateCallback) {
        NvsUtils.checkFunctionInMainThread();
        this.m_generateTemplateCallback = generateTemplateCallback;
        nativeSetTemplateCallbackInterface(generateTemplateCallback);
    }

    public void setInternalObject(long j) {
        if (this.m_internalObject != 0) {
            setCallbackInterface(null);
        }
        this.m_internalObject = j;
    }

    public int uninstallAssetPackage(String str, int i) {
        NvsUtils.checkFunctionInMainThread();
        return nativeUninstallAssetPackage(this.m_internalObject, str, i);
    }

    public int upgradeAssetPackage(String str, String str2, int i, boolean z, StringBuilder sb) {
        NvsUtils.checkFunctionInMainThread();
        return nativeUpgradeAssetPackage(this.m_internalObject, str, str2, i, z, sb);
    }
}
