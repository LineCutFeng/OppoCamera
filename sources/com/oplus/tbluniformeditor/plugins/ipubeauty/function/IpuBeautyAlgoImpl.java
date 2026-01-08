package com.oplus.tbluniformeditor.plugins.ipubeauty.function;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorSpace;
import android.graphics.Paint;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.aeb;
import com.oplus.aiunit.vision.cj0;
import com.oplus.aiunit.vision.ddo;
import com.oplus.aiunit.vision.e93;
import com.oplus.tbluniformeditor.plugins.ipubeauty.data.Const;
import com.oplus.tbluniformeditor.plugins.ipubeauty.data.FaceBeautyBean;
import com.oplus.tbluniformeditor.plugins.ipubeauty.data.IpuBeautyExtendData;
import com.oplus.tbluniformeditor.plugins.ipubeauty.data.IpuBeautyParameter;
import com.oplus.tbluniformeditor.plugins.ipubeauty.data.IpuBeautySourceInfo;
import com.oplus.tbluniformeditor.plugins.ipubeauty.helper.IpuBeautyHelper;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.PluginContext;
import com.oplus.tbluniformeditor.plugins.pool.export.meta.IPluginMetaDelegate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import kotlin.Pair;

/* loaded from: classes3.dex */
public class IpuBeautyAlgoImpl implements IPluginFuncDelegate {
    private static final int NUMBER_1 = 1;
    private static final int NUMBER_128 = 128;
    private static final String TAG = e93.d("IpuBeautyAlgoImpl");
    private final PluginContext mContext;
    private final IpuBeautyEngine mIpuBeautyEngine;
    private volatile boolean mHasInitialized = false;
    private volatile boolean mHasCanceled = false;

    private IpuBeautyAlgoImpl(@NonNull PluginContext pluginContext) {
        this.mContext = pluginContext;
        this.mIpuBeautyEngine = new IpuBeautyEngine(pluginContext.getContext());
    }

    private int doBeauty(IPluginArgumentsAccessor iPluginArgumentsAccessor, IpuBeautySourceInfo ipuBeautySourceInfo) {
        List<Integer> list = (List) iPluginArgumentsAccessor.getArg(Const.IPU_BEAUTY_EFFECT_PARAM, Collections.emptyList());
        String str = (String) iPluginArgumentsAccessor.getArg(Const.IPU_BEAUTY_EFFECT_SELECT_TYPE, "");
        boolean booleanValue = ((Boolean) iPluginArgumentsAccessor.getArg(Const.IPU_BEAUTY_DEBUG, Boolean.FALSE)).booleanValue();
        String str2 = TAG;
        cj0.c(str2, "[doBeauty] , debug: " + booleanValue + ", type: " + str + ", effectParam: " + list);
        long currentTimeMillis = System.currentTimeMillis();
        int render = this.mIpuBeautyEngine.render(booleanValue, str, list, ipuBeautySourceInfo);
        HashMap<String, Object> hashMap = new HashMap<>();
        hashMap.put(Const.IPU_BEAUTY_EFFECT_SELECT_TYPE, str);
        IpuBeautyHelper.INSTANCE.setResultInfo(iPluginArgumentsAccessor, render, hashMap);
        cj0.c(str2, "doBeauty. call render return " + render + ", cost time = " + (System.currentTimeMillis() - currentTimeMillis));
        return render;
    }

