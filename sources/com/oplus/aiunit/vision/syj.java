package com.oplus.aiunit.vision;

import com.heytap.env.TestEnv;
import com.heytap.httpdns.env.ApiEnv;
import com.heytap.httpdns.env.WhiteHttpPolicy;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: ServerConstants.kt */
/* loaded from: classes6.dex */
public final class syj {

    /* renamed from: a  reason: collision with root package name */
    public static final String f10138a = jl7.a();

    static {
        ArrayList arrayList = new ArrayList();
        for (Object obj : hma.q()) {
            if (!StringsKt.isBlank((String) obj)) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            WhiteHttpPolicy.INSTANCE.add(StringsKt__StringsJVMKt.replace$default((String) it.next(), "http://", "", false, 4, (Object) null));
        }
        if (!StringsKt.isBlank(jl7.a())) {
            WhiteHttpPolicy.INSTANCE.add(StringsKt__StringsJVMKt.replace$default(jl7.a(), "http://", "", false, 4, (Object) null));
        }
        try {
            WhiteHttpPolicy whiteHttpPolicy = WhiteHttpPolicy.INSTANCE;
            String tapHttpDnsHostTest = TestEnv.tapHttpDnsHostTest();
            Intrinsics.checkNotNullExpressionValue(tapHttpDnsHostTest, "com.heytap.env.TestEnv.tapHttpDnsHostTest()");
            whiteHttpPolicy.add(StringsKt__StringsJVMKt.replace$default(tapHttpDnsHostTest, "http://", "", false, 4, (Object) null));
            String tapHttpDnsHostDev = TestEnv.tapHttpDnsHostDev();
            Intrinsics.checkNotNullExpressionValue(tapHttpDnsHostDev, "com.heytap.env.TestEnv.tapHttpDnsHostDev()");
            whiteHttpPolicy.add(StringsKt__StringsJVMKt.replace$default(tapHttpDnsHostDev, "http://", "", false, 4, (Object) null));
        } catch (Throwable unused) {
        }
    }

    public static String a(wb7 wb7) {
        Intrinsics.checkNotNullParameter(wb7, "env");
        if (ryj.d[wb7.a().ordinal()] != 1) {
            return jl7.a();
        }
        String tapHttpExtDnsHost = TestEnv.tapHttpExtDnsHost();
        Intrinsics.checkNotNullExpressionValue(tapHttpExtDnsHost, "com.heytap.env.TestEnv.tapHttpExtDnsHost()");
        return tapHttpExtDnsHost;
    }

    public static String b(wb7 wb7) {
        Intrinsics.checkNotNullParameter(wb7, "env");
        String p = hma.p(wb7.b());
        int i = ryj.c[wb7.a().ordinal()];
        if (i == 1) {
            String tapHttpDnsHostTest = TestEnv.tapHttpDnsHostTest();
            if (StringsKt.startsWith(p, "https:", true)) {
                Intrinsics.checkNotNullExpressionValue(tapHttpDnsHostTest, "host");
                tapHttpDnsHostTest = StringsKt__StringsJVMKt.replace$default(tapHttpDnsHostTest, "http://", "https://", false, 4, (Object) null);
            }
            Intrinsics.checkNotNullExpressionValue(tapHttpDnsHostTest, "if(productHost.startsWit…   host\n                }");
            return tapHttpDnsHostTest;
        } else if (i != 2) {
            return p;
        } else {
            String tapHttpDnsHostDev = TestEnv.tapHttpDnsHostDev();
            if (StringsKt.startsWith(p, "https:", true)) {
                Intrinsics.checkNotNullExpressionValue(tapHttpDnsHostDev, "host");
                tapHttpDnsHostDev = StringsKt__StringsJVMKt.replace$default(tapHttpDnsHostDev, "http://", "https://", false, 4, (Object) null);
            }
            Intrinsics.checkNotNullExpressionValue(tapHttpDnsHostDev, "if(productHost.startsWit…   host\n                }");
            return tapHttpDnsHostDev;
        }
    }

    public static String c(ApiEnv apiEnv) {
        Intrinsics.checkNotNullParameter(apiEnv, "env");
        int i = ryj.f9696a[apiEnv.ordinal()];
        if (i == 1) {
            String taphttpPublicKeyTest = TestEnv.taphttpPublicKeyTest();
            Intrinsics.checkNotNullExpressionValue(taphttpPublicKeyTest, "com.heytap.env.TestEnv.taphttpPublicKeyTest()");
            return taphttpPublicKeyTest;
        } else if (i != 2) {
            return "3059301306072a8648ce3d020106082a8648ce3d030107034200043d5a5fb0fea339b515ac2b91a351edde77cc26b952d29a13d2f731397dcc6f8c96414d195df40901a42c0bfd2afe50b51b68133bc5262784eda909f599ec4426";
        } else {
            String taphttpPublicKeyDev = TestEnv.taphttpPublicKeyDev();
            Intrinsics.checkNotNullExpressionValue(taphttpPublicKeyDev, "com.heytap.env.TestEnv.taphttpPublicKeyDev()");
            return taphttpPublicKeyDev;
        }
    }
}
