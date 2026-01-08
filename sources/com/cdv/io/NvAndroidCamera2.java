package com.cdv.io;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.CaptureFailure;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.hardware.camera2.params.MeteringRectangle;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.media.CamcorderProfile;
import android.media.Image;
import android.media.ImageReader;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaRecorder;
import android.os.Handler;
import android.util.Log;
import android.util.Range;
import android.util.Rational;
import android.util.Size;
import android.view.OrientationEventListener;
import com.cdv.io.NvAndroidAudioRecorder;
import com.oplus.aiunit.vision.df1;
import com.oplus.tblplayer.misc.MediaInfo;
import com.videoeditor.requestconverter.utils.VideoUtils;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes5.dex */
public class NvAndroidCamera2 {
    private static final int MEISHE_FLASH_MODE_AUTO = 2;
    private static final int MEISHE_FLASH_MODE_OFF = 0;
    private static final int MEISHE_FLASH_MODE_ON = 1;
    private static final int MEISHE_FLASH_MODE_TORCH = 3;
    private static final String TAG = "Meishe Camera2";
    private static final long m_replyTimeout = 10000;
    private CameraCharacteristics m_cameraCharacteristics;
    private CameraDevice m_cameraDevice;
    private String m_cameraId;
    private int m_cameraIndex;
    public CameraInfo m_cameraInfo;
    private CameraCaptureSession m_captureSession;
    private Handler m_handler;
    private ImageReader m_imageReader;
    private ImageReader m_imageReaderToTakePicture;
    private MediaRecorder m_mediaRecorder;
    private OrientationEventListener m_orientationEventListener;
    private Size m_previewSize;
    private CaptureRequest.Builder m_requestBuilder;
    private SurfaceTexture m_surfaceTexture;
    private int m_texId;
    private boolean m_verbose;
    private CaptureRequest.Key m_zoomRatioKey;
    private CameraCharacteristics.Key m_zoomRatioRangeKey;
    private boolean m_previewWithImageReader = false;
    private boolean m_needAccessPreviewDataWithCPU = false;
    private int m_expectedFps = 30;
    private boolean m_openingCameraDevice = false;
    private boolean m_openCameraDeviceSucceeded = false;
    private AtomicReference<CameraCaptureSession> m_captureSessionWaitingClose = new AtomicReference<>();
    private AtomicReference<CameraCaptureSession> m_captureSessionWaitingReady = new AtomicReference<>();
    private boolean m_capturePictureWithNewSession = false;
    private boolean m_capturePictureSucceeded = false;
    private NvAndroidAudioRecorder m_audioRecorder = null;
    private boolean m_isRecording = false;
    private AtomicReference<CaptureRequest> m_captureRequestToSync = new AtomicReference<>();
    private boolean m_isFocusing = false;
    private float m_zoomRatio = 1.0f;
    private int m_flashMode = 0;
    private int m_currentOrientationAngle = -1;
    private int m_lastValidOrientationAngle = -1;
    private NvSyncEvent m_replyEvent = new NvSyncEvent(false);
    private final CameraDevice.StateCallback m_cameraDeviceStateCallback = new CameraDevice.StateCallback() { // from class: com.cdv.io.NvAndroidCamera2.9
        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onDisconnected(CameraDevice cameraDevice) {
            Log.e(NvAndroidCamera2.TAG, "Camera '" + cameraDevice.getId() + "' has been disconnected!");
            if (NvAndroidCamera2.this.m_openingCameraDevice) {
                NvAndroidCamera2.this.m_cameraDevice = cameraDevice;
                NvAndroidCamera2.this.m_openingCameraDevice = false;
                NvAndroidCamera2.this.m_openCameraDeviceSucceeded = false;
                NvAndroidCamera2.this.m_replyEvent.setEvent();
                return;
            }
            NvAndroidCamera2.notifyCameraDisconnected(NvAndroidCamera2.this.m_cameraIndex);
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onError(CameraDevice cameraDevice, int i) {
            Log.e(NvAndroidCamera2.TAG, "Camera '" + cameraDevice.getId() + "' has has encountered a serious error! errno=" + i);
            if (NvAndroidCamera2.this.m_openingCameraDevice) {
                NvAndroidCamera2.this.m_cameraDevice = cameraDevice;
                NvAndroidCamera2.this.m_openingCameraDevice = false;
                NvAndroidCamera2.this.m_openCameraDeviceSucceeded = false;
                NvAndroidCamera2.this.m_replyEvent.setEvent();
                return;
            }
            NvAndroidCamera2.notifyCameraError(NvAndroidCamera2.this.m_cameraIndex, i);
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onOpened(CameraDevice cameraDevice) {
            NvAndroidCamera2.this.m_cameraDevice = cameraDevice;
            NvAndroidCamera2.this.m_openingCameraDevice = false;
            NvAndroidCamera2.this.m_openCameraDeviceSucceeded = true;
            NvAndroidCamera2.this.m_replyEvent.setEvent();
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onClosed(CameraDevice cameraDevice) {
        }
    };
    final CameraCaptureSession.StateCallback m_cameraCaptureSessionStateCallback = new CameraCaptureSession.StateCallback() { // from class: com.cdv.io.NvAndroidCamera2.10
        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onClosed(CameraCaptureSession cameraCaptureSession) {
            if (NvAndroidCamera2.this.m_captureSessionWaitingClose.compareAndSet(cameraCaptureSession, null)) {
                NvAndroidCamera2.this.m_replyEvent.setEvent();
            }
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onConfigureFailed(CameraCaptureSession cameraCaptureSession) {
            Log.e(NvAndroidCamera2.TAG, "Failed to configure camera capture session!");
            NvAndroidCamera2.this.m_captureSession = null;
            NvAndroidCamera2.this.m_replyEvent.setEvent();
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onConfigured(CameraCaptureSession cameraCaptureSession) {
            NvAndroidCamera2.this.m_captureSession = cameraCaptureSession;
            NvAndroidCamera2.this.m_replyEvent.setEvent();
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onReady(CameraCaptureSession cameraCaptureSession) {
            if (NvAndroidCamera2.this.m_captureSessionWaitingReady.compareAndSet(cameraCaptureSession, null)) {
                NvAndroidCamera2.this.m_replyEvent.setEvent();
            }
        }
    };
    final CameraCaptureSession.CaptureCallback m_cameraCaptureSessionCaptureCallback = new CameraCaptureSession.CaptureCallback() { // from class: com.cdv.io.NvAndroidCamera2.11
        private void process(CaptureResult captureResult) {
            Integer num = (Integer) captureResult.get(CaptureResult.CONTROL_AF_STATE);
            if (num == null) {
                return;
            }
            if ((num.intValue() == 4 || num.intValue() == 5) && NvAndroidCamera2.this.m_isFocusing) {
                boolean z = false;
                NvAndroidCamera2.this.m_isFocusing = false;
                int i = NvAndroidCamera2.this.m_cameraIndex;
                if (num.intValue() == 4) {
                    z = true;
                }
                NvAndroidCamera2.notifyAutoFocusComplete(i, z);
            }
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
            process(totalCaptureResult);
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureFailed(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureFailure captureFailure) {
            if (captureFailure.getReason() == 0) {
                Log.e(NvAndroidCamera2.TAG, "A capture request has failed!");
            }
            if (NvAndroidCamera2.this.m_captureRequestToSync.compareAndSet(captureRequest, null)) {
                AtomicBoolean atomicBoolean = (AtomicBoolean) captureRequest.getTag();
                if (atomicBoolean != null) {
                    atomicBoolean.set(false);
                }
                NvAndroidCamera2.this.m_replyEvent.setEvent();
            }
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureProgressed(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureResult captureResult) {
            process(captureResult);
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureStarted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, long j, long j2) {
            if (NvAndroidCamera2.this.m_captureRequestToSync.compareAndSet(captureRequest, null)) {
                AtomicBoolean atomicBoolean = (AtomicBoolean) captureRequest.getTag();
                if (atomicBoolean != null) {
                    atomicBoolean.set(true);
                }
                NvAndroidCamera2.this.m_replyEvent.setEvent();
            }
        }
    };

    /* loaded from: classes5.dex */
    public class CameraInfo {
        public float m_aeCompenationStep;
        public int m_cpuAccessibleImageFormat;
        public int m_hardwareLevel;
        public Size[] m_imageReaderVideoSizeArray;
        public int m_maxAECompensation;
        public float m_maxZoomRatio;
        public Size[] m_mediaRecorderVideoSizeArray;
        public int m_minAECompensation;
        public Rect m_sensorActiveArrayRect;
        public boolean m_supportAutoExposure;
        public boolean m_supportAutoExposureArea;
        public boolean m_supportAutoFocus;
        public boolean m_supportAutoWhiteBalanceArea;
        public boolean m_supportBuiltinZoomRatio;
        public boolean m_supportContinuousFocus;
        public boolean m_supportFlash;
        public boolean m_supportFocusArea;
        public boolean m_supportOpticalStabilization;
        public Size[] m_surfaceTextureVideoSizeArray;

        private CameraInfo(CameraCharacteristics cameraCharacteristics) {
            this.m_hardwareLevel = 2;
            this.m_cpuAccessibleImageFormat = 0;
            this.m_supportFlash = false;
            this.m_supportAutoFocus = false;
            this.m_supportContinuousFocus = false;
            this.m_supportFocusArea = false;
            this.m_supportAutoExposure = false;
            this.m_supportAutoExposureArea = false;
            this.m_supportAutoWhiteBalanceArea = false;
            this.m_supportBuiltinZoomRatio = false;
            this.m_maxZoomRatio = 1.0f;
            this.m_minAECompensation = 0;
            this.m_maxAECompensation = 0;
            this.m_aeCompenationStep = 0.0f;
            this.m_supportOpticalStabilization = false;
            int intValue = ((Integer) cameraCharacteristics.get(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL)).intValue();
            this.m_hardwareLevel = intValue;
            Log.d(NvAndroidCamera2.TAG, "Camera hardware level: ".concat(intValue == 2 ? "LEGACY" : intValue == 0 ? "LIMITED" : intValue == 1 ? "FULL" : intValue == 3 ? "LEVEL 3" : intValue == 4 ? "EXTERNAL" : MediaInfo.RENDERER_TYPE_UNKNOWN));
            this.m_sensorActiveArrayRect = (Rect) cameraCharacteristics.get(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE);
            if (NvAndroidCamera2.this.m_verbose) {
                Log.d(NvAndroidCamera2.TAG, "SENSOR_INFO_PIXEL_ARRAY_SIZE: " + ((Size) cameraCharacteristics.get(CameraCharacteristics.SENSOR_INFO_PIXEL_ARRAY_SIZE)).toString());
                Log.d(NvAndroidCamera2.TAG, "SENSOR_INFO_ACTIVE_ARRAY_SIZE: " + this.m_sensorActiveArrayRect.toString());
            }
            StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) cameraCharacteristics.get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
            if (streamConfigurationMap.isOutputSupportedFor(35)) {
                this.m_cpuAccessibleImageFormat = 35;
            } else {
                Log.e(NvAndroidCamera2.TAG, "We can't select a proper CPU accessible image format!");
            }
            this.m_surfaceTextureVideoSizeArray = streamConfigurationMap.getOutputSizes(SurfaceTexture.class);
            this.m_imageReaderVideoSizeArray = streamConfigurationMap.getOutputSizes(this.m_cpuAccessibleImageFormat);
            this.m_mediaRecorderVideoSizeArray = streamConfigurationMap.getOutputSizes(MediaRecorder.class);
            this.m_supportFlash = ((Boolean) cameraCharacteristics.get(CameraCharacteristics.FLASH_INFO_AVAILABLE)).booleanValue();
            int[] iArr = (int[]) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AF_AVAILABLE_MODES);
            for (int i : iArr) {
                if (i == 1) {
                    this.m_supportAutoFocus = true;
                } else if (i == 3) {
                    this.m_supportContinuousFocus = true;
                }
            }
            this.m_supportFocusArea = ((Integer) cameraCharacteristics.get(CameraCharacteristics.CONTROL_MAX_REGIONS_AF)).intValue() >= 1;
            boolean z = ((Integer) cameraCharacteristics.get(CameraCharacteristics.CONTROL_MAX_REGIONS_AE)).intValue() >= 1;
            this.m_supportAutoExposureArea = z;
            this.m_supportAutoExposure = z;
            this.m_supportAutoWhiteBalanceArea = ((Integer) cameraCharacteristics.get(CameraCharacteristics.CONTROL_MAX_REGIONS_AWB)).intValue() >= 1;
            if (NvAndroidCamera2.this.m_zoomRatioRangeKey != null) {
                try {
                    Range range = (Range) cameraCharacteristics.get(NvAndroidCamera2.this.m_zoomRatioRangeKey);
                    if (range != null) {
                        if (NvAndroidCamera2.this.m_verbose) {
                            Log.d(NvAndroidCamera2.TAG, "CONTROL_ZOOM_RATIO_RANGE: " + range);
                        }
                        if (((Float) range.getUpper()).floatValue() > 1.0f) {
                            this.m_maxZoomRatio = ((Float) range.getUpper()).floatValue();
                            this.m_supportBuiltinZoomRatio = true;
                        }
                    }
                } catch (Exception e) {
                    df1.a(e, new StringBuilder(""), NvAndroidCamera2.TAG);
                }
            }
            if (!this.m_supportBuiltinZoomRatio) {
                this.m_maxZoomRatio = ((Float) cameraCharacteristics.get(CameraCharacteristics.SCALER_AVAILABLE_MAX_DIGITAL_ZOOM)).floatValue();
                if (NvAndroidCamera2.this.m_verbose) {
                    Log.d(NvAndroidCamera2.TAG, "SCALER_AVAILABLE_MAX_DIGITAL_ZOOM: " + this.m_maxZoomRatio);
                }
            }
            Range range2 = (Range) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AE_COMPENSATION_RANGE);
            this.m_minAECompensation = ((Integer) range2.getLower()).intValue();
            this.m_maxAECompensation = ((Integer) range2.getUpper()).intValue();
            Rational rational = (Rational) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AE_COMPENSATION_STEP);
            this.m_aeCompenationStep = rational.floatValue();
            if (NvAndroidCamera2.this.m_verbose) {
                Log.d(NvAndroidCamera2.TAG, "CONTROL_AE_COMPENSATION_RANGE: " + range2.toString());
                Log.d(NvAndroidCamera2.TAG, "CONTROL_AE_COMPENSATION_STEP: " + rational.toString());
            }
            int[] iArr2 = (int[]) cameraCharacteristics.get(CameraCharacteristics.LENS_INFO_AVAILABLE_OPTICAL_STABILIZATION);
            if (iArr2 != null) {
                for (int i2 : iArr2) {
                    if (i2 == 1) {
                        this.m_supportOpticalStabilization = true;
                        return;
                    }
                }
            }
        }
    }

    private NvAndroidCamera2(Context context, int i, String str, Handler handler, int i2, boolean z) {
        this.m_verbose = false;
        try {
            this.m_zoomRatioRangeKey = (CameraCharacteristics.Key) CameraCharacteristics.class.getField("CONTROL_ZOOM_RATIO_RANGE").get(CameraCharacteristics.class);
            this.m_zoomRatioKey = (CaptureRequest.Key) CaptureRequest.class.getField("CONTROL_ZOOM_RATIO").get(CaptureRequest.class);
        } catch (Exception e) {
            df1.a(e, new StringBuilder(""), TAG);
        }
        this.m_cameraIndex = i;
        this.m_cameraId = str;
        this.m_handler = handler;
        this.m_texId = i2;
        this.m_verbose = z;
        CameraCharacteristics cameraCharacteristics = ((CameraManager) context.getSystemService("camera")).getCameraCharacteristics(str);
        this.m_cameraCharacteristics = cameraCharacteristics;
        this.m_cameraInfo = new CameraInfo(cameraCharacteristics);
        this.m_orientationEventListener = new OrientationEventListener(context, 3) { // from class: com.cdv.io.NvAndroidCamera2.1
            @Override // android.view.OrientationEventListener
            public void onOrientationChanged(int i3) {
                synchronized (NvAndroidCamera2.this) {
                    NvAndroidCamera2.this.m_currentOrientationAngle = i3;
                    if (i3 != -1) {
                        NvAndroidCamera2.this.m_lastValidOrientationAngle = i3;
                    }
                }
            }
        };
    }

    private int calcMediaRecorderOrientationHint() {
        int i;
        int phasedDeviceOrienationAngle = getPhasedDeviceOrienationAngle();
        CameraCharacteristics cameraCharacteristics = this.m_cameraCharacteristics;
        boolean z = false;
        if (!(cameraCharacteristics == null || ((Integer) cameraCharacteristics.get(CameraCharacteristics.LENS_FACING)).intValue() == 0)) {
            z = true;
        }
        int intValue = ((Integer) this.m_cameraCharacteristics.get(CameraCharacteristics.SENSOR_ORIENTATION)).intValue();
        if (z) {
            i = intValue + phasedDeviceOrienationAngle;
        } else {
            i = (intValue - phasedDeviceOrienationAngle) + 360;
        }
        return i % 360;
    }

    private Rect calcRectFromNormalizedPreviewRect(float f, float f2, float f3, float f4) {
        int width = this.m_cameraInfo.m_sensorActiveArrayRect.width();
        int height = this.m_cameraInfo.m_sensorActiveArrayRect.height();
        Rect rect = (Rect) this.m_requestBuilder.get(CaptureRequest.SCALER_CROP_REGION);
        if (rect == null) {
            rect = new Rect(0, 0, width, height);
        }
        int width2 = rect.width();
        int height2 = rect.height();
        float f5 = (float) width2;
        int floor = (int) Math.floor((double) (((f + 1.0f) / 2.0f) * f5));
        int ceil = (int) Math.ceil((double) (((f2 + 1.0f) / 2.0f) * f5));
        float f6 = (float) height2;
        int ceil2 = (int) Math.ceil((double) (f6 - (((f3 + 1.0f) / 2.0f) * f6)));
        int min = Math.min(Math.max(floor, 0), width - 1);
        int min2 = Math.min(Math.max(ceil, min + 1), width);
        int min3 = Math.min(Math.max((int) Math.floor((double) (f6 - (((f4 + 1.0f) / 2.0f) * f6))), 0), height - 1);
        Rect rect2 = new Rect(min, min3, min2, Math.min(Math.max(ceil2, min3 + 1), height));
        rect2.offset(rect.left, rect.top);
        return rect2;
    }

    private int calcVideoBitRate(int i, int i2, int i3, int i4, int i5) {
        int i6 = i * i2;
        return (int) (((((long) (i4 * i5)) * ((long) i3)) + ((long) (i6 / 2))) / ((long) i6));
    }

    private void doStartAutoExposure(Rect rect) {
        try {
            if (((Integer) this.m_requestBuilder.get(CaptureRequest.CONTROL_AE_MODE)).intValue() != 1) {
                this.m_requestBuilder.set(CaptureRequest.CONTROL_AE_MODE, 1);
            }
            if (rect != null) {
                this.m_requestBuilder.set(CaptureRequest.CONTROL_AE_REGIONS, new MeteringRectangle[]{new MeteringRectangle(rect, 1)});
            } else {
                this.m_requestBuilder.set(CaptureRequest.CONTROL_AE_REGIONS, null);
            }
            this.m_captureSession.setRepeatingRequest(this.m_requestBuilder.build(), this.m_cameraCaptureSessionCaptureCallback, this.m_handler);
        } catch (Exception e) {
            df1.a(e, new StringBuilder(""), TAG);
        }
    }

    private boolean doStartFocus() {
        try {
            Integer num = (Integer) this.m_requestBuilder.get(CaptureRequest.CONTROL_AF_MODE);
            if (num == null || num.intValue() != 1) {
                this.m_requestBuilder.set(CaptureRequest.CONTROL_AF_MODE, 1);
                this.m_captureSession.setRepeatingRequest(this.m_requestBuilder.build(), this.m_cameraCaptureSessionCaptureCallback, this.m_handler);
            }
            this.m_requestBuilder.set(CaptureRequest.CONTROL_AF_TRIGGER, 1);
            this.m_captureSession.capture(this.m_requestBuilder.build(), this.m_cameraCaptureSessionCaptureCallback, this.m_handler);
            this.m_isFocusing = true;
            return true;
        } catch (Exception e) {
            Log.e(TAG, "" + e.getMessage());
            return false;
        } finally {
            this.m_requestBuilder.set(CaptureRequest.CONTROL_AF_TRIGGER, 0);
        }
    }

    private void drainImageReader() {
        try {
            notifyCloseAcquiredImages(this.m_cameraIndex);
            while (true) {
                Image acquireLatestImage = this.m_imageReader.acquireLatestImage();
                if (acquireLatestImage != null) {
                    acquireLatestImage.close();
                } else {
                    return;
                }
            }
        } catch (Exception e) {
            df1.a(e, new StringBuilder(""), TAG);
        }
    }

    private static ArrayList<MediaCodecInfo> getAvcEncoderInfos() {
        boolean z;
        ArrayList<MediaCodecInfo> arrayList = new ArrayList<>();
        try {
            MediaCodecInfo[] codecInfos = new MediaCodecList(1).getCodecInfos();
            for (MediaCodecInfo mediaCodecInfo : codecInfos) {
                if (mediaCodecInfo.isEncoder()) {
                    String[] supportedTypes = mediaCodecInfo.getSupportedTypes();
                    int length = supportedTypes.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            z = false;
                            break;
                        } else if (supportedTypes[i].equals("video/avc")) {
                            z = true;
                            break;
                        } else {
                            i++;
                        }
                    }
                    if (z) {
                        arrayList.add(mediaCodecInfo);
                    }
                }
            }
        } catch (Exception e) {
            df1.a(e, new StringBuilder(""), TAG);
        }
        return arrayList;
    }

    private int getPhasedOrientationAngle(int i) {
        if (i <= 45 || i >= 315) {
            return 0;
        }
        if (i < 135) {
            return 90;
        }
        if (i <= 225) {
            return 180;
        }
        return 270;
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x0036  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0057  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x00b5  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void initCaptureRequestBuilder(android.hardware.camera2.CaptureRequest.Builder r10) {
        /*
            r9 = this;
            android.hardware.camera2.CaptureRequest$Key r0 = android.hardware.camera2.CaptureRequest.CONTROL_MODE
            r1 = 1
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r10.set(r0, r1)
            r9.setupRequestBuilderWithFlashMode(r10)
            com.cdv.io.NvAndroidCamera2$CameraInfo r0 = r9.m_cameraInfo
            boolean r2 = r0.m_supportContinuousFocus
            if (r2 == 0) goto L_0x001e
            android.hardware.camera2.CaptureRequest$Key r0 = android.hardware.camera2.CaptureRequest.CONTROL_AF_MODE
            r1 = 3
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
        L_0x001a:
            r10.set(r0, r1)
            goto L_0x0025
        L_0x001e:
            boolean r0 = r0.m_supportAutoFocus
            if (r0 == 0) goto L_0x0025
            android.hardware.camera2.CaptureRequest$Key r0 = android.hardware.camera2.CaptureRequest.CONTROL_AF_MODE
            goto L_0x001a
        L_0x0025:
            android.hardware.camera2.CameraCharacteristics r0 = r9.m_cameraCharacteristics
            android.hardware.camera2.CameraCharacteristics$Key r1 = android.hardware.camera2.CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES
            java.lang.Object r0 = r0.get(r1)
            android.util.Range[] r0 = (android.util.Range[]) r0
            boolean r1 = r9.m_verbose
            java.lang.String r2 = "Meishe Camera2"
            r3 = 0
            if (r1 == 0) goto L_0x0054
            int r1 = r0.length
            r4 = r3
        L_0x0038:
            if (r4 >= r1) goto L_0x0054
            r5 = r0[r4]
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "AE fps range: "
            r6.<init>(r7)
            java.lang.String r5 = r5.toString()
            r6.append(r5)
            java.lang.String r5 = r6.toString()
            android.util.Log.d(r2, r5)
            int r4 = r4 + 1
            goto L_0x0038
        L_0x0054:
            int r1 = r0.length
            if (r1 <= 0) goto L_0x00b1
            r1 = r0[r3]
            java.lang.Comparable r1 = r1.getLower()
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
            r4 = 1000(0x3e8, float:1.401E-42)
            if (r1 < r4) goto L_0x006a
            r1 = 1148846080(0x447a0000, float:1000.0)
            goto L_0x006c
        L_0x006a:
            r1 = 1065353216(0x3f800000, float:1.0)
        L_0x006c:
            r4 = -1
            r5 = 0
        L_0x006e:
            int r6 = r0.length
            if (r3 >= r6) goto L_0x00aa
            r6 = r0[r3]
            java.lang.Comparable r7 = r6.getLower()
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r7 = r7.intValue()
            java.lang.Comparable r6 = r6.getUpper()
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r6 = r6.intValue()
            int r6 = r6 + r7
            float r6 = (float) r6
            r7 = 1073741824(0x40000000, float:2.0)
            float r7 = r7 * r1
            float r6 = r6 / r7
            if (r4 < 0) goto L_0x00a5
            int r7 = r9.m_expectedFps
            float r7 = (float) r7
            float r7 = r6 - r7
            float r7 = java.lang.Math.abs(r7)
            int r8 = r9.m_expectedFps
            float r8 = (float) r8
            float r8 = r5 - r8
            float r8 = java.lang.Math.abs(r8)
            int r7 = (r7 > r8 ? 1 : (r7 == r8 ? 0 : -1))
            if (r7 >= 0) goto L_0x00a7
        L_0x00a5:
            r4 = r3
            r5 = r6
        L_0x00a7:
            int r3 = r3 + 1
            goto L_0x006e
        L_0x00aa:
            android.hardware.camera2.CaptureRequest$Key r1 = android.hardware.camera2.CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE
            r0 = r0[r4]
            r10.set(r1, r0)
        L_0x00b1:
            boolean r0 = r9.m_verbose
            if (r0 == 0) goto L_0x00cc
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Current AE fps range: "
            r0.<init>(r1)
            android.hardware.camera2.CaptureRequest$Key r1 = android.hardware.camera2.CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE
            java.lang.Object r1 = r10.get(r1)
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            android.util.Log.d(r2, r0)
        L_0x00cc:
            r9.setupCropRegionByZoomRatio(r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cdv.io.NvAndroidCamera2.initCaptureRequestBuilder(android.hardware.camera2.CaptureRequest$Builder):void");
    }

    public static boolean isLegacyCamera(Context context) {
        try {
            CameraManager cameraManager = (CameraManager) context.getSystemService("camera");
            if (((Integer) cameraManager.getCameraCharacteristics(cameraManager.getCameraIdList()[0]).get(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL)).intValue() == 2) {
                return true;
            }
            return false;
        } catch (Exception e) {
            df1.a(e, new StringBuilder(""), TAG);
            return true;
        }
    }

    /* access modifiers changed from: private */
    public static native void notifyAudioRecordData(int i, ByteBuffer byteBuffer, int i2);

    /* access modifiers changed from: private */
    public static native void notifyAutoFocusComplete(int i, boolean z);

    /* access modifiers changed from: private */
    public static native void notifyCameraDisconnected(int i);

    /* access modifiers changed from: private */
    public static native void notifyCameraError(int i, int i2);

    private static native void notifyCloseAcquiredImages(int i);

    /* access modifiers changed from: private */
    public static native void notifyImageReaderImageAvailable(int i);

    /* access modifiers changed from: private */
    public static native void notifyMediaRecorderError(int i, int i2, int i3);

    /* access modifiers changed from: private */
    public static native void notifyMediaRecorderInfo(int i, int i2, int i3);

    /* access modifiers changed from: private */
    public static native void notifyPictureTaken(int i, Image image);

    /* access modifiers changed from: private */
    public static native void notifySurfaceTextureFrameAvailable(int i);

    public static NvAndroidCamera2 open(Context context, int i, String str, Handler handler, int i2, boolean z) {
        try {
            NvAndroidCamera2 nvAndroidCamera2 = new NvAndroidCamera2(context, i, str, handler, i2, z);
            if (nvAndroidCamera2.openCamera((CameraManager) context.getSystemService("camera"))) {
                return nvAndroidCamera2;
            }
            nvAndroidCamera2.close();
            return null;
        } catch (Exception e) {
            Log.e(TAG, "Failed to open camera '" + str + "'!");
            df1.a(e, new StringBuilder(""), TAG);
            return null;
        }
    }

    private boolean openCamera(CameraManager cameraManager) {
        try {
            this.m_openingCameraDevice = true;
            cameraManager.openCamera(this.m_cameraId, this.m_cameraDeviceStateCallback, this.m_handler);
            this.m_replyEvent.waitEvent(10000);
            this.m_openingCameraDevice = false;
            if (this.m_openCameraDeviceSucceeded) {
                return true;
            }
            this.m_cameraDevice.close();
            this.m_cameraDevice = null;
            return false;
        } catch (Exception e) {
            df1.a(e, new StringBuilder(""), TAG);
            return false;
        }
    }

    private void setupCropRegionByZoomRatio(CaptureRequest.Builder builder) {
        float f;
        int width = this.m_cameraInfo.m_sensorActiveArrayRect.width();
        int height = this.m_cameraInfo.m_sensorActiveArrayRect.height();
        if (this.m_cameraInfo.m_supportBuiltinZoomRatio) {
            builder.set(this.m_zoomRatioKey, Float.valueOf(this.m_zoomRatio));
            f = 1.0f;
        } else {
            f = this.m_zoomRatio;
        }
        int i = (int) (((float) width) / f);
        int i2 = (int) (((float) height) / f);
        int i3 = (width - i) / 2;
        int i4 = (height - i2) / 2;
        Rect rect = new Rect(i3, i4, i + i3, i2 + i4);
        builder.set(CaptureRequest.SCALER_CROP_REGION, rect);
        if (this.m_verbose) {
            Log.d(TAG, "SCALER_CROP_REGION: " + rect);
        }
    }

    private boolean setupMediaRecorder(String str, Size size, int i, float f) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int calcVideoBitRate = (int) (((float) calcVideoBitRate(VideoUtils.VIDEO_RESOLUTION_1280, 720, 6000000, size.getWidth(), size.getHeight())) * f);
        CamcorderProfile camcorderProfile = CamcorderProfile.get(1);
        if (camcorderProfile != null) {
            calcVideoBitRate = Math.min(calcVideoBitRate, calcVideoBitRate(camcorderProfile.videoFrameWidth, camcorderProfile.videoFrameHeight, camcorderProfile.videoBitRate, size.getWidth(), size.getHeight()));
            i5 = camcorderProfile.videoCodec;
            i4 = camcorderProfile.audioChannels;
            i3 = camcorderProfile.audioSampleRate;
            i2 = camcorderProfile.audioBitRate;
            i6 = camcorderProfile.audioCodec;
        } else {
            i3 = 44100;
            i2 = 128000;
            i6 = 3;
            i5 = 2;
            i4 = 2;
        }
        try {
            this.m_mediaRecorder.setAudioSource(5);
            this.m_mediaRecorder.setVideoSource(2);
            this.m_mediaRecorder.setOutputFormat(2);
            this.m_mediaRecorder.setOutputFile(str);
            this.m_mediaRecorder.setVideoEncodingBitRate(calcVideoBitRate);
            this.m_mediaRecorder.setVideoFrameRate(i);
            this.m_mediaRecorder.setVideoSize(size.getWidth(), size.getHeight());
            this.m_mediaRecorder.setVideoEncoder(i5);
            this.m_mediaRecorder.setAudioEncodingBitRate(i2);
            this.m_mediaRecorder.setAudioSamplingRate(i3);
            this.m_mediaRecorder.setAudioChannels(i4);
            this.m_mediaRecorder.setAudioEncoder(i6);
            this.m_mediaRecorder.setOrientationHint(calcMediaRecorderOrientationHint());
            if (this.m_verbose) {
                Log.d(TAG, "MediaRecroder conf: videoBitRate:" + calcVideoBitRate + ", videoFrameRate:" + i + ", audioBitRate:" + i2 + ", audioSampleRate:" + i3 + ", audioChannels:" + i4);
            }
            this.m_mediaRecorder.prepare();
            return true;
        } catch (Exception e) {
            df1.a(e, new StringBuilder(""), TAG);
            this.m_mediaRecorder.reset();
            return false;
        }
    }

    private void setupRequestBuilderWithFlashMode(CaptureRequest.Builder builder) {
        if (this.m_cameraInfo.m_supportFlash) {
            int i = this.m_flashMode;
            int i2 = 2;
            if (i == 0 || i == 3) {
                this.m_requestBuilder.set(CaptureRequest.CONTROL_AE_MODE, 1);
                CaptureRequest.Builder builder2 = this.m_requestBuilder;
                CaptureRequest.Key key = CaptureRequest.FLASH_MODE;
                if (this.m_flashMode == 0) {
                    i2 = 0;
                }
                builder2.set(key, Integer.valueOf(i2));
            } else if (i == 1 || i == 2) {
                CaptureRequest.Builder builder3 = this.m_requestBuilder;
                CaptureRequest.Key key2 = CaptureRequest.CONTROL_AE_MODE;
                if (i == 1) {
                    i2 = 3;
                }
                builder3.set(key2, Integer.valueOf(i2));
            }
        }
    }

    public static boolean support4KAvcEncoding() {
        try {
            Iterator<MediaCodecInfo> it = getAvcEncoderInfos().iterator();
            while (it.hasNext()) {
                MediaCodecInfo.VideoCapabilities videoCapabilities = it.next().getCapabilitiesForType("video/avc").getVideoCapabilities();
                Range<Integer> supportedWidths = videoCapabilities.getSupportedWidths();
                Range<Integer> supportedHeights = videoCapabilities.getSupportedHeights();
                if (supportedWidths.getUpper().intValue() >= 3840 && supportedHeights.getUpper().intValue() >= 2160) {
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            df1.a(e, new StringBuilder(""), TAG);
            return false;
        }
    }

    public Image acquireLastestImage() {
        try {
            Image acquireLatestImage = this.m_imageReader.acquireLatestImage();
            if (acquireLatestImage == null) {
                return null;
            }
            return acquireLatestImage;
        } catch (Exception e) {
            df1.a(e, new StringBuilder(""), TAG);
            return null;
        }
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:19:0x0012 */
    /* JADX DEBUG: Multi-variable search result rejected for r6v0, resolved type: com.cdv.io.NvAndroidCamera2 */
    /* JADX DEBUG: Multi-variable search result rejected for r6v1, resolved type: com.cdv.io.NvAndroidCamera2 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v6, types: [int] */
    /* JADX WARN: Type inference failed for: r6v3, types: [android.hardware.camera2.CaptureRequest$Builder] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Object, java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void cancelFocus() {
        /*
            r6 = this;
            java.lang.String r0 = ""
            android.hardware.camera2.CameraCaptureSession r1 = r6.m_captureSession
            if (r1 == 0) goto L_0x0061
            com.cdv.io.NvAndroidCamera2$CameraInfo r1 = r6.m_cameraInfo
            boolean r1 = r1.m_supportAutoFocus
            if (r1 != 0) goto L_0x000d
            goto L_0x0061
        L_0x000d:
            boolean r1 = r6.m_isFocusing
            if (r1 != 0) goto L_0x0012
            return
        L_0x0012:
            r1 = 0
            android.hardware.camera2.CaptureRequest$Builder r2 = r6.m_requestBuilder     // Catch: Exception -> 0x0033, all -> 0x0031
            android.hardware.camera2.CaptureRequest$Key r3 = android.hardware.camera2.CaptureRequest.CONTROL_AF_TRIGGER     // Catch: Exception -> 0x0033, all -> 0x0031
            r4 = 2
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch: Exception -> 0x0033, all -> 0x0031
            r2.set(r3, r4)     // Catch: Exception -> 0x0033, all -> 0x0031
            android.hardware.camera2.CameraCaptureSession r2 = r6.m_captureSession     // Catch: Exception -> 0x0033, all -> 0x0031
            android.hardware.camera2.CaptureRequest$Builder r3 = r6.m_requestBuilder     // Catch: Exception -> 0x0033, all -> 0x0031
            android.hardware.camera2.CaptureRequest r3 = r3.build()     // Catch: Exception -> 0x0033, all -> 0x0031
            android.hardware.camera2.CameraCaptureSession$CaptureCallback r4 = r6.m_cameraCaptureSessionCaptureCallback     // Catch: Exception -> 0x0033, all -> 0x0031
            android.os.Handler r5 = r6.m_handler     // Catch: Exception -> 0x0033, all -> 0x0031
            r2.capture(r3, r4, r5)     // Catch: Exception -> 0x0033, all -> 0x0031
            r6.m_isFocusing = r1     // Catch: Exception -> 0x0033, all -> 0x0031
            goto L_0x0049
        L_0x0031:
            r0 = move-exception
            goto L_0x0055
        L_0x0033:
            r2 = move-exception
            java.lang.String r3 = "Meishe Camera2"
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: all -> 0x0031
            r4.<init>(r0)     // Catch: all -> 0x0031
            java.lang.String r0 = r2.getMessage()     // Catch: all -> 0x0031
            r4.append(r0)     // Catch: all -> 0x0031
            java.lang.String r0 = r4.toString()     // Catch: all -> 0x0031
            android.util.Log.e(r3, r0)     // Catch: all -> 0x0031
        L_0x0049:
            android.hardware.camera2.CaptureRequest$Builder r6 = r6.m_requestBuilder
            android.hardware.camera2.CaptureRequest$Key r0 = android.hardware.camera2.CaptureRequest.CONTROL_AF_TRIGGER
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r6.set(r0, r1)
            return
        L_0x0055:
            android.hardware.camera2.CaptureRequest$Builder r6 = r6.m_requestBuilder
            android.hardware.camera2.CaptureRequest$Key r2 = android.hardware.camera2.CaptureRequest.CONTROL_AF_TRIGGER
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r6.set(r2, r1)
            throw r0
        L_0x0061:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cdv.io.NvAndroidCamera2.cancelFocus():void");
    }

    public void close() {
        stopCapture();
        try {
            CameraDevice cameraDevice = this.m_cameraDevice;
            if (cameraDevice != null) {
                cameraDevice.close();
                this.m_cameraDevice = null;
            }
        } catch (Exception e) {
            df1.a(e, new StringBuilder(""), TAG);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x0069 A[Catch: Exception -> 0x007e, TryCatch #0 {Exception -> 0x007e, blocks: (B:3:0x0003, B:5:0x0018, B:6:0x0020, B:7:0x0024, B:9:0x0037, B:10:0x0040, B:11:0x0043, B:13:0x0047, B:15:0x004b, B:16:0x0052, B:18:0x0069, B:20:0x006f), top: B:25:0x0003 }] */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x006f A[Catch: Exception -> 0x007e, TRY_LEAVE, TryCatch #0 {Exception -> 0x007e, blocks: (B:3:0x0003, B:5:0x0018, B:6:0x0020, B:7:0x0024, B:9:0x0037, B:10:0x0040, B:11:0x0043, B:13:0x0047, B:15:0x004b, B:16:0x0052, B:18:0x0069, B:20:0x006f), top: B:25:0x0003 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean doStartPreview() {
        /*
            r6 = this;
            java.lang.String r0 = "Meishe Camera2"
            r1 = 0
            android.hardware.camera2.CameraDevice r2 = r6.m_cameraDevice     // Catch: Exception -> 0x007e
            r3 = 3
            android.hardware.camera2.CaptureRequest$Builder r2 = r2.createCaptureRequest(r3)     // Catch: Exception -> 0x007e
            r6.m_requestBuilder = r2     // Catch: Exception -> 0x007e
            r6.initCaptureRequestBuilder(r2)     // Catch: Exception -> 0x007e
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch: Exception -> 0x007e
            r2.<init>()     // Catch: Exception -> 0x007e
            boolean r3 = r6.m_previewWithImageReader     // Catch: Exception -> 0x007e
            if (r3 == 0) goto L_0x0024
            android.media.ImageReader r3 = r6.m_imageReader     // Catch: Exception -> 0x007e
            android.view.Surface r3 = r3.getSurface()     // Catch: Exception -> 0x007e
            android.hardware.camera2.CaptureRequest$Builder r4 = r6.m_requestBuilder     // Catch: Exception -> 0x007e
        L_0x0020:
            r4.addTarget(r3)     // Catch: Exception -> 0x007e
            goto L_0x0040
        L_0x0024:
            android.view.Surface r3 = new android.view.Surface     // Catch: Exception -> 0x007e
            android.graphics.SurfaceTexture r4 = r6.m_surfaceTexture     // Catch: Exception -> 0x007e
            r3.<init>(r4)     // Catch: Exception -> 0x007e
            android.hardware.camera2.CaptureRequest$Builder r4 = r6.m_requestBuilder     // Catch: Exception -> 0x007e
            r4.addTarget(r3)     // Catch: Exception -> 0x007e
            r2.add(r3)     // Catch: Exception -> 0x007e
            boolean r3 = r6.m_needAccessPreviewDataWithCPU     // Catch: Exception -> 0x007e
            if (r3 == 0) goto L_0x0043
            android.media.ImageReader r3 = r6.m_imageReader     // Catch: Exception -> 0x007e
            android.view.Surface r3 = r3.getSurface()     // Catch: Exception -> 0x007e
            android.hardware.camera2.CaptureRequest$Builder r4 = r6.m_requestBuilder     // Catch: Exception -> 0x007e
            goto L_0x0020
        L_0x0040:
            r2.add(r3)     // Catch: Exception -> 0x007e
        L_0x0043:
            android.media.ImageReader r3 = r6.m_imageReaderToTakePicture     // Catch: Exception -> 0x007e
            if (r3 == 0) goto L_0x0052
            boolean r4 = r6.m_capturePictureWithNewSession     // Catch: Exception -> 0x007e
            if (r4 != 0) goto L_0x0052
            android.view.Surface r3 = r3.getSurface()     // Catch: Exception -> 0x007e
            r2.add(r3)     // Catch: Exception -> 0x007e
        L_0x0052:
            r3 = 0
            r6.m_captureSession = r3     // Catch: Exception -> 0x007e
            android.hardware.camera2.CameraDevice r3 = r6.m_cameraDevice     // Catch: Exception -> 0x007e
            android.hardware.camera2.CameraCaptureSession$StateCallback r4 = r6.m_cameraCaptureSessionStateCallback     // Catch: Exception -> 0x007e
            android.os.Handler r5 = r6.m_handler     // Catch: Exception -> 0x007e
            r3.createCaptureSession(r2, r4, r5)     // Catch: Exception -> 0x007e
            com.cdv.io.NvSyncEvent r2 = r6.m_replyEvent     // Catch: Exception -> 0x007e
            r3 = 10000(0x2710, double:4.9407E-320)
            r2.waitEvent(r3)     // Catch: Exception -> 0x007e
            android.hardware.camera2.CameraCaptureSession r2 = r6.m_captureSession     // Catch: Exception -> 0x007e
            if (r2 != 0) goto L_0x006f
            java.lang.String r6 = "Failed to create capture session!"
            android.util.Log.e(r0, r6)     // Catch: Exception -> 0x007e
            return r1
        L_0x006f:
            android.hardware.camera2.CaptureRequest$Builder r3 = r6.m_requestBuilder     // Catch: Exception -> 0x007e
            android.hardware.camera2.CaptureRequest r3 = r3.build()     // Catch: Exception -> 0x007e
            android.hardware.camera2.CameraCaptureSession$CaptureCallback r4 = r6.m_cameraCaptureSessionCaptureCallback     // Catch: Exception -> 0x007e
            android.os.Handler r6 = r6.m_handler     // Catch: Exception -> 0x007e
            r2.setRepeatingRequest(r3, r4, r6)     // Catch: Exception -> 0x007e
            r6 = 1
            return r6
        L_0x007e:
            r6 = move-exception
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = ""
            r2.<init>(r3)
            com.oplus.aiunit.vision.df1.a(r6, r2, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cdv.io.NvAndroidCamera2.doStartPreview():boolean");
    }

    public int getCurrentFps() {
        if (this.m_captureSession == null || this.m_previewSize == null) {
            Log.e(TAG, "You must call startPreview() before calling getCurrentFps()!");
            return 30;
        }
        Range range = (Range) this.m_requestBuilder.get(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE);
        if (range == null) {
            return 30;
        }
        int intValue = ((Integer) range.getUpper()).intValue();
        if (((Integer) range.getLower()).intValue() >= 1000) {
            return intValue / 1000;
        }
        return intValue;
    }

    public int getPhasedDeviceOrienationAngle() {
        int i;
        synchronized (this) {
            i = this.m_currentOrientationAngle;
            if (i == -1 && (i = this.m_lastValidOrientationAngle) == -1) {
                i = 0;
            }
        }
        return getPhasedOrientationAngle(i);
    }

    public long getSurfaceTextureTimestamp() {
        SurfaceTexture surfaceTexture = this.m_surfaceTexture;
        if (surfaceTexture != null) {
            return surfaceTexture.getTimestamp();
        }
        return 0;
    }

    public void getSurfaceTextureTransformMatrix(float[] fArr) {
        SurfaceTexture surfaceTexture = this.m_surfaceTexture;
        if (surfaceTexture != null) {
            surfaceTexture.getTransformMatrix(fArr);
        }
    }

    public boolean isOpticalStabilizationOn() {
        CaptureRequest.Builder builder;
        if (!this.m_cameraInfo.m_supportOpticalStabilization || this.m_captureSession == null || (builder = this.m_requestBuilder) == null || ((Integer) builder.get(CaptureRequest.LENS_OPTICAL_STABILIZATION_MODE)).intValue() != 1) {
            return false;
        }
        return true;
    }

    public boolean setAECompensation(int i) {
        if (this.m_captureSession != null) {
            CameraInfo cameraInfo = this.m_cameraInfo;
            if (i >= cameraInfo.m_minAECompensation && i <= cameraInfo.m_maxAECompensation) {
                Integer num = (Integer) this.m_requestBuilder.get(CaptureRequest.CONTROL_AE_EXPOSURE_COMPENSATION);
                if (num != null && num.intValue() == i) {
                    return true;
                }
                try {
                    this.m_requestBuilder.set(CaptureRequest.CONTROL_AE_EXPOSURE_COMPENSATION, Integer.valueOf(i));
                    this.m_captureSession.setRepeatingRequest(this.m_requestBuilder.build(), this.m_cameraCaptureSessionCaptureCallback, this.m_handler);
                    return true;
                } catch (Exception e) {
                    df1.a(e, new StringBuilder(""), TAG);
                }
            }
        }
        return false;
    }

    public void setFlashMode(int i) {
        if (this.m_captureSession != null && this.m_cameraInfo.m_supportFlash && i != this.m_flashMode) {
            this.m_flashMode = i;
            try {
                setupRequestBuilderWithFlashMode(this.m_requestBuilder);
                this.m_captureSession.setRepeatingRequest(this.m_requestBuilder.build(), this.m_cameraCaptureSessionCaptureCallback, this.m_handler);
            } catch (Exception e) {
                df1.a(e, new StringBuilder(""), TAG);
            }
        }
    }

    public boolean setZoomRatio(float f) {
        if (this.m_captureSession != null && f >= 1.0f && f <= this.m_cameraInfo.m_maxZoomRatio) {
            if (((double) Math.abs(f - this.m_zoomRatio)) < 0.001d) {
                return true;
            }
            this.m_zoomRatio = f;
            setupCropRegionByZoomRatio(this.m_requestBuilder);
            try {
                this.m_captureSession.setRepeatingRequest(this.m_requestBuilder.build(), this.m_cameraCaptureSessionCaptureCallback, this.m_handler);
                return true;
            } catch (Exception e) {
                df1.a(e, new StringBuilder(""), TAG);
            }
        }
        return false;
    }

    public void startAutoExposure() {
        if (this.m_captureSession != null && this.m_cameraInfo.m_supportAutoExposure) {
            doStartAutoExposure(null);
        }
    }

    public boolean startFocus() {
        if (this.m_captureSession == null) {
            return false;
        }
        CameraInfo cameraInfo = this.m_cameraInfo;
        if (!cameraInfo.m_supportAutoFocus) {
            return false;
        }
        if (cameraInfo.m_supportFocusArea) {
            this.m_requestBuilder.set(CaptureRequest.CONTROL_AF_REGIONS, null);
        }
        return doStartFocus();
    }

    public int startPreview(Size size, Size size2, int i, boolean z, int i2, boolean z2, boolean z3) {
        Size size3;
        Size size4;
        Size[] sizeArr;
        int i3;
        if (this.m_cameraDevice == null || size == null) {
            return -1;
        }
        this.m_previewSize = size;
        this.m_previewWithImageReader = z;
        this.m_needAccessPreviewDataWithCPU = z2;
        this.m_expectedFps = i;
        Size size5 = null;
        if (z3) {
            try {
                NvAndroidAudioRecorder nvAndroidAudioRecorder = new NvAndroidAudioRecorder();
                this.m_audioRecorder = nvAndroidAudioRecorder;
                if (!nvAndroidAudioRecorder.startRecord(new NvAndroidAudioRecorder.RecordDataCallback() { // from class: com.cdv.io.NvAndroidCamera2.2
                    @Override // com.cdv.io.NvAndroidAudioRecorder.RecordDataCallback
                    public void onAudioRecordDataArrived(ByteBuffer byteBuffer, int i4) {
                        NvAndroidCamera2.notifyAudioRecordData(NvAndroidCamera2.this.m_cameraIndex, byteBuffer, i4);
                    }
                })) {
                    this.m_audioRecorder.releaseAudioRecorder();
                    this.m_audioRecorder = null;
                }
            } catch (Exception e) {
                Log.e(TAG, "" + e.getMessage());
                stopCapture();
                return -1;
            }
        }
        if (z || z2) {
            if (z) {
                size3 = this.m_previewSize;
            } else {
                Size[] sizeArr2 = this.m_cameraInfo.m_imageReaderVideoSizeArray;
                int length = sizeArr2.length;
                int i4 = 0;
                while (true) {
                    if (i4 >= length) {
                        size4 = null;
                        break;
                    } else if (sizeArr2[i4].equals(this.m_previewSize)) {
                        size4 = this.m_previewSize;
                        break;
                    } else {
                        i4++;
                    }
                }
                if (size4 == null) {
                    double width = ((double) this.m_previewSize.getWidth()) / ((double) this.m_previewSize.getHeight());
                    int width2 = this.m_previewSize.getWidth() * this.m_previewSize.getHeight();
                    Size[] sizeArr3 = this.m_cameraInfo.m_imageReaderVideoSizeArray;
                    int length2 = sizeArr3.length;
                    int i5 = 0;
                    while (true) {
                        if (i5 >= length2) {
                            size4 = size5;
                            size3 = size4;
                            break;
                        }
                        Size size6 = sizeArr3[i5];
                        if (size6.getWidth() * size6.getHeight() >= width2) {
                            i3 = width2;
                            sizeArr = sizeArr3;
                        } else {
                            if (size5 == null) {
                                size5 = size6;
                            }
                            i3 = width2;
                            sizeArr = sizeArr3;
                            if (Math.abs((((double) size6.getWidth()) / ((double) size6.getHeight())) - width) < 0.01d) {
                                size4 = size5;
                                size3 = size6;
                                break;
                            }
                        }
                        i5++;
                        width2 = i3;
                        sizeArr3 = sizeArr;
                    }
                    if (size3 == null) {
                        if (size4 == null) {
                            Log.w(TAG, "Failed to select a proper ImageReader size!");
                            Size[] sizeArr4 = this.m_cameraInfo.m_imageReaderVideoSizeArray;
                            size3 = sizeArr4[sizeArr4.length - 1];
                        }
                    }
                }
                size3 = size4;
            }
            int i6 = this.m_cameraInfo.m_cpuAccessibleImageFormat;
            if (!z2) {
                i6 = 34;
            }
            if (this.m_verbose) {
                Log.d(TAG, "Create ImageReader with size: " + size3);
            }
            ImageReader newInstance = ImageReader.newInstance(size3.getWidth(), size3.getHeight(), i6, i2);
            this.m_imageReader = newInstance;
            newInstance.setOnImageAvailableListener(new ImageReader.OnImageAvailableListener() { // from class: com.cdv.io.NvAndroidCamera2.3
                @Override // android.media.ImageReader.OnImageAvailableListener
                public void onImageAvailable(ImageReader imageReader) {
                    NvAndroidCamera2.notifyImageReaderImageAvailable(NvAndroidCamera2.this.m_cameraIndex);
                }
            }, this.m_handler);
        }
        if (!this.m_previewWithImageReader) {
            SurfaceTexture surfaceTexture = new SurfaceTexture(this.m_texId);
            this.m_surfaceTexture = surfaceTexture;
            surfaceTexture.setDefaultBufferSize(this.m_previewSize.getWidth(), this.m_previewSize.getHeight());
            this.m_surfaceTexture.setOnFrameAvailableListener(new SurfaceTexture.OnFrameAvailableListener() { // from class: com.cdv.io.NvAndroidCamera2.4
                @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
                public void onFrameAvailable(SurfaceTexture surfaceTexture2) {
                    NvAndroidCamera2.notifySurfaceTextureFrameAvailable(NvAndroidCamera2.this.m_cameraIndex);
                }
            }, this.m_handler);
        }
        if (size2 != null) {
            int i7 = this.m_cameraInfo.m_hardwareLevel;
            if (i7 == 2 || i7 == 0) {
                this.m_capturePictureWithNewSession = true;
            }
            ImageReader newInstance2 = ImageReader.newInstance(size2.getWidth(), size2.getHeight(), this.m_cameraInfo.m_cpuAccessibleImageFormat, 2);
            this.m_imageReaderToTakePicture = newInstance2;
            newInstance2.setOnImageAvailableListener(new ImageReader.OnImageAvailableListener() { // from class: com.cdv.io.NvAndroidCamera2.5
                @Override // android.media.ImageReader.OnImageAvailableListener
                public void onImageAvailable(ImageReader imageReader) {
                    try {
                        Image acquireLatestImage = imageReader.acquireLatestImage();
                        if (acquireLatestImage != null) {
                            NvAndroidCamera2.notifyPictureTaken(NvAndroidCamera2.this.m_cameraIndex, acquireLatestImage);
                            acquireLatestImage.close();
                        }
                    } catch (Exception e2) {
                        df1.a(e2, new StringBuilder(""), NvAndroidCamera2.TAG);
                    }
                }
            }, this.m_handler);
        }
        if (!doStartPreview()) {
            stopCapture();
            return -1;
        }
        OrientationEventListener orientationEventListener = this.m_orientationEventListener;
        if (orientationEventListener != null && orientationEventListener.canDetectOrientation()) {
            this.m_orientationEventListener.enable();
        }
        if (!z3 || this.m_audioRecorder != null) {
            return 0;
        }
        return 1;
    }

    /* JADX WARNING: Removed duplicated region for block: B:29:0x00c1 A[Catch: Exception -> 0x0114, TryCatch #0 {Exception -> 0x0114, blocks: (B:10:0x0013, B:12:0x0017, B:13:0x0030, B:16:0x003b, B:18:0x005c, B:19:0x005f, B:21:0x0074, B:22:0x007c, B:23:0x0080, B:25:0x0093, B:26:0x009c, B:27:0x009f, B:29:0x00c1, B:31:0x00cc, B:33:0x0100, B:35:0x010b), top: B:42:0x0013 }] */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x00cc A[Catch: Exception -> 0x0114, TryCatch #0 {Exception -> 0x0114, blocks: (B:10:0x0013, B:12:0x0017, B:13:0x0030, B:16:0x003b, B:18:0x005c, B:19:0x005f, B:21:0x0074, B:22:0x007c, B:23:0x0080, B:25:0x0093, B:26:0x009c, B:27:0x009f, B:29:0x00c1, B:31:0x00cc, B:33:0x0100, B:35:0x010b), top: B:42:0x0013 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean startRecord(java.lang.String r7, android.util.Size r8, float r9) {
        /*
        // Method dump skipped, instructions count: 304
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cdv.io.NvAndroidCamera2.startRecord(java.lang.String, android.util.Size, float):boolean");
    }

    public void stopCapture() {
        NvAndroidAudioRecorder nvAndroidAudioRecorder = this.m_audioRecorder;
        if (nvAndroidAudioRecorder != null) {
            nvAndroidAudioRecorder.stopRecord();
            this.m_audioRecorder.releaseAudioRecorder();
            this.m_audioRecorder = null;
        }
        OrientationEventListener orientationEventListener = this.m_orientationEventListener;
        if (orientationEventListener != null && orientationEventListener.canDetectOrientation()) {
            this.m_orientationEventListener.disable();
        }
        try {
            stopRecord();
            CameraCaptureSession cameraCaptureSession = this.m_captureSession;
            if (cameraCaptureSession != null) {
                cameraCaptureSession.stopRepeating();
                this.m_captureSession.abortCaptures();
                this.m_captureSessionWaitingClose.set(this.m_captureSession);
                this.m_captureSession.close();
                this.m_replyEvent.waitEvent(10000);
                this.m_captureSessionWaitingClose.set(null);
                this.m_captureSession = null;
            }
            MediaRecorder mediaRecorder = this.m_mediaRecorder;
            if (mediaRecorder != null) {
                mediaRecorder.release();
                this.m_mediaRecorder = null;
            }
            ImageReader imageReader = this.m_imageReaderToTakePicture;
            if (imageReader != null) {
                imageReader.close();
                this.m_imageReaderToTakePicture = null;
            }
            ImageReader imageReader2 = this.m_imageReader;
            if (imageReader2 != null) {
                imageReader2.close();
                this.m_imageReader = null;
            }
            this.m_requestBuilder = null;
            SurfaceTexture surfaceTexture = this.m_surfaceTexture;
            if (surfaceTexture != null) {
                surfaceTexture.release();
                this.m_surfaceTexture = null;
            }
        } catch (Exception e) {
            df1.a(e, new StringBuilder(""), TAG);
            this.m_captureSessionWaitingClose.set(null);
        }
        this.m_previewSize = null;
    }

    public boolean stopRecord() {
        boolean z;
        if (!this.m_isRecording) {
            return false;
        }
        try {
            this.m_captureSession.stopRepeating();
            this.m_captureSession.abortCaptures();
            this.m_captureSessionWaitingClose.set(this.m_captureSession);
            this.m_captureSession.close();
            this.m_replyEvent.waitEvent(10000);
            this.m_captureSessionWaitingClose.set(null);
            this.m_captureSession = null;
            if (this.m_imageReader != null) {
                drainImageReader();
            }
            this.m_mediaRecorder.stop();
            this.m_mediaRecorder.reset();
            z = true;
        } catch (Exception e) {
            df1.a(e, new StringBuilder(""), TAG);
            this.m_captureSessionWaitingClose.set(null);
            z = false;
        }
        this.m_isRecording = false;
        doStartPreview();
        return z;
    }

    public boolean switchToContinuousFocus() {
        if (this.m_captureSession != null && this.m_cameraInfo.m_supportContinuousFocus) {
            try {
                Integer num = (Integer) this.m_requestBuilder.get(CaptureRequest.CONTROL_AF_MODE);
                if (num != null && num.intValue() == 3) {
                    return true;
                }
                this.m_requestBuilder.set(CaptureRequest.CONTROL_AF_MODE, 3);
                this.m_captureSession.setRepeatingRequest(this.m_requestBuilder.build(), this.m_cameraCaptureSessionCaptureCallback, this.m_handler);
                return true;
            } catch (Exception e) {
                df1.a(e, new StringBuilder(""), TAG);
            }
        }
        return false;
    }

    public boolean takePicture() {
        if (this.m_captureSession == null || this.m_previewSize == null) {
            Log.e(TAG, "You must call startPreview() before calling takePicture()!");
            return false;
        } else if (this.m_isRecording || this.m_imageReaderToTakePicture == null) {
            return false;
        } else {
            try {
                CaptureRequest.Builder createCaptureRequest = this.m_cameraDevice.createCaptureRequest(2);
                initCaptureRequestBuilder(createCaptureRequest);
                createCaptureRequest.addTarget(this.m_imageReaderToTakePicture.getSurface());
                if (this.m_capturePictureWithNewSession) {
                    this.m_captureSessionWaitingReady.set(this.m_captureSession);
                    this.m_captureSession.stopRepeating();
                    this.m_captureSession.abortCaptures();
                    this.m_replyEvent.waitEvent(10000);
                    this.m_captureSessionWaitingReady.set(null);
                    this.m_captureSession = null;
                    this.m_cameraDevice.createCaptureSession(Arrays.asList(this.m_imageReaderToTakePicture.getSurface()), this.m_cameraCaptureSessionStateCallback, this.m_handler);
                    this.m_replyEvent.waitEvent(10000);
                    if (this.m_captureSession == null) {
                        Log.e(TAG, "Failed to create capture session to take picture!");
                        return false;
                    }
                }
                this.m_capturePictureSucceeded = false;
                this.m_captureSession.capture(createCaptureRequest.build(), new CameraCaptureSession.CaptureCallback() { // from class: com.cdv.io.NvAndroidCamera2.6
                    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
                    public void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
                        NvAndroidCamera2.this.m_capturePictureSucceeded = true;
                        Log.d(NvAndroidCamera2.TAG, "Capture picture succeeded!");
                        NvAndroidCamera2.this.m_replyEvent.setEvent();
                    }

                    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
                    public void onCaptureFailed(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureFailure captureFailure) {
                        Log.e(NvAndroidCamera2.TAG, "Capture picture failed!");
                        NvAndroidCamera2.this.m_replyEvent.setEvent();
                    }
                }, this.m_handler);
                this.m_replyEvent.waitEvent(10000);
                if (this.m_capturePictureWithNewSession) {
                    doStartPreview();
                }
                return true;
            } catch (Exception e) {
                df1.a(e, new StringBuilder(""), TAG);
                this.m_captureSessionWaitingReady.set(null);
                return false;
            }
        }
    }

    public void toggleOpticalStabilization(boolean z) {
        CaptureRequest.Builder builder;
        if (this.m_cameraInfo.m_supportOpticalStabilization && this.m_captureSession != null && (builder = this.m_requestBuilder) != null) {
            Integer num = (Integer) builder.get(CaptureRequest.LENS_OPTICAL_STABILIZATION_MODE);
            if (num == null || num.intValue() != z) {
                try {
                    this.m_requestBuilder.set(CaptureRequest.LENS_OPTICAL_STABILIZATION_MODE, Integer.valueOf(z ? 1 : 0));
                    this.m_captureSession.setRepeatingRequest(this.m_requestBuilder.build(), this.m_cameraCaptureSessionCaptureCallback, this.m_handler);
                } catch (Exception e) {
                    df1.a(e, new StringBuilder(""), TAG);
                }
            }
        }
    }

    public void updateSurfaceTextureImage() {
        try {
            SurfaceTexture surfaceTexture = this.m_surfaceTexture;
            if (surfaceTexture != null) {
                surfaceTexture.updateTexImage();
            }
        } catch (Exception e) {
            df1.a(e, new StringBuilder(""), TAG);
        }
    }

    public void startAutoExposure(float f, float f2, float f3, float f4) {
        if (this.m_captureSession != null && this.m_cameraInfo.m_supportAutoExposure) {
            Rect calcRectFromNormalizedPreviewRect = calcRectFromNormalizedPreviewRect(f, f2, f3, f4);
            if (this.m_verbose) {
                Log.d(TAG, "Auto-exposure metering rect: " + calcRectFromNormalizedPreviewRect);
            }
            doStartAutoExposure(calcRectFromNormalizedPreviewRect);
        }
    }

    public boolean startFocus(float f, float f2, float f3, float f4) {
        if (this.m_captureSession != null) {
            CameraInfo cameraInfo = this.m_cameraInfo;
            if (cameraInfo.m_supportAutoFocus && cameraInfo.m_supportFocusArea) {
                try {
                    Rect calcRectFromNormalizedPreviewRect = calcRectFromNormalizedPreviewRect(f, f2, f3, f4);
                    if (this.m_verbose) {
                        Log.d(TAG, "Auto-focus rect: " + calcRectFromNormalizedPreviewRect);
                    }
                    this.m_requestBuilder.set(CaptureRequest.CONTROL_AF_REGIONS, new MeteringRectangle[]{new MeteringRectangle(calcRectFromNormalizedPreviewRect, 1)});
                    return doStartFocus();
                } catch (Exception e) {
                    df1.a(e, new StringBuilder(""), TAG);
                }
            }
        }
        return false;
    }
}