    private int doFaceDetect(IPluginArgumentsAccessor iPluginArgumentsAccessor, IpuBeautySourceInfo ipuBeautySourceInfo, IpuBeautyExtendData ipuBeautyExtendData) {
        Bitmap inBitmap = ipuBeautySourceInfo.getInBitmap();
        Bitmap outBitmap = ipuBeautySourceInfo.getOutBitmap();
        if (inBitmap == null || outBitmap == null) {
            String str = TAG;
            cj0.f(str, "[doFaceDetect] bitmap is null sourceInfo = " + ipuBeautySourceInfo, null);
            IpuBeautyHelper.INSTANCE.setResultInfo(iPluginArgumentsAccessor, 809, null);
            return 809;
        }
        boolean booleanValue = ((Boolean) iPluginArgumentsAccessor.getArg(Const.IPU_BEAUTY_DEBUG, Boolean.FALSE)).booleanValue();
        String str2 = TAG;
        StringBuilder a2 = ddo.a("[doFaceDetect] debug = ", booleanValue, ", inBitmap size = ");
        a2.append(inBitmap.getWidth());
        a2.append(" - ");
        a2.append(inBitmap.getHeight());
        cj0.c(str2, a2.toString());
        IpuBeautyHelper.dumpBitmapIfNeed(booleanValue, inBitmap, "FaceDetect-beforeInBitmap");
        Bitmap addTransparentPadding = addTransparentPadding(inBitmap);
        cj0.c(str2, "[doFaceDetect] alignedBitmap w: " + addTransparentPadding.getWidth() + ", h = " + addTransparentPadding.getHeight());
        if (addTransparentPadding == inBitmap) {
            cj0.c(str2, "[doFaceDetect] strideAligned no execute!");
        }
        cj0.c(str2, "[doFaceDetect] alignedBitmap size: " + addTransparentPadding.getWidth() + " - " + addTransparentPadding.getHeight());
        IpuBeautyHelper.dumpBitmapIfNeed(booleanValue, addTransparentPadding, "FaceDetect-alignedBitmap");
        Pair<Integer, Boolean> faceDetect = this.mIpuBeautyEngine.faceDetect(addTransparentPadding, ipuBeautyExtendData);
        iPluginArgumentsAccessor.setStoreAbleArg("key_face_detection", faceDetect.getSecond());
        new Canvas(outBitmap).drawBitmap(inBitmap, 0.0f, 0.0f, (Paint) null);
        IpuBeautyHelper.dumpBitmapIfNeed(booleanValue, outBitmap, "FaceDetect-afterOutBitmap");
        IpuBeautyHelper ipuBeautyHelper = IpuBeautyHelper.INSTANCE;
        ipuBeautyHelper.setResultInfo(iPluginArgumentsAccessor, faceDetect.getFirst().intValue(), ipuBeautyHelper.buildFaceDetectResponseResult(faceDetect.getSecond().booleanValue()));
        return faceDetect.getFirst().intValue();
    }

    private static Integer getAlignedStrideUpToMultipleOfNumber(int i, int i2) {
        if (i2 <= 1) {
            return Integer.valueOf(i);
        }
        int exponent = Math.getExponent((float) i2);
        return Integer.valueOf((((i2 - 1) + i) >> exponent) << exponent);
    }

    private static List<IPluginMetaDelegate.Parameter<?>> ipuBeautyConfig(Context context) {
        String str = TAG;
        cj0.c(str, "ipuBeautyConfig. ");
        ArrayList arrayList = new ArrayList();
        List<FaceBeautyBean> ipuBeautyBeanList = IpuBeautyEngine.Companion.getIpuBeautyBeanList();
        cj0.c(str, "ipuBeautyConfig. final size = " + ipuBeautyBeanList.size());
        for (FaceBeautyBean faceBeautyBean : ipuBeautyBeanList) {
            IpuBeautyParameter ipuBeautyParameter = new IpuBeautyParameter();
            ipuBeautyParameter.setIdentifier(faceBeautyBean.getType());
            ipuBeautyParameter.setDescription(faceBeautyBean.getType());
            ipuBeautyParameter.setType(faceBeautyBean.getType());
            if (faceBeautyBean.isSingleItem()) {
                ipuBeautyParameter.setMax(Integer.valueOf(faceBeautyBean.getMax()));
                ipuBeautyParameter.setMin(Integer.valueOf(faceBeautyBean.getMin()));
            }
            ipuBeautyParameter.setExtras(aeb.a(faceBeautyBean));
            arrayList.add(ipuBeautyParameter);
        }
        return arrayList;
    }

