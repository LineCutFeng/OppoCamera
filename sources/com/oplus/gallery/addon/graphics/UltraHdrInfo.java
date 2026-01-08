package com.oplus.gallery.addon.graphics;

import android.os.Parcel;
import android.os.Parcelable;
import com.android.providers.downloads.Downloads;
import com.oplus.aiunit.vision.ij8;
import com.oplus.aiunit.vision.kj1;
import com.oplus.aiunit.vision.ym4;
import com.oplus.aiunit.vision.zd8;
import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import com.oplus.tbluniformeditor.plugins.ipufilter.data.Const;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: OplusImageHdrWrapper.kt */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b'\b\b\u0018\u0000 =2\u00020\u0001:\u0001>B[\u0012\u0006\u0010\u001e\u001a\u00020\u0012\u0012\u0006\u0010\u001f\u001a\u00020\u0012\u0012\u0006\u0010 \u001a\u00020\u0012\u0012\u0006\u0010!\u001a\u00020\u0012\u0012\u0006\u0010\"\u001a\u00020\u0012\u0012\u0006\u0010#\u001a\u00020\u0018\u0012\u0006\u0010$\u001a\u00020\u0018\u0012\u0006\u0010%\u001a\u00020\u0018\u0012\b\b\u0002\u0010&\u001a\u00020\u0006\u0012\b\b\u0002\u0010'\u001a\u00020\u0006¢\u0006\u0004\b:\u0010;B\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b:\u0010<J\u0006\u0010\u0003\u001a\u00020\u0002J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\b\u0010\n\u001a\u00020\u0006H\u0016J\u0013\u0010\r\u001a\u00020\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002J\b\u0010\u000e\u001a\u00020\u0006H\u0016J\u0006\u0010\u000f\u001a\u00020\u0006J\u0006\u0010\u0011\u001a\u00020\u0010J\t\u0010\u0013\u001a\u00020\u0012HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0012HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0012HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0012HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0012HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0018HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0018HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0018HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0006HÆ\u0003Jm\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u001e\u001a\u00020\u00122\b\b\u0002\u0010\u001f\u001a\u00020\u00122\b\b\u0002\u0010 \u001a\u00020\u00122\b\b\u0002\u0010!\u001a\u00020\u00122\b\b\u0002\u0010\"\u001a\u00020\u00122\b\b\u0002\u0010#\u001a\u00020\u00182\b\b\u0002\u0010$\u001a\u00020\u00182\b\b\u0002\u0010%\u001a\u00020\u00182\b\b\u0002\u0010&\u001a\u00020\u00062\b\b\u0002\u0010'\u001a\u00020\u0006HÆ\u0001J\t\u0010)\u001a\u00020\u0010HÖ\u0001R\u0017\u0010\u001e\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u001e\u0010*\u001a\u0004\b+\u0010,R\u0017\u0010\u001f\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u001f\u0010*\u001a\u0004\b-\u0010,R\u0017\u0010 \u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b \u0010*\u001a\u0004\b.\u0010,R\u0017\u0010!\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b!\u0010*\u001a\u0004\b/\u0010,R\u0017\u0010\"\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\"\u0010*\u001a\u0004\b0\u0010,R\u0017\u0010#\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\b#\u00101\u001a\u0004\b2\u00103R\u0017\u0010$\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\b$\u00101\u001a\u0004\b4\u00103R\u0017\u0010%\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\b%\u00101\u001a\u0004\b5\u00103R\u0017\u0010&\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b&\u00106\u001a\u0004\b7\u00108R\u0017\u0010'\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b'\u00106\u001a\u0004\b9\u00108¨\u0006?"}, d2 = {"Lcom/oplus/gallery/addon/graphics/UltraHdrInfo;", "Landroid/os/Parcelable;", "", "checkIsValid", "Landroid/os/Parcel;", "parcel", "", Downloads.Impl.COLUMN_FLAGS, "", "writeToParcel", "describeContents", "", "other", "equals", "hashCode", "size", "", "toDetailString", "", "component1", "component2", "component3", "component4", "component5", "", "component6", "component7", "component8", "component9", "component10", "ratioMin", "ratioMax", "gamma", "epsilonSdr", "epsilonHdr", "displayRatioSdr", "displayRatioHdr", "scale", "baseImageType", "type", "copy", "toString", "[F", "getRatioMin", "()[F", "getRatioMax", "getGamma", "getEpsilonSdr", "getEpsilonHdr", Const.IPU_FILTER_RANG_TYPE_DEFAULT, "getDisplayRatioSdr", "()F", "getDisplayRatioHdr", "getScale", "I", "getBaseImageType", "()I", "getType", "<init>", "([F[F[F[F[FFFFII)V", "(Landroid/os/Parcel;)V", "CREATOR", com.baidu.mapauto.auth.net.a.b, "libsysapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nOplusImageHdrWrapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OplusImageHdrWrapper.kt\ncom/oplus/gallery/addon/graphics/UltraHdrInfo\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,460:1\n12524#2,2:461\n*S KotlinDebug\n*F\n+ 1 OplusImageHdrWrapper.kt\ncom/oplus/gallery/addon/graphics/UltraHdrInfo\n*L\n239#1:461,2\n*E\n"})
/* loaded from: classes6.dex */
public final class UltraHdrInfo implements Parcelable {
    public static final a CREATOR = new a();
    public static final float FLOAT_FACTOR = 0.001f;
    private final int baseImageType;
    private final float displayRatioHdr;
    private final float displayRatioSdr;
    private final float[] epsilonHdr;
    private final float[] epsilonSdr;
    private final float[] gamma;
    private final float[] ratioMax;
    private final float[] ratioMin;
    private final float scale;
    private final int type;

