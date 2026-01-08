package com.oplus.tbluniformeditor.plugins.portraitblur.function;

import android.graphics.Bitmap;
import com.oplus.aiunit.vision.cj0;
import com.oplus.aiunit.vision.e93;
import com.oplus.aiunit.vision.fzl;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginPipelineAccessor;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.PluginContext;
import com.oplus.tbluniformeditor.plugins.portraitblur.data.SourceInfo;
import com.oplus.tbluniformeditor.plugins.portraitblur.node.INode;
import com.oplus.tbluniformeditor.plugins.portraitblur.node.PortraitBlurHelper;
import com.oplus.tbluniformeditor.plugins.portraitblur.node.source.CpuNodeSource;
import com.oplus.tbluniformeditor.plugins.portraitblur.node.source.GpuNodeSource;
import com.oplus.tbluniformeditor.plugins.portraitblur.node.source.INodeSource;
import com.oplus.tbluniformeditor.plugins.portraitblur.node.source.SourceType;
import com.oplus.tbluniformeditor.plugins.portraitblur.node.transform.TransformParam;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PortraitBlurAlgoImpl.kt */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u0000 !2\u00020\u0001:\u0001!B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0010\u0010\u0013\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\u0012\u0010\u0016\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J\u0010\u0010\u0017\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u0018\u001a\u00020\u0006H\u0016J\u0012\u0010\u0019\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J \u0010\u001a\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\b\u0010\u001f\u001a\u00020 H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R&\u0010\u0007\u001a\u001a\u0012\u0014\u0012\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n\u0012\u0004\u0012\u00020\u000b0\t\u0018\u00010\bX\u000e¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/portraitblur/function/PortraitBlurAlgoImpl;", "Lcom/oplus/tbluniformeditor/plugins/pool/export/inst/IPluginFuncDelegate;", "context", "Lcom/oplus/tbluniformeditor/plugins/pool/export/inst/PluginContext;", "(Lcom/oplus/tbluniformeditor/plugins/pool/export/inst/PluginContext;)V", "mHasInitialized", "", "nodes", "", "Lkotlin/Pair;", "Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/INode;", "", TrackHelper.KEY_CANCEL, "accessor", "Lcom/oplus/tbluniformeditor/plugins/pool/export/inst/IPluginArgumentsAccessor;", "createFirstNodeSource", "Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/source/INodeSource;", "sourceInfo", "Lcom/oplus/tbluniformeditor/plugins/portraitblur/data/SourceInfo;", "execute", "getAlgoPluginName", "", "getInputInfo", "getOutputInfo", "hasInitialized", "initialize", "prepareInput", "Lcom/oplus/tbluniformeditor/plugins/pool/export/inst/IPluginPipelineAccessor;", "nodeSource", "nodeInputType", "Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/source/SourceType;", "release", "", "Companion", "libportraitblurplugin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPortraitBlurAlgoImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PortraitBlurAlgoImpl.kt\ncom/oplus/tbluniformeditor/plugins/portraitblur/function/PortraitBlurAlgoImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,188:1\n1855#2,2:189\n1855#2,2:191\n*S KotlinDebug\n*F\n+ 1 PortraitBlurAlgoImpl.kt\ncom/oplus/tbluniformeditor/plugins/portraitblur/function/PortraitBlurAlgoImpl\n*L\n92#1:189,2\n180#1:191,2\n*E\n"})
/* loaded from: classes3.dex */
public final class PortraitBlurAlgoImpl implements IPluginFuncDelegate {
    public static final Companion Companion = new Companion(null);
    private static final String TAG;
    private final PluginContext context;
    private volatile boolean mHasInitialized;
    private List<? extends Pair<? extends INode<?>, ? extends Object>> nodes;

