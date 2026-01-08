package com.oplus.aiunit.vision;

import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import java.util.function.Supplier;
import java.util.regex.Pattern;

/* compiled from: MarketNameInfo.java */
/* loaded from: classes11.dex */
public final class s9c {

    /* renamed from: a  reason: collision with root package name */
    public static String f9812a = "";
    @Nullable
    public static volatile String b;

    public static String a() {
        m0c.c("MarketNameInfo", "getMarketName, final mMarketName: " + f9812a);
        return f9812a;
    }

    public static void b(boolean z, boolean z2) {
        String str;
        String str2;
        if (b != null) {
            str = b;
        } else {
            b = apl.b("ro.vendor.oplus.market.watermark");
            if (TextUtils.isEmpty(b)) {
                b = apl.b("ro.vendor.oplus.market.enname");
            }
            if (TextUtils.equals(b, "")) {
                b = apl.b("ro.vendor.oplus.market.name");
            }
            if (TextUtils.equals(b, "")) {
                b = Build.MODEL;
            }
            m0c.c("MarketNameInfo", "getVendorMarketNameCache, sMarketNameCache: " + b);
            str = b;
        }
        f9812a = str;
        String b2 = apl.b("ro.hw.phone.color");
        m0c.f("MarketNameInfo", new Supplier(b2, z, z2) { // from class: com.oplus.aiunit.vision.r9c

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ String f9340a;
            public final /* synthetic */ boolean b;
            public final /* synthetic */ boolean c;

            {
                this.f9340a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // java.util.function.Supplier
            public final Object get() {
                return "initMarketNameInfo, mMarketName: " + s9c.f9812a + ", colorFlag: " + this.f9340a + ", isRealMe: " + this.b + ", isDomestic: " + this.c;
            }
        });
        if ("00FFF002".equals(b2) && (str2 = f9812a) != null && !str2.toLowerCase().contains("Lamborghini".toLowerCase())) {
            f9812a = vdo.a(new StringBuilder(), f9812a, " Lamborghini");
        }
        if (z) {
            if (z2) {
                f9812a = apl.b("ro.vendor.oplus.market.name");
            }
            String str3 = f9812a;
            if (str3 != null && (str3.contains("GT Exp. Master Edition") || f9812a.contains("GT Master Edition"))) {
                f9812a = "GT Master";
            }
            String str4 = f9812a;
            if (str4 != null) {
                String[] split = str4.split(SysPerformanceCollector.APP_CPU_INFO_SEPARATOR);
                if (split.length > 1 && Pattern.matches("[0-9]+W", split[split.length - 1])) {
                    f9812a = f9812a.substring(0, f9812a.lastIndexOf(split[split.length - 1]) - 1);
                }
            }
            String str5 = f9812a;
            if (str5 != null && str5.contains("narzo")) {
                f9812a = f9812a.replace("realme ", "");
            }
            b = f9812a;
        }
    }
}
