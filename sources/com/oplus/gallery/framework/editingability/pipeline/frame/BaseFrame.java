package com.oplus.gallery.framework.editingability.pipeline.frame;

import android.graphics.ColorSpace;
import android.util.Size;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.q35;
import com.oplus.aiunit.vision.yxh;
import com.oplus.aiunit.vision.z3a;
import com.oplus.gallery.foundation.codec.extend.ExtendStruct;
import com.oplus.gallery.foundation.codec.extend.HdrTransformData;
import com.oplus.gallery.foundation.codec.extend.HdrTransformDataStruct;
import com.oplus.gallery.framework.abilities.editing.asset.MetadataType;
import com.oplus.gallery.framework.abilities.editing.sink.IAvSink;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.FileMetadataType;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFileMetadataAccessor;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFrameMetaAccessor;
import com.oplus.tbluniformeditor.plugins.pool.export.meta.IPluginMetaDelegate;
import com.oplus.tbluniformeditor.plugins.portraitblur.data.Constant;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BaseFrame.kt */
/* loaded from: classes9.dex */
public interface BaseFrame extends IPluginFrameMetaAccessor, IPluginFileMetadataAccessor {

    /* compiled from: BaseFrame.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/framework/editingability/pipeline/frame/BaseFrame$ColorFormat;", "", "(Ljava/lang/String;I)V", "None", "ALPHA_8", "ARGB_8888", "RGBA_1010102", "ARGB_F16", "editingability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes9.dex */
    public static final class ColorFormat extends Enum<ColorFormat> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ ColorFormat[] $VALUES;
        public static final ColorFormat None = new ColorFormat("None", 0);
        public static final ColorFormat ALPHA_8 = new ColorFormat("ALPHA_8", 1);
        public static final ColorFormat ARGB_8888 = new ColorFormat("ARGB_8888", 2);
        public static final ColorFormat RGBA_1010102 = new ColorFormat("RGBA_1010102", 3);
        public static final ColorFormat ARGB_F16 = new ColorFormat("ARGB_F16", 4);

        private static final /* synthetic */ ColorFormat[] $values() {
            return new ColorFormat[]{None, ALPHA_8, ARGB_8888, RGBA_1010102, ARGB_F16};
        }

