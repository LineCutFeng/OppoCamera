package com.oplus.tbluniformeditor.plugins.mosaic.function;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.cj0;
import com.oplus.aiunit.vision.dl2;
import com.oplus.aiunit.vision.e93;
import com.oplus.aiunit.vision.q2o;
import com.oplus.aiunit.vision.rk5;
import com.oplus.dmp.sdk.common.Const;
import com.oplus.tbluniformeditor.mosaicpainter.MosaicPainter;
import com.oplus.tbluniformeditor.plugins.mosaic.Consts;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.PluginContext;
import com.oplus.tbluniformeditor.plugins.pool.export.meta.IPluginMetaDelegate;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/* loaded from: classes3.dex */
public class MosaicAlgoImpl implements IPluginFuncDelegate {
    public static final int MOSAIC_POINT_SIZE = 2;
    public static final float MOSAIC_SIZE_RATIO = 0.05f;
    private static final String TAG = e93.d("MosaicAlgoImpl");
    private final PluginContext mContext;
    private MosaicPainter mMosaicPainter = null;
    private final boolean mHasInitialized = false;
    private final boolean mHasCanceled = false;

    /* loaded from: classes3.dex */
    public static class ExecuteParam {
        public String command = "";
        public int inputWidth = 0;
        public int inputHeight = 0;
        public int inputTexture = 0;
        public int outputWidth = 0;
        public int outputHeight = 0;
        public int outputTexture = 0;
    }

    private MosaicAlgoImpl(@NonNull PluginContext pluginContext) {
        this.mContext = pluginContext;
        MosaicPainter.initAssertManager(pluginContext.getContext().getApplicationContext().getAssets());
        int i = cj0.i();
        if (i == 48) {
            MosaicPainter.setLogLevel(2);
        } else if (i == 40) {
            MosaicPainter.setLogLevel(3);
        } else if (i == 32) {
            MosaicPainter.setLogLevel(4);
        } else if (i == 24) {
            MosaicPainter.setLogLevel(5);
        } else {
            MosaicPainter.setLogLevel(6);
        }
    }

    private void autoMosaic(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, ExecuteParam executeParam) {
        this.mMosaicPainter.autoMosaic(((Integer) iPluginArgumentsAccessor.getArg(Consts.KEY_AUTO_MOSAIC_TYPE, 0)).intValue(), executeParam.inputTexture, executeParam.inputWidth, executeParam.inputHeight, (float[]) iPluginArgumentsAccessor.getArg(Consts.KEY_AUTO_MOSAIC_RECTS, null));
    }