    /* compiled from: PortraitBlurAlgoImpl.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0004¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/portraitblur/function/PortraitBlurAlgoImpl$Companion;", "", "()V", "TAG", "", "libportraitblurplugin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes3.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* compiled from: PortraitBlurAlgoImpl.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes3.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SourceType.values().length];
            try {
                iArr[SourceType.CPU.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SourceType.GPU.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    static {
        String d = e93.d("PortraitBlurAlgoImpl");
        Intrinsics.checkNotNullExpressionValue(d, "getPluginsImplTag(\"PortraitBlurAlgoImpl\")");
        TAG = d;
    }

    private PortraitBlurAlgoImpl(PluginContext pluginContext) {
        this.context = pluginContext;
    }

    private final INodeSource createFirstNodeSource(SourceInfo sourceInfo) {
        return sourceInfo.getInputSource();
    }

    private final INodeSource prepareInput(IPluginPipelineAccessor iPluginPipelineAccessor, INodeSource iNodeSource, SourceType sourceType) {
        GpuNodeSource gpuNodeSource;
        if (iNodeSource.getSourceType() == sourceType) {
            return iNodeSource;
        }
        int i = WhenMappings.$EnumSwitchMapping$0[sourceType.ordinal()];
        CpuNodeSource cpuNodeSource = null;
        if (i == 1) {
            Intrinsics.checkNotNull(iNodeSource, "null cannot be cast to non-null type com.oplus.tbluniformeditor.plugins.portraitblur.node.source.GpuNodeSource");
            GpuNodeSource gpuNodeSource2 = (GpuNodeSource) iNodeSource;
            Bitmap bitmap = iPluginPipelineAccessor.toBitmap(gpuNodeSource2.getTextureId());
            Intrinsics.checkNotNullExpressionValue(bitmap, "accessor.toBitmap(nodeSource.textureId)");
            GpuNodeSource gainMapNodeSource = gpuNodeSource2.getGainMapNodeSource();
            if (gainMapNodeSource != null) {
                Bitmap bitmap2 = iPluginPipelineAccessor.toBitmap(gainMapNodeSource.getTextureId());
                Intrinsics.checkNotNullExpressionValue(bitmap2, "accessor.toBitmap(it.textureId)");
                cpuNodeSource = new CpuNodeSource(bitmap2, null, iPluginPipelineAccessor, 2, null);
            }
            return new CpuNodeSource(bitmap, cpuNodeSource, iPluginPipelineAccessor);
        } else if (i == 2) {
            Intrinsics.checkNotNull(iNodeSource, "null cannot be cast to non-null type com.oplus.tbluniformeditor.plugins.portraitblur.node.source.CpuNodeSource");
            CpuNodeSource cpuNodeSource2 = (CpuNodeSource) iNodeSource;
            int texture = iPluginPipelineAccessor.toTexture(cpuNodeSource2.getBitmap());
            CpuNodeSource gainMapNodeSource2 = cpuNodeSource2.getGainMapNodeSource();
            if (gainMapNodeSource2 != null) {
                int texture2 = iPluginPipelineAccessor.toTexture(gainMapNodeSource2.getBitmap());
                Bitmap.Config config = gainMapNodeSource2.getBitmap().getConfig();
                Intrinsics.checkNotNullExpressionValue(config, "it.bitmap.config");
                gpuNodeSource = new GpuNodeSource(texture2, gainMapNodeSource2.getBitmap().getWidth(), gainMapNodeSource2.getBitmap().getHeight(), fzl.a(config), null, null, iPluginPipelineAccessor, 48, null);
            } else {
                gpuNodeSource = null;
            }
            int width = cpuNodeSource2.getBitmap().getWidth();
            int height = cpuNodeSource2.getBitmap().getHeight();
            Bitmap.Config config2 = cpuNodeSource2.getBitmap().getConfig();
            Intrinsics.checkNotNullExpressionValue(config2, "nodeSource.bitmap.config");
            GpuNodeSource gpuNodeSource3 = new GpuNodeSource(texture, width, height, fzl.a(config2), null, gpuNodeSource, iPluginPipelineAccessor, 16, null);
            iNodeSource.recycle();
            return gpuNodeSource3;
        } else {
            throw new NoWhenBranchMatchedException();
        }
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean cancel(IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        Intrinsics.checkNotNullParameter(iPluginArgumentsAccessor, "accessor");
        return true;
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x003b  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x008a  */
    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean execute(com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor r10) {
        /*
            r9 = this;
            java.lang.String r0 = "accessor"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            com.oplus.tbluniformeditor.plugins.portraitblur.node.PortraitBlurHelper r0 = com.oplus.tbluniformeditor.plugins.portraitblur.node.PortraitBlurHelper.INSTANCE
            com.oplus.tbluniformeditor.plugins.portraitblur.data.SourceInfo r1 = r0.checkAndGetSourceFromPipeline(r10)
            r2 = 0
            if (r1 == 0) goto L_0x00ba
            java.util.List<? extends kotlin.Pair<? extends com.oplus.tbluniformeditor.plugins.portraitblur.node.INode<?>, ? extends java.lang.Object>> r3 = r9.nodes
            java.util.Collection r3 = (java.util.Collection) r3
            r4 = 1
            if (r3 == 0) goto L_0x001e
            boolean r3 = r3.isEmpty()
            if (r3 == 0) goto L_0x001c
            goto L_0x001e
        L_0x001c:
            r3 = r2
            goto L_0x001f
        L_0x001e:
            r3 = r4
        L_0x001f:
            if (r3 == 0) goto L_0x0023
            goto L_0x00ba
        L_0x0023:
            com.oplus.tbluniformeditor.plugins.portraitblur.node.source.INodeSource r0 = r9.createFirstNodeSource(r1)
            com.oplus.tbluniformeditor.plugins.portraitblur.node.source.GpuNodeSource r1 = r1.getOutputSource()
            java.util.List<? extends kotlin.Pair<? extends com.oplus.tbluniformeditor.plugins.portraitblur.node.INode<?>, ? extends java.lang.Object>> r3 = r9.nodes
            if (r3 == 0) goto L_0x00b9
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.Iterator r3 = r3.iterator()
        L_0x0035:
            boolean r5 = r3.hasNext()
            if (r5 == 0) goto L_0x00b9
            java.lang.Object r5 = r3.next()
            kotlin.Pair r5 = (kotlin.Pair) r5
            java.lang.Object r6 = r5.component1()
            com.oplus.tbluniformeditor.plugins.portraitblur.node.INode r6 = (com.oplus.tbluniformeditor.plugins.portraitblur.node.INode) r6
            java.lang.Object r5 = r5.component2()
            java.lang.String r7 = "null cannot be cast to non-null type com.oplus.tbluniformeditor.plugins.portraitblur.node.INode<kotlin.Any>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6, r7)
            com.oplus.tbluniformeditor.plugins.portraitblur.node.source.SourceType r7 = r6.getInputType()
            com.oplus.tbluniformeditor.plugins.portraitblur.node.source.INodeSource r0 = r9.prepareInput(r10, r0, r7)
            java.util.List<? extends kotlin.Pair<? extends com.oplus.tbluniformeditor.plugins.portraitblur.node.INode<?>, ? extends java.lang.Object>> r7 = r9.nodes
            if (r7 == 0) goto L_0x0067
            java.util.Collection r7 = (java.util.Collection) r7
            boolean r7 = r7.isEmpty()
            r7 = r7 ^ r4
            if (r7 != r4) goto L_0x0067
            r7 = r4
            goto L_0x0068
        L_0x0067:
            r7 = r2
        L_0x0068:
            r8 = 0
            if (r7 == 0) goto L_0x0087
            java.util.List<? extends kotlin.Pair<? extends com.oplus.tbluniformeditor.plugins.portraitblur.node.INode<?>, ? extends java.lang.Object>> r7 = r9.nodes
            if (r7 == 0) goto L_0x007e
            java.lang.Object r7 = kotlin.collections.CollectionsKt.last(r7)
            kotlin.Pair r7 = (kotlin.Pair) r7
            if (r7 == 0) goto L_0x007e
            java.lang.Object r7 = r7.getFirst()
            com.oplus.tbluniformeditor.plugins.portraitblur.node.INode r7 = (com.oplus.tbluniformeditor.plugins.portraitblur.node.INode) r7
            goto L_0x007f
        L_0x007e:
            r7 = r8
        L_0x007f:
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r7)
            if (r7 == 0) goto L_0x0087
            r7 = r4
            goto L_0x0088
        L_0x0087:
            r7 = r2
        L_0x0088:
            if (r7 == 0) goto L_0x0099
            boolean r7 = r6 instanceof com.oplus.tbluniformeditor.plugins.portraitblur.node.BaseNode
            if (r7 == 0) goto L_0x0092
            r7 = r6
            com.oplus.tbluniformeditor.plugins.portraitblur.node.BaseNode r7 = (com.oplus.tbluniformeditor.plugins.portraitblur.node.BaseNode) r7
            goto L_0x0093
        L_0x0092:
            r7 = r8
        L_0x0093:
            if (r7 != 0) goto L_0x0096
            goto L_0x0099
        L_0x0096:
            r7.setOutputSource(r1)
        L_0x0099:
            boolean r7 = r6.init(r0, r5)
            if (r7 == 0) goto L_0x00a5
            boolean r5 = r6.process(r0, r5)
            if (r5 != 0) goto L_0x0035
        L_0x00a5:
            java.lang.String r9 = com.oplus.tbluniformeditor.plugins.portraitblur.function.PortraitBlurAlgoImpl.TAG
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r0 = "[execute], node fail, node = "
            r10.<init>(r0)
            r10.append(r6)
            java.lang.String r10 = r10.toString()
            com.oplus.aiunit.vision.cj0.f(r9, r10, r8)
            return r2
        L_0x00b9:
            return r4
        L_0x00ba:
            r9 = 102(0x66, float:1.43E-43)
            r0.setResultInfo(r10, r9)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.tbluniformeditor.plugins.portraitblur.function.PortraitBlurAlgoImpl.execute(com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor):boolean");
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public String getAlgoPluginName() {
        String name = this.context.getMeta().getName();
        Intrinsics.checkNotNullExpressionValue(name, "context.meta.name");
        return name;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean getInputInfo(IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (iPluginArgumentsAccessor == null) {
            cj0.f(TAG, "[getInputInfo] fail: accessor is null", null);
            return false;
        }
        PortraitBlurHelper portraitBlurHelper = PortraitBlurHelper.INSTANCE;
        boolean argFromPipelineDuringGetInputInfo = portraitBlurHelper.getArgFromPipelineDuringGetInputInfo(iPluginArgumentsAccessor);
        if (argFromPipelineDuringGetInputInfo) {
            portraitBlurHelper.setArgToPipelineDuringGetInputInfo(iPluginArgumentsAccessor, portraitBlurHelper.checkDynamicRangeScheme(iPluginArgumentsAccessor), portraitBlurHelper.checkIsIndependent(iPluginArgumentsAccessor));
        }
        return argFromPipelineDuringGetInputInfo;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean getOutputInfo(IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        Object obj;
        Pair pair;
        Intrinsics.checkNotNullParameter(iPluginArgumentsAccessor, "accessor");
        PortraitBlurHelper portraitBlurHelper = PortraitBlurHelper.INSTANCE;
        boolean argFromPipelineDuringGetOutputInfo = portraitBlurHelper.getArgFromPipelineDuringGetOutputInfo(iPluginArgumentsAccessor);
        if (!argFromPipelineDuringGetOutputInfo) {
            return argFromPipelineDuringGetOutputInfo;
        }
        boolean checkIsIndependent = portraitBlurHelper.checkIsIndependent(iPluginArgumentsAccessor);
        String checkDynamicRangeScheme = portraitBlurHelper.checkDynamicRangeScheme(iPluginArgumentsAccessor);
        List<? extends Pair<? extends INode<?>, ? extends Object>> list = this.nodes;
        if (list == null) {
            list = portraitBlurHelper.checkAndGetNodes(iPluginArgumentsAccessor, this.context);
        }
        this.nodes = list;
        TransformParam transformParam = null;
        if (list == null || (pair = (Pair) CollectionsKt.last((List<? extends Object>) list)) == null) {
            obj = null;
        } else {
            obj = pair.getSecond();
        }
        if (obj instanceof TransformParam) {
            transformParam = (TransformParam) obj;
        }
        return portraitBlurHelper.setArgToPipelineDuringGetOutputInfo(iPluginArgumentsAccessor, checkDynamicRangeScheme, checkIsIndependent, transformParam);
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean hasInitialized() {
        cj0.c(TAG, "initialize");
        this.mHasInitialized = true;
        return true;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean initialize(IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        cj0.c(TAG, "initialize");
        this.mHasInitialized = true;
        return true;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public void release() {
        List<? extends Pair<? extends INode<?>, ? extends Object>> list = this.nodes;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((INode) ((Pair) it.next()).getFirst()).recycle();
            }
        }
        this.nodes = null;
    }
}
