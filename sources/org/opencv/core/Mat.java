package org.opencv.core;

import androidx.webkit.ProxyConfig;
import com.oplus.aiunit.vision.bic;
import com.oplus.aiunit.vision.c25;
import com.oplus.aiunit.vision.cic;
import com.oplus.aiunit.vision.hbd;
import com.oplus.aiunit.vision.wdo;
import java.nio.ByteBuffer;

/* loaded from: classes3.dex */
public class Mat {

    /* renamed from: a  reason: collision with root package name */
    public final long f16381a;

    public Mat() {
        this.f16381a = n_Mat();
    }

    private static native void locateROI_0(long j, double[] dArr, double[] dArr2);

    private static native String nDump(long j);

    private static native double[] nGet(long j, int i, int i2);

    private static native int nGetB(long j, int i, int i2, int i3, byte[] bArr);

    private static native int nGetBIdx(long j, int[] iArr, int i, byte[] bArr);

    private static native int nGetD(long j, int i, int i2, int i3, double[] dArr);

    private static native int nGetDIdx(long j, int[] iArr, int i, double[] dArr);

    private static native int nGetF(long j, int i, int i2, int i3, float[] fArr);

    private static native int nGetFIdx(long j, int[] iArr, int i, float[] fArr);

    private static native int nGetI(long j, int i, int i2, int i3, int[] iArr);

    private static native int nGetIIdx(long j, int[] iArr, int i, int[] iArr2);

    private static native double[] nGetIdx(long j, int[] iArr);

    private static native int nGetS(long j, int i, int i2, int i3, short[] sArr);

    private static native int nGetSIdx(long j, int[] iArr, int i, short[] sArr);

    private static native int nPutB(long j, int i, int i2, int i3, byte[] bArr);

    private static native int nPutBIdx(long j, int[] iArr, int i, byte[] bArr);

    private static native int nPutBwIdxOffset(long j, int[] iArr, int i, int i2, byte[] bArr);

    private static native int nPutBwOffset(long j, int i, int i2, int i3, int i4, byte[] bArr);

    private static native int nPutD(long j, int i, int i2, int i3, double[] dArr);

    private static native int nPutDIdx(long j, int[] iArr, int i, double[] dArr);

    private static native int nPutF(long j, int i, int i2, int i3, float[] fArr);

    private static native int nPutFIdx(long j, int[] iArr, int i, float[] fArr);

    private static native int nPutI(long j, int i, int i2, int i3, int[] iArr);

    private static native int nPutIIdx(long j, int[] iArr, int i, int[] iArr2);

    private static native int nPutS(long j, int i, int i2, int i3, short[] sArr);

    private static native int nPutSIdx(long j, int[] iArr, int i, short[] sArr);

    private static native long n_Mat();

    private static native long n_Mat(double d, double d2, int i);

    private static native long n_Mat(double d, double d2, int i, double d3, double d4, double d5, double d6);

    private static native long n_Mat(int i, int i2, int i3);

    private static native long n_Mat(int i, int i2, int i3, double d, double d2, double d3, double d4);

    private static native long n_Mat(int i, int i2, int i3, ByteBuffer byteBuffer);

    private static native long n_Mat(int i, int i2, int i3, ByteBuffer byteBuffer, long j);

    private static native long n_Mat(int i, int[] iArr, int i2);

    private static native long n_Mat(int i, int[] iArr, int i2, double d, double d2, double d3, double d4);

    private static native long n_Mat(long j, int i, int i2);

    private static native long n_Mat(long j, int i, int i2, int i3, int i4);

    private static native long n_Mat(long j, Range[] rangeArr);

    private static native long n_adjustROI(long j, int i, int i2, int i3, int i4);

    private static native void n_assignTo(long j, long j2);

    private static native void n_assignTo(long j, long j2, int i);

    private static native int n_channels(long j);

    private static native int n_checkVector(long j, int i);

    private static native int n_checkVector(long j, int i, int i2);

    private static native int n_checkVector(long j, int i, int i2, boolean z);

    private static native long n_clone(long j);

    private static native long n_col(long j, int i);

    private static native long n_colRange(long j, int i, int i2);

    private static native int n_cols(long j);

    private static native void n_convertTo(long j, long j2, int i);

    private static native void n_convertTo(long j, long j2, int i, double d);

    private static native void n_convertTo(long j, long j2, int i, double d, double d2);

    private static native void n_copySize(long j, long j2);

    private static native void n_copyTo(long j, long j2);

