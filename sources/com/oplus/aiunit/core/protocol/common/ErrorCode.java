package com.oplus.aiunit.core.protocol.common;

import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import com.oplus.tbluniformeditor.plugins.transform.Const;

/* loaded from: classes6.dex */
public enum ErrorCode {
    UNKNOWN(-1),
    kErrorNone(0),
    kErrorOperationNoPerm(1),
    kErrorNoSuchFileOrDirectory(2),
    kErrorIOError(5),
    kErrorParamLengthMismatch(7),
    kErrorNoMemory(12),
    kErrorPermissionDenied(13),
    kErrorBusy(16),
    kErrorFileExists(17),
    kErrorNotADirectory(20),
    kErrorIsADirectory(21),
    kErrorInvalidParam(22),
    kErrorTooManyFiles(24),
    kErrorFileTooBig(27),
    kErrorReadOnlyFile(30),
    kErrorOutOfMathDomain(33),
    kErrorOutOfMathRange(34),
    kErrorFileNameTooLong(36),
    kErrorMethodNotImplement(38),
    kErrorDirectoryNotEmpty(39),
    kErrorNoDataAvailable(61),
    kErrorTimeOut(62),
    kErrorOutOfResources(63),
    kErrorCommunication(70),
    kErrorProtocol(71),
    kErrorCannotExecASharedLib(83),
    kErrorNoBufferSpace(105),
    kErrorRemoteDead(106),
    KErrorNetworkUnavailable(107),
    kErrorStop(108),
    kErrorRequestLimit(109),
    kErrorCancelledByUser(110),
    kErrorEnvFailed(200),
    kErrorGetRuntime(201),
    kErrorInterrupt(202),
    kErrorNewTask(EventType.SCENE_MODE_AUDIO_IN),
    kErrorScheduleApi(EventType.SCENE_MODE_CAMERA),
    kErrorTaskPending(EventType.SCENE_MODE_VIDEO),
    kErrorRepeatedTask(EventType.SCENE_MODE_DOWNLOAD),
    kErrorInvalidTask(207),
    kErrorRepeatedLlmTask(EventType.SCENE_MODE_AUDIO_CALL),
    kErrorEnvBattery(EventType.SCENE_MODE_GAME),
    kErrorEnvMemory(EventType.SCENE_MODE_VIDEO_LIVE),
    kErrorEnvGaming(EventType.SCENE_MODE_HOLIDAY),
    kErrorEnvNetwork(EventType.SCENE_MODE_FILE_UPLOAD),
    kErrorEnvPower(EventType.SCENE_MODE_MUSIC_PLAY),
    kErrorEnvTemperature(EventType.SCENE_MODE_BT_DEVICE),
    kErrorScreenState(EventType.SCENE_MODE_LEARNING),
    kErrorLlmOapAlive(EventType.SCENE_MODE_NAVIGATION),
    kErrorChargeState(EventType.SCENE_MODE_VPN),
    kErrorEngineNotFound(300),
    kErrorConfigFileInvalid(301),
    kErrorConfigInvalid(302),
    kErrorModelFileNotFound(303),
    kErrorModelFileInvalid(304),
    kErrorInvalidServiceState(305),
    kErrorCodeExpiration(306),
    kErrorNotReady(307),
    kErrorVersionMismatch(308),
    kErrorServiceVersionOutOfDate(309),
    kErrorClientVersionOutOfDate(310),
    kErrorNoNeed(311),
    kErrorPluginVersion(312),
    kErrorPluginManifest(313),
    kErrorCheckSumInvalid(314),
    kErrorOaaNotFound(350),
    kErrorNotInit(400),
    kErrorPluginNotFound(401),
    kErrorPluginNoVersion(402),
    kErrorPluginNoPluginImplementation(403),
    kErrorPluginClassNotInstantiation(404),
    kErrorAssetsFilesIllegal(Const.TRANSFORM_CODE_ROAD_COUNT_INVALID),
    kErrorAssetsCopyFailed(406),
    kErrorPluginLoadFailed(407),
    kErrorNoClassLoader(408),
    kErrorNoPluginContext(Const.TRANSFORM_CODE_INPUT_MAP_INDEX_INVALID),
    kErrorPluginPathNotExists(410),
    KErrorClassNotFound(411),
    kErrorMDPError(500),
    kErrorSynchronizeFailed(501),
    kErrorPluginNotUsable(502),
    kErrorFileCRCError(503),
    kErrorNoUpdate(504),
    kErrorNoRemoteConfig(505),
    kErrorConfigNotIllegalNoDownloadParam(506),
    kErrorDownloadError(507),
    kErrorSyncFailed(508),
    kErrorDetectorHasEmptyEngine(509),
    kErrorDetectorUpdateSubEngineFailed(510),
    kErrorUnknownConfig(511),
    kErrorDownloadNotAllowed(512),
    kErrorUpdateInMainThread(513),
    kErrorUpdateButNoListener(514),
    kErrorUpdateWaitFailed(515),
    kErrorRouteDisabled(600),
    kErrorRouteNotFound(601),
    kErrorApiLevelNotSupported(700),
    kErrorSdkVersionNotSupported(701),
    kErrorAIUnitVersionNotSupported(702),
    kErrorOSVersionNotSupported(703),
    kErrorDeviceNotSupported(704),
    kErrorUnitNotFound(800),
    kErrorDetectorNotFound(801),
    kErrorAuthorizeFail(802),
    kErrorRouterFail(803),
    kErrorAttachFail(804),
    kErrorProcessFail(805),
    kErrorLowMemory(900),
    kErrorLowBattery(901),
    kErrorLowPowerSaveModel(902),
    kErrorOverload(903),
    kErrorHighTemperature(904),
    kErrorUserForceLocal(905),
    kErrorPrivacyReject(906),
    kErrorUrlEmpty(907),
    kErrorNoInternet(950),
    kErrorNoDownload(951),
    kErrorSwitchClose(952),
    kErrorNoApply(953),
    kErrorApplying(954),
    kErrorApplyFail(955),
    kErrorNoAccount(956),
    kErrorOffline(957),
    kErrorDetectNotInit(958),
    kErrorDetectNotAvailable(959),
    kErrorInProcessing(960),
    kErrorDetectNotInstalled(961),
    kErrorConcurrencyError(962);
    
    private int value;

    ErrorCode(int i) {
        this.value = i;
    }

    public static ErrorCode find(int i) {
        ErrorCode errorCode;
        int i2 = 0;
        while (true) {
            if (i2 >= values().length) {
                errorCode = null;
                break;
            } else if (values()[i2].equals(i)) {
                errorCode = values()[i2];
                break;
            } else {
                i2++;
            }
        }
        if (errorCode == null) {
            return UNKNOWN;
        }
        return errorCode;
    }

    public boolean equals(int i) {
        if (this.value == i) {
            return true;
        }
        return false;
    }

    public int value() {
        return this.value;
    }
}