    public Bitmap addTransparentPadding(Bitmap bitmap) {
        int intValue = getAlignedStrideUpToMultipleOfNumber(bitmap.getWidth(), 128).intValue();
        int intValue2 = getAlignedStrideUpToMultipleOfNumber(bitmap.getHeight(), 128).intValue();
        String str = TAG;
        cj0.c(str, "[addTransparentPadding] paddingWidth = " + intValue + ", paddingHeight = " + intValue2);
        ColorSpace colorSpace = bitmap.getColorSpace();
        if (colorSpace == null) {
            colorSpace = ColorSpace.get(ColorSpace.Named.DCI_P3);
        }
        Bitmap createBitmap = Bitmap.createBitmap(intValue, intValue2, bitmap.getConfig(), bitmap.hasAlpha(), colorSpace);
        Canvas canvas = new Canvas(createBitmap);
        canvas.drawColor(0);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        return createBitmap;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean cancel(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        this.mHasCanceled = true;
        IpuBeautyHelper.INSTANCE.setResultInfo(iPluginArgumentsAccessor, 0, null);
        return true;
    }

    /* JADX WARNING: Removed duplicated region for block: B:25:0x0071  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x007b A[Catch: all -> 0x0084, TryCatch #0 {, blocks: (B:12:0x004a, B:17:0x005a, B:20:0x0064, B:27:0x0076, B:28:0x007b, B:29:0x007f), top: B:36:0x004a }] */
    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean execute(@androidx.annotation.NonNull com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor r9) {
        /*
            r8 = this;
            java.lang.String r0 = "global_key_execute_command"
            r1 = 0
            java.lang.Object r0 = r9.getArg(r0, r1)
            java.lang.String r0 = (java.lang.String) r0
            com.oplus.tbluniformeditor.plugins.ipubeauty.helper.IpuBeautyHelper r2 = com.oplus.tbluniformeditor.plugins.ipubeauty.helper.IpuBeautyHelper.INSTANCE
            boolean r3 = r2.checkCommandError(r0, r9)
            r4 = 0
            if (r3 == 0) goto L_0x001a
            java.lang.String r8 = com.oplus.tbluniformeditor.plugins.ipubeauty.function.IpuBeautyAlgoImpl.TAG
            java.lang.String r9 = "[execute] checkCommandError fail"
            com.oplus.aiunit.vision.cj0.f(r8, r9, r1)
            return r4
        L_0x001a:
            com.oplus.tbluniformeditor.plugins.ipubeauty.data.IpuBeautySourceInfo r3 = r2.checkSourceInfo(r9)
            if (r3 != 0) goto L_0x0028
            java.lang.String r8 = com.oplus.tbluniformeditor.plugins.ipubeauty.function.IpuBeautyAlgoImpl.TAG
            java.lang.String r9 = "[execute] checkSourceInfo fail"
            com.oplus.aiunit.vision.cj0.f(r8, r9, r1)
            return r4
        L_0x0028:
            com.oplus.tbluniformeditor.plugins.ipubeauty.data.IpuBeautyExtendData r1 = r2.getIpuBeautyExtendData(r9)
            java.lang.String r2 = com.oplus.tbluniformeditor.plugins.ipubeauty.function.IpuBeautyAlgoImpl.TAG
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "[execute] sourceInfo = "
            r5.<init>(r6)
            r5.append(r3)
            java.lang.String r6 = ", ipuBeautyExtendData = "
            r5.append(r6)
            r5.append(r1)
            java.lang.String r5 = r5.toString()
            com.oplus.aiunit.vision.cj0.c(r2, r5)
            java.lang.Class<com.oplus.tbluniformeditor.plugins.ipubeauty.function.IpuBeautyAlgoImpl> r2 = com.oplus.tbluniformeditor.plugins.ipubeauty.function.IpuBeautyAlgoImpl.class
            monitor-enter(r2)
            int r5 = r0.hashCode()     // Catch: all -> 0x0084
            r6 = -1262780747(0xffffffffb4bb7eb5, float:-3.4923656E-7)
            r7 = 1
            if (r5 == r6) goto L_0x0064
            r6 = 541007048(0x203f1cc8, float:1.6187852E-19)
            if (r5 == r6) goto L_0x005a
            goto L_0x006e
        L_0x005a:
            java.lang.String r5 = "cmd_face_detection"
            boolean r0 = r0.equals(r5)     // Catch: all -> 0x0084
            if (r0 == 0) goto L_0x006e
            r0 = r4
            goto L_0x006f
        L_0x0064:
            java.lang.String r5 = "ipu_beauty_plugin_cmd_render"
            boolean r0 = r0.equals(r5)     // Catch: all -> 0x0084
            if (r0 == 0) goto L_0x006e
            r0 = r7
            goto L_0x006f
        L_0x006e:
            r0 = -1
        L_0x006f:
            if (r0 == 0) goto L_0x007b
            if (r0 == r7) goto L_0x0076
            r8 = 801(0x321, float:1.122E-42)
            goto L_0x007f
        L_0x0076:
            int r8 = r8.doBeauty(r9, r3)     // Catch: all -> 0x0084
            goto L_0x007f
        L_0x007b:
            int r8 = r8.doFaceDetect(r9, r3, r1)     // Catch: all -> 0x0084
        L_0x007f:
            monitor-exit(r2)     // Catch: all -> 0x0084
            if (r8 != 0) goto L_0x0083
            r4 = r7
        L_0x0083:
            return r4
        L_0x0084:
            r8 = move-exception
            monitor-exit(r2)     // Catch: all -> 0x0084
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.tbluniformeditor.plugins.ipubeauty.function.IpuBeautyAlgoImpl.execute(com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor):boolean");
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public String getAlgoPluginName() {
        return this.mContext.getMeta().getName();
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean getInputInfo(@Nullable IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (iPluginArgumentsAccessor == null) {
            cj0.f(TAG, "[getInputInfo] fail: accessor is null", null);
            return false;
        }
        IpuBeautyHelper ipuBeautyHelper = IpuBeautyHelper.INSTANCE;
        boolean argFromPipelineDuringGetInputInfo = ipuBeautyHelper.getArgFromPipelineDuringGetInputInfo(iPluginArgumentsAccessor);
        if (argFromPipelineDuringGetInputInfo) {
            ipuBeautyHelper.setArgToPipelineDuringGetInputInfo(iPluginArgumentsAccessor);
        }
        return argFromPipelineDuringGetInputInfo;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean getOutputInfo(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        IpuBeautyHelper ipuBeautyHelper = IpuBeautyHelper.INSTANCE;
        boolean argFromPipelineDuringGetOutputInfo = ipuBeautyHelper.getArgFromPipelineDuringGetOutputInfo(iPluginArgumentsAccessor);
        if (argFromPipelineDuringGetOutputInfo) {
            return ipuBeautyHelper.setArgToPipelineDuringGetOutputInfo(iPluginArgumentsAccessor);
        }
        return argFromPipelineDuringGetOutputInfo;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean hasInitialized() {
        return this.mHasInitialized;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean initialize(@Nullable IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (!this.mHasInitialized) {
            if (iPluginArgumentsAccessor == null) {
                cj0.f(TAG, "[initialize] fail: accessor is null", null);
                return false;
            }
            this.mHasInitialized = true;
        }
        return true;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean onBindGL(@Nullable IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        return super.onBindGL(iPluginArgumentsAccessor);
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean onUnbindGL(@Nullable IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        return super.onUnbindGL(iPluginArgumentsAccessor);
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public void release() {
        cj0.c(TAG, "release. ");
        synchronized (IpuBeautyAlgoImpl.class) {
            this.mIpuBeautyEngine.release();
        }
    }
}
