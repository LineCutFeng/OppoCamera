package com.oplus.aiunit.vision;

import android.content.Context;
import android.util.Log;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Formatter;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* compiled from: ScreenAdaptUtil.kt */
/* loaded from: classes11.dex */
public class yfj implements bxk, pae, ago {

    /* renamed from: a  reason: collision with root package name */
    public static final yfj f12543a = new yfj();
    public static Context b;

    public static String p(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        Formatter formatter = new Formatter(sb);
        for (byte b2 : bArr) {
            formatter.format("%02x", Byte.valueOf(b2));
        }
        return sb.toString();
    }

    public static String q(byte[] bArr) {
        try {
            MessageDigest instance = MessageDigest.getInstance(MessageDigestAlgorithms.MD5);
            instance.update(bArr);
            return r(instance.digest());
        } catch (NoSuchAlgorithmException e) {
            el3.b("MD5Utils", "calcMd5 fail, " + e.getMessage());
            return "";
        }
    }

    public static String r(byte[] bArr) {
        StringBuilder sb = new StringBuilder("");
        for (byte b2 : bArr) {
            int i = b2;
            if (b2 < 0) {
                i = b2 + 256;
            }
            if (i < 16) {
                sb.append("0");
            }
            sb.append(Integer.toHexString(i == 1 ? 1 : 0));
        }
        return sb.toString();
    }

    public static Context s() {
        return b;
    }

    @JvmStatic
    public static int t(int i, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return (int) ((((float) ydn.i(1.0f, (int) ((((float) i) / context.getResources().getDisplayMetrics().density) + 0.5f))) * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static byte[] u(String str) {
        int length = str.length();
        byte[] bArr = new byte[length / 2];
        for (int i = 0; i < length; i += 2) {
            bArr[i / 2] = (byte) (Character.digit(str.charAt(i + 1), 16) + (Character.digit(str.charAt(i), 16) << 4));
        }
        return bArr;
    }

    @JvmStatic
    public static boolean v(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (((int) ((((float) 600) * context.getResources().getDisplayMetrics().density) + 0.5f)) < context.getResources().getDisplayMetrics().widthPixels) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.ago
    public void a(String str, int i) {
        Log.i("NLogWriter", "loganProtocolStatus: " + str + "," + i);
    }

    @Override // com.oplus.aiunit.vision.bxk
    public void c(bpi bpi) {
        Intrinsics.checkNotNullParameter(bpi, "reply");
        bpi.e();
    }

    @Override // com.oplus.aiunit.vision.bxk
    public void d(zmh zmh) {
        Intrinsics.checkNotNullParameter(zmh, "reply");
        zmh.b("reply.failure.busy");
    }

    @Override // com.oplus.aiunit.vision.pae
    public void e(int i) {
        bm9.a("onLoadingError ", i, "OnLoadingListenerImpl", null);
    }

    @Override // com.oplus.aiunit.vision.bxk
    public void f(z6l z6l) {
        Intrinsics.checkNotNullParameter(z6l, "reply");
        z6l.b("reply.failure.busy");
    }

    @Override // com.oplus.aiunit.vision.bxk
    public void g(gpi gpi) {
        Intrinsics.checkNotNullParameter(gpi, "reply");
        gpi.e();
    }

    @Override // com.oplus.aiunit.vision.bxk
    public void h(jcl jcl) {
        Intrinsics.checkNotNullParameter(jcl, "reply");
        jcl.e();
    }

    @Override // com.oplus.aiunit.vision.bxk
    public void i(oki oki) {
        Intrinsics.checkNotNullParameter(oki, "reply");
        oki.e();
    }

    @Override // com.oplus.aiunit.vision.bxk
    public void l(fnh fnh) {
        Intrinsics.checkNotNullParameter(fnh, "reply");
        fnh.b("reply.failure.busy");
    }

    @Override // com.oplus.aiunit.vision.bxk
    public void m(c4n c4n) {
        Intrinsics.checkNotNullParameter(c4n, "reply");
        c4n.e();
    }

    @Override // com.oplus.aiunit.vision.bxk
    public void n(bnh bnh) {
        Intrinsics.checkNotNullParameter(bnh, "reply");
        bnh.b("reply.failure.busy");
    }

    @Override // com.oplus.aiunit.vision.bxk
    public void a(u22 u22) {
        Intrinsics.checkNotNullParameter(u22, "reply");
        u22.b("reply.failure.busy");
    }

    @Override // com.oplus.aiunit.vision.pae
    public void o(Object obj) {
    }

    @Override // com.oplus.aiunit.vision.pae
    public void b(int i, Object obj) {
    }

    @Override // com.oplus.aiunit.vision.bxk
    public void k(int i, int i2) {
    }
}
