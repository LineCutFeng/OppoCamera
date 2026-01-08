package com.oplus.gallery.framework.editingability.pipeline.frame;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.util.Size;
import com.oplus.aiunit.vision.f96;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.x58;
import com.oplus.aiunit.vision.y58;
import com.oplus.aiunit.vision.yk4;
import com.oplus.aiunit.vision.z3a;
import com.oplus.gallery.framework.abilities.editing.sink.IAvSink;
import com.oplus.gallery.framework.editingability.pipeline.frame.BaseFrame;
import com.oplus.tblplayer.misc.MediaInfo;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.FileMetadataType;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CpuFrame.kt */
/* loaded from: classes9.dex */
public final class b implements BaseFrame {
    public static final ColorSpace m = yk4.j();

    /* renamed from: a  reason: collision with root package name */
    public final Bitmap f14253a;
    public final x58 b;
    public String c;
    public IAvSink.HdrFrameType d = IAvSink.HdrFrameType.SDR;
    public String e = "";
    public String f = "";
    public BaseFrame g;
    public final BaseFrame.ColorFormat h;
    public Map<String, Object> i;
    public ColorSpace j;
    public boolean k;
    public z3a l;

    /* compiled from: CpuFrame.kt */
    /* loaded from: classes9.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f14254a;

        static {
            int[] iArr = new int[Bitmap.Config.values().length];
            try {
                iArr[Bitmap.Config.ARGB_8888.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Bitmap.Config.ALPHA_8.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Bitmap.Config.RGBA_F16.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Bitmap.Config.RGBA_1010102.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f14254a = iArr;
        }
    }

    public b(Bitmap bitmap, x58 x58) {
        BaseFrame.ColorFormat colorFormat;
        int i;
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(x58, "bitmapPool");
        this.f14253a = bitmap;
        this.b = x58;
        if (!isValid()) {
            colorFormat = BaseFrame.ColorFormat.None;
        } else {
            Bitmap.Config config = bitmap.getConfig();
            if (config == null) {
                i = -1;
            } else {
                i = a.f14254a[config.ordinal()];
            }
            if (i == 1) {
                colorFormat = BaseFrame.ColorFormat.ARGB_8888;
            } else if (i == 2) {
                colorFormat = BaseFrame.ColorFormat.ALPHA_8;
            } else if (i == 3) {
                colorFormat = BaseFrame.ColorFormat.ARGB_F16;
            } else if (i != 4) {
                f96.a(kg8.f6299a, "CpuFrame", new c(this));
                colorFormat = BaseFrame.ColorFormat.None;
            } else {
                colorFormat = BaseFrame.ColorFormat.RGBA_1010102;
            }
        }
        this.h = colorFormat;
        this.i = new LinkedHashMap();
        ColorSpace colorSpace = bitmap.getColorSpace();
        ColorSpace colorSpace2 = m;
        if (colorSpace != null) {
            colorSpace = Intrinsics.areEqual(colorSpace.getName(), MediaInfo.RENDERER_TYPE_UNKNOWN) ? colorSpace2 : colorSpace;
            if (colorSpace != null) {
                colorSpace2 = colorSpace;
            }
        }
        this.j = colorSpace2;
    }

    @Override // com.oplus.gallery.framework.editingability.pipeline.frame.BaseFrame
    public final boolean a() {
        return this.k;
    }

    @Override // com.oplus.gallery.framework.editingability.pipeline.frame.BaseFrame
    public final BaseFrame b() {
        return this.g;
    }

    @Override // com.oplus.gallery.framework.editingability.pipeline.frame.BaseFrame
    public final void c(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.e = str;
    }

    @Override // com.oplus.gallery.framework.editingability.pipeline.frame.BaseFrame
    public final void d(IAvSink.HdrFrameType hdrFrameType) {
        Intrinsics.checkNotNullParameter(hdrFrameType, "<set-?>");
        this.d = hdrFrameType;
    }

    @Override // com.oplus.gallery.framework.editingability.pipeline.frame.BaseFrame
    public final BaseFrame.MemoryLocation e() {
        return BaseFrame.MemoryLocation.CPU;
    }

    @Override // com.oplus.gallery.framework.editingability.pipeline.frame.BaseFrame
    public final void f(ColorSpace colorSpace) {
        Intrinsics.checkNotNullParameter(colorSpace, "<set-?>");
        this.j = colorSpace;
    }

    @Override // com.oplus.gallery.framework.editingability.pipeline.frame.BaseFrame
    public final String g() {
        return this.c;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFrameMetaAccessor
    public final Map<String, Object> getMeta(String str) {
        return BaseFrame.a.b(this, str);
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFileMetadataAccessor
    public final Map<String, Object> getMetadata(String str, FileMetadataType fileMetadataType) {
        return BaseFrame.a.c(this, str, fileMetadataType);
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFileMetadataAccessor
    public final byte[] getMetadataBytes(String str, FileMetadataType fileMetadataType) {
        return BaseFrame.a.d(this, str, fileMetadataType);
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFileMetadataAccessor
    public final Object getMetadataObj(String str, FileMetadataType fileMetadataType) {
        return BaseFrame.a.e(this, str, fileMetadataType);
    }

    @Override // com.oplus.gallery.framework.editingability.pipeline.frame.BaseFrame
    public final Size getSize() {
        Bitmap bitmap = this.f14253a;
        return new Size(bitmap.getWidth(), bitmap.getHeight());
    }

    @Override // com.oplus.gallery.framework.editingability.pipeline.frame.BaseFrame
    public final z3a h() {
        return this.l;
    }

    @Override // com.oplus.gallery.framework.editingability.pipeline.frame.BaseFrame
    public final String i() {
        return this.e;
    }

    @Override // com.oplus.gallery.framework.editingability.pipeline.frame.BaseFrame
    public final boolean isValid() {
        if (this.f14253a.isRecycled() || this.h == BaseFrame.ColorFormat.None) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.gallery.framework.editingability.pipeline.frame.BaseFrame
    public final ColorSpace j() {
        return this.j;
    }

    @Override // com.oplus.gallery.framework.editingability.pipeline.frame.BaseFrame
    public final Map<String, Object> k() {
        return this.i;
    }

    @Override // com.oplus.gallery.framework.editingability.pipeline.frame.BaseFrame
    public final void l() {
        x(false);
    }

    @Override // com.oplus.gallery.framework.editingability.pipeline.frame.BaseFrame
    public final void m() {
        this.k = false;
    }

    @Override // com.oplus.gallery.framework.editingability.pipeline.frame.BaseFrame
    public final boolean n() {
        return BaseFrame.a.f(this);
    }

    @Override // com.oplus.gallery.framework.editingability.pipeline.frame.BaseFrame
    public final IAvSink.HdrFrameType o() {
        return this.d;
    }

    @Override // com.oplus.gallery.framework.editingability.pipeline.frame.BaseFrame
    public final void p(LinkedHashMap linkedHashMap) {
        Intrinsics.checkNotNullParameter(linkedHashMap, "<set-?>");
        this.i = linkedHashMap;
    }

    @Override // com.oplus.gallery.framework.editingability.pipeline.frame.BaseFrame
    public final void q() {
        BaseFrame.a.a(this);
    }

    @Override // com.oplus.gallery.framework.editingability.pipeline.frame.BaseFrame
    public final void r(BaseFrame baseFrame) {
        this.g = baseFrame;
    }

    @Override // com.oplus.gallery.framework.editingability.pipeline.frame.BaseFrame
    public final String s() {
        return this.f;
    }

    @Override // com.oplus.gallery.framework.editingability.pipeline.frame.BaseFrame
    public final void t(z3a z3a) {
        this.l = z3a;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("(bitmap=");
        Bitmap bitmap = this.f14253a;
        sb.append(bitmap);
        sb.append(" - ");
        sb.append(bitmap.getWidth());
        sb.append('*');
        sb.append(bitmap.getHeight());
        sb.append(", size=");
        sb.append(getSize());
        sb.append(", hdrFrame=");
        sb.append(this.g);
        sb.append(", colorFormat=");
        sb.append(this.h);
        sb.append(')');
        return sb.toString();
    }

    @Override // com.oplus.gallery.framework.editingability.pipeline.frame.BaseFrame
    public final void u(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f = str;
    }

    @Override // com.oplus.gallery.framework.editingability.pipeline.frame.BaseFrame
    public final BaseFrame.ColorFormat v() {
        return this.h;
    }

    public final Bitmap w() {
        return this.f14253a;
    }

    public final void x(boolean z) {
        if (!z) {
            x58 x58 = this.b;
            x58.getClass();
            Bitmap bitmap = this.f14253a;
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            kg8.c("Editor#FrameBitmapPool", 3, new y58(bitmap));
            x58.b.a(bitmap);
        }
        BaseFrame baseFrame = this.g;
        if (baseFrame != null) {
            baseFrame.l();
        }
        this.i.clear();
        this.g = null;
    }
}
