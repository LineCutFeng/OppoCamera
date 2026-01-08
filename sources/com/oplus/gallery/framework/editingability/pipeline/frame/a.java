package com.oplus.gallery.framework.editingability.pipeline.frame;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.se8;
import com.oplus.aiunit.vision.x58;
import com.oplus.aiunit.vision.yk4;
import com.oplus.gallery.addon.graphics.UltraHdrInfo;
import com.oplus.gallery.framework.abilities.editing.sink.IAvSink;
import com.oplus.gallery.framework.editingability.pipeline.frame.BaseFrame;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;

/* compiled from: BaseFrame.kt */
@SourceDebugExtension({"SMAP\nBaseFrame.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseFrame.kt\ncom/oplus/gallery/framework/editingability/pipeline/frame/BaseFrameKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,488:1\n1#2:489\n*E\n"})
/* loaded from: classes9.dex */
public final class a {

    /* compiled from: BaseFrame.kt */
    /* renamed from: com.oplus.gallery.framework.editingability.pipeline.frame.a$a  reason: collision with other inner class name */
    /* loaded from: classes9.dex */
    public /* synthetic */ class C0827a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f14252a;
        public static final /* synthetic */ int[] b;
        public static final /* synthetic */ int[] c;

        static {
            int[] iArr = new int[IAvSink.HdrFrameType.values().length];
            try {
                iArr[IAvSink.HdrFrameType.TYPE_LOCAL_HDR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[IAvSink.HdrFrameType.TYPE_ULTRA_HDR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[IAvSink.HdrFrameType.SDR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f14252a = iArr;
            int[] iArr2 = new int[BaseFrame.ColorFormat.values().length];
            try {
                iArr2[BaseFrame.ColorFormat.None.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[BaseFrame.ColorFormat.ALPHA_8.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[BaseFrame.ColorFormat.ARGB_8888.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[BaseFrame.ColorFormat.ARGB_F16.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[BaseFrame.ColorFormat.RGBA_1010102.ordinal()] = 5;
            } catch (NoSuchFieldError unused8) {
            }
            b = iArr2;
            int[] iArr3 = new int[BaseFrame.MemoryLocation.values().length];
            try {
                iArr3[BaseFrame.MemoryLocation.CPU.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[BaseFrame.MemoryLocation.GPU.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            c = iArr3;
        }
    }

    public static final int a(BaseFrame.ColorFormat colorFormat) {
        Intrinsics.checkNotNullParameter(colorFormat, "<this>");
        int i = C0827a.b[colorFormat.ordinal()];
        if (i == 1) {
            return 0;
        }
        if (i == 2) {
            return 1;
        }
        if (i == 3) {
            return 5;
        }
        if (i == 4) {
            return 6;
        }
        if (i == 5) {
            return 8;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final BaseFrame.ColorFormat b(int i) {
        if (i == 0) {
            return BaseFrame.ColorFormat.None;
        }
        if (i == 1) {
            return BaseFrame.ColorFormat.ALPHA_8;
        }
        if (i == 5) {
            return BaseFrame.ColorFormat.ARGB_8888;
        }
        if (i == 6) {
            return BaseFrame.ColorFormat.ARGB_F16;
        }
        if (i == 8) {
            return BaseFrame.ColorFormat.RGBA_1010102;
        }
        kg8.l("BaseFrame", 3, "[convertToPipelineColorFormat] can't resolve this pixFormat:" + i, null);
        return BaseFrame.ColorFormat.None;
    }

    public static final void c(BaseFrame baseFrame, BaseFrame baseFrame2) {
        ColorSpace colorSpace;
        UltraHdrInfo ultraHdrInfo;
        Intrinsics.checkNotNullParameter(baseFrame, "<this>");
        Intrinsics.checkNotNullParameter(baseFrame2, "sourceFrame");
        baseFrame.d(baseFrame2.o());
        baseFrame.c(baseFrame2.i());
        baseFrame.u(baseFrame2.s());
        if (!baseFrame2.a() || !(baseFrame instanceof b)) {
            colorSpace = baseFrame2.j();
        } else {
            ColorSpace j = baseFrame2.j();
            if (Intrinsics.areEqual(j, (ColorSpace) yk4.d.getValue())) {
                colorSpace = yk4.j();
            } else if (Intrinsics.areEqual(j, (ColorSpace.Rgb) yk4.l.getValue())) {
                colorSpace = yk4.c();
            } else {
                colorSpace = baseFrame2.j();
            }
        }
        baseFrame.f(colorSpace);
        baseFrame.p(d(baseFrame2.k()));
        if (baseFrame.a() && (baseFrame instanceof d)) {
            Object obj = baseFrame.k().get("ultra_hdr_metadata_info");
            if (obj instanceof UltraHdrInfo) {
                ultraHdrInfo = (UltraHdrInfo) obj;
            } else {
                ultraHdrInfo = null;
            }
            if (ultraHdrInfo != null) {
                ((d) baseFrame).o = ultraHdrInfo.getDisplayRatioHdr();
            }
        }
        baseFrame.t(baseFrame2.h());
    }

    public static final LinkedHashMap d(Map map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            if (TypeIntrinsics.isMutableMap(value)) {
                Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any?>");
                value = d(TypeIntrinsics.asMutableMap(value));
            } else if (TypeIntrinsics.isMutableList(value)) {
                Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.collections.MutableList<kotlin.Any?>");
                value = CollectionsKt.toMutableList((Collection) TypeIntrinsics.asMutableList(value));
            }
            linkedHashMap.put(str, value);
        }
        return linkedHashMap;
    }

    public static final void e(BaseFrame baseFrame, se8 se8, x58 x58, BaseFrame baseFrame2) {
        BaseFrame baseFrame3;
        Intrinsics.checkNotNullParameter(baseFrame, "<this>");
        Intrinsics.checkNotNullParameter(se8, "glEngine");
        Intrinsics.checkNotNullParameter(x58, "bitmapPool");
        Intrinsics.checkNotNullParameter(baseFrame2, "sourceFrame");
        c(baseFrame, baseFrame2);
        BaseFrame b = baseFrame2.b();
        if (b != null) {
            int i = C0827a.c[b.e().ordinal()];
            if (i == 1) {
                baseFrame3 = se8.k((b) b);
            } else if (i == 2) {
                Bitmap c = se8.c((d) b);
                if (c != null) {
                    baseFrame3 = new b(c, x58);
                } else {
                    baseFrame3 = null;
                }
            } else {
                throw new NoWhenBranchMatchedException();
            }
            baseFrame.r(baseFrame3);
        }
    }

    @SuppressLint({"NewApi"})
    public static final Bitmap.Config f(BaseFrame.ColorFormat colorFormat) {
        Intrinsics.checkNotNullParameter(colorFormat, "<this>");
        int i = C0827a.b[colorFormat.ordinal()];
        if (i == 1) {
            return Bitmap.Config.ARGB_8888;
        }
        if (i == 2) {
            return Bitmap.Config.ALPHA_8;
        }
        if (i == 3) {
            return Bitmap.Config.ARGB_8888;
        }
        if (i == 4) {
            return Bitmap.Config.RGBA_F16;
        }
        if (i == 5) {
            return Bitmap.Config.RGBA_1010102;
        }
        throw new NoWhenBranchMatchedException();
    }
}
