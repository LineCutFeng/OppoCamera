package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.Gainmap;
import android.os.Parcel;
import android.util.Size;
import com.oplus.gallery.addon.graphics.UltraHdrInfo;
import com.oplus.gallery.foundation.codec.extend.HdrTransformDataStruct;
import com.oplus.gallery.framework.abilities.editing.asset.MetadataType;
import com.oplus.gallery.framework.abilities.editing.editor.PipelineEditMode;
import com.oplus.gallery.framework.abilities.editing.sink.IAvSink;
import com.oplus.gallery.framework.editingability.pipeline.LayerRequestHdrType;
import com.oplus.gallery.framework.editingability.pipeline.frame.BaseFrame;
import com.oplus.tbluniformeditor.plugins.portraitblur.data.Constant;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: FramePipelineAssemblerUtil.kt */
@SourceDebugExtension({"SMAP\nFramePipelineAssemblerUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FramePipelineAssemblerUtil.kt\ncom/oplus/gallery/framework/editingability/pipeline/FramePipelineAssemblerUtilKt\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,680:1\n215#2,2:681\n1855#3,2:683\n1864#3,3:686\n1549#3:689\n1620#3,3:690\n2634#3:693\n1#4:685\n1#4:694\n*S KotlinDebug\n*F\n+ 1 FramePipelineAssemblerUtil.kt\ncom/oplus/gallery/framework/editingability/pipeline/FramePipelineAssemblerUtilKt\n*L\n109#1:681,2\n145#1:683,2\n394#1:686,3\n583#1:689\n583#1:690,3\n593#1:693\n593#1:694\n*E\n"})
/* loaded from: classes9.dex */
public final class k78 {