    /* compiled from: OplusImageHdrWrapper.kt */
    /* loaded from: classes6.dex */
    public static final class a implements Parcelable.Creator<UltraHdrInfo> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final UltraHdrInfo createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new UltraHdrInfo(parcel);
        }

        /* Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final UltraHdrInfo[] newArray(int i) {
            return new UltraHdrInfo[i];
        }
    }

    public UltraHdrInfo(float[] fArr, float[] fArr2, float[] fArr3, float[] fArr4, float[] fArr5, float f, float f2, float f3, int i, int i2) {
        Intrinsics.checkNotNullParameter(fArr, "ratioMin");
        Intrinsics.checkNotNullParameter(fArr2, "ratioMax");
        Intrinsics.checkNotNullParameter(fArr3, "gamma");
        Intrinsics.checkNotNullParameter(fArr4, "epsilonSdr");
        Intrinsics.checkNotNullParameter(fArr5, "epsilonHdr");
        this.ratioMin = fArr;
        this.ratioMax = fArr2;
        this.gamma = fArr3;
        this.epsilonSdr = fArr4;
        this.epsilonHdr = fArr5;
        this.displayRatioSdr = f;
        this.displayRatioHdr = f2;
        this.scale = f3;
        this.baseImageType = i;
        this.type = i2;
    }

    public static /* synthetic */ UltraHdrInfo copy$default(UltraHdrInfo ultraHdrInfo, float[] fArr, float[] fArr2, float[] fArr3, float[] fArr4, float[] fArr5, float f, float f2, float f3, int i, int i2, int i3, Object obj) {
        float[] fArr6;
        float[] fArr7;
        float[] fArr8;
        float[] fArr9;
        float[] fArr10;
        float f4;
        float f5;
        float f6;
        int i4;
        int i5;
        if ((i3 & 1) != 0) {
            fArr6 = ultraHdrInfo.ratioMin;
        } else {
            fArr6 = fArr;
        }
        if ((i3 & 2) != 0) {
            fArr7 = ultraHdrInfo.ratioMax;
        } else {
            fArr7 = fArr2;
        }
        if ((i3 & 4) != 0) {
            fArr8 = ultraHdrInfo.gamma;
        } else {
            fArr8 = fArr3;
        }
        if ((i3 & 8) != 0) {
            fArr9 = ultraHdrInfo.epsilonSdr;
        } else {
            fArr9 = fArr4;
        }
        if ((i3 & 16) != 0) {
            fArr10 = ultraHdrInfo.epsilonHdr;
        } else {
            fArr10 = fArr5;
        }
        if ((i3 & 32) != 0) {
            f4 = ultraHdrInfo.displayRatioSdr;
        } else {
            f4 = f;
        }
        if ((i3 & 64) != 0) {
            f5 = ultraHdrInfo.displayRatioHdr;
        } else {
            f5 = f2;
        }
        if ((i3 & 128) != 0) {
            f6 = ultraHdrInfo.scale;
        } else {
            f6 = f3;
        }
        if ((i3 & 256) != 0) {
            i4 = ultraHdrInfo.baseImageType;
        } else {
            i4 = i;
        }
        if ((i3 & 512) != 0) {
            i5 = ultraHdrInfo.type;
        } else {
            i5 = i2;
        }
        return ultraHdrInfo.copy(fArr6, fArr7, fArr8, fArr9, fArr10, f4, f5, f6, i4, i5);
    }

    public final boolean checkIsValid() {
        boolean z;
        boolean z2;
        boolean z3;
        float f = this.displayRatioSdr;
        UltraHdrInfo ultraHdrInfo = a.f13293a;
        if (Math.abs(f - 1.0f) < 0.001f) {
            z = true;
        } else {
            z = false;
        }
        if (!z || this.displayRatioHdr < 1.0f) {
            return false;
        }
        float[] fArr = this.ratioMax;
        int length = fArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                z2 = false;
                break;
            }
            if (fArr[i] < 1.0f) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3) {
                z2 = true;
                break;
            }
            i++;
        }
        if (z2) {
            return false;
        }
        return true;
    }

    public final float[] component1() {
        return this.ratioMin;
    }

    public final int component10() {
        return this.type;
    }

    public final float[] component2() {
        return this.ratioMax;
    }

    public final float[] component3() {
        return this.gamma;
    }

    public final float[] component4() {
        return this.epsilonSdr;
    }

    public final float[] component5() {
        return this.epsilonHdr;
    }

    public final float component6() {
        return this.displayRatioSdr;
    }

    public final float component7() {
        return this.displayRatioHdr;
    }

    public final float component8() {
        return this.scale;
    }

    public final int component9() {
        return this.baseImageType;
    }

    public final UltraHdrInfo copy(float[] fArr, float[] fArr2, float[] fArr3, float[] fArr4, float[] fArr5, float f, float f2, float f3, int i, int i2) {
        Intrinsics.checkNotNullParameter(fArr, "ratioMin");
        Intrinsics.checkNotNullParameter(fArr2, "ratioMax");
        Intrinsics.checkNotNullParameter(fArr3, "gamma");
        Intrinsics.checkNotNullParameter(fArr4, "epsilonSdr");
        Intrinsics.checkNotNullParameter(fArr5, "epsilonHdr");
        return new UltraHdrInfo(fArr, fArr2, fArr3, fArr4, fArr5, f, f2, f3, i, i2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // java.lang.Object
    public boolean equals(Object obj) {
        Class<?> cls;
        boolean z;
        boolean z2;
        boolean z3;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(UltraHdrInfo.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.oplus.gallery.addon.graphics.UltraHdrInfo");
        UltraHdrInfo ultraHdrInfo = (UltraHdrInfo) obj;
        if (!Arrays.equals(this.ratioMin, ultraHdrInfo.ratioMin) || !Arrays.equals(this.ratioMax, ultraHdrInfo.ratioMax) || !Arrays.equals(this.gamma, ultraHdrInfo.gamma) || !Arrays.equals(this.epsilonSdr, ultraHdrInfo.epsilonSdr) || !Arrays.equals(this.epsilonHdr, ultraHdrInfo.epsilonHdr)) {
            return false;
        }
        if (this.displayRatioSdr == ultraHdrInfo.displayRatioSdr) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            return false;
        }
        if (this.displayRatioHdr == ultraHdrInfo.displayRatioHdr) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            return false;
        }
        if (this.scale == ultraHdrInfo.scale) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3 && this.baseImageType == ultraHdrInfo.baseImageType && this.type == ultraHdrInfo.type) {
            return true;
        }
        return false;
    }

    public final int getBaseImageType() {
        return this.baseImageType;
    }

    public final float getDisplayRatioHdr() {
        return this.displayRatioHdr;
    }

    public final float getDisplayRatioSdr() {
        return this.displayRatioSdr;
    }

    public final float[] getEpsilonHdr() {
        return this.epsilonHdr;
    }

    public final float[] getEpsilonSdr() {
        return this.epsilonSdr;
    }

    public final float[] getGamma() {
        return this.gamma;
    }

    public final float[] getRatioMax() {
        return this.ratioMax;
    }

    public final float[] getRatioMin() {
        return this.ratioMin;
    }

    public final float getScale() {
        return this.scale;
    }

    public final int getType() {
        return this.type;
    }

    @Override // java.lang.Object
    public int hashCode() {
        return ((ym4.a(this.scale, ym4.a(this.displayRatioHdr, ym4.a(this.displayRatioSdr, ij8.a(this.epsilonHdr, ij8.a(this.epsilonSdr, ij8.a(this.gamma, ij8.a(this.ratioMax, Arrays.hashCode(this.ratioMin) * 31, 31), 31), 31), 31), 31), 31), 31) + this.baseImageType) * 31) + this.type;
    }

    public final int size() {
        return (this.epsilonSdr.length * 4) + (this.gamma.length * 4) + (this.ratioMax.length * 4) + (this.ratioMin.length * 4) + this.epsilonHdr.length + 4 + 4 + 4 + 4 + 4;
    }

    public final String toDetailString() {
        StringBuilder sb = new StringBuilder();
        sb.append("UltraHdrInfo:");
        Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
        sb.append('\n');
        Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
        StringBuilder sb2 = new StringBuilder("ratioMin:");
        String arrays = Arrays.toString(this.ratioMin);
        Intrinsics.checkNotNullExpressionValue(arrays, "toString(...)");
        sb2.append(arrays);
        sb.append(sb2.toString());
        Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
        sb.append('\n');
        Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
        StringBuilder sb3 = new StringBuilder("ratioMax:");
        String arrays2 = Arrays.toString(this.ratioMax);
        Intrinsics.checkNotNullExpressionValue(arrays2, "toString(...)");
        sb3.append(arrays2);
        sb3.append(FileHighlighter.PARAMS_DIVIDER);
        sb.append(sb3.toString());
        Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
        sb.append('\n');
        Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
        StringBuilder sb4 = new StringBuilder("gamma:");
        String arrays3 = Arrays.toString(this.gamma);
        Intrinsics.checkNotNullExpressionValue(arrays3, "toString(...)");
        sb4.append(arrays3);
        sb4.append(FileHighlighter.PARAMS_DIVIDER);
        sb.append(sb4.toString());
        Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
        sb.append('\n');
        Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
        StringBuilder sb5 = new StringBuilder("epsilonSdr:");
        String arrays4 = Arrays.toString(this.epsilonSdr);
        Intrinsics.checkNotNullExpressionValue(arrays4, "toString(...)");
        sb5.append(arrays4);
        sb5.append(FileHighlighter.PARAMS_DIVIDER);
        sb.append(sb5.toString());
        Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
        sb.append('\n');
        Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
        StringBuilder sb6 = new StringBuilder("epsilonHdr:");
        String arrays5 = Arrays.toString(this.epsilonHdr);
        Intrinsics.checkNotNullExpressionValue(arrays5, "toString(...)");
        sb6.append(arrays5);
        sb6.append(FileHighlighter.PARAMS_DIVIDER);
        sb.append(sb6.toString());
        Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
        sb.append('\n');
        Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
        sb.append("displayRatioSdr:" + this.displayRatioSdr + FileHighlighter.PARAMS_DIVIDER);
        sb.append("displayRatioHdr:" + this.displayRatioHdr + FileHighlighter.PARAMS_DIVIDER);
        sb.append("scale:" + this.scale + FileHighlighter.PARAMS_DIVIDER);
        sb.append("baseImageType:" + this.baseImageType + FileHighlighter.PARAMS_DIVIDER);
        sb.append("type:" + this.type + FileHighlighter.PARAMS_DIVIDER);
        String sb7 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb7, "toString(...)");
        return sb7;
    }

    @Override // java.lang.Object
    public String toString() {
        StringBuilder sb = new StringBuilder("UltraHdrInfo(ratioMin=");
        zd8.a(this.ratioMin, sb, ", ratioMax=");
        zd8.a(this.ratioMax, sb, ", gamma=");
        zd8.a(this.gamma, sb, ", epsilonSdr=");
        zd8.a(this.epsilonSdr, sb, ", epsilonHdr=");
        zd8.a(this.epsilonHdr, sb, ", displayRatioSdr=");
        sb.append(this.displayRatioSdr);
        sb.append(", displayRatioHdr=");
        sb.append(this.displayRatioHdr);
        sb.append(", scale=");
        sb.append(this.scale);
        sb.append(", baseImageType=");
        sb.append(this.baseImageType);
        sb.append(", type=");
        return kj1.a(sb, this.type, ')');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeFloatArray(this.ratioMin);
        parcel.writeFloatArray(this.ratioMax);
        parcel.writeFloatArray(this.gamma);
        parcel.writeFloatArray(this.epsilonSdr);
        parcel.writeFloatArray(this.epsilonHdr);
        parcel.writeFloat(this.displayRatioSdr);
        parcel.writeFloat(this.displayRatioHdr);
        parcel.writeFloat(this.scale);
        parcel.writeInt(this.baseImageType);
        parcel.writeInt(this.type);
    }

    public /* synthetic */ UltraHdrInfo(float[] fArr, float[] fArr2, float[] fArr3, float[] fArr4, float[] fArr5, float f, float f2, float f3, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(fArr, fArr2, fArr3, fArr4, fArr5, f, f2, f3, (i3 & 256) != 0 ? 0 : i, (i3 & 512) != 0 ? 0 : i2);
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public UltraHdrInfo(android.os.Parcel r14) {
        /*
            r13 = this;
            java.lang.String r0 = "parcel"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
            float[] r0 = r14.createFloatArray()
            r1 = 0
            if (r0 != 0) goto L_0x000e
            float[] r0 = new float[r1]
        L_0x000e:
            r3 = r0
            float[] r0 = r14.createFloatArray()
            if (r0 != 0) goto L_0x0017
            float[] r0 = new float[r1]
        L_0x0017:
            r4 = r0
            float[] r0 = r14.createFloatArray()
            if (r0 != 0) goto L_0x0020
            float[] r0 = new float[r1]
        L_0x0020:
            r5 = r0
            float[] r0 = r14.createFloatArray()
            if (r0 != 0) goto L_0x0029
            float[] r0 = new float[r1]
        L_0x0029:
            r6 = r0
            float[] r0 = r14.createFloatArray()
            if (r0 != 0) goto L_0x0032
            float[] r0 = new float[r1]
        L_0x0032:
            r7 = r0
            float r8 = r14.readFloat()
            float r9 = r14.readFloat()
            float r10 = r14.readFloat()
            int r11 = r14.readInt()
            int r12 = r14.readInt()
            r2 = r13
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.addon.graphics.UltraHdrInfo.<init>(android.os.Parcel):void");
    }
}
