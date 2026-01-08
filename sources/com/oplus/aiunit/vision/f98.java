package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.editing.bootstrap.InputSourceType;
import com.oplus.gallery.framework.abilities.editing.sink.IAvSink;
import com.oplus.gallery.framework.editingability.pipeline.ExpectedDisplayMode;
import com.oplus.gallery.framework.editingability.pipeline.TransformAlgorithmType;
import com.oplus.gallery.framework.editingability.pipeline.frame.BaseFrame;
import com.oplus.gallery.framework.editingability.pipeline.frame.d;
import com.oplus.gallery.framework.editingability.pipeline.frame.e;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: FramePipelineDriverUtil.kt */
@SourceDebugExtension({"SMAP\nFramePipelineDriverUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FramePipelineDriverUtil.kt\ncom/oplus/gallery/framework/editingability/pipeline/FramePipelineDriverUtilKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 StandardExt.kt\ncom/oplus/gallery/foundation/util/ext/StandardExtKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 6 Timing.kt\nkotlin/system/TimingKt\n*L\n1#1,1042:1\n1#2:1043\n46#3,3:1044\n46#3,3:1047\n37#4,2:1050\n1855#5,2:1052\n1855#5,2:1054\n31#6,6:1056\n*S KotlinDebug\n*F\n+ 1 FramePipelineDriverUtil.kt\ncom/oplus/gallery/framework/editingability/pipeline/FramePipelineDriverUtilKt\n*L\n210#1:1044,3\n236#1:1047,3\n296#1:1050,2\n993#1:1052,2\n997#1:1054,2\n1007#1:1056,6\n*E\n"})
/* loaded from: classes9.dex */
public final class f98 {

    /* compiled from: FramePipelineDriverUtil.kt */
    /* loaded from: classes9.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f4044a;
        public static final /* synthetic */ int[] b;
        public static final /* synthetic */ int[] c;
        public static final /* synthetic */ int[] d;
        public static final /* synthetic */ int[] e;