    private static native void n_copyTo(long j, long j2, long j3);

    private static native void n_create(long j, double d, double d2, int i);

    private static native void n_create(long j, int i, int i2, int i3);

    private static native void n_create(long j, int i, int[] iArr, int i2);

    private static native long n_cross(long j, long j2);

    private static native long n_dataAddr(long j);

    private static native void n_delete(long j);

    private static native int n_depth(long j);

    private static native long n_diag(long j);

    private static native long n_diag(long j, int i);

    private static native int n_dims(long j);

    private static native double n_dot(long j, long j2);

    private static native long n_elemSize(long j);

    private static native long n_elemSize1(long j);

    private static native boolean n_empty(long j);

    private static native long n_eye(double d, double d2, int i);

    private static native long n_eye(int i, int i2, int i3);

    private static native long n_inv(long j);

    private static native long n_inv(long j, int i);

    private static native boolean n_isContinuous(long j);

    private static native boolean n_isSubmatrix(long j);

    private static native long n_mul(long j, long j2);

    private static native long n_mul(long j, long j2, double d);

    private static native long n_ones(double d, double d2, int i);

    private static native long n_ones(int i, int i2, int i3);

    private static native long n_ones(int i, int[] iArr, int i2);

    private static native void n_push_back(long j, long j2);

    private static native void n_release(long j);

    private static native long n_reshape(long j, int i);

    private static native long n_reshape(long j, int i, int i2);

    private static native long n_reshape_1(long j, int i, int i2, int[] iArr);

    private static native long n_row(long j, int i);

    private static native long n_rowRange(long j, int i, int i2);

    private static native int n_rows(long j);

    private static native long n_setTo(long j, double d, double d2, double d3, double d4);

    private static native long n_setTo(long j, double d, double d2, double d3, double d4, long j2);

    private static native long n_setTo(long j, long j2);

    private static native long n_setTo(long j, long j2, long j3);

    private static native double[] n_size(long j);

    private static native int n_size_i(long j, int i);

    private static native long n_step1(long j);

    private static native long n_step1(long j, int i);

    private static native long n_submat(long j, int i, int i2, int i3, int i4);

    private static native long n_submat_ranges(long j, Range[] rangeArr);

    private static native long n_submat_rr(long j, int i, int i2, int i3, int i4);

    private static native long n_t(long j);

    private static native long n_total(long j);

    private static native int n_type(long j);

    private static native long n_zeros(double d, double d2, int i);

    private static native long n_zeros(int i, int i2, int i3);

    private static native long n_zeros(int i, int[] iArr, int i2);

    public final int a() {
        return n_channels(this.f16381a);
    }

    public final int b() {
        return n_cols(this.f16381a);
    }

    public final void c(Mat mat, int i, double d, double d2) {
        n_convertTo(this.f16381a, mat.f16381a, i, d, d2);
    }

    public final Object clone() {
        return new Mat(n_clone(this.f16381a));
    }

    public final void d(byte[] bArr) {
        int m = m();
        int length = bArr.length;
        int i = c25.f2623a;
        if (length % ((m >> 3) + 1) == 0) {
            int i2 = m & 7;
            if (i2 == 0 || i2 == 1) {
                nGetB(this.f16381a, 0, 0, bArr.length, bArr);
                return;
            }
            throw new UnsupportedOperationException(bic.a("Mat data type is not compatible: ", m));
        }
        throw new UnsupportedOperationException("Provided data element number (" + bArr.length + ") should be multiple of the Mat channels count (" + ((m >> 3) + 1) + ")");
    }

    public final void e(double[] dArr) {
        int m = m();
        int length = dArr.length;
        int i = c25.f2623a;
        if (length % ((m >> 3) + 1) != 0) {
            throw new UnsupportedOperationException("Provided data element number (" + dArr.length + ") should be multiple of the Mat channels count (" + ((m >> 3) + 1) + ")");
        } else if ((m & 7) == 6) {
            nGetD(this.f16381a, 0, 0, dArr.length, dArr);
        } else {
            throw new UnsupportedOperationException(bic.a("Mat data type is not compatible: ", m));
        }
    }

    public final void f(float[] fArr) {
        int m = m();
        int length = fArr.length;
        int i = c25.f2623a;
        if (length % ((m >> 3) + 1) != 0) {
            throw new UnsupportedOperationException("Provided data element number (" + fArr.length + ") should be multiple of the Mat channels count (" + ((m >> 3) + 1) + ")");
        } else if ((m & 7) == 5) {
            nGetF(this.f16381a, 0, 0, fArr.length, fArr);
        } else {
            throw new UnsupportedOperationException(bic.a("Mat data type is not compatible: ", m));
        }
    }