        static {
            ColorFormat[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private ColorFormat(String str, int i) {
        }

        public static EnumEntries<ColorFormat> getEntries() {
            return $ENTRIES;
        }

        public static ColorFormat valueOf(String str) {
            return (ColorFormat) Enum.valueOf(ColorFormat.class, str);
        }

        public static ColorFormat[] values() {
            return (ColorFormat[]) $VALUES.clone();
        }
    }

    /* compiled from: BaseFrame.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/framework/editingability/pipeline/frame/BaseFrame$MemoryLocation;", "", "(Ljava/lang/String;I)V", "CPU", "GPU", "editingability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes9.dex */
    public static final class MemoryLocation extends Enum<MemoryLocation> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ MemoryLocation[] $VALUES;
        public static final MemoryLocation CPU = new MemoryLocation("CPU", 0);
        public static final MemoryLocation GPU = new MemoryLocation("GPU", 1);

        private static final /* synthetic */ MemoryLocation[] $values() {
            return new MemoryLocation[]{CPU, GPU};
        }

        static {
            MemoryLocation[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private MemoryLocation(String str, int i) {
        }

        public static EnumEntries<MemoryLocation> getEntries() {
            return $ENTRIES;
        }

        public static MemoryLocation valueOf(String str) {
            return (MemoryLocation) Enum.valueOf(MemoryLocation.class, str);
        }

        public static MemoryLocation[] values() {
            return (MemoryLocation[]) $VALUES.clone();
        }
    }

    /* compiled from: BaseFrame.kt */
    /* loaded from: classes9.dex */
    public static final class a {
        public static void a(BaseFrame baseFrame) {
            baseFrame.d(IAvSink.HdrFrameType.SDR);
            baseFrame.m();
            baseFrame.k().clear();
            baseFrame.c(IPluginMetaDelegate.HdrScheme.SCHEME_HDR_NONE);
            baseFrame.u("none");
            BaseFrame b = baseFrame.b();
            if (b != null) {
                b.l();
            }
            baseFrame.r(null);
        }

        public static Map<String, Object> b(BaseFrame baseFrame, String str) {
            HdrTransformDataStruct hdrTransformDataStruct;
            HdrTransformData hdrTransformData;
            Intrinsics.checkNotNullParameter(str, "key");
            if (!Intrinsics.areEqual(str, Constant.ULTRA_TRANSFORM_DATA_INFO_KEY)) {
                return null;
            }
            Object obj = baseFrame.k().get(Constant.ULTRA_TRANSFORM_DATA_INFO_KEY);
            if (obj instanceof HdrTransformDataStruct) {
                hdrTransformDataStruct = (HdrTransformDataStruct) obj;
            } else {
                hdrTransformDataStruct = null;
            }
            if (hdrTransformDataStruct != null) {
                hdrTransformData = hdrTransformDataStruct.a();
            } else {
                hdrTransformData = null;
            }
            if (hdrTransformData != null) {
                return q35.a(hdrTransformData);
            }
            return null;
        }

        public static Map<String, Object> c(BaseFrame baseFrame, String str, FileMetadataType fileMetadataType) {
            Intrinsics.checkNotNullParameter(str, "key");
            Intrinsics.checkNotNullParameter(fileMetadataType, "fileMetadataType");
            z3a h = baseFrame.h();
            if (h != null) {
                MetadataType.a aVar = MetadataType.Companion;
                int ordinal = fileMetadataType.ordinal();
                aVar.getClass();
                ExtendStruct<?> a2 = h.a(MetadataType.a.a(ordinal), str);
                if (a2 != null) {
                    Object a3 = a2.a();
                    if (a3 == null) {
                        StringBuilder a4 = yxh.a("[getFileMeta], toData error, key = ", str, ", assetMetadata = ");
                        a4.append(baseFrame.h());
                        kg8.l("BaseFrame", 3, a4.toString(), null);
                        return null;
                    }
                    Map<String, Object> a5 = q35.a(a3);
                    if (a5 != null) {
                        return a5;
                    }
                    StringBuilder a6 = yxh.a("[getFileMeta], toMap error, key = ", str, ", assetMetadata = ");
                    a6.append(baseFrame.h());
                    kg8.l("BaseFrame", 3, a6.toString(), null);
                    return null;
                }
            }
            StringBuilder a7 = yxh.a("[getFileMeta], getMetadataStruct error, key = ", str, ", assetMetadata = ");
            a7.append(baseFrame.h());
            kg8.l("BaseFrame", 3, a7.toString(), null);
            return null;
        }

        public static byte[] d(BaseFrame baseFrame, String str, FileMetadataType fileMetadataType) {
            Object obj;
            byte[] bArr;
            Intrinsics.checkNotNullParameter(str, "key");
            Intrinsics.checkNotNullParameter(fileMetadataType, "fileMetadataType");
            z3a h = baseFrame.h();
            if (h != null) {
                MetadataType.a aVar = MetadataType.Companion;
                int ordinal = fileMetadataType.ordinal();
                aVar.getClass();
                obj = h.c(MetadataType.a.a(ordinal), str);
            } else {
                obj = null;
            }
            if (obj instanceof byte[]) {
                bArr = (byte[]) obj;
            } else {
                bArr = null;
            }
            if (bArr != null) {
                return bArr;
            }
            StringBuilder a2 = yxh.a("[getMetadataBytes], getMetadata error, key = ", str, ", assetMetadata = ");
            a2.append(baseFrame.h());
            kg8.l("BaseFrame", 3, a2.toString(), null);
            return null;
        }

        public static Object e(BaseFrame baseFrame, String str, FileMetadataType fileMetadataType) {
            Intrinsics.checkNotNullParameter(str, "key");
            Intrinsics.checkNotNullParameter(fileMetadataType, "fileMetadataType");
            z3a h = baseFrame.h();
            if (h != null) {
                MetadataType.a aVar = MetadataType.Companion;
                int ordinal = fileMetadataType.ordinal();
                aVar.getClass();
                Object c = h.c(MetadataType.a.a(ordinal), str);
                if (c != null) {
                    return c;
                }
            }
            StringBuilder a2 = yxh.a("[getMetadataObj], getMetadataObj error, key = ", str, ", assetMetadata = ");
            a2.append(baseFrame.h());
            kg8.l("BaseFrame", 3, a2.toString(), null);
            return null;
        }

        public static boolean f(BaseFrame baseFrame) {
            if (baseFrame.o() == IAvSink.HdrFrameType.SDR || (baseFrame.b() == null && !baseFrame.a())) {
                return false;
            }
            return true;
        }
    }

    boolean a();

    BaseFrame b();

    void c(String str);

    void d(IAvSink.HdrFrameType hdrFrameType);

    MemoryLocation e();

    void f(ColorSpace colorSpace);

    String g();

    Size getSize();

    z3a h();

    String i();

    boolean isValid();

    ColorSpace j();

    Map<String, Object> k();

    void l();

    void m();

    boolean n();

    IAvSink.HdrFrameType o();

    void p(LinkedHashMap linkedHashMap);

    void q();

    void r(BaseFrame baseFrame);

    String s();

    void t(z3a z3a);

    void u(String str);

    ColorFormat v();
}