        static {
            int[] iArr = new int[InputSourceType.values().length];
            try {
                iArr[InputSourceType.CPU.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[InputSourceType.GPU.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f4044a = iArr;
            int[] iArr2 = new int[ExpectedDisplayMode.values().length];
            try {
                iArr2[ExpectedDisplayMode.DISPLAY_COMBINE_HDR.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[ExpectedDisplayMode.DISPLAY_INDEPENDENT_HDR.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[ExpectedDisplayMode.DISPLAY_SDR.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            b = iArr2;
            int[] iArr3 = new int[TransformAlgorithmType.values().length];
            try {
                iArr3[TransformAlgorithmType.HDR_LINEAR_TRANSFORM.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr3[TransformAlgorithmType.HDR_2_SDR.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr3[TransformAlgorithmType.HDR_SINGLE_GAIN_MAP.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr3[TransformAlgorithmType.NONE.ordinal()] = 4;
            } catch (NoSuchFieldError unused9) {
            }
            c = iArr3;
            int[] iArr4 = new int[BaseFrame.MemoryLocation.values().length];
            try {
                iArr4[BaseFrame.MemoryLocation.CPU.ordinal()] = 1;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr4[BaseFrame.MemoryLocation.GPU.ordinal()] = 2;
            } catch (NoSuchFieldError unused11) {
            }
            d = iArr4;
            int[] iArr5 = new int[IAvSink.HdrFrameType.values().length];
            try {
                iArr5[IAvSink.HdrFrameType.TYPE_LOCAL_HDR.ordinal()] = 1;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr5[IAvSink.HdrFrameType.TYPE_ULTRA_HDR.ordinal()] = 2;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr5[IAvSink.HdrFrameType.SDR.ordinal()] = 3;
            } catch (NoSuchFieldError unused14) {
            }
            e = iArr5;
        }
    }

    /* compiled from: FramePipelineDriverUtil.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[prepareInputSource] the source gpuFrame & cpuFrame is null";
        }
    }

    /* compiled from: FramePipelineDriverUtil.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ String $sourceType;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str) {
            super(0);
            this.$sourceType = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[prepareInputSource] The sourceType is not support yet, sourceType=" + this.$sourceType;
        }
    }

    public static final Pair<Integer, String> a(IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        Intrinsics.checkNotNullParameter(iPluginArgumentsAccessor, "<this>");
        return new Pair<>(iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_RESULT_CODE, -1), iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_RESULT_MSG, ""));
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:29:0x007e */
    /* JADX DEBUG: Multi-variable search result rejected for r3v1, resolved type: com.oplus.gallery.framework.editingability.pipeline.frame.d */
    /* JADX DEBUG: Multi-variable search result rejected for r3v3, resolved type: com.oplus.gallery.framework.editingability.pipeline.frame.d */
    /* JADX DEBUG: Multi-variable search result rejected for r3v5, resolved type: com.oplus.gallery.framework.editingability.pipeline.frame.d */
    /* JADX DEBUG: Multi-variable search result rejected for r3v8, resolved type: com.oplus.gallery.framework.editingability.pipeline.frame.d */
    /* JADX DEBUG: Multi-variable search result rejected for r3v14, resolved type: com.oplus.gallery.framework.editingability.pipeline.frame.d */
    /* JADX WARN: Multi-variable type inference failed */
    public static BaseFrame b(se8 se8, x58 x58, BaseFrame baseFrame, boolean z, boolean z2) {
        d dVar;
        Intrinsics.checkNotNullParameter(se8, "glEngine");
        Intrinsics.checkNotNullParameter(x58, "bitmapPool");
        Intrinsics.checkNotNullParameter(baseFrame, "sourceFrame");
        if (z) {
            if (baseFrame instanceof com.oplus.gallery.framework.editingability.pipeline.frame.b) {
                d g = vw4.g((com.oplus.gallery.framework.editingability.pipeline.frame.b) baseFrame, se8, false);
                dVar = g;
                if (g == null) {
                    kg8.K("Editor#FramePipelineDriverUtil", "getOrLog: [prepareFrame], uploadToGpuFrame is null.", null);
                    dVar = null;
                }
                if (dVar != null) {
                    if (z2) {
                        baseFrame.l();
                    }
                }
                return null;
            } else if (!(baseFrame instanceof d) || !baseFrame.a()) {
                return baseFrame;
            } else {
                Pair<Boolean, d> g2 = se8.g((d) baseFrame);
                boolean booleanValue = g2.component1().booleanValue();
                dVar = g2.component2();
                if (!booleanValue || dVar == 0) {
                    kg8.s("Editor#FramePipelineDriverUtil", 3, null, new v98(booleanValue, dVar), 4);
                }
                if (z2) {
                    baseFrame.l();
                }
            }
            return dVar;
        } else if (!(baseFrame instanceof d)) {
            return baseFrame;
        } else {
            com.oplus.gallery.framework.editingability.pipeline.frame.b b2 = e.b((d) baseFrame, se8, x58);
            dVar = b2;
            if (b2 == null) {
                kg8.K("Editor#FramePipelineDriverUtil", "getOrLog: [prepareFrame], downloadToCpuFrame is null.", null);
                dVar = 0;
            }
            if (dVar != 0) {
                if (z2) {
                    baseFrame.l();
                }
                return dVar;
            }
            return null;
        }
    }

    public static final BaseFrame c(se8 se8, x58 x58, String str, BaseFrame baseFrame, BaseFrame baseFrame2) {
        BaseFrame b2;
        Intrinsics.checkNotNullParameter(se8, "glEngine");
        Intrinsics.checkNotNullParameter(x58, "bitmapPool");
        Intrinsics.checkNotNullParameter(str, "sourceType");
        if (baseFrame == null && baseFrame2 == null) {
            kg8.s("Editor#FramePipelineDriverUtil", 3, null, b.INSTANCE, 4);
            return null;
        } else if (!Intrinsics.areEqual(str, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE)) {
            if (!Intrinsics.areEqual(str, "bitmap")) {
                kg8.s("Editor#FramePipelineDriverUtil", 3, null, new c(str), 4);
            } else if (baseFrame2 != null) {
                return baseFrame2;
            } else {
                if (baseFrame != null) {
                    b2 = b(se8, x58, baseFrame, false, false);
                    return b2;
                }
            }
            return null;
        } else if (baseFrame != null) {
            return baseFrame;
        } else {
            if (baseFrame2 != null) {
                b2 = b(se8, x58, baseFrame2, true, false);
                return b2;
            }
            return null;
        }
    }

    /* JADX INFO: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x00d6, code lost:
        if (r3.equals(com.oplus.tbluniformeditor.plugins.pool.export.meta.IPluginMetaDelegate.HdrScheme.SCHEME_HDR_HLG) == false) goto L_0x0126;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x00df, code lost:
        if (r3.equals(com.oplus.tbluniformeditor.plugins.pool.export.meta.IPluginMetaDelegate.HdrScheme.SCHEME_HDR_DOLBY) == false) goto L_0x0126;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x011d, code lost:
        if (r3.equals(com.oplus.tbluniformeditor.plugins.pool.export.meta.IPluginMetaDelegate.HdrScheme.SCHEME_HDR_PQ) == false) goto L_0x0126;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x0120, code lost:
        com.oplus.aiunit.vision.kg8.s("Editor#FramePipelineDriverUtil", 3, null, com.oplus.aiunit.vision.oa8.INSTANCE, 4);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void d(com.oplus.gallery.framework.editingability.pipeline.ExpectedDisplayMode r12, com.oplus.gallery.framework.editingability.pipeline.frame.BaseFrame r13, com.oplus.aiunit.vision.yn0 r14, com.oplus.gallery.framework.editingability.pipeline.frame.BaseFrame r15) {
        /*
        // Method dump skipped, instructions count: 344
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.f98.d(com.oplus.gallery.framework.editingability.pipeline.ExpectedDisplayMode, com.oplus.gallery.framework.editingability.pipeline.frame.BaseFrame, com.oplus.aiunit.vision.yn0, com.oplus.gallery.framework.editingability.pipeline.frame.BaseFrame):void");
    }
}