    public final void finalize() {
        n_delete(this.f16381a);
        super.finalize();
    }

    public final void g(int[] iArr) {
        int m = m();
        int length = iArr.length;
        int i = c25.f2623a;
        if (length % ((m >> 3) + 1) != 0) {
            throw new UnsupportedOperationException("Provided data element number (" + iArr.length + ") should be multiple of the Mat channels count (" + ((m >> 3) + 1) + ")");
        } else if ((m & 7) == 4) {
            nGetI(this.f16381a, 0, 0, iArr.length, iArr);
        } else {
            throw new UnsupportedOperationException(bic.a("Mat data type is not compatible: ", m));
        }
    }

    public final void h(short[] sArr) {
        int m = m();
        int length = sArr.length;
        int i = c25.f2623a;
        if (length % ((m >> 3) + 1) == 0) {
            int i2 = m & 7;
            if (i2 == 2 || i2 == 3) {
                nGetS(this.f16381a, 0, 0, sArr.length, sArr);
                return;
            }
            throw new UnsupportedOperationException(bic.a("Mat data type is not compatible: ", m));
        }
        throw new UnsupportedOperationException("Provided data element number (" + sArr.length + ") should be multiple of the Mat channels count (" + ((m >> 3) + 1) + ")");
    }

    public final void i(int[] iArr) {
        int m = m();
        int length = iArr.length;
        int i = c25.f2623a;
        if (length % ((m >> 3) + 1) != 0) {
            throw new UnsupportedOperationException("Provided data element number (" + iArr.length + ") should be multiple of the Mat channels count (" + ((m >> 3) + 1) + ")");
        } else if ((m & 7) == 4) {
            nPutI(this.f16381a, 0, 0, iArr.length, iArr);
        } else {
            throw new UnsupportedOperationException(bic.a("Mat data type is not compatible: ", m));
        }
    }

    public final void j() {
        n_release(this.f16381a);
    }

    public final int k() {
        return n_rows(this.f16381a);
    }

    public final long l() {
        return n_total(this.f16381a);
    }

    public final int m() {
        return n_type(this.f16381a);
    }

    public final String toString() {
        String str;
        String str2;
        StringBuilder sb;
        long j = this.f16381a;
        if (n_dims(j) > 0) {
            str = "";
        } else {
            str = "-1*-1*";
        }
        for (int i = 0; i < n_dims(j); i++) {
            str = cic.a(wdo.a(str), n_size_i(j, i), ProxyConfig.MATCH_ALL_SCHEMES);
        }
        StringBuilder b = hbd.b("Mat [ ", str);
        int m = m();
        int i2 = c25.f2623a;
        switch (m & 7) {
            case 0:
                str2 = "CV_8U";
                break;
            case 1:
                str2 = "CV_8S";
                break;
            case 2:
                str2 = "CV_16U";
                break;
            case 3:
                str2 = "CV_16S";
                break;
            case 4:
                str2 = "CV_32S";
                break;
            case 5:
                str2 = "CV_32F";
                break;
            case 6:
                str2 = "CV_64F";
                break;
            case 7:
                str2 = "CV_16F";
                break;
            default:
                throw new UnsupportedOperationException(bic.a("Unsupported CvType value: ", m));
        }
        int i3 = (m >> 3) + 1;
        if (i3 <= 4) {
            sb = new StringBuilder();
            sb.append(str2);
            sb.append("C");
            sb.append(i3);
        } else {
            sb = new StringBuilder();
            sb.append(str2);
            sb.append("C(");
            sb.append(i3);
            sb.append(")");
        }
        b.append(sb.toString());
        b.append(", isCont=");
        b.append(n_isContinuous(j));
        b.append(", isSubmat=");
        b.append(n_isSubmatrix(j));
        b.append(", nativeObj=0x");
        b.append(Long.toHexString(j));
        b.append(", dataAddr=0x");
        b.append(Long.toHexString(n_dataAddr(j)));
        b.append(" ]");
        return b.toString();
    }

    public Mat(int i, int i2) {
        this.f16381a = n_Mat(i, 1, i2);
    }

    public Mat(long j) {
        if (j != 0) {
            this.f16381a = j;
            return;
        }
        throw new UnsupportedOperationException("Native object address is NULL");
    }
}
