package com.oplus.aiunit.vision;

import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import java.math.BigInteger;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.ECPublicKeySpec;
import java.security.spec.InvalidKeySpecException;
import java.util.Objects;

/* compiled from: EllipticCurvePoint.java */
/* loaded from: classes.dex */
public final class y57 {

    /* renamed from: a  reason: collision with root package name */
    public final ECPoint f12412a;
    public final ECParameterSpec b;

    public y57(ECParameterSpec eCParameterSpec, ECPoint eCPoint) {
        this.f12412a = eCPoint;
        this.b = eCParameterSpec;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:27:0x00aa, code lost:
        if (r14.pow(3).add(r0.getA().multiply(r14)).add(r0.getB()).mod(r4).compareTo(r2.pow(2).mod(r4)) == 0) goto L_0x00ac;
     */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x00b1  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.oplus.aiunit.vision.y57 a(java.security.spec.ECParameterSpec r13, byte[] r14) {
        /*
        // Method dump skipped, instructions count: 487
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.y57.a(java.security.spec.ECParameterSpec, byte[]):com.oplus.aiunit.vision.y57");
    }

    public static byte[] c(BigInteger bigInteger, int i) {
        byte[] byteArray = bigInteger.toByteArray();
        if (byteArray.length == i) {
            return byteArray;
        }
        byte[] bArr = new byte[i];
        int length = byteArray.length - i;
        int i2 = 0;
        int max = Math.max(length, 0);
        if (length <= 0) {
            i2 = -length;
        }
        System.arraycopy(byteArray, max, bArr, i2, Math.min(byteArray.length, i));
        return bArr;
    }

    public final ECPublicKey b() {
        try {
            return (ECPublicKey) KeyFactory.getInstance("EC").generatePublic(new ECPublicKeySpec(this.f12412a, this.b));
        } catch (NoSuchAlgorithmException e) {
            throw new InvalidKeySpecException(e);
        }
    }

    public final boolean equals(Object obj) {
        boolean z;
        if (this == obj) {
            return true;
        }
        if (obj instanceof y57) {
            y57 y57 = (y57) obj;
            ECParameterSpec eCParameterSpec = y57.b;
            ECParameterSpec eCParameterSpec2 = this.b;
            if (!eCParameterSpec2.getGenerator().equals(eCParameterSpec.getGenerator()) || !eCParameterSpec2.getOrder().equals(eCParameterSpec.getOrder()) || eCParameterSpec2.getCofactor() != eCParameterSpec.getCofactor() || !eCParameterSpec2.getCurve().equals(eCParameterSpec.getCurve())) {
                z = false;
            } else {
                z = true;
            }
            if (z && this.f12412a.equals(y57.f12412a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f12412a, this.b);
    }

    public final String toString() {
        boolean z;
        ECPoint eCPoint = ECPoint.POINT_INFINITY;
        ECPoint eCPoint2 = this.f12412a;
        if (eCPoint2 == eCPoint) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return "INF";
        }
        StringBuffer stringBuffer = new StringBuffer("(");
        ECParameterSpec eCParameterSpec = this.b;
        stringBuffer.append(yfj.p(c(eCPoint2.getAffineX(), (eCParameterSpec.getCurve().getField().getFieldSize() + 7) / 8)));
        stringBuffer.append(FileHighlighter.PARAMS_DIVIDER);
        stringBuffer.append(yfj.p(c(eCPoint2.getAffineY(), (eCParameterSpec.getCurve().getField().getFieldSize() + 7) / 8)));
        stringBuffer.append(')');
        return stringBuffer.toString();
    }
}
