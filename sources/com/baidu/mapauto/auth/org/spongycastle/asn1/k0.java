package com.baidu.mapauto.auth.org.spongycastle.asn1;

import com.baidu.mapauto.auth.b;
import com.baidu.mapauto.auth.org.spongycastle.util.encoders.c;
import com.baidu.mapauto.auth.org.spongycastle.util.encoders.d;
import com.baidu.mapauto.auth.org.spongycastle.util.encoders.e;
import com.oplus.aiunit.vision.mz4;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import java.io.ByteArrayOutputStream;

/* loaded from: classes.dex */
public final class k0 extends a {
    public k0(boolean z, int i, byte[] bArr) {
        super(z, i, bArr);
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.a, com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final void a(p pVar) {
        int i;
        if (this.f802a) {
            i = 96;
        } else {
            i = 64;
        }
        int i2 = this.b;
        byte[] bArr = this.c;
        pVar.a(i, i2);
        pVar.b(bArr.length);
        pVar.f831a.write(bArr);
    }

    public final String toString() {
        StringBuffer stringBuffer = new StringBuffer("[");
        if (this.f802a) {
            stringBuffer.append("CONSTRUCTED ");
        }
        stringBuffer.append("APPLICATION ");
        stringBuffer.append(Integer.toString(this.b));
        stringBuffer.append("]");
        if (this.c != null) {
            stringBuffer.append(" #");
            byte[] bArr = this.c;
            e eVar = d.f860a;
            int length = bArr.length;
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                eVar.getClass();
                for (int i = 0; i < 0 + length; i++) {
                    int i2 = bArr[i] & 255;
                    byteArrayOutputStream.write(eVar.f861a[i2 >>> 4]);
                    byteArrayOutputStream.write(eVar.f861a[i2 & 15]);
                }
                stringBuffer.append(com.baidu.mapauto.auth.org.spongycastle.util.d.a(byteArrayOutputStream.toByteArray()));
            } catch (Exception e) {
                throw new c(mz4.b(e, b.a("exception encoding Hex string: ")), e);
            }
        } else {
            stringBuffer.append(" #null");
        }
        stringBuffer.append(SysPerformanceCollector.APP_CPU_INFO_SEPARATOR);
        return stringBuffer.toString();
    }
}
