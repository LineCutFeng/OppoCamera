package com.oplus.tbluniformeditor.plugins.ipubeauty.helper;

import android.graphics.Bitmap;
import com.oplus.aiunit.vision.bl2;
import com.oplus.aiunit.vision.cj0;
import com.oplus.aiunit.vision.e93;
import com.oplus.aiunit.vision.ghc;
import com.oplus.aiunit.vision.jb5;
import com.oplus.tbl.exoplayer2.analytics.AnalyticsListener;
import com.oplus.tbluniformeditor.plugins.ipubeauty.data.Const;
import com.oplus.tbluniformeditor.plugins.ipubeauty.data.IpuBeautyExtendData;
import com.oplus.tbluniformeditor.plugins.ipubeauty.data.IpuBeautySourceInfo;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor;
import java.io.File;
import java.io.FileOutputStream;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.commons.codec.language.Soundex;
import org.apache.commons.io.FilenameUtils;

/* compiled from: IpuBeautyHelper.kt */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b%\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J.\u0010\u000e\u001a\"\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000fj\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u0001`\u00102\u0006\u0010\u0011\u001a\u00020\u0012J\u0018\u0010\u0013\u001a\u00020\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0015\u001a\u00020\u0016J\u001a\u0010\u0017\u001a\u00020\u00122\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J-\u0010\u001a\u001a\u00020\u00122\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u001c2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u0004H\u0002¢\u0006\u0002\u0010\u001eJ\u001a\u0010\u001f\u001a\u00020\u00122\b\u0010 \u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\"\u0010!\u001a\u00020\u00122\b\u0010\"\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u0004H\u0002J-\u0010#\u001a\u00020\u00122\u000e\u0010$\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u001c2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u0004H\u0002¢\u0006\u0002\u0010%J=\u0010&\u001a\u00020\u00122\u000e\u0010'\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u001c2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0014\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u00042\u0006\u0010(\u001a\u00020\u0004H\u0002¢\u0006\u0002\u0010)J\"\u0010*\u001a\u00020\u00122\b\u0010+\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u0004H\u0002J\u0018\u0010,\u001a\u00020\u00122\u0006\u0010-\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0018\u0010.\u001a\u00020\u00122\u0006\u0010/\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J%\u00100\u001a\u00020\u00122\u000e\u00101\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u001c2\u0006\u0010\u0015\u001a\u00020\u0016H\u0002¢\u0006\u0002\u00102J%\u00103\u001a\u00020\u00122\u000e\u00104\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u001c2\u0006\u0010\u0015\u001a\u00020\u0016H\u0002¢\u0006\u0002\u00102J%\u00105\u001a\u00020\u00122\u000e\u00106\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u001c2\u0006\u0010\u0015\u001a\u00020\u0016H\u0002¢\u0006\u0002\u00102J\u000e\u00107\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0016J-\u00108\u001a\u00020\u00122\u000e\u00109\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u001c2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010:\u001a\u00020\u0004H\u0002¢\u0006\u0002\u0010\u001eJ\"\u0010;\u001a\u00020\u00122\b\u0010<\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u0004H\u0002J\"\u0010=\u001a\u00020\u00122\b\u0010>\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010:\u001a\u00020\u0004H\u0002J\"\u0010?\u001a\u00020\u00122\b\u0010@\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u0004H\u0002J\u0010\u0010A\u001a\u0004\u0018\u00010B2\u0006\u0010\u0015\u001a\u00020\u0016J0\u0010C\u001a\u00020\u00122\u0006\u0010D\u001a\u00020\u00042\u0006\u0010E\u001a\u00020\u00042\u0006\u0010F\u001a\u00020\u00042\u0006\u0010G\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J$\u0010H\u001a\u00020I2\b\b\u0002\u0010J\u001a\u00020\u00122\b\u0010K\u001a\u0004\u0018\u00010L2\u0006\u0010M\u001a\u00020\bH\u0007J\u000e\u0010N\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0016J\u000e\u0010O\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0016J\u0010\u0010P\u001a\u00020\b2\u0006\u0010Q\u001a\u00020\u0004H\u0002J\u000e\u0010R\u001a\u00020S2\u0006\u0010\u0015\u001a\u00020\u0016J\u0016\u0010T\u001a\u00020B2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010K\u001a\u00020LJ\u000e\u0010U\u001a\u00020B2\u0006\u0010\u0015\u001a\u00020\u0016J\u000e\u0010V\u001a\u00020I2\u0006\u0010\u0015\u001a\u00020\u0016J\u000e\u0010W\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0016JD\u0010X\u001a\u00020I2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010Q\u001a\u00020\u00042,\b\u0002\u0010Y\u001a&\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u000fj\u0012\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u0001`\u0010R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bXT¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bXT¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bXT¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\n \r*\u0004\u0018\u00010\b0\bX\u0004¢\u0006\u0002\n\u0000¨\u0006Z"}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/ipubeauty/helper/IpuBeautyHelper;", "", "()V", "MAP_FORMAT_SDR", "", "QUALITY", "ROAD_COUNT", "ROAD_DYNAMIC_RANGE_SCHEME_ARGS_SDR", "", "ROAD_DYNAMIC_RANGE_SCHEME_SDR", "ROAD_DYNAMIC_RANGE_SDR", "ROAD_MAP_COUNT_SDR", "TAG", "kotlin.jvm.PlatformType", "buildFaceDetectResponseResult", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "hasFace", "", "checkCommandError", "command", "accessor", "Lcom/oplus/tbluniformeditor/plugins/pool/export/inst/IPluginArgumentsAccessor;", "checkInputSourceMapCntError", "inputSourceMapCnt", "", "checkInputSourceMapError", "inputSourceMap", "", "mapCnt", "([Ljava/lang/Object;Lcom/oplus/tbluniformeditor/plugins/pool/export/inst/IPluginArgumentsAccessor;I)Z", "checkInputSourceMapFormatError", "frameFormat", "checkInputSourceMapHeightError", "inputSourceMapHeight", "checkInputSourceMapIndexError", "inputSourceMapIndex", "([[ILcom/oplus/tbluniformeditor/plugins/pool/export/inst/IPluginArgumentsAccessor;I)Z", "checkInputSourceMapPackageError", "inputSourceMapPackage", "inputPrimaryIndex", "([Ljava/lang/String;Lcom/oplus/tbluniformeditor/plugins/pool/export/inst/IPluginArgumentsAccessor;Ljava/lang/String;II)Z", "checkInputSourceMapWidthError", "inputSourceMapWidth", "checkInputSourceRoadCntError", "inputSourceRoadCnt", "checkInputSourceRoadDynamicRangeEditSchemeError", "editScheme", "checkInputSourceRoadDynamicRangeError", "dynamicRange", "([Ljava/lang/String;Lcom/oplus/tbluniformeditor/plugins/pool/export/inst/IPluginArgumentsAccessor;)Z", "checkInputSourceRoadDynamicRangeSchemeArgsError", "dynamicRangeSchemeArgs", "checkInputSourceRoadDynamicRangeSchemeError", "dynamicRangeScheme", "checkIsInputHDR", "checkOutputSourceMapError", "outputSourceMap", "outputSourceMapCnt", "checkOutputSourceMapHeightError", "outputSourceMapHeight", "checkOutputSourceMapIndexError", "outputSourceMapIndex", "checkOutputSourceMapWidthError", "outputSourceMapWidth", "checkSourceInfo", "Lcom/oplus/tbluniformeditor/plugins/ipubeauty/data/IpuBeautySourceInfo;", "checkSourceSizeError", "inputWidth", "inputHeight", "outputWidth", "outputHeight", "dumpBitmapIfNeed", "", "debug", "bitmap", "Landroid/graphics/Bitmap;", "fileName", "getArgFromPipelineDuringGetInputInfo", "getArgFromPipelineDuringGetOutputInfo", "getErrorMessage", "code", "getIpuBeautyExtendData", "Lcom/oplus/tbluniformeditor/plugins/ipubeauty/data/IpuBeautyExtendData;", "getIpuBeautySourceInfo", "getLocalBeautySourceInfo", "setArgToPipelineDuringGetInputInfo", "setArgToPipelineDuringGetOutputInfo", "setResultInfo", "responseResult", "libipubeautyplugin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nIpuBeautyHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IpuBeautyHelper.kt\ncom/oplus/tbluniformeditor/plugins/ipubeauty/helper/IpuBeautyHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,819:1\n1#2:820\n*E\n"})
/* loaded from: classes3.dex */
public final class IpuBeautyHelper {
    private static final int MAP_FORMAT_SDR = 5;
    private static final int QUALITY = 80;
    private static final int ROAD_COUNT = 1;
    private static final String ROAD_DYNAMIC_RANGE_SCHEME_ARGS_SDR = "{}";
    private static final String ROAD_DYNAMIC_RANGE_SCHEME_SDR = "hdr_none";
    private static final String ROAD_DYNAMIC_RANGE_SDR = "sdr";
    private static final int ROAD_MAP_COUNT_SDR = 1;
    public static final IpuBeautyHelper INSTANCE = new IpuBeautyHelper();
    private static final String TAG = e93.d("IpuBeautyHelper");

    private IpuBeautyHelper() {
    }

    private final boolean checkInputSourceMapCntError(int[] iArr, IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (iArr != null && Arrays.stream(iArr).sum() == 1) {
            return false;
        }
        setResultInfo$default(this, iPluginArgumentsAccessor, 802, null, 4, null);
        return true;
    }

    private final boolean checkInputSourceMapError(Object[] objArr, IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        if (objArr != null && objArr.length == i) {
            return false;
        }
        setResultInfo$default(this, iPluginArgumentsAccessor, 802, null, 4, null);
        return true;
    }

    private final boolean checkInputSourceMapFormatError(int[] iArr, IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        boolean z;
        if (iArr != null) {
            if (iArr.length == 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z && iArr[0] == 5) {
                return false;
            }
        }
        setResultInfo$default(this, iPluginArgumentsAccessor, 802, null, 4, null);
        return true;
    }

    private final boolean checkInputSourceMapHeightError(int[] iArr, IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        if (iArr != null && iArr.length == i) {
            return false;
        }
        setResultInfo$default(this, iPluginArgumentsAccessor, 802, null, 4, null);
        return true;
    }

    private final boolean checkInputSourceMapIndexError(int[][] iArr, IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        if (iArr == null) {
            setResultInfo$default(this, iPluginArgumentsAccessor, 802, null, 4, null);
            return true;
        }
        Iterator it = ArrayIteratorKt.iterator(iArr);
        int i2 = 0;
        while (it.hasNext()) {
            i2 += ((int[]) it.next()).length;
        }
        if (i2 == i) {
            return false;
        }
        setResultInfo$default(this, iPluginArgumentsAccessor, 802, null, 4, null);
        return true;
    }

    private final boolean checkInputSourceMapPackageError(String[] strArr, IPluginArgumentsAccessor iPluginArgumentsAccessor, String str, int i, int i2) {
        if (strArr == null || strArr.length != i) {
            setResultInfo$default(this, iPluginArgumentsAccessor, 802, null, 4, null);
            return true;
        } else if (Intrinsics.areEqual(str, "cmd_face_detection")) {
            if (Intrinsics.areEqual("bitmap", strArr[i2])) {
                return false;
            }
            setResultInfo$default(this, iPluginArgumentsAccessor, 802, null, 4, null);
            return true;
        } else if (Intrinsics.areEqual(Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE, strArr[i2])) {
            return false;
        } else {
            setResultInfo$default(this, iPluginArgumentsAccessor, 802, null, 4, null);
            return true;
        }
    }

    private final boolean checkInputSourceMapWidthError(int[] iArr, IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        if (iArr != null && iArr.length == i) {
            return false;
        }
        setResultInfo$default(this, iPluginArgumentsAccessor, 802, null, 4, null);
        return true;
    }

    private final boolean checkInputSourceRoadCntError(int i, IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (i == 1) {
            return false;
        }
        setResultInfo$default(this, iPluginArgumentsAccessor, 802, null, 4, null);
        return true;
    }

    private final boolean checkInputSourceRoadDynamicRangeEditSchemeError(String str, IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (Intrinsics.areEqual("none", str)) {
            return false;
        }
        setResultInfo$default(this, iPluginArgumentsAccessor, 802, null, 4, null);
        return true;
    }

    private final boolean checkInputSourceRoadDynamicRangeError(String[] strArr, IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        boolean z;
        boolean z2;
        if (strArr != null) {
            if (strArr.length == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2) {
                z = false;
                if (z && Intrinsics.areEqual(strArr[0], "sdr")) {
                    return false;
                }
                setResultInfo$default(this, iPluginArgumentsAccessor, 802, null, 4, null);
                return true;
            }
        }
        z = true;
        if (z) {
        }
        setResultInfo$default(this, iPluginArgumentsAccessor, 802, null, 4, null);
        return true;
    }

    private final boolean checkInputSourceRoadDynamicRangeSchemeArgsError(String[] strArr, IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        boolean z;
        boolean z2;
        if (strArr != null) {
            if (strArr.length == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2) {
                z = false;
                if (z && Intrinsics.areEqual(strArr[0], "{}")) {
                    return false;
                }
                setResultInfo$default(this, iPluginArgumentsAccessor, 802, null, 4, null);
                return true;
            }
        }
        z = true;
        if (z) {
        }
        setResultInfo$default(this, iPluginArgumentsAccessor, 802, null, 4, null);
        return true;
    }

    private final boolean checkInputSourceRoadDynamicRangeSchemeError(String[] strArr, IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        boolean z;
        boolean z2;
        if (strArr != null) {
            if (strArr.length == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2) {
                z = false;
                if (z && Intrinsics.areEqual(strArr[0], "hdr_none")) {
                    return false;
                }
                setResultInfo$default(this, iPluginArgumentsAccessor, 802, null, 4, null);
                return true;
            }
        }
        z = true;
        if (z) {
        }
        setResultInfo$default(this, iPluginArgumentsAccessor, 802, null, 4, null);
        return true;
    }

    private final boolean checkOutputSourceMapError(Object[] objArr, IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        if (objArr != null && objArr.length == i) {
            return false;
        }
        setResultInfo$default(this, iPluginArgumentsAccessor, 802, null, 4, null);
        return true;
    }

    private final boolean checkOutputSourceMapHeightError(int[] iArr, IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        if (iArr != null && iArr.length == i) {
            return false;
        }
        setResultInfo$default(this, iPluginArgumentsAccessor, 802, null, 4, null);
        return true;
    }

    private final boolean checkOutputSourceMapIndexError(int[] iArr, IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        if (iArr != null && iArr.length == i) {
            return false;
        }
        setResultInfo$default(this, iPluginArgumentsAccessor, 802, null, 4, null);
        return true;
    }

    private final boolean checkOutputSourceMapWidthError(int[] iArr, IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        if (iArr != null && iArr.length == i) {
            return false;
        }
        setResultInfo$default(this, iPluginArgumentsAccessor, 802, null, 4, null);
        return true;
    }

    private final boolean checkSourceSizeError(int i, int i2, int i3, int i4, IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (i != 0 && i2 != 0 && i == i3 && i2 == i4) {
            return false;
        }
        setResultInfo$default(this, iPluginArgumentsAccessor, 802, null, 4, null);
        return true;
    }

    @JvmStatic
    public static final void dumpBitmapIfNeed(boolean z, Bitmap bitmap, String str) {
        Intrinsics.checkNotNullParameter(str, "fileName");
        if (z) {
            File file = new File("/sdcard/DCIM/");
            th = null;
            if (!file.exists()) {
                String str2 = TAG;
                cj0.c(str2, "dumpBitmap: create galleryIssueFilePath");
                if (!file.mkdir()) {
                    cj0.f(str2, "dumpBitmap: failed to mkdir!", th);
                }
            }
            FileOutputStream fileOutputStream = new FileOutputStream(new File(file, System.currentTimeMillis() + Soundex.SILENT_MARKER + str + ".jpg"));
            if (bitmap != null) {
                try {
                    bitmap.compress(Bitmap.CompressFormat.JPEG, 80, fileOutputStream);
                } finally {
                    try {
                        throw th;
                    } finally {
                    }
                }
            }
        }
    }

    public static /* synthetic */ void dumpBitmapIfNeed$default(boolean z, Bitmap bitmap, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        dumpBitmapIfNeed(z, bitmap, str);
    }

    private final String getErrorMessage(int i) {
        if (i == 0) {
            return "success";
        }
        switch (i) {
            case 801:
                return "unknown error";
            case 802:
                return "input invalid parameters";
            case 803:
                return "unsupported processing";
            case 804:
                return "no enough memory";
            case 805:
                return "bad state";
            case 806:
                return "not found necessary file";
            case 807:
                return "spotlight engine is time expired";
            default:
                switch (i) {
                    case 809:
                        return Const.MSG_BEAUTY_FAIL_BITMAP_IS_NULL;
                    case 810:
                        return Const.MSG_BEAUTY_FAIL_BEAUTY_PARAM_INVALID;
                    case Const.CODE_IPU_BEAUTY_FACE_DETECT_ERROR:
                        return Const.MSG_BEAUTY_FACE_DETECT_ERROR;
                    case Const.CODE_IPU_BEAUTY_PREPROCESS_ERROR:
                        return Const.MSG_BEAUTY_PREPROCESS_ERROR;
                    case Const.CODE_IPU_BEAUTY_ADD_EFFECT_ERROR:
                        return Const.MSG_BEAUTY_ADD_EFFECT_ERROR;
                    case Const.CODE_IPU_BEAUTY_INIT_ERROR:
                        return Const.MSG_BEAUTY_INIT_ERROR;
                    case Const.CODE_IPU_BEAUTY_PROCESS_IMAGE_ERROR:
                        return Const.MSG_BEAUTY_PROCESS_IMAGE_ERROR;
                    case Const.CODE_IPU_BEAUTY_PROCESS_RETURN_NULL:
                        return Const.MSG_BEAUTY_PROCESS_RETURN_NULL;
                    default:
                        return ghc.a("Excepted error (code: ", i, ')');
                }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.oplus.tbluniformeditor.plugins.ipubeauty.helper.IpuBeautyHelper */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void setResultInfo$default(IpuBeautyHelper ipuBeautyHelper, IPluginArgumentsAccessor iPluginArgumentsAccessor, int i, HashMap hashMap, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            hashMap = null;
        }
        ipuBeautyHelper.setResultInfo(iPluginArgumentsAccessor, i, hashMap);
    }

    public final HashMap<String, Object> buildFaceDetectResponseResult(boolean z) {
        HashMap<String, Object> hashMap = new HashMap<>();
        hashMap.put(Const.KEY_BEAUTY_RESPONSE_HAS_FACE, Boolean.valueOf(z));
        return hashMap;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0020, code lost:
        if (r8.equals(com.oplus.tbluniformeditor.plugins.ipubeauty.data.Const.IPU_BEAUTY_CMD_RENDER) != false) goto L_0x0035;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0029, code lost:
        if (r8.equals("cmd_normal_beauty") == false) goto L_0x0037;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0032, code lost:
        if (r8.equals("cmd_one_key_beauty") == false) goto L_0x0037;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0035, code lost:
        return false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0017, code lost:
        if (r8.equals("cmd_face_detection") == false) goto L_0x0037;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean checkCommandError(java.lang.String r8, com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor r9) {
        /*
            r7 = this;
            java.lang.String r0 = "accessor"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            r0 = 1
            if (r8 != 0) goto L_0x0009
            return r0
        L_0x0009:
            int r1 = r8.hashCode()
            switch(r1) {
                case -1994837126: goto L_0x002c;
                case -1701514097: goto L_0x0023;
                case -1262780747: goto L_0x001a;
                case 541007048: goto L_0x0011;
                default: goto L_0x0010;
            }
        L_0x0010:
            goto L_0x0037
        L_0x0011:
            java.lang.String r1 = "cmd_face_detection"
            boolean r8 = r8.equals(r1)
            if (r8 != 0) goto L_0x0035
            goto L_0x0037
        L_0x001a:
            java.lang.String r1 = "ipu_beauty_plugin_cmd_render"
            boolean r8 = r8.equals(r1)
            if (r8 == 0) goto L_0x0037
            goto L_0x0035
        L_0x0023:
            java.lang.String r1 = "cmd_normal_beauty"
            boolean r8 = r8.equals(r1)
            if (r8 != 0) goto L_0x0035
            goto L_0x0037
        L_0x002c:
            java.lang.String r1 = "cmd_one_key_beauty"
            boolean r8 = r8.equals(r1)
            if (r8 != 0) goto L_0x0035
            goto L_0x0037
        L_0x0035:
            r0 = 0
            goto L_0x0041
        L_0x0037:
            r3 = 802(0x322, float:1.124E-42)
            r4 = 0
            r5 = 4
            r6 = 0
            r1 = r7
            r2 = r9
            setResultInfo$default(r1, r2, r3, r4, r5, r6)
        L_0x0041:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.tbluniformeditor.plugins.ipubeauty.helper.IpuBeautyHelper.checkCommandError(java.lang.String, com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor):boolean");
    }

    public final boolean checkIsInputHDR(IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        Intrinsics.checkNotNullParameter(iPluginArgumentsAccessor, "accessor");
        String[] strArr = (String[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_DYNAMIC_RANGE, null);
        if (checkInputSourceRoadDynamicRangeError(strArr, iPluginArgumentsAccessor)) {
            return false;
        }
        Intrinsics.checkNotNull(strArr);
        return Intrinsics.areEqual(strArr[0], Constants.GLOBAL_VALUE_ROAD_DYNAMIC_RANGE_HDR);
    }

    public final IpuBeautySourceInfo checkSourceInfo(IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        Integer num;
        Integer num2;
        Intrinsics.checkNotNullParameter(iPluginArgumentsAccessor, "accessor");
        String str = (String) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_EXECUTE_COMMAND, null);
        if (checkCommandError(str, iPluginArgumentsAccessor)) {
            jb5.a("[checkSourceInfo] checkCommandError fail. cmd: ", str, TAG, null);
            return null;
        }
        Integer num3 = (Integer) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_COUNT, -1);
        Intrinsics.checkNotNullExpressionValue(num3, "inSrcRoadCnt");
        if (checkInputSourceRoadCntError(num3.intValue(), iPluginArgumentsAccessor)) {
            cj0.f(TAG, "[checkSourceInfo] checkInputSourceRoadCntError fail. inSrcRoadCnt: " + num3, null);
            return null;
        }
        int[] iArr = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_COUNT, null);
        if (checkInputSourceMapCntError(iArr, iPluginArgumentsAccessor)) {
            cj0.f(TAG, "[checkSourceInfo] checkInputSourceMapCntError fail. inSrcMapCnt: " + iArr, null);
            return null;
        }
        int sum = Arrays.stream(iArr).sum();
        int[][] iArr2 = (int[][]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_INDEX, null);
        if (checkInputSourceMapIndexError(iArr2, iPluginArgumentsAccessor, sum)) {
            cj0.f(TAG, "[checkSourceInfo] checkInputSourceMapIndexError fail. inMapCnt " + sum + ",inSrcMapIdx " + iArr2, null);
            return null;
        }
        int i = iArr2[0][0];
        String[] strArr = (String[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_PACKAGE, null);
        Intrinsics.checkNotNullExpressionValue(str, "cmd");
        if (checkInputSourceMapPackageError(strArr, iPluginArgumentsAccessor, str, sum, i)) {
            cj0.f(TAG, "[checkSourceInfo] checkInputSourceMapPackageError fail. inSrcMapPkg: " + strArr + ". inPrimIdx: " + i, null);
            return null;
        }
        Object[] objArr = (Object[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_MAP, null);
        if (checkInputSourceMapError(objArr, iPluginArgumentsAccessor, sum)) {
            String str2 = TAG;
            StringBuilder sb = new StringBuilder("[checkSourceInfo] checkInputSourceMapError fail. inSrcMap size : ");
            if (objArr != null) {
                num2 = Integer.valueOf(objArr.length);
            } else {
                num2 = null;
            }
            sb.append(num2);
            sb.append(FilenameUtils.EXTENSION_SEPARATOR);
            cj0.f(str2, sb.toString(), null);
            return null;
        }
        int[] iArr3 = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_MAP_WIDTH, null);
        if (checkInputSourceMapWidthError(iArr3, iPluginArgumentsAccessor, sum)) {
            cj0.f(TAG, "[checkSourceInfo] checkInputSourceMapWidthError fail. inSrcMapWidth : " + iArr3 + FilenameUtils.EXTENSION_SEPARATOR, null);
            return null;
        }
        int[] iArr4 = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_MAP_HEIGHT, null);
        if (checkInputSourceMapHeightError(iArr4, iPluginArgumentsAccessor, sum)) {
            cj0.f(TAG, "[checkSourceInfo] checkInputSourceMapHeightError fail. inSrcMapHeight : " + iArr4 + FilenameUtils.EXTENSION_SEPARATOR, null);
            return null;
        }
        int i2 = iArr3[i];
        int i3 = iArr4[i];
        Integer num4 = (Integer) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_MAP_COUNT, -1);
        int[] iArr5 = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_MAP_INDEX, null);
        Intrinsics.checkNotNullExpressionValue(num4, "outMapCnt");
        if (checkOutputSourceMapIndexError(iArr5, iPluginArgumentsAccessor, num4.intValue())) {
            cj0.f(TAG, "[checkSourceInfo] checkOutputSourceMapIndexError fail. outSrcMapIdx : " + iArr5 + FilenameUtils.EXTENSION_SEPARATOR, null);
            return null;
        }
        int i4 = iArr5[0];
        Object[] objArr2 = (Object[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP, null);
        if (checkOutputSourceMapError(objArr2, iPluginArgumentsAccessor, num4.intValue())) {
            String str3 = TAG;
            StringBuilder sb2 = new StringBuilder("[checkSourceInfo] checkOutputSourceMapError fail. outSrcMap size : ");
            if (objArr2 != null) {
                num = Integer.valueOf(objArr2.length);
            } else {
                num = null;
            }
            sb2.append(num);
            sb2.append(FilenameUtils.EXTENSION_SEPARATOR);
            cj0.f(str3, sb2.toString(), null);
            return null;
        }
        int[] iArr6 = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP_WIDTH, null);
        if (checkOutputSourceMapWidthError(iArr6, iPluginArgumentsAccessor, num4.intValue())) {
            cj0.f(TAG, "[checkSourceInfo] checkOutputSourceMapWidthError fail. outSrcMapWidth : " + iArr6 + FilenameUtils.EXTENSION_SEPARATOR, null);
            return null;
        }
        int[] iArr7 = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP_HEIGHT, null);
        if (checkOutputSourceMapHeightError(iArr7, iPluginArgumentsAccessor, num4.intValue())) {
            cj0.f(TAG, "[checkSourceInfo] checkOutputSourceMapHeightError fail. outSrcMapHeight : " + iArr7 + FilenameUtils.EXTENSION_SEPARATOR, null);
            return null;
        }
        int i5 = iArr6[i4];
        int i6 = iArr7[i4];
        if (checkSourceSizeError(i2, i3, i5, i6, iPluginArgumentsAccessor)) {
            String str4 = TAG;
            StringBuilder a2 = bl2.a("[checkSourceInfo] checkSourceSizeError fail. srcWidth : ", i2, "  srcHeight : ", i3, "  dstWidth : ");
            a2.append(i5);
            a2.append("  dstHeight : ");
            a2.append(i6);
            a2.append(" .");
            cj0.f(str4, a2.toString(), null);
            return null;
        }
        Integer num5 = (Integer) iPluginArgumentsAccessor.getArg(Const.IPU_BEAUTY_INPUT_FUNCTION_TYPE, 0);
        IpuBeautySourceInfo ipuBeautySourceInfo = new IpuBeautySourceInfo(0, 0, 0, 0, 0, 0, 0, null, null, 0, AnalyticsListener.EVENT_DROPPED_VIDEO_FRAMES, null);
        if (Intrinsics.areEqual(str, "cmd_face_detection")) {
            Object obj = objArr[i];
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.graphics.Bitmap");
            ipuBeautySourceInfo.setInBitmap((Bitmap) obj);
            Object obj2 = objArr2[i4];
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type android.graphics.Bitmap");
            ipuBeautySourceInfo.setOutBitmap((Bitmap) obj2);
        } else {
            Object obj3 = objArr[i];
            Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.Int");
            ipuBeautySourceInfo.setInTextureId(((Integer) obj3).intValue());
            ipuBeautySourceInfo.setInTextureWidth(i2);
            ipuBeautySourceInfo.setInTextureHeight(i3);
            Object obj4 = objArr2[i4];
            Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.Int");
            ipuBeautySourceInfo.setOutTextureId(((Integer) obj4).intValue());
            ipuBeautySourceInfo.setOutTextureWidth(i5);
            ipuBeautySourceInfo.setOutTextureHeight(i6);
            Intrinsics.checkNotNullExpressionValue(num5, "ipuInputFunctionType");
            ipuBeautySourceInfo.setInputFunctionType(num5.intValue());
        }
        setResultInfo$default(this, iPluginArgumentsAccessor, 0, null, 4, null);
        return ipuBeautySourceInfo;
    }

    public final boolean getArgFromPipelineDuringGetInputInfo(IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        Intrinsics.checkNotNullParameter(iPluginArgumentsAccessor, "accessor");
        if (checkCommandError((String) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_EXECUTE_COMMAND, null), iPluginArgumentsAccessor)) {
            return false;
        }
        String str = (String) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_DYNAMIC_RANGE_EDIT_SCHEME, null);
        Intrinsics.checkNotNullExpressionValue(str, "editSch");
        if (checkInputSourceRoadDynamicRangeEditSchemeError(str, iPluginArgumentsAccessor)) {
            return false;
        }
        Integer num = (Integer) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_COUNT, -1);
        Intrinsics.checkNotNullExpressionValue(num, "roadCnt");
        if (!checkInputSourceRoadCntError(num.intValue(), iPluginArgumentsAccessor) && !checkInputSourceRoadDynamicRangeError((String[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_DYNAMIC_RANGE, null), iPluginArgumentsAccessor) && !checkInputSourceRoadDynamicRangeSchemeError((String[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_DYNAMIC_RANGE_SCHEME, null), iPluginArgumentsAccessor) && !checkInputSourceRoadDynamicRangeSchemeArgsError((String[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_DYNAMIC_RANGE_SCHEME_ARGS, null), iPluginArgumentsAccessor)) {
            return !checkInputSourceMapFormatError((int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_MAP_FORMAT, null), iPluginArgumentsAccessor);
        }
        return false;
    }

    public final boolean getArgFromPipelineDuringGetOutputInfo(IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        Intrinsics.checkNotNullParameter(iPluginArgumentsAccessor, "accessor");
        if (checkCommandError((String) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_EXECUTE_COMMAND, null), iPluginArgumentsAccessor)) {
            return false;
        }
        int[] iArr = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_COUNT, null);
        if (checkInputSourceMapCntError(iArr, iPluginArgumentsAccessor)) {
            return false;
        }
        int sum = Arrays.stream(iArr).sum();
        if (checkInputSourceMapWidthError((int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_MAP_WIDTH, null), iPluginArgumentsAccessor, sum)) {
            return false;
        }
        return !checkInputSourceMapHeightError((int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_MAP_HEIGHT, null), iPluginArgumentsAccessor, sum);
    }

    public final IpuBeautyExtendData getIpuBeautyExtendData(IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        Intrinsics.checkNotNullParameter(iPluginArgumentsAccessor, "accessor");
        IpuBeautyExtendData ipuBeautyExtendData = new IpuBeautyExtendData(0.0f, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0.0f, 0.0f, 0, 0, null, 32767, null);
        Float valueOf = Float.valueOf(0.0f);
        Object arg = iPluginArgumentsAccessor.getArg(Const.KEY_BEAUTY_EXTEND_VERSION, valueOf);
        Intrinsics.checkNotNullExpressionValue(arg, "accessor.getArg(Const.KE…EAUTY_EXTEND_VERSION, 0f)");
        ipuBeautyExtendData.setVersion(((Number) arg).floatValue());
        Object arg2 = iPluginArgumentsAccessor.getArg(Const.KEY_BEAUTY_EXTEND_FACE_INFO_VERSION, 0);
        Intrinsics.checkNotNullExpressionValue(arg2, "accessor.getArg(Const.KE…END_FACE_INFO_VERSION, 0)");
        ipuBeautyExtendData.setFiLibVersion(((Number) arg2).intValue());
        Object arg3 = iPluginArgumentsAccessor.getArg(Const.KEY_BEAUTY_EXTEND_FACE_BEAUTY_VERSION, 0);
        Intrinsics.checkNotNullExpressionValue(arg3, "accessor.getArg(Const.KE…D_FACE_BEAUTY_VERSION, 0)");
        ipuBeautyExtendData.setFbLibVersion(((Number) arg3).intValue());
        Object arg4 = iPluginArgumentsAccessor.getArg(Const.KEY_BEAUTY_EXTEND_CAP_MODE, 0);
        Intrinsics.checkNotNullExpressionValue(arg4, "accessor.getArg(Const.KE…EAUTY_EXTEND_CAP_MODE, 0)");
        ipuBeautyExtendData.setCapMode(((Number) arg4).intValue());
        Object arg5 = iPluginArgumentsAccessor.getArg(Const.KEY_BEAUTY_EXTEND_CAMERA_ID, 0);
        Intrinsics.checkNotNullExpressionValue(arg5, "accessor.getArg(Const.KE…AUTY_EXTEND_CAMERA_ID, 0)");
        ipuBeautyExtendData.setCameraId(((Number) arg5).intValue());
        Object arg6 = iPluginArgumentsAccessor.getArg(Const.KEY_BEAUTY_EXTEND_LOGIC_CAMERA_ID, 0);
        Intrinsics.checkNotNullExpressionValue(arg6, "accessor.getArg(Const.KE…XTEND_LOGIC_CAMERA_ID, 0)");
        ipuBeautyExtendData.setLogicCameraId(((Number) arg6).intValue());
        Object arg7 = iPluginArgumentsAccessor.getArg(Const.KEY_BEAUTY_EXTEND_ISO, 0);
        Intrinsics.checkNotNullExpressionValue(arg7, "accessor.getArg(Const.KEY_BEAUTY_EXTEND_ISO, 0)");
        ipuBeautyExtendData.setIso(((Number) arg7).intValue());
        Object arg8 = iPluginArgumentsAccessor.getArg(Const.KEY_BEAUTY_EXTEND_COLOR_TEMPERATURE, 0);
        Intrinsics.checkNotNullExpressionValue(arg8, "accessor.getArg(Const.KE…END_COLOR_TEMPERATURE, 0)");
        ipuBeautyExtendData.setColorTemperature(((Number) arg8).intValue());
        Object arg9 = iPluginArgumentsAccessor.getArg(Const.KEY_BEAUTY_EXTEND_BEAUTY_TYPE, 0);
        Intrinsics.checkNotNullExpressionValue(arg9, "accessor.getArg(Const.KE…TY_EXTEND_BEAUTY_TYPE, 0)");
        ipuBeautyExtendData.setBeautyType(((Number) arg9).intValue());
        Object arg10 = iPluginArgumentsAccessor.getArg(Const.KEY_BEAUTY_EXTEND_FACE_LUMA, 0);
        Intrinsics.checkNotNullExpressionValue(arg10, "accessor.getArg(Const.KE…AUTY_EXTEND_FACE_LUMA, 0)");
        ipuBeautyExtendData.setFaceLuma(((Number) arg10).intValue());
        Object arg11 = iPluginArgumentsAccessor.getArg(Const.KEY_BEAUTY_EXTEND_ZOOM_RATIO, valueOf);
        Intrinsics.checkNotNullExpressionValue(arg11, "accessor.getArg(Const.KE…TY_EXTEND_ZOOM_RATIO, 0f)");
        ipuBeautyExtendData.setZoomRatio(((Number) arg11).floatValue());
        Object arg12 = iPluginArgumentsAccessor.getArg(Const.KEY_BEAUTY_EXTEND_FACE_LUMA_RATIO, valueOf);
        Intrinsics.checkNotNullExpressionValue(arg12, "accessor.getArg(Const.KE…TEND_FACE_LUMA_RATIO, 0f)");
        ipuBeautyExtendData.setFaceLumaRatio(((Number) arg12).floatValue());
        Object arg13 = iPluginArgumentsAccessor.getArg(Const.KEY_BEAUTY_EXTEND_ORIENTATION, 0);
        Intrinsics.checkNotNullExpressionValue(arg13, "accessor.getArg(Const.KE…TY_EXTEND_ORIENTATION, 0)");
        ipuBeautyExtendData.setOrientation(((Number) arg13).intValue());
        Object arg14 = iPluginArgumentsAccessor.getArg(Const.KEY_BEAUTY_EXTEND_FACE_BEAUTY_STRATEGY, 0);
        Intrinsics.checkNotNullExpressionValue(arg14, "accessor.getArg(Const.KE…_FACE_BEAUTY_STRATEGY, 0)");
        ipuBeautyExtendData.setFaceBeautyStrategy(((Number) arg14).intValue());
        ipuBeautyExtendData.setSensorName((String) iPluginArgumentsAccessor.getArg(Const.KEY_BEAUTY_EXTEND_SENSOR_NAME, null));
        return ipuBeautyExtendData;
    }

    public final IpuBeautySourceInfo getIpuBeautySourceInfo(IPluginArgumentsAccessor iPluginArgumentsAccessor, Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(iPluginArgumentsAccessor, "accessor");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Integer num = (Integer) iPluginArgumentsAccessor.getArg(Const.INIT_DATA_OUTPUT_TEXTURE_ID, 0);
        Integer num2 = (Integer) iPluginArgumentsAccessor.getArg(Const.INIT_DATA_INPUT_TEXTURE_ID, 0);
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Intrinsics.checkNotNullExpressionValue(num, "getArg(Const.INIT_DATA_OUTPUT_TEXTURE_ID, 0)");
        int intValue = num.intValue();
        Intrinsics.checkNotNullExpressionValue(num2, "getArg(Const.INIT_DATA_INPUT_TEXTURE_ID, 0)");
        return new IpuBeautySourceInfo(1, intValue, width, height, num2.intValue(), 0, 0, bitmap, null, 0, 864, null);
    }

    public final IpuBeautySourceInfo getLocalBeautySourceInfo(IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        Intrinsics.checkNotNullParameter(iPluginArgumentsAccessor, "accessor");
        return new IpuBeautySourceInfo(1, ((Integer[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP, null))[0].intValue(), ((int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP_WIDTH, null))[0], ((int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP_HEIGHT, null))[0], ((Integer[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_MAP, null))[0].intValue(), 0, 0, null, null, 0, 992, null);
    }

    public final void setArgToPipelineDuringGetInputInfo(IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        String[] strArr;
        Intrinsics.checkNotNullParameter(iPluginArgumentsAccessor, "accessor");
        String str = (String) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_EXECUTE_COMMAND, null);
        if (!checkCommandError(str, iPluginArgumentsAccessor)) {
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_COUNT, new int[]{1});
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_INDEX, new int[][]{new int[]{0}});
            if (Intrinsics.areEqual(str, "cmd_face_detection")) {
                strArr = new String[]{"bitmap"};
            } else {
                strArr = new String[]{Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE};
            }
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_PACKAGE, strArr);
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_SEMANTIC, new String[]{Constants.GLOBAL_VALUE_SOURCE_SEMANTIC_PRIMARY});
            setResultInfo$default(this, iPluginArgumentsAccessor, 0, null, 4, null);
        }
    }

    public final boolean setArgToPipelineDuringGetOutputInfo(IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        String[] strArr;
        Intrinsics.checkNotNullParameter(iPluginArgumentsAccessor, "accessor");
        String str = (String) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_EXECUTE_COMMAND, null);
        if (checkCommandError(str, iPluginArgumentsAccessor)) {
            return false;
        }
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_COUNT, 1);
        String[] strArr2 = (String[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_DYNAMIC_RANGE, null);
        if (checkInputSourceRoadDynamicRangeError(strArr2, iPluginArgumentsAccessor)) {
            return false;
        }
        Intrinsics.checkNotNull(strArr2);
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_DYNAMIC_RANGE, strArr2[0]);
        String[] strArr3 = (String[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_DYNAMIC_RANGE_SCHEME, null);
        if (checkInputSourceRoadDynamicRangeSchemeError(strArr3, iPluginArgumentsAccessor)) {
            return false;
        }
        Intrinsics.checkNotNull(strArr3);
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_DYNAMIC_RANGE_SCHEME, strArr3[0]);
        String[] strArr4 = (String[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_DYNAMIC_RANGE_SCHEME_ARGS, null);
        if (checkInputSourceRoadDynamicRangeSchemeArgsError(strArr4, iPluginArgumentsAccessor)) {
            return false;
        }
        Intrinsics.checkNotNull(strArr4);
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_DYNAMIC_RANGE_SCHEME_ARGS, strArr4[0]);
        int[] iArr = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_MAP_FORMAT, null);
        if (checkInputSourceMapFormatError(iArr, iPluginArgumentsAccessor)) {
            return false;
        }
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP_FORMAT, iArr);
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_MAP_COUNT, 1);
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_MAP_INDEX, new int[]{0});
        if (Intrinsics.areEqual(str, "cmd_face_detection")) {
            strArr = new String[]{"bitmap"};
        } else {
            strArr = new String[]{Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE};
        }
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_MAP_PACKAGE, strArr);
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_MAP_SEMANTIC, new String[]{Constants.GLOBAL_VALUE_SOURCE_SEMANTIC_PRIMARY});
        int[] iArr2 = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_COUNT, null);
        if (checkInputSourceMapCntError(iArr2, iPluginArgumentsAccessor)) {
            return false;
        }
        int sum = Arrays.stream(iArr2).sum();
        int[] iArr3 = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_MAP_WIDTH, null);
        if (checkInputSourceMapWidthError(iArr3, iPluginArgumentsAccessor, sum)) {
            return false;
        }
        int[] iArr4 = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_MAP_HEIGHT, null);
        if (checkInputSourceMapHeightError(iArr4, iPluginArgumentsAccessor, sum)) {
            return false;
        }
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP_WIDTH, iArr3);
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP_HEIGHT, iArr4);
        setResultInfo$default(this, iPluginArgumentsAccessor, 0, null, 4, null);
        return true;
    }

    public final void setResultInfo(IPluginArgumentsAccessor iPluginArgumentsAccessor, int i, HashMap<String, Object> hashMap) {
        Intrinsics.checkNotNullParameter(iPluginArgumentsAccessor, "accessor");
        if (hashMap != null) {
            hashMap.put(Const.KEY_BEAUTY_RESPONSE_CODE, Integer.valueOf(i));
            String str = (String) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_EXECUTE_COMMAND, null);
            if (str != null) {
                Intrinsics.checkNotNullExpressionValue(str, "command");
                hashMap.put(Const.KEY_BEAUTY_RESPONSE_CMD, str);
            }
            iPluginArgumentsAccessor.setImmediateArg(Const.KEY_BEAUTY_RESPONSE_RESULT, MapsKt.toMutableMap(hashMap));
        }
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_RESULT_CODE, Integer.valueOf(i));
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_RESULT_MSG, getErrorMessage(i));
    }
}
