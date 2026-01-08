package com.cdv.utils;

import android.app.ActivityManager;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.graphics.Path;
import android.hardware.display.DisplayManager;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaExtractor;
import android.media.MediaMuxer;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.os.Process;
import android.util.Log;
import com.oplus.aiunit.vision.df1;
import com.oplus.aiunit.vision.jnd;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.storyboard.StoryBoardUtils;
import com.videoeditor.requestconverter.utils.UriUtils;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.BitSet;

/* loaded from: classes5.dex */
public class NvAndroidUtils {
    private static final int BG_CORE_MASK = 240;
    private static final int CPU_COUNT = Runtime.getRuntime().availableProcessors();
    private static final String TAG = "Meicam";

    public static int GetLevelSupportedFromProfile(String str, MediaCodecInfo mediaCodecInfo, int i) {
        MediaCodecInfo.CodecCapabilities capabilitiesForType;
        int i2;
        if (mediaCodecInfo == null) {
            return -1;
        }
        try {
            capabilitiesForType = mediaCodecInfo.getCapabilitiesForType(str);
        } catch (Exception unused) {
        }
        if (capabilitiesForType == null) {
            return -1;
        }
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr = capabilitiesForType.profileLevels;
        int i3 = 0;
        for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : codecProfileLevelArr) {
            if (codecProfileLevel.profile == i && (i2 = codecProfileLevel.level) > i3) {
                i3 = i2;
            }
        }
        MediaCodecInfo.CodecCapabilities createFromProfileLevel = MediaCodecInfo.CodecCapabilities.createFromProfileLevel(str, i, i3);
        if (createFromProfileLevel == null) {
            return -1;
        }
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr2 = createFromProfileLevel.profileLevels;
        if (codecProfileLevelArr2.length > 0) {
            return codecProfileLevelArr2[0].level;
        }
        return -1;
    }

    public static void bindCore() {
        int id = (int) Thread.currentThread().getId();
        Log.e(TAG, "bindCore currentTid: " + id);
        setThreadAffinity(id, 240);
    }

    public static Path createGraphicsPathFromByteBuffers(ByteBuffer byteBuffer, ByteBuffer byteBuffer2, int i) {
        try {
            byteBuffer2.position(0);
            byteBuffer2.order(ByteOrder.LITTLE_ENDIAN);
            Path path = new Path();
            for (int i2 = 0; i2 < i; i2++) {
                byte b = byteBuffer.get(i2);
                if (b == 0) {
                    path.moveTo(byteBuffer2.getFloat(), byteBuffer2.getFloat());
                } else if (b == 1) {
                    path.lineTo(byteBuffer2.getFloat(), byteBuffer2.getFloat());
                } else if (b == 2) {
                    path.quadTo(byteBuffer2.getFloat(), byteBuffer2.getFloat(), byteBuffer2.getFloat(), byteBuffer2.getFloat());
                } else if (b == 3) {
                    path.cubicTo(byteBuffer2.getFloat(), byteBuffer2.getFloat(), byteBuffer2.getFloat(), byteBuffer2.getFloat(), byteBuffer2.getFloat(), byteBuffer2.getFloat());
                }
            }
            return path;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static MediaExtractor createMediaExtractorFromMediaFilePath(Context context, String str) {
        Exception e;
        MediaExtractor mediaExtractor;
        try {
            mediaExtractor = new MediaExtractor();
        } catch (Exception e2) {
            e = e2;
            mediaExtractor = null;
        }
        try {
            if (str.startsWith(UriUtils.CONTENT_PREFIX)) {
                ParcelFileDescriptor openFileDescriptor = context.getContentResolver().openFileDescriptor(Uri.parse(str), "r");
                mediaExtractor.setDataSource(openFileDescriptor.getFileDescriptor());
                openFileDescriptor.close();
            } else if (str.startsWith(StoryBoardUtils.ASSETS_PATH_HEAD)) {
                AssetFileDescriptor openFd = context.getAssets().openFd(str.substring(8));
                mediaExtractor.setDataSource(openFd.getFileDescriptor(), openFd.getStartOffset(), openFd.getLength());
                openFd.close();
            } else {
                mediaExtractor.setDataSource(str);
            }
            return mediaExtractor;
        } catch (Exception e3) {
            e = e3;
            df1.a(e, new StringBuilder(""), TAG);
            if (mediaExtractor != null) {
                mediaExtractor.release();
            }
            return null;
        }
    }

    public static MediaMuxer createMediaMuxerFromContentUrl(Context context, String str) {
        try {
            ParcelFileDescriptor openFileDescriptor = context.getContentResolver().openFileDescriptor(Uri.parse(str), "rwt");
            MediaMuxer mediaMuxer = new MediaMuxer(openFileDescriptor.getFileDescriptor(), 0);
            openFileDescriptor.close();
            return mediaMuxer;
        } catch (Exception unused) {
            return null;
        }
    }

    public static boolean displayIsSupportHDR(Context context) {
        try {
            int[] supportedHdrTypes = ((DisplayManager) context.getSystemService(DisplayManager.class)).getDisplay(0).getHdrCapabilities().getSupportedHdrTypes();
            if (supportedHdrTypes.length == 0) {
                return false;
            }
            for (int i = 0; i < supportedHdrTypes.length; i++) {
                Log.d(TAG, "Display support HDR Type:" + supportedHdrTypes[i]);
            }
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public static float getDisplayHDRMaxLuminance(Context context) {
        try {
            return ((DisplayManager) context.getSystemService(DisplayManager.class)).getDisplay(0).getHdrCapabilities().getDesiredMaxLuminance();
        } catch (Exception e) {
            e.printStackTrace();
            return 0.0f;
        }
    }

    public static float getDisplayHDRMinLuminance(Context context) {
        try {
            return ((DisplayManager) context.getSystemService(DisplayManager.class)).getDisplay(0).getHdrCapabilities().getDesiredMinLuminance();
        } catch (Exception e) {
            e.printStackTrace();
            return 0.0f;
        }
    }

    public static double getMaxFPSOfVideoResolution(String str, boolean z, int i, int i2) {
        try {
            int codecCount = MediaCodecList.getCodecCount();
            for (int i3 = 0; i3 < codecCount; i3++) {
                MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i3);
                if (codecInfoAt.isEncoder() == z) {
                    String name = codecInfoAt.getName();
                    String[] supportedTypes = codecInfoAt.getSupportedTypes();
                    for (String str2 : supportedTypes) {
                        if (!str2.startsWith("audio/") || name.startsWith("OMX.")) {
                            return codecInfoAt.getCapabilitiesForType(str2).getVideoCapabilities().getSupportedFrameRatesFor(i, i2).getUpper().doubleValue();
                        }
                    }
                    continue;
                }
            }
            return 0.0d;
        } catch (Exception unused) {
            return 0.0d;
        }
    }

    public static String getMimeTypeFromContentUrl(Context context, String str) {
        try {
            return context.getContentResolver().getType(Uri.parse(str));
        } catch (Exception unused) {
            return null;
        }
    }

    public static long getSystemMemorySizeInBytes(Context context) {
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(memoryInfo);
        return memoryInfo.totalMem;
    }

    public static boolean isColorFormatSupportByMediaCodec(String str, boolean z, int i) {
        try {
            int codecCount = MediaCodecList.getCodecCount();
            for (int i2 = 0; i2 < codecCount; i2++) {
                MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i2);
                if (codecInfoAt.isEncoder() == z) {
                    String name = codecInfoAt.getName();
                    String[] supportedTypes = codecInfoAt.getSupportedTypes();
                    for (String str2 : supportedTypes) {
                        if (!str2.startsWith("audio/") || name.startsWith("OMX.")) {
                            int[] iArr = codecInfoAt.getCapabilitiesForType(str2).colorFormats;
                            for (int i3 : iArr) {
                                Log.d(TAG, "isColorFormatSupportByMediaCodec() pixel format:=" + i3);
                                if (i3 == i) {
                                    return true;
                                }
                            }
                            continue;
                        }
                    }
                    continue;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public static int openFdForContentUrl(Context context, String str, String str2) {
        try {
            return context.getContentResolver().openFileDescriptor(Uri.parse(str), str2).detachFd();
        } catch (Exception unused) {
            return -1;
        }
    }

    public static boolean setCurrentThreadPriority(int i) {
        try {
            Process.setThreadPriority(i);
            return true;
        } catch (Exception e) {
            jnd.a(e, new StringBuilder(""), TAG);
            return false;
        }
    }

    private static void setThreadAffinity(int i, int i2) {
        BitSet bitSet = new BitSet(CPU_COUNT);
        for (int i3 = 0; i3 < CPU_COUNT; i3++) {
            if (((1 << i3) & i2) > 0) {
                bitSet.set(i3);
            }
        }
        try {
            Class.forName("android.os.Process").getMethod("setThreadAffinity", Integer.TYPE, byte[].class).invoke(null, Integer.valueOf(i), bitSet.toByteArray());
        } catch (Exception e) {
            Log.e(TAG, "SZNP_setThreadAffinity error: " + e);
        }
    }

    public static void setThreadPriority() {
        Process.setThreadPriority(-2);
    }
}