    /* compiled from: FramePipelineAssemblerUtil.kt */
    /* loaded from: classes9.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f6185a;

        static {
            int[] iArr = new int[PipelineEditMode.values().length];
            try {
                iArr[PipelineEditMode.SDR_DISPLAY_MODE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PipelineEditMode.HDR_DISPLAY_COMBINE_MODE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[LayerRequestHdrType.values().length];
            try {
                iArr2[LayerRequestHdrType.LOCAL_HDR.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[LayerRequestHdrType.INDEPENDENT_ULTRA_HDR.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr3 = new int[IAvSink.HdrFrameType.values().length];
            try {
                iArr3[IAvSink.HdrFrameType.TYPE_LOCAL_HDR.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr3[IAvSink.HdrFrameType.TYPE_ULTRA_HDR.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr3[IAvSink.HdrFrameType.SDR.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            f6185a = iArr3;
        }
    }

    /* compiled from: FramePipelineAssemblerUtil.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ Exception $e;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Exception exc) {
            super(0);
            this.$e = exc;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return mz4.b(this.$e, new StringBuilder("UltraHdrInfo toByteArray error = "));
        }
    }

    /* compiled from: FramePipelineAssemblerUtil.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ Exception $e;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(Exception exc) {
            super(0);
            this.$e = exc;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return mz4.b(this.$e, new StringBuilder("ByteArray toUltraHdrInfo error = "));
        }
    }

    public static final void a(com.oplus.gallery.framework.editingability.pipeline.frame.b bVar, sg1 sg1, Size size, f71 f71, o71 o71, x58 x58) {
        IAvSink.HdrFrameType hdrFrameType;
        Bitmap b2;
        byte[] bArr;
        Intrinsics.checkNotNullParameter(bVar, "sourceFrame");
        Intrinsics.checkNotNullParameter(sg1, "asset");
        Intrinsics.checkNotNullParameter(size, "sdrSize");
        Intrinsics.checkNotNullParameter(f71, "assetFrameAccessor");
        Intrinsics.checkNotNullParameter(o71, "assetMetadataAccessor");
        Intrinsics.checkNotNullParameter(x58, "bitmapPool");
        if (o71.e(sg1)) {
            IAvSink.HdrFrameType hdrFrameType2 = IAvSink.HdrFrameType.TYPE_LOCAL_HDR;
            Bitmap b3 = f71.b(sg1, size, hdrFrameType2);
            if (b3 != null) {
                bVar.r(new com.oplus.gallery.framework.editingability.pipeline.frame.b(b3, x58));
                bVar.d(hdrFrameType2);
                b(bVar, sg1, size, f71, bVar.o());
            }
            if (b3 == null) {
                return;
            }
            if (!d()) {
                kg8.s("Editor#FramePipelineAssemblerUtil", 3, null, x78.INSTANCE, 4);
                return;
            }
            Object obj = bVar.k().get("local_hdr_metadata_info");
            if (obj instanceof byte[]) {
                bArr = (byte[]) obj;
            } else {
                bArr = null;
            }
            if (bArr == null) {
                kg8.s("Editor#FramePipelineAssemblerUtil", 3, null, a88.INSTANCE, 4);
                return;
            }
            Bitmap w = bVar.w();
            if (w == null) {
                kg8.s("Editor#FramePipelineAssemblerUtil", 3, null, b88.INSTANCE, 4);
                return;
            }
            long currentTimeMillis = System.currentTimeMillis();
            Gainmap c2 = vp9.c(b3, w, bArr);
            kg8.c("Editor#FramePipelineAssemblerUtil", 3, new y78(currentTimeMillis));
            if (c2 != null) {
                UltraHdrInfo e = com.oplus.gallery.addon.graphics.a.e(c2);
                kg8.c("Editor#FramePipelineAssemblerUtil", 3, new z78(e));
                Bitmap gainmapContents = c2.getGainmapContents();
                Intrinsics.checkNotNull(gainmapContents);
                com.oplus.gallery.framework.editingability.pipeline.frame.b bVar2 = new com.oplus.gallery.framework.editingability.pipeline.frame.b(gainmapContents, x58);
                BaseFrame b4 = bVar.b();
                if (b4 != null) {
                    b4.l();
                }
                bVar.r(bVar2);
                bVar.d(IAvSink.HdrFrameType.TYPE_ULTRA_HDR);
                bVar.k().clear();
                bVar.k().put("ultra_hdr_metadata_info", e);
                return;
            }
            kg8.s("Editor#FramePipelineAssemblerUtil", 3, null, c88.INSTANCE, 4);
        } else if (o71.f(sg1) && (b2 = f71.b(sg1, size, (hdrFrameType = IAvSink.HdrFrameType.TYPE_ULTRA_HDR))) != null) {
            bVar.r(new com.oplus.gallery.framework.editingability.pipeline.frame.b(b2, x58));
            bVar.d(hdrFrameType);
            b(bVar, sg1, size, f71, bVar.o());
            c(bVar, sg1, o71);
        }
    }

    public static final void b(com.oplus.gallery.framework.editingability.pipeline.frame.b bVar, sg1 sg1, Size size, f71 f71, IAvSink.HdrFrameType hdrFrameType) {
        UltraHdrInfo ultraHdrInfo;
        Intrinsics.checkNotNullParameter(bVar, "sourceFrame");
        Intrinsics.checkNotNullParameter(sg1, "asset");
        Intrinsics.checkNotNullParameter(size, "sdrSize");
        Intrinsics.checkNotNullParameter(f71, "assetFrameAccessor");
        Intrinsics.checkNotNullParameter(hdrFrameType, "hdrFrameType");
        Map<String, Object> map = bVar.i;
        int i = a.f6185a[hdrFrameType.ordinal()];
        if (i == 1) {
            map.put("local_hdr_metadata_info", f71.c(sg1, size.getWidth(), size.getHeight(), hdrFrameType));
        } else if (i == 2) {
            byte[] c2 = f71.c(sg1, size.getWidth(), size.getHeight(), hdrFrameType);
            if (c2 != null) {
                ultraHdrInfo = f(c2);
            } else {
                ultraHdrInfo = null;
            }
            map.put("ultra_hdr_metadata_info", ultraHdrInfo);
        }
    }

    public static final void c(BaseFrame baseFrame, sg1 sg1, o71 o71) {
        Object obj;
        Intrinsics.checkNotNullParameter(baseFrame, "sourceFrame");
        Intrinsics.checkNotNullParameter(sg1, "asset");
        Intrinsics.checkNotNullParameter(o71, "assetMetadataAccessor");
        if (o71.d(sg1)) {
            Map<String, Object> k = baseFrame.k();
            Intrinsics.checkNotNullParameter(sg1, "asset");
            Object b2 = o71.b(sg1, MetadataType.EXTENDED, "hdr.transform.data");
            HdrTransformDataStruct hdrTransformDataStruct = null;
            if (b2 != null) {
                fm7.f4205a.getClass();
                byte[] a2 = fm7.a(b2);
                if (a2 != null) {
                    try {
                        Result.Companion companion = Result.Companion;
                        obj = Result.m99constructorimpl(new HdrTransformDataStruct(a2));
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.Companion;
                        obj = Result.m99constructorimpl(ResultKt.createFailure(th));
                    }
                    Throwable r0 = Result.m102exceptionOrNullimpl(obj);
                    if (r0 != null) {
                        kg8.s("Pipe#AssetMetadataAccessor", 3, null, new n71(r0), 4);
                    }
                    if (!Result.m105isFailureimpl(obj)) {
                        hdrTransformDataStruct = obj;
                    }
                    hdrTransformDataStruct = hdrTransformDataStruct;
                }
            }
            k.put(Constant.ULTRA_TRANSFORM_DATA_INFO_KEY, hdrTransformDataStruct);
        }
    }

    public static final boolean d() {
        if (Boolean.getBoolean("feature_is_support_local_hdr_only") || !h01.c()) {
            return false;
        }
        return true;
    }

    public static final byte[] e(UltraHdrInfo ultraHdrInfo) {
        Intrinsics.checkNotNullParameter(ultraHdrInfo, "<this>");
        Parcel obtain = Parcel.obtain();
        Intrinsics.checkNotNullExpressionValue(obtain, "obtain(...)");
        try {
            ultraHdrInfo.writeToParcel(obtain, 0);
            return obtain.marshall();
        } catch (Exception e) {
            kg8.s("Editor#FramePipelineAssemblerUtil", 3, null, new b(e), 4);
            return null;
        } finally {
            obtain.recycle();
        }
    }

    public static final UltraHdrInfo f(byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        Parcel obtain = Parcel.obtain();
        Intrinsics.checkNotNullExpressionValue(obtain, "obtain(...)");
        UltraHdrInfo ultraHdrInfo = null;
        try {
            try {
                obtain.unmarshall(bArr, 0, bArr.length);
                obtain.setDataPosition(0);
                UltraHdrInfo.CREATOR.getClass();
                Intrinsics.checkNotNullParameter(obtain, "parcel");
                UltraHdrInfo ultraHdrInfo2 = new UltraHdrInfo(obtain);
                if (ultraHdrInfo2.checkIsValid()) {
                    ultraHdrInfo = ultraHdrInfo2;
                }
            } catch (Exception e) {
                kg8.s("Editor#FramePipelineAssemblerUtil", 3, null, new c(e), 4);
            }
            return ultraHdrInfo;
        } finally {
            obtain.recycle();
        }
    }
}