    private boolean checkArg(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, ExecuteParam executeParam) {
        if (!checkInputSourceRoadDynamicRangeEditScheme(iPluginArgumentsAccessor) || !checkInputSourceRoadCount(iPluginArgumentsAccessor) || !checkInputSourceRoadDynamicRange(iPluginArgumentsAccessor) || !checkInputSourceRoadDynamicRangeScheme(iPluginArgumentsAccessor) || !checkInputSourceMapFormat(iPluginArgumentsAccessor) || !checkInputSourceRoadMapCount(iPluginArgumentsAccessor) || !checkInputSourceMapIndex(iPluginArgumentsAccessor) || !checkInputSourceMapPackage(iPluginArgumentsAccessor) || !checkInputSourceMapSemantic(iPluginArgumentsAccessor)) {
            return false;
        }
        int[] iArr = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_MAP_WIDTH, null);
        if (iArr == null || iArr.length != 1) {
            setResultInfo(iPluginArgumentsAccessor, 11);
            return false;
        }
        int[] iArr2 = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_MAP_HEIGHT, null);
        if (iArr2 == null || iArr2.length != 1) {
            setResultInfo(iPluginArgumentsAccessor, 12);
            return false;
        }
        Object[] objArr = (Object[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_MAP, null);
        if (objArr == null || objArr.length != 1) {
            setResultInfo(iPluginArgumentsAccessor, 13);
            return false;
        }
        int[] iArr3 = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_Z_ORDER, null);
        if (iArr3 == null || iArr3.length != 1) {
            setResultInfo(iPluginArgumentsAccessor, 14);
            return false;
        }
        executeParam.outputWidth = ((int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP_WIDTH, null))[0];
        executeParam.outputHeight = ((int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP_HEIGHT, null))[0];
        executeParam.outputTexture = ((Integer) ((Object[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP, null))[0]).intValue();
        executeParam.inputWidth = iArr[0];
        executeParam.inputHeight = iArr2[0];
        executeParam.inputTexture = ((Integer) objArr[0]).intValue();
        return true;
    }

    private boolean checkExecuteCommand(String str, IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (Consts.MOSAIC_PLUGIN_CMDS.contains(str)) {
            return true;
        }
        setResultInfo(iPluginArgumentsAccessor, 15);
        return false;
    }

    private boolean checkInputSourceMapFormat(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        int[] iArr = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_MAP_FORMAT, null);
        if (iArr != null && iArr.length == 1 && iArr[0] == 5) {
            return true;
        }
        setResultInfo(iPluginArgumentsAccessor, 6);
        return false;
    }

    private boolean checkInputSourceMapIndex(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        int[] iArr;
        int[][] iArr2 = (int[][]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_INDEX, null);
        if (iArr2 != null && iArr2.length == 1 && (iArr = iArr2[0]) != null && iArr.length == 1 && iArr[0] == 0) {
            return true;
        }
        setResultInfo(iPluginArgumentsAccessor, 8);
        return false;
    }

    private boolean checkInputSourceMapPackage(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        String[] strArr = (String[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_PACKAGE, null);
        if (strArr != null && strArr.length == 1 && TextUtils.equals(strArr[0], Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE)) {
            return true;
        }
        setResultInfo(iPluginArgumentsAccessor, 9);
        return false;
    }

    private boolean checkInputSourceMapSemantic(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        String[] strArr = (String[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_SEMANTIC, null);
        if (strArr != null && strArr.length == 1 && Objects.equals(strArr[0], Constants.GLOBAL_VALUE_SOURCE_SEMANTIC_PRIMARY)) {
            return true;
        }
        setResultInfo(iPluginArgumentsAccessor, 10);
        return false;
    }

    private boolean checkInputSourceRoadCount(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (((Integer) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_COUNT, 0)).intValue() == 1) {
            return true;
        }
        setResultInfo(iPluginArgumentsAccessor, 3);
        return false;
    }

    private boolean checkInputSourceRoadDynamicRange(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        String[] strArr = (String[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_DYNAMIC_RANGE, null);
        if (strArr != null && strArr.length == 1 && strArr[0].equals("sdr")) {
            return true;
        }
        setResultInfo(iPluginArgumentsAccessor, 4);
        return false;
    }

    private boolean checkInputSourceRoadDynamicRangeEditScheme(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        String str = (String) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_DYNAMIC_RANGE_EDIT_SCHEME, null);
        if (str != null && str.equals("none")) {
            return true;
        }
        setResultInfo(iPluginArgumentsAccessor, 2);
        return false;
    }

    private boolean checkInputSourceRoadDynamicRangeScheme(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        String[] strArr = (String[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_DYNAMIC_RANGE_SCHEME, null);
        if (strArr != null && strArr.length == 1 && strArr[0].equals(IPluginMetaDelegate.HdrScheme.SCHEME_HDR_NONE)) {
            return true;
        }
        setResultInfo(iPluginArgumentsAccessor, 5);
        return false;
    }

    private boolean checkInputSourceRoadMapCount(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        int[] iArr = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_COUNT, null);
        if (iArr != null && iArr.length == 1 && iArr[0] == 1) {
            return true;
        }
        setResultInfo(iPluginArgumentsAccessor, 7);
        return false;
    }

    private boolean checkMosaicPainter(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, ExecuteParam executeParam) {
        if (((Boolean) iPluginArgumentsAccessor.getArg(Consts.KEY_RESET_CONTEXT, Boolean.FALSE)).booleanValue() && (TextUtils.equals(Consts.CMD_MOSAIC_DOWN, executeParam.command) || TextUtils.equals(Consts.CMD_MOSAIC_MANUAL_MOSAIC, executeParam.command) || TextUtils.equals(Consts.CMD_MOSAIC_AUTO_MOSAIC, executeParam.command))) {
            releaseMosaicPainter();
            float min = (float) Math.min(executeParam.inputWidth, executeParam.inputHeight);
            this.mMosaicPainter = new MosaicPainter(executeParam.inputTexture, executeParam.inputWidth, executeParam.inputHeight, ((Float) iPluginArgumentsAccessor.getArg(Consts.KEY_PIXEL_SIZE, Float.valueOf(0.05f))).floatValue() * min, ((Float) iPluginArgumentsAccessor.getArg(Consts.KEY_DOT_SIZE, Float.valueOf(0.05f))).floatValue() * min, ((Float) iPluginArgumentsAccessor.getArg(Consts.KEY_BLUR_LEVEL, Float.valueOf(1.0f))).floatValue());
        }
        if (this.mMosaicPainter != null) {
            return true;
        }
        setResultInfo(iPluginArgumentsAccessor, 16);
        return false;
    }

    /* JADX INFO: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x004a, code lost:
        if (r0.equals(com.oplus.tbluniformeditor.plugins.mosaic.Consts.CMD_MOSAIC_AUTO_MOSAIC) == false) goto L_0x001a;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean doRender(@androidx.annotation.NonNull com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor r14, com.oplus.tbluniformeditor.plugins.mosaic.function.MosaicAlgoImpl.ExecuteParam r15) {
        /*
            r13 = this;
            boolean r0 = r13.checkMosaicPainter(r14, r15)
            r1 = 0
            if (r0 != 0) goto L_0x0008
            return r1
        L_0x0008:
            java.lang.String r0 = r15.command
            r0.getClass()
            int r2 = r0.hashCode()
            java.lang.String r3 = "cmd_manual_mosaic"
            java.lang.String r4 = "cmd_auto_mosaic"
            r5 = 1
            r6 = -1
            switch(r2) {
                case -1660735083: goto L_0x0046;
                case -1569866530: goto L_0x003d;
                case -1356943424: goto L_0x0032;
                case 1646923911: goto L_0x0027;
                case 1647191990: goto L_0x001c;
                default: goto L_0x001a;
            }
        L_0x001a:
            r1 = r6
            goto L_0x004d
        L_0x001c:
            java.lang.String r1 = "cmd_move"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0025
            goto L_0x001a
        L_0x0025:
            r1 = 4
            goto L_0x004d
        L_0x0027:
            java.lang.String r1 = "cmd_down"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0030
            goto L_0x001a
        L_0x0030:
            r1 = 3
            goto L_0x004d
        L_0x0032:
            java.lang.String r1 = "cmd_up"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x003b
            goto L_0x001a
        L_0x003b:
            r1 = 2
            goto L_0x004d
        L_0x003d:
            boolean r0 = r0.equals(r3)
            if (r0 != 0) goto L_0x0044
            goto L_0x001a
        L_0x0044:
            r1 = r5
            goto L_0x004d
        L_0x0046:
            boolean r0 = r0.equals(r4)
            if (r0 != 0) goto L_0x004d
            goto L_0x001a
        L_0x004d:
            java.lang.String r0 = "global_key_no_cache_frame"
            switch(r1) {
                case 0: goto L_0x0071;
                case 1: goto L_0x006c;
                case 2: goto L_0x0068;
                case 3: goto L_0x005f;
                case 4: goto L_0x0053;
                default: goto L_0x0052;
            }
        L_0x0052:
            goto L_0x0074
        L_0x0053:
            boolean r5 = r13.mosaicMove(r14, r15)
            if (r5 == 0) goto L_0x0074
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            r14.setTemporaryArg(r0, r1)
            goto L_0x0074
        L_0x005f:
            r13.mosaicDown(r14, r15)
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            r14.setTemporaryArg(r0, r1)
            goto L_0x0074
        L_0x0068:
            r13.mosaicUp(r14, r15)
            goto L_0x0074
        L_0x006c:
            boolean r5 = r13.manualMosaic(r14, r15)
            goto L_0x0074
        L_0x0071:
            r13.autoMosaic(r14, r15)
        L_0x0074:
            if (r5 == 0) goto L_0x00a4
            java.lang.String r14 = r15.command
            boolean r14 = android.text.TextUtils.equals(r4, r14)
            if (r14 != 0) goto L_0x0099
            java.lang.String r14 = r15.command
            boolean r14 = android.text.TextUtils.equals(r3, r14)
            if (r14 == 0) goto L_0x0087
            goto L_0x0099
        L_0x0087:
            com.oplus.tbluniformeditor.mosaicpainter.MosaicPainter r6 = r13.mMosaicPainter
            int r7 = r15.inputTexture
            int r8 = r15.inputWidth
            int r9 = r15.inputHeight
            int r10 = r15.outputTexture
            int r11 = r15.outputWidth
            int r12 = r15.outputHeight
            r6.getDrawingMosaicResult(r7, r8, r9, r10, r11, r12)
            goto L_0x00a4
        L_0x0099:
            com.oplus.tbluniformeditor.mosaicpainter.MosaicPainter r13 = r13.mMosaicPainter
            int r14 = r15.outputTexture
            int r0 = r15.outputWidth
            int r15 = r15.outputHeight
            r13.getFullDrawMosaicResult(r14, r0, r15)
        L_0x00a4:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.tbluniformeditor.plugins.mosaic.function.MosaicAlgoImpl.doRender(com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor, com.oplus.tbluniformeditor.plugins.mosaic.function.MosaicAlgoImpl$ExecuteParam):boolean");
    }

    private static float getPaintSize(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, ExecuteParam executeParam) {
        return ((Float) iPluginArgumentsAccessor.getArg(Consts.KEY_PAINT_SIZE, Float.valueOf(0.05f))).floatValue() * ((float) Math.min(executeParam.inputWidth, executeParam.inputHeight));
    }

    private boolean manualMosaic(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, ExecuteParam executeParam) {
        List list = (List) iPluginArgumentsAccessor.getArg(Consts.KEY_PAINT_POINTS, null);
        int intValue = ((Integer) iPluginArgumentsAccessor.getArg(Consts.KEY_PAINT_POINTS_OFFSET, null)).intValue();
        int intValue2 = ((Integer) iPluginArgumentsAccessor.getArg(Consts.KEY_PAINT_POINTS_SIZE, null)).intValue();
        if (intValue < 0 || intValue2 < 2 || intValue >= list.size() || intValue + intValue2 > list.size()) {
            String str = TAG;
            StringBuilder sb = new StringBuilder("mosaic_plugin ");
            q2o.a(sb, executeParam.command, " error offset = ", intValue, " size = ");
            sb.append(intValue2);
            sb.append(" totalSize = ");
            sb.append(list.size());
            cj0.f(str, sb.toString(), null);
            return true;
        }
        this.mMosaicPainter.manualMosaic(((Integer) iPluginArgumentsAccessor.getArg(Consts.KEY_PAINT_TYPE, 0)).intValue(), executeParam.inputTexture, executeParam.inputWidth, executeParam.inputHeight, getPaintSize(iPluginArgumentsAccessor, executeParam), rk5.e(intValue, intValue2, list));
        return true;
    }

    private void mosaicDown(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, ExecuteParam executeParam) {
        int intValue = ((Integer) iPluginArgumentsAccessor.getArg(Consts.KEY_PAINT_TYPE, 0)).intValue();
        float paintSize = getPaintSize(iPluginArgumentsAccessor, executeParam);
        List list = (List) iPluginArgumentsAccessor.getArg(Consts.KEY_PAINT_POINTS, null);
        int intValue2 = ((Integer) iPluginArgumentsAccessor.getArg(Consts.KEY_PAINT_POINTS_OFFSET, 0)).intValue();
        int intValue3 = ((Integer) iPluginArgumentsAccessor.getArg(Consts.KEY_PAINT_POINTS_SIZE, 0)).intValue();
        if (intValue2 < list.size() && intValue2 + intValue3 <= list.size()) {
            float[] e = rk5.e(intValue2, intValue3, list);
            if (e.length >= 2) {
                this.mMosaicPainter.startPaint(intValue, paintSize, e);
                if (e.length >= 4) {
                    this.mMosaicPainter.addPoints(Arrays.copyOfRange(e, 2, e.length - 2));
                }
            }
        }
    }

    private boolean mosaicMove(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, ExecuteParam executeParam) {
        List list = (List) iPluginArgumentsAccessor.getArg(Consts.KEY_PAINT_POINTS, null);
        int intValue = ((Integer) iPluginArgumentsAccessor.getArg(Consts.KEY_PAINT_POINTS_OFFSET, 0)).intValue();
        int intValue2 = ((Integer) iPluginArgumentsAccessor.getArg(Consts.KEY_PAINT_POINTS_SIZE, 0)).intValue();
        if (intValue < 0 || intValue2 < 2 || intValue >= list.size() || intValue + intValue2 > list.size()) {
            String str = TAG;
            StringBuilder sb = new StringBuilder("mosaic_plugin ");
            q2o.a(sb, executeParam.command, " error offset = ", intValue, " size = ");
            sb.append(intValue2);
            sb.append(" totalSize = ");
            sb.append(list.size());
            cj0.f(str, sb.toString(), null);
            return true;
        }
        this.mMosaicPainter.addPoints(rk5.e(intValue, intValue2, list));
        return true;
    }

    private void mosaicUp(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, ExecuteParam executeParam) {
        List list = (List) iPluginArgumentsAccessor.getArg(Consts.KEY_PAINT_POINTS, null);
        int intValue = ((Integer) iPluginArgumentsAccessor.getArg(Consts.KEY_PAINT_POINTS_OFFSET, 0)).intValue();
        int intValue2 = ((Integer) iPluginArgumentsAccessor.getArg(Consts.KEY_PAINT_POINTS_SIZE, 0)).intValue();
        if (list != null && intValue2 >= 2 && intValue + intValue2 <= list.size()) {
            this.mMosaicPainter.addPoints(rk5.e(intValue, intValue2, list));
        }
        this.mMosaicPainter.endPaint();
    }

    private void releaseMosaicPainter() {
        MosaicPainter mosaicPainter = this.mMosaicPainter;
        if (mosaicPainter != null) {
            mosaicPainter.release();
            this.mMosaicPainter = null;
        }
    }

    private void setExecuteArg(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, int i, int i2, int i3) {
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_COUNT, 1);
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_DYNAMIC_RANGE, "sdr");
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_DYNAMIC_RANGE_SCHEME, "none");
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_DYNAMIC_RANGE_SCHEME_ARGS, Const.EMPTY_JSON_STR);
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_MAP_COUNT, 1);
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_MAP_INDEX, new int[]{0});
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_MAP_PACKAGE, new String[]{Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE});
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_MAP_SEMANTIC, new String[]{Constants.GLOBAL_VALUE_SOURCE_SEMANTIC_PRIMARY});
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP_WIDTH, new int[]{i});
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP_HEIGHT, new int[]{i2});
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP, new Object[]{Integer.valueOf(i3)});
        setResultInfo(iPluginArgumentsAccessor, 0);
    }

    private void setResultInfo(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_RESULT_CODE, Integer.valueOf(i));
        String errorMessage = Consts.getErrorMessage(i);
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_RESULT_MSG, errorMessage);
        if (i != 0) {
            cj0.f(TAG, dl2.a("error code: ", i, " : ", errorMessage), null);
        }
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean cancel(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        return true;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean execute(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        ExecuteParam executeParam = new ExecuteParam();
        String str = (String) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_EXECUTE_COMMAND, "");
        executeParam.command = str;
        if (!checkExecuteCommand(str, iPluginArgumentsAccessor)) {
            return false;
        }
        String str2 = TAG;
        cj0.c(str2, "execute, cmd: " + executeParam.command);
        if (!checkArg(iPluginArgumentsAccessor, executeParam)) {
            return false;
        }
        if (TextUtils.equals(Consts.CMD_MOSAIC_RELEASE, executeParam.command)) {
            setExecuteArg(iPluginArgumentsAccessor, executeParam.outputWidth, executeParam.outputHeight, executeParam.outputTexture);
            releaseMosaicPainter();
            return true;
        }
        printParam(iPluginArgumentsAccessor, executeParam);
        if (!doRender(iPluginArgumentsAccessor, executeParam)) {
            return false;
        }
        setExecuteArg(iPluginArgumentsAccessor, executeParam.outputWidth, executeParam.outputHeight, executeParam.outputTexture);
        return true;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public String getAlgoPluginName() {
        return Consts.PLUGIN_NAME;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean getInputInfo(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        String str = (String) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_EXECUTE_COMMAND, "");
        if (!checkExecuteCommand(str, iPluginArgumentsAccessor)) {
            return false;
        }
        String str2 = TAG;
        cj0.c(str2, "getInputInfo, cmd: " + str);
        if (!checkInputSourceRoadDynamicRangeEditScheme(iPluginArgumentsAccessor) || !checkInputSourceRoadCount(iPluginArgumentsAccessor) || !checkInputSourceRoadDynamicRange(iPluginArgumentsAccessor) || !checkInputSourceRoadDynamicRangeScheme(iPluginArgumentsAccessor) || !checkInputSourceMapFormat(iPluginArgumentsAccessor)) {
            return false;
        }
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_COUNT, new int[]{1});
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_INDEX, new int[][]{new int[]{0}});
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_PACKAGE, new String[]{Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE});
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_SEMANTIC, new String[]{Constants.GLOBAL_VALUE_SOURCE_SEMANTIC_PRIMARY});
        setResultInfo(iPluginArgumentsAccessor, 0);
        return true;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean getOutputInfo(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        String str = (String) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_EXECUTE_COMMAND, "");
        if (!checkExecuteCommand(str, iPluginArgumentsAccessor)) {
            return false;
        }
        String str2 = TAG;
        cj0.c(str2, "getOutputInfo, cmd: " + str);
        if (!checkInputSourceRoadDynamicRangeEditScheme(iPluginArgumentsAccessor) || !checkInputSourceRoadCount(iPluginArgumentsAccessor) || !checkInputSourceRoadDynamicRange(iPluginArgumentsAccessor) || !checkInputSourceRoadDynamicRangeScheme(iPluginArgumentsAccessor) || !checkInputSourceMapFormat(iPluginArgumentsAccessor) || !checkInputSourceRoadMapCount(iPluginArgumentsAccessor) || !checkInputSourceMapIndex(iPluginArgumentsAccessor) || !checkInputSourceMapPackage(iPluginArgumentsAccessor) || !checkInputSourceMapSemantic(iPluginArgumentsAccessor)) {
            return false;
        }
        int[] iArr = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_MAP_WIDTH, null);
        if (iArr == null || iArr.length != 1) {
            setResultInfo(iPluginArgumentsAccessor, 11);
            return false;
        }
        int[] iArr2 = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_MAP_HEIGHT, null);
        if (iArr2 == null || iArr2.length != 1) {
            setResultInfo(iPluginArgumentsAccessor, 12);
            return false;
        }
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_COUNT, 1);
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_MAP_COUNT, 1);
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_MAP_INDEX, new int[]{0});
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_MAP_PACKAGE, new String[]{Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE});
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_MAP_SEMANTIC, new String[]{Constants.GLOBAL_VALUE_SOURCE_SEMANTIC_PRIMARY});
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP_FORMAT, new int[]{5});
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_MAP_SEMANTIC, new String[]{Constants.GLOBAL_VALUE_SOURCE_SEMANTIC_PRIMARY});
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP_WIDTH, iArr);
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP_HEIGHT, iArr2);
        setResultInfo(iPluginArgumentsAccessor, 0);
        return true;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean hasInitialized() {
        return true;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean initialize(@Nullable IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        return true;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean onBindGL(@Nullable IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        return true;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean onUnbindGL(@Nullable IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        releaseMosaicPainter();
        return true;
    }

    public void printParam(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, ExecuteParam executeParam) {
        String str = TAG;
        cj0.c(str, "printParam: global_key_execute_command = " + ((String) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_EXECUTE_COMMAND, "unknown")));
        StringBuilder sb = new StringBuilder("printParam: key_pixel_size = ");
        Float valueOf = Float.valueOf(0.0f);
        sb.append(iPluginArgumentsAccessor.getArg(Consts.KEY_PIXEL_SIZE, valueOf));
        cj0.c(str, sb.toString());
        cj0.c(str, "printParam: key_dot_size = " + iPluginArgumentsAccessor.getArg(Consts.KEY_DOT_SIZE, valueOf));
        cj0.c(str, "printParam: key_blur_level = " + iPluginArgumentsAccessor.getArg(Consts.KEY_BLUR_LEVEL, valueOf));
        cj0.c(str, "printParam: key_paint_type = " + iPluginArgumentsAccessor.getArg(Consts.KEY_PAINT_TYPE, 0));
        cj0.c(str, "printParam: key_paint_size = " + iPluginArgumentsAccessor.getArg(Consts.KEY_PAINT_SIZE, valueOf));
        cj0.c(str, "printParam: key_paint_points = " + iPluginArgumentsAccessor.getArg(Consts.KEY_PAINT_POINTS, null));
        cj0.c(str, "printParam: key_paint_points_offset = " + iPluginArgumentsAccessor.getArg(Consts.KEY_PAINT_POINTS_OFFSET, 0));
        cj0.c(str, "printParam: key_paint_points_size = " + iPluginArgumentsAccessor.getArg(Consts.KEY_PAINT_POINTS_SIZE, 0));
        cj0.c(str, "printParam: key_reset_context = " + iPluginArgumentsAccessor.getArg(Consts.KEY_RESET_CONTEXT, 0));
        cj0.c(str, "printParam: key_auto_mosaic_type = " + iPluginArgumentsAccessor.getArg(Consts.KEY_AUTO_MOSAIC_TYPE, 0));
        cj0.c(str, "printParam: key_auto_mosaic_rects = " + iPluginArgumentsAccessor.getArg(Consts.KEY_AUTO_MOSAIC_RECTS, null));
        cj0.c(str, "printParam: inputWidth = " + executeParam.inputWidth);
        cj0.c(str, "printParam: inputHeight = " + executeParam.inputHeight);
        cj0.c(str, "printParam: outputWidth = " + executeParam.outputWidth);
        cj0.c(str, "printParam: outputHeight = " + executeParam.outputHeight);
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public void release() {
    }
}
