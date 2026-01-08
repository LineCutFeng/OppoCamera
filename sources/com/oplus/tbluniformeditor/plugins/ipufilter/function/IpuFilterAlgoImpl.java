package com.oplus.tbluniformeditor.plugins.ipufilter.function;

import android.content.Context;
import android.util.ArrayMap;
import android.util.ArraySet;
import android.util.Log;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.aeb;
import com.oplus.aiunit.vision.cj0;
import com.oplus.aiunit.vision.e93;
import com.oplus.aiunit.vision.el4;
import com.oplus.aiunit.vision.fri;
import com.oplus.aiunit.vision.fz1;
import com.oplus.aiunit.vision.gz1;
import com.oplus.aiunit.vision.hgi;
import com.oplus.aiunit.vision.hsi;
import com.oplus.aiunit.vision.iyl;
import com.oplus.aiunit.vision.jg2;
import com.oplus.aiunit.vision.jri;
import com.oplus.aiunit.vision.l4a;
import com.oplus.aiunit.vision.meb;
import com.oplus.aiunit.vision.nja;
import com.oplus.aiunit.vision.nvl;
import com.oplus.aiunit.vision.onb;
import com.oplus.aiunit.vision.teb;
import com.oplus.tbluniformeditor.common.gl.OpenGlUtil;
import com.oplus.tbluniformeditor.ipu.IpuFilterManager;
import com.oplus.tbluniformeditor.ipu.bean.IpuExtraInfo;
import com.oplus.tbluniformeditor.ipu.bean.IpuSourceInfo;
import com.oplus.tbluniformeditor.plugins.ipufilter.bean.IpuCustomMetaParameter;
import com.oplus.tbluniformeditor.plugins.ipufilter.bean.IpuParameter;
import com.oplus.tbluniformeditor.plugins.ipufilter.data.Const;
import com.oplus.tbluniformeditor.plugins.ipufilter.utils.IpuFilterUtil;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.PluginContext;
import com.oplus.tbluniformeditor.plugins.pool.export.meta.IPluginMetaDelegate;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public class IpuFilterAlgoImpl implements IPluginFuncDelegate {
    private static final String TAG = e93.d("IpuFilterAlgoImpl");
    private final PluginContext mContext;
    private IpuFilterManager mIpuFilterManager = null;
    private fz1 mBasicToneManager = null;
    private volatile boolean mHasInitialized = false;

    private IpuFilterAlgoImpl(@NonNull PluginContext pluginContext) {
        this.mContext = pluginContext;
    }

    private String getErrorMessage(int i) {
        if (i == 0) {
            return Const.TBL_MSG_IPU_FILTER_SUCCESS;
        }
        if (i == 201) {
            return Const.TBL_MSG_IPU_FILTER_FAIL_UNKNOWN;
        }
        if (i != 202) {
            return onb.a("Excepted error (code: ", i, ")");
        }
        return Const.TBL_MSG_IPU_FILTER_FAIL_INVALID_PARAM;
    }

    private synchronized void initIpuFilterManager() {
        if (this.mIpuFilterManager == null) {
            this.mIpuFilterManager = new IpuFilterManager(this.mContext.getContext());
            String str = TAG;
            cj0.c(str, "[initIpuFilterManager] mIpuFilterManager: " + this.mIpuFilterManager);
            this.mIpuFilterManager.initFilterProcessUnit();
        }
    }

    private static List<IPluginMetaDelegate.Parameter<?>> ipuFilterConfig(Context context) {
        Boolean bool;
        List list;
        int i;
        ArrayList arrayList = new ArrayList();
        Pair<List<HashMap<String, Object>>, Boolean> ipuFilterItems = new IpuFilterManager(context).getIpuFilterItems();
        if (ipuFilterItems != null) {
            list = (List) ipuFilterItems.first;
            bool = (Boolean) ipuFilterItems.second;
        } else {
            list = null;
            bool = null;
        }
        cj0.c(TAG, "ipuFilterConfig filterItems:" + list);
        if (list != null && list.size() > 0) {
            for (int i2 = 0; i2 < list.size(); i2++) {
                IpuParameter ipuParameter = new IpuParameter();
                String str = (String) ((HashMap) list.get(i2)).get("drawing_item_filter_type");
                String str2 = (String) ((HashMap) list.get(i2)).get("drawing_item_filter_name");
                Object obj = ((HashMap) list.get(i2)).get("drawing_item_is_master");
                if (obj instanceof Integer) {
                    i = ((Integer) obj).intValue();
                } else {
                    i = 0;
                }
                ipuParameter.setIdentifier(str);
                ipuParameter.setDescription(str2);
                ipuParameter.setMax(parseValue(Float.valueOf(1.0f)));
                ipuParameter.setMin(parseValue(Float.valueOf(0.0f)));
                ipuParameter.setDefault(parseValue(Float.valueOf(1.0f)));
                ipuParameter.setType(Const.IPU_FILTER_RANG_TYPE_DEFAULT);
                IpuExtraInfo ipuExtraInfo = new IpuExtraInfo();
                ipuExtraInfo.setFilterName(str2);
                ipuExtraInfo.setMasterType(i);
                ipuParameter.setExtras(aeb.a(ipuExtraInfo));
                arrayList.add(ipuParameter);
            }
        }
        String str3 = TAG;
        cj0.c(str3, "ipuFilterConfig supportHdr:" + bool);
        if (bool != null) {
            IpuParameter ipuParameter2 = new IpuParameter();
            ipuParameter2.setIdentifier(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_DYNAMIC_RANGE_EDIT_SCHEME);
            ipuParameter2.setType(Const.IPU_FILTER_RANG_TYPE_DEFAULT);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(IPluginMetaDelegate.HdrEditScheme.EDIT_SCHEME_INDEPENDENT);
            if (bool.booleanValue()) {
                arrayList2.add(IPluginMetaDelegate.HdrEditScheme.EDIT_SCHEME_COMBINE);
            }
            String a2 = aeb.a(new IpuCustomMetaParameter(arrayList2));
            cj0.c(str3, "ipuFilterConfig supportHdr extras:" + a2);
            ipuParameter2.setExtras(a2);
            arrayList.add(ipuParameter2);
        }
        return arrayList;
    }

    private void onRenderEffects(IpuSourceInfo ipuSourceInfo, boolean z) {
        if (ipuSourceInfo == null) {
            cj0.f(TAG, "[onRenderEffects] fail: sourceInfo is null", null);
            return;
        }
        IpuFilterManager ipuFilterManager = this.mIpuFilterManager;
        if (ipuFilterManager == null) {
            cj0.f(TAG, "[onRenderEffects] fail: mIpuFilterManager is null", null);
        } else {
            ipuFilterManager.drawFrame(ipuSourceInfo, z);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:59:0x010f, code lost:
        if (r7.equals(com.oplus.tbluniformeditor.plugins.pool.export.meta.IPluginMetaDelegate.HdrScheme.SCHEME_LOCAL_HDR) != false) goto L_0x011f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x0118, code lost:
        if (r7.equals(com.oplus.tbluniformeditor.plugins.pool.export.meta.IPluginMetaDelegate.HdrScheme.SCHEME_HDR_NONE) == false) goto L_0x011a;
     */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x00aa  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x00e1  */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x0122  */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x01ea  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void processBasicTone(@androidx.annotation.NonNull com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor r19, com.oplus.tbluniformeditor.ipu.bean.IpuSourceInfo r20) {
        /*
        // Method dump skipped, instructions count: 523
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.tbluniformeditor.plugins.ipufilter.function.IpuFilterAlgoImpl.processBasicTone(com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor, com.oplus.tbluniformeditor.ipu.bean.IpuSourceInfo):void");
    }

    private synchronized void releaseIpuFilterManager() {
        if (this.mIpuFilterManager != null) {
            String str = TAG;
            cj0.c(str, "[releaseIpuFilterManager] mIpuFilterManager: " + this.mIpuFilterManager);
            this.mIpuFilterManager.release();
            this.mIpuFilterManager = null;
        }
    }

    private void setResultInfo(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_RESULT_CODE, Integer.valueOf(i));
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_RESULT_MSG, getErrorMessage(i));
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean cancel(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        setResultInfo(iPluginArgumentsAccessor, 0);
        return true;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean execute(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        boolean z;
        boolean z2;
        if (iyl.a((String) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_EXECUTE_COMMAND, null))) {
            setResultInfo(iPluginArgumentsAccessor, 202);
            return false;
        }
        boolean checkIsInputHDR = IpuFilterUtil.checkIsInputHDR(iPluginArgumentsAccessor);
        IpuSourceInfo checkAndGetSourceFromPipeline = IpuFilterUtil.checkAndGetSourceFromPipeline(iPluginArgumentsAccessor, checkIsInputHDR);
        if (checkAndGetSourceFromPipeline == null) {
            setResultInfo(iPluginArgumentsAccessor, 202);
            return false;
        }
        if (checkAndGetSourceFromPipeline.getTextureFormat() == 6) {
            z = true;
        } else {
            z = false;
        }
        cj0.c(TAG, "[execute] isHDR:" + checkIsInputHDR + " isF16:" + z);
        if (!checkIsInputHDR || !z) {
            z2 = false;
        } else {
            z2 = true;
        }
        onRenderEffects(checkAndGetSourceFromPipeline, z2);
        processBasicTone(iPluginArgumentsAccessor, checkAndGetSourceFromPipeline);
        setResultInfo(iPluginArgumentsAccessor, 0);
        if (checkIsInputHDR) {
            OpenGlUtil.d(checkAndGetSourceFromPipeline.getInGainTexId(), checkAndGetSourceFromPipeline.getOutGainTexId(), checkAndGetSourceFromPipeline.getInGainWidth(), checkAndGetSourceFromPipeline.getInGainHeight());
            IpuFilterUtil.copyHdrInfo(iPluginArgumentsAccessor, checkAndGetSourceFromPipeline);
        }
        return true;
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
        boolean argFromPipelineDuringGetInputInfo = IpuFilterUtil.getArgFromPipelineDuringGetInputInfo(iPluginArgumentsAccessor);
        if (argFromPipelineDuringGetInputInfo) {
            IpuFilterUtil.setArgToPipelineDuringGetInputInfo(iPluginArgumentsAccessor, IpuFilterUtil.checkIsInputHDR(iPluginArgumentsAccessor));
        }
        return argFromPipelineDuringGetInputInfo;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean getOutputInfo(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        boolean argFromPipelineDuringGetOutputInfo = IpuFilterUtil.getArgFromPipelineDuringGetOutputInfo(iPluginArgumentsAccessor);
        if (argFromPipelineDuringGetOutputInfo) {
            return IpuFilterUtil.setArgToPipelineDuringGetOutputInfo(iPluginArgumentsAccessor, IpuFilterUtil.checkIsInputHDR(iPluginArgumentsAccessor));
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
        initIpuFilterManager();
        return super.onBindGL(iPluginArgumentsAccessor);
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean onUnbindGL(@Nullable IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        releaseIpuFilterManager();
        fz1 fz1 = this.mBasicToneManager;
        if (fz1 != null) {
            cj0.c("BasicToneManager", "release.");
            gz1 gz1 = fz1.b;
            if (gz1 != null) {
                ((l4a) gz1.c.getValue()).release();
                ((l4a) gz1.d.getValue()).release();
            }
            fz1.b = null;
            el4 el4 = fz1.c;
            el4.getClass();
            cj0.c("ColorSpaceRenderer", "<release> release");
            fri fri = el4.f3735a;
            Intrinsics.checkNotNullParameter(fri, "renderArgs");
            teb.m mVar = teb.d;
            CollectionsKt.removeAll((Iterable) fri.i(teb.g.getValue()), jri.INSTANCE);
            el4.f3735a.getClass();
            hgi.a aVar = hgi.i;
            StringBuilder sb = new StringBuilder("clean: cachePool. size: ");
            hgi.a aVar2 = hgi.i;
            meb<nvl, hgi> meb = aVar2.get();
            Intrinsics.checkNotNull(meb);
            sb.append(meb.f);
            sb.append(", thread: ");
            sb.append(Thread.currentThread());
            cj0.c("RealTexture", sb.toString());
            meb<nvl, hgi> meb2 = aVar2.get();
            Intrinsics.checkNotNull(meb2);
            meb<nvl, hgi> meb3 = meb2;
            synchronized (meb3) {
                Collection<LinkedList<hgi>> values = meb3.d.values();
                Intrinsics.checkNotNullExpressionValue(values, "cache.values");
                Iterator<T> it = values.iterator();
                while (it.hasNext()) {
                    LinkedList<nja> linkedList = (LinkedList) it.next();
                    Intrinsics.checkNotNullExpressionValue(linkedList, "list");
                    for (nja nja : linkedList) {
                        nja.recycle();
                    }
                }
                meb3.d.clear();
                meb3.f = 0;
            }
            hgi.i.remove();
            StringBuilder sb2 = new StringBuilder("clean: texRef. size: ");
            hgi.b bVar = hgi.j;
            ArraySet<hgi> arraySet = bVar.get();
            Intrinsics.checkNotNull(arraySet);
            sb2.append(arraySet.size());
            sb2.append(", thread: ");
            sb2.append(Thread.currentThread());
            cj0.c("RealTexture", sb2.toString());
            ArraySet<hgi> arraySet2 = bVar.get();
            Intrinsics.checkNotNull(arraySet2);
            Iterator<hgi> it2 = arraySet2.iterator();
            Intrinsics.checkNotNullExpressionValue(it2, "texRefs.get()!!.iterator()");
            while (it2.hasNext()) {
                it2.next().recycle();
            }
            hgi.j.remove();
            hsi.a aVar3 = hsi.c;
            cj0.c("Renderer", "clean: is called.");
            ArrayMap<Class<? extends hsi>, hsi> arrayMap = hsi.c.get();
            Intrinsics.checkNotNull(arrayMap);
            Collection<hsi> values2 = arrayMap.values();
            Intrinsics.checkNotNullExpressionValue(values2, "cache.get()!!.values");
            for (hsi hsi : values2) {
                hsi.getClass();
            }
            hsi.c.remove();
            jg2.a aVar4 = jg2.e;
            Log.d("BufferDataBinder", "clean: is called.");
            ArrayMap<FloatBuffer, jg2> arrayMap2 = jg2.e.get();
            Intrinsics.checkNotNull(arrayMap2);
            for (Map.Entry<FloatBuffer, jg2> entry : arrayMap2.entrySet()) {
                entry.getValue().recycle();
            }
            jg2.e.remove();
            this.mBasicToneManager = null;
        }
        return super.onUnbindGL(iPluginArgumentsAccessor);
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public void release() {
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    private static <T> T parseValue(Object obj) {
        return obj;
    }
}
