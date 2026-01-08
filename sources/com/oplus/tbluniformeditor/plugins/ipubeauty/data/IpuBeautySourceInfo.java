package com.oplus.tbluniformeditor.plugins.ipubeauty.data;

import android.graphics.Bitmap;
import com.oplus.aiunit.vision.cic;
import com.oplus.aiunit.vision.l65;
import com.oplus.tbl.exoplayer2.analytics.AnalyticsListener;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: IpuBeautySourceInfo.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b'\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\b\u0018\u0000 82\u00020\u0001:\u00018Bm\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003¢\u0006\u0002\u0010\u000eJ\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u000bHÆ\u0003Jq\u00101\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\r\u001a\u00020\u0003HÆ\u0001J\u0013\u00102\u001a\u0002032\b\u00104\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00105\u001a\u00020\u0003HÖ\u0001J\b\u00106\u001a\u000207H\u0016R\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\t\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0007\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0014\"\u0004\b\u0018\u0010\u0016R\u001a\u0010\b\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0014\"\u0004\b\u001a\u0010\u0016R\u001a\u0010\r\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0014\"\u0004\b\u001c\u0010\u0016R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0010\"\u0004\b\u001e\u0010\u0012R\u001a\u0010\u0006\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0014\"\u0004\b \u0010\u0016R\u001a\u0010\u0004\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0014\"\u0004\b\"\u0010\u0016R\u001a\u0010\u0005\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0014\"\u0004\b$\u0010\u0016R\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0014\"\u0004\b&\u0010\u0016¨\u00069"}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/ipubeauty/data/IpuBeautySourceInfo;", "", "textureType", "", "outTextureId", "outTextureWidth", "outTextureHeight", "inTextureId", "inTextureWidth", "inTextureHeight", "inBitmap", "Landroid/graphics/Bitmap;", "outBitmap", "inputFunctionType", "(IIIIIIILandroid/graphics/Bitmap;Landroid/graphics/Bitmap;I)V", "getInBitmap", "()Landroid/graphics/Bitmap;", "setInBitmap", "(Landroid/graphics/Bitmap;)V", "getInTextureHeight", "()I", "setInTextureHeight", "(I)V", "getInTextureId", "setInTextureId", "getInTextureWidth", "setInTextureWidth", "getInputFunctionType", "setInputFunctionType", "getOutBitmap", "setOutBitmap", "getOutTextureHeight", "setOutTextureHeight", "getOutTextureId", "setOutTextureId", "getOutTextureWidth", "setOutTextureWidth", "getTextureType", "setTextureType", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "", "Companion", "libipubeautyplugin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class IpuBeautySourceInfo {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "IpuBeautySourceInfo";
    private Bitmap inBitmap;
    private int inTextureHeight;
    private int inTextureId;
    private int inTextureWidth;
    private int inputFunctionType;
    private Bitmap outBitmap;
    private int outTextureHeight;
    private int outTextureId;
    private int outTextureWidth;
    private int textureType;

    /* compiled from: IpuBeautySourceInfo.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/ipubeauty/data/IpuBeautySourceInfo$Companion;", "", "()V", "TAG", "", "libipubeautyplugin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes3.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public IpuBeautySourceInfo() {
        this(0, 0, 0, 0, 0, 0, 0, null, null, 0, AnalyticsListener.EVENT_DROPPED_VIDEO_FRAMES, null);
    }

    public final int component1() {
        return this.textureType;
    }

    public final int component10() {
        return this.inputFunctionType;
    }

    public final int component2() {
        return this.outTextureId;
    }

    public final int component3() {
        return this.outTextureWidth;
    }

    public final int component4() {
        return this.outTextureHeight;
    }

    public final int component5() {
        return this.inTextureId;
    }

    public final int component6() {
        return this.inTextureWidth;
    }

    public final int component7() {
        return this.inTextureHeight;
    }

    public final Bitmap component8() {
        return this.inBitmap;
    }

    public final Bitmap component9() {
        return this.outBitmap;
    }

    public final IpuBeautySourceInfo copy(int i, int i2, int i3, int i4, int i5, int i6, int i7, Bitmap bitmap, Bitmap bitmap2, int i8) {
        return new IpuBeautySourceInfo(i, i2, i3, i4, i5, i6, i7, bitmap, bitmap2, i8);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IpuBeautySourceInfo)) {
            return false;
        }
        IpuBeautySourceInfo ipuBeautySourceInfo = (IpuBeautySourceInfo) obj;
        if (this.textureType == ipuBeautySourceInfo.textureType && this.outTextureId == ipuBeautySourceInfo.outTextureId && this.outTextureWidth == ipuBeautySourceInfo.outTextureWidth && this.outTextureHeight == ipuBeautySourceInfo.outTextureHeight && this.inTextureId == ipuBeautySourceInfo.inTextureId && this.inTextureWidth == ipuBeautySourceInfo.inTextureWidth && this.inTextureHeight == ipuBeautySourceInfo.inTextureHeight && Intrinsics.areEqual(this.inBitmap, ipuBeautySourceInfo.inBitmap) && Intrinsics.areEqual(this.outBitmap, ipuBeautySourceInfo.outBitmap) && this.inputFunctionType == ipuBeautySourceInfo.inputFunctionType) {
            return true;
        }
        return false;
    }

    public final Bitmap getInBitmap() {
        return this.inBitmap;
    }

    public final int getInTextureHeight() {
        return this.inTextureHeight;
    }

    public final int getInTextureId() {
        return this.inTextureId;
    }

    public final int getInTextureWidth() {
        return this.inTextureWidth;
    }

    public final int getInputFunctionType() {
        return this.inputFunctionType;
    }

    public final Bitmap getOutBitmap() {
        return this.outBitmap;
    }

    public final int getOutTextureHeight() {
        return this.outTextureHeight;
    }

    public final int getOutTextureId() {
        return this.outTextureId;
    }

    public final int getOutTextureWidth() {
        return this.outTextureWidth;
    }

    public final int getTextureType() {
        return this.textureType;
    }

    public int hashCode() {
        int i;
        int a2 = l65.a(this.inTextureHeight, l65.a(this.inTextureWidth, l65.a(this.inTextureId, l65.a(this.outTextureHeight, l65.a(this.outTextureWidth, l65.a(this.outTextureId, Integer.hashCode(this.textureType) * 31, 31), 31), 31), 31), 31), 31);
        Bitmap bitmap = this.inBitmap;
        int i2 = 0;
        if (bitmap == null) {
            i = 0;
        } else {
            i = bitmap.hashCode();
        }
        int i3 = (a2 + i) * 31;
        Bitmap bitmap2 = this.outBitmap;
        if (bitmap2 != null) {
            i2 = bitmap2.hashCode();
        }
        return Integer.hashCode(this.inputFunctionType) + ((i3 + i2) * 31);
    }

    public final void setInBitmap(Bitmap bitmap) {
        this.inBitmap = bitmap;
    }

    public final void setInTextureHeight(int i) {
        this.inTextureHeight = i;
    }

    public final void setInTextureId(int i) {
        this.inTextureId = i;
    }

    public final void setInTextureWidth(int i) {
        this.inTextureWidth = i;
    }

    public final void setInputFunctionType(int i) {
        this.inputFunctionType = i;
    }

    public final void setOutBitmap(Bitmap bitmap) {
        this.outBitmap = bitmap;
    }

    public final void setOutTextureHeight(int i) {
        this.outTextureHeight = i;
    }

    public final void setOutTextureId(int i) {
        this.outTextureId = i;
    }

    public final void setOutTextureWidth(int i) {
        this.outTextureWidth = i;
    }

    public final void setTextureType(int i) {
        this.textureType = i;
    }

    public String toString() {
        Integer num;
        Integer num2;
        Integer num3;
        StringBuilder sb = new StringBuilder("IpuBeautySourceInfo{textureType: ");
        sb.append(this.textureType);
        sb.append(", outTextureId: ");
        sb.append(this.outTextureId);
        sb.append(",  outTextureWidth: ");
        sb.append(this.outTextureWidth);
        sb.append(", outTextureHeight: ");
        sb.append(this.outTextureHeight);
        sb.append(", inTextureId: ");
        sb.append(this.inTextureId);
        sb.append(", inTextureWidth: ");
        sb.append(this.inTextureWidth);
        sb.append(", inTextureHeight: ");
        sb.append(this.inTextureHeight);
        sb.append(", inBitmap.width: ");
        Bitmap bitmap = this.inBitmap;
        Integer num4 = null;
        if (bitmap != null) {
            num = Integer.valueOf(bitmap.getWidth());
        } else {
            num = null;
        }
        sb.append(num);
        sb.append(", inBitmap.height: ");
        Bitmap bitmap2 = this.inBitmap;
        if (bitmap2 != null) {
            num2 = Integer.valueOf(bitmap2.getHeight());
        } else {
            num2 = null;
        }
        sb.append(num2);
        sb.append(", outBitmap.width: ");
        Bitmap bitmap3 = this.outBitmap;
        if (bitmap3 != null) {
            num3 = Integer.valueOf(bitmap3.getWidth());
        } else {
            num3 = null;
        }
        sb.append(num3);
        sb.append(", outBitmap.height: ");
        Bitmap bitmap4 = this.outBitmap;
        if (bitmap4 != null) {
            num4 = Integer.valueOf(bitmap4.getHeight());
        }
        sb.append(num4);
        sb.append(", inputFunctionType: ");
        return cic.a(sb, this.inputFunctionType, " }");
    }

    public IpuBeautySourceInfo(int i, int i2, int i3, int i4, int i5, int i6, int i7, Bitmap bitmap, Bitmap bitmap2, int i8) {
        this.textureType = i;
        this.outTextureId = i2;
        this.outTextureWidth = i3;
        this.outTextureHeight = i4;
        this.inTextureId = i5;
        this.inTextureWidth = i6;
        this.inTextureHeight = i7;
        this.inBitmap = bitmap;
        this.outBitmap = bitmap2;
        this.inputFunctionType = i8;
    }

    public /* synthetic */ IpuBeautySourceInfo(int i, int i2, int i3, int i4, int i5, int i6, int i7, Bitmap bitmap, Bitmap bitmap2, int i8, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this((i9 & 1) != 0 ? 0 : i, (i9 & 2) != 0 ? 0 : i2, (i9 & 4) != 0 ? -1 : i3, (i9 & 8) != 0 ? -1 : i4, (i9 & 16) != 0 ? 0 : i5, (i9 & 32) != 0 ? -1 : i6, (i9 & 64) != 0 ? -1 : i7, (i9 & 128) != 0 ? null : bitmap, (i9 & 256) != 0 ? null : bitmap2, (i9 & 512) != 0 ? 0 : i8);
    }
}
