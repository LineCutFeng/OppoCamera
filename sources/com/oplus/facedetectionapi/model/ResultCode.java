package com.oplus.facedetectionapi.model;

import net.butterflytv.rtmp_client.RtmpClient;

/* loaded from: classes5.dex */
public enum ResultCode {
    OK(0),
    E_INVALIDARG(-1),
    E_HANDLE(-2),
    E_OUTOFMEMORY(-3),
    E_FAIL(-4),
    E_DELNOTFOUND(-5),
    E_INVALID_PIXEL_FORMAT(-6),
    E_FILE_NOT_FOUND(-7),
    E_INVALID_FILE_FORMAT(-8),
    E_FILE_EXPIRE(-9),
    E_INVALID_AUTH(-13),
    E_INVALID_APPID(-14),
    E_AUTH_EXPIRE(-15),
    E_UUID_MISMATCH(-16),
    E_ONLINE_AUTH_CONNECT_FAIL(-17),
    E_ONLINE_AUTH_TIMEOUT(-18),
    E_ONLINE_AUTH_INVALID(-19),
    E_LICENSE_IS_NOT_ACTIVABLE(-20),
    E_ACTIVE_FAIL(-21),
    E_ACTIVE_CODE_INVALID(-22),
    E_UNSUPPORTED(-1000),
    E_MISSLICENSE(-1001),
    E_MULTI_CALLS(-1002);
    
    private static final String DESCRIPTION_E_ACTIVE_CODE_INVALID = "invalid active code";
    private static final String DESCRIPTION_E_ACTIVE_FAIL = "license active failed";
    private static final String DESCRIPTION_E_AUTH_EXPIRE = "date expired";
    private static final String DESCRIPTION_E_DELNOTFOUND = "define not found";
    private static final String DESCRIPTION_E_FAIL = "run in fail inside";
    private static final String DESCRIPTION_E_FILE_EXPIRE = "model out of date";
    private static final String DESCRIPTION_E_FILE_NOT_FOUND = "file no found";
    private static final String DESCRIPTION_E_HANDLE = "handle Error,may be cause by sdk out of date or model file incorrect";
    private static final String DESCRIPTION_E_INVALIDARG = "invalid argument";
    private static final String DESCRIPTION_E_INVALID_APPID = "invalid appid";
    private static final String DESCRIPTION_E_INVALID_AUTH = "invalid license";
    private static final String DESCRIPTION_E_INVALID_FILE_FORMAT = "model format error";
    private static final String DESCRIPTION_E_INVALID_PIXEL_FORMAT = "invalid pixel format";
    private static final String DESCRIPTION_E_LICENSE_IS_NOT_ACTIVABLE = "invalid active code";
    private static final String DESCRIPTION_E_MISSLICENSE = "con't find license";
    private static final String DESCRIPTION_E_MULTI_CALLS = "multi calls init license";
    private static final String DESCRIPTION_E_ONLINE_AUTH_CONNECT_FAIL = "online auth connect fail";
    private static final String DESCRIPTION_E_ONLINE_AUTH_INVALID = "check online fail";
    private static final String DESCRIPTION_E_ONLINE_AUTH_TIMEOUT = "check online timeout";
    private static final String DESCRIPTION_E_OUTOFMEMORY = "out of memory";
    private static final String DESCRIPTION_E_UNSUPPORTED = "unsupport function called";
    private static final String DESCRIPTION_E_UUID_MISMATCH = "uuid mismatch";
    private static final String DESCRIPTION_OK = "OK";
    private final int resultCode;

    ResultCode(int i) {
        this.resultCode = i;
    }

    public static String getDescription(int i) {
        switch (i) {
            case -1002:
                return DESCRIPTION_E_MULTI_CALLS;
            case -1001:
                return DESCRIPTION_E_MISSLICENSE;
            case -1000:
                return DESCRIPTION_E_UNSUPPORTED;
            default:
                switch (i) {
                    case RtmpClient.RtmpIOException.URL_MISSING_PROTOCOL:
                        return "invalid active code";
                    case RtmpClient.RtmpIOException.RTMP_AMF_ENCODE_FAIL:
                        return DESCRIPTION_E_ACTIVE_FAIL;
                    case RtmpClient.RtmpIOException.RTMP_SEND_PACKET_FAIL:
                        return "invalid active code";
                    case RtmpClient.RtmpIOException.RTMP_PACKET_TOO_SMALL:
                        return DESCRIPTION_E_ONLINE_AUTH_INVALID;
                    case RtmpClient.RtmpIOException.RTMP_STREAM_BAD_DATASIZE:
                        return DESCRIPTION_E_ONLINE_AUTH_TIMEOUT;
                    case RtmpClient.RtmpIOException.RTMP_MEM_ALLOC_FAIL:
                        return DESCRIPTION_E_ONLINE_AUTH_CONNECT_FAIL;
                    case RtmpClient.RtmpIOException.RTMP_READ_CORRUPT_STREAM:
                        return DESCRIPTION_E_UUID_MISMATCH;
                    case RtmpClient.RtmpIOException.RTMP_KEYFRAME_TS_MISMATCH:
                        return DESCRIPTION_E_AUTH_EXPIRE;
                    case RtmpClient.RtmpIOException.CONNECTION_LOST:
                        return DESCRIPTION_E_INVALID_APPID;
                    case RtmpClient.RtmpIOException.RTMP_CONNECT_FAIL:
                        return DESCRIPTION_E_INVALID_AUTH;
                    default:
                        switch (i) {
                            case -9:
                                return DESCRIPTION_E_FILE_EXPIRE;
                            case -8:
                                return DESCRIPTION_E_INVALID_FILE_FORMAT;
                            case -7:
                                return DESCRIPTION_E_FILE_NOT_FOUND;
                            case -6:
                                return DESCRIPTION_E_INVALID_PIXEL_FORMAT;
                            case -5:
                                return DESCRIPTION_E_DELNOTFOUND;
                            case -4:
                                return DESCRIPTION_E_FAIL;
                            case -3:
                                return DESCRIPTION_E_OUTOFMEMORY;
                            case -2:
                                return DESCRIPTION_E_HANDLE;
                            case -1:
                                return "invalid argument";
                            case 0:
                                return "OK";
                            default:
                                return null;
                        }
                }
        }
    }

    public int getValue() {
        return this.resultCode;
    }
}
