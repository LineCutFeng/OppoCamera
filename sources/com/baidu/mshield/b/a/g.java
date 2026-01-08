package com.baidu.mshield.b.a;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.sec.privacy.e.a;
import com.baidu.sec.privacy.f.c;
import com.customer.feedback.sdk.util.HeaderInfoHelper;
import java.util.HashMap;

/* compiled from: SysInfoUtils.java */
/* loaded from: classes.dex */
public class g {

    /* renamed from: a  reason: collision with root package name */
    public static final HashMap<String, String> f959a = new HashMap<>();

    public static String a(Context context) {
        return a.a(context).b();
    }

    public static String b() {
        return a("arv");
    }

    public static String c(Context context) {
        try {
            String a2 = a(context);
            String a3 = com.baidu.sec.privacy.f.g.a(HeaderInfoHelper.RO_BUILD_ID, "");
            if (TextUtils.isEmpty(a2)) {
                return a3;
            }
            if (a2.equalsIgnoreCase("HUAWEI")) {
                return com.baidu.sec.privacy.f.g.a("ro.build.version.emui", a3);
            }
            if (a2.equalsIgnoreCase("XIAOMI")) {
                return com.baidu.sec.privacy.f.g.a("ro.build.version.incremental", a3);
            }
            if (a2.equalsIgnoreCase("OPPO")) {
                return com.baidu.sec.privacy.f.g.a("ro.build.version.opporom", a3);
            }
            if (a2.equalsIgnoreCase("VIVO")) {
                return com.baidu.sec.privacy.f.g.a("ro.vivo.rom.version", a3);
            }
            if (a2.equalsIgnoreCase("BBK")) {
                return com.baidu.sec.privacy.f.g.a("ro.build.version.bbk", a3);
            }
            if (a2.equalsIgnoreCase("MEIZU")) {
                return com.baidu.sec.privacy.f.g.a("ro.build.version.incremental", a3);
            }
            if (a2.equalsIgnoreCase("SAMSUNG")) {
                return a3;
            }
            if (a2.equalsIgnoreCase("GiONEE")) {
                return a3;
            }
            if (a2.equalsIgnoreCase("ZTE")) {
                String a4 = com.baidu.sec.privacy.f.g.a("ro.build.rom.id", a3);
                if (!a3.equals(a4)) {
                    return a4;
                }
                String a5 = com.baidu.sec.privacy.f.g.a("apps.setting.product.release", a3);
                if (a3.equals(a5)) {
                    return com.baidu.sec.privacy.f.g.a("ro.bliss.display.version", a3);
                }
                return a5;
            }
            if (!a2.equalsIgnoreCase("LeMobile") && !a2.equalsIgnoreCase("Letv")) {
                if (a2.equalsIgnoreCase("LENOVO")) {
                    String a6 = a();
                    if (!TextUtils.isEmpty(a6)) {
                        if (a6.equalsIgnoreCase("Lenovo A5800-D")) {
                            return com.baidu.sec.privacy.f.g.a("ro.build.cmccdisplay.id", a3);
                        }
                        if (a6.equalsIgnoreCase("Lenovo K900")) {
                            return com.baidu.sec.privacy.f.g.a("ro.build.version.incremental", a3);
                        }
                    }
                } else if (a2.equalsIgnoreCase("YuLong")) {
                    return a3;
                } else {
                    if (a2.equalsIgnoreCase("OnePlus")) {
                        return com.baidu.sec.privacy.f.g.a("ro.rom.version", a3);
                    }
                    if (a2.equalsIgnoreCase("QiKU")) {
                        return com.baidu.sec.privacy.f.g.a("ro.build.uiversion", a3);
                    }
                    if (a2.equalsIgnoreCase("nubia")) {
                        return com.baidu.sec.privacy.f.g.a("ro.build.rom.id", a3);
                    }
                    if (a2.equalsIgnoreCase("motorola")) {
                        return a3;
                    }
                    if (a2.equalsIgnoreCase("HTC")) {
                        return com.baidu.sec.privacy.f.g.a("ro.build.sense.version", a3);
                    }
                    if (a2.equalsIgnoreCase("ZUK")) {
                        return com.baidu.sec.privacy.f.g.a("ro.build.version.incremental", a3);
                    }
                    if (a2.equalsIgnoreCase("K-Touch")) {
                        return com.baidu.sec.privacy.f.g.a("ro.yunos.version", a3);
                    }
                    if (a2.equalsIgnoreCase("MeiTu")) {
                        return com.baidu.sec.privacy.f.g.a("ro.build.version.meios", a3);
                    }
                    if (a2.equalsIgnoreCase("DOOV")) {
                        return com.baidu.sec.privacy.f.g.a("ro.fota.version", a3);
                    }
                    if (a2.equalsIgnoreCase("hisense")) {
                        String a7 = a();
                        if (!TextUtils.isEmpty(a7)) {
                            if (a7.equalsIgnoreCase("hisense e76")) {
                                return com.baidu.sec.privacy.f.g.a("ro.hs.ui.style", a3);
                            }
                            if (a7.equalsIgnoreCase("hisense e51-m")) {
                                return com.baidu.sec.privacy.f.g.a("hw.cabl.version", a3);
                            }
                        }
                    } else if (a2.equalsIgnoreCase("Changhong")) {
                        return com.baidu.sec.privacy.f.g.a("ro.fota.version", a3);
                    } else {
                        if (a2.equalsIgnoreCase("smartisan")) {
                            return com.baidu.sec.privacy.f.g.a("ro.smartisan.version", a3);
                        }
                        if (a2.equalsIgnoreCase("NM")) {
                            return com.baidu.sec.privacy.f.g.a("ro.xh.display.version", a3);
                        }
                        if (a2.equalsIgnoreCase("HONOR")) {
                            return com.baidu.sec.privacy.f.g.a("ro.build.version.emui", a3);
                        }
                        if (a2.equalsIgnoreCase("REALME")) {
                            return com.baidu.sec.privacy.f.g.a("ro.build.version.opporom", a3);
                        }
                    }
                }
                return a3;
            }
            return com.baidu.sec.privacy.f.g.a("ro.letv.release.version", a3);
        } catch (Throwable th) {
            c.a(th);
            return "";
        }
    }

    public static String a() {
        return a("mod");
    }

    public static String b(Context context) {
        String a2;
        try {
            a2 = a(context);
        } catch (Throwable th) {
            c.a(th);
        }
        if (TextUtils.isEmpty(a2)) {
            return "";
        }
        if (a2.equalsIgnoreCase("HUAWEI")) {
            return "EmotionUI";
        }
        if (a2.equalsIgnoreCase("HONOR")) {
            return "MagicUI";
        }
        if (a2.equalsIgnoreCase("XIAOMI")) {
            return com.baidu.sec.privacy.f.g.a("ro.miui.ui.version.name", "MIUI");
        }
        if (a2.equalsIgnoreCase("OPPO")) {
            return "ColorOS";
        }
        if (a2.equalsIgnoreCase("VIVO")) {
            return com.baidu.sec.privacy.f.g.a("ro.vivo.os.name", "Funtouch");
        }
        if (a2.equalsIgnoreCase("BBK")) {
            return "BBK";
        }
        if (a2.equalsIgnoreCase("MEIZU")) {
            return com.baidu.sec.privacy.f.g.a("ro.build.user", "Flyme");
        }
        if (a2.equalsIgnoreCase("samsung")) {
            return "SAMSUNG";
        }
        if (a2.equalsIgnoreCase("GiONEE")) {
            return com.baidu.sec.privacy.f.g.a(HeaderInfoHelper.RO_BUILD_ID, "Amigo");
        }
        if (a2.equalsIgnoreCase("ZTE")) {
            String a3 = a();
            if (TextUtils.isEmpty(a3) || !a3.equalsIgnoreCase("X9180")) {
                return com.baidu.sec.privacy.f.g.a("ro.build.nubia.rom.name", "ZTE");
            }
            return "Bliss";
        } else if (a2.equalsIgnoreCase("LeMobile") || a2.equalsIgnoreCase("Letv")) {
            return "EUI";
        } else {
            if (a2.equalsIgnoreCase("LENOVO")) {
                return "LENOVO";
            }
            if (a2.equalsIgnoreCase("YuLong")) {
                return "COOLUI";
            }
            if (a2.equalsIgnoreCase("OnePlus")) {
                return "H2OS";
            }
            if (a2.equalsIgnoreCase("QiKU")) {
                return "QIKU";
            }
            if (a2.equalsIgnoreCase("nubia")) {
                return com.baidu.sec.privacy.f.g.a("ro.build.nubia.rom.name", "NUBIAUI");
            }
            if (a2.equalsIgnoreCase("motorola")) {
                return "MOTOROLA";
            }
            if (a2.equalsIgnoreCase("HTC")) {
                return "HTC Sense";
            }
            if (a2.equalsIgnoreCase("ZUK")) {
                return "ZUI";
            }
            if (a2.equalsIgnoreCase("coolpad")) {
                return "COOLPAD";
            }
            if (a2.equalsIgnoreCase("360")) {
                return com.baidu.sec.privacy.f.g.a("ro.build.uiversion", "360");
            }
            if (a2.equalsIgnoreCase("K-Touch")) {
                return "KTOUCH";
            }
            if (a2.equalsIgnoreCase("MeiTu")) {
                return com.baidu.sec.privacy.f.g.a("ro.build.user", "MEITU");
            }
            if (a2.equalsIgnoreCase("DOOV")) {
                return com.baidu.sec.privacy.f.g.a("ro.fota.oem", "DOOV");
            }
            if (a2.equalsIgnoreCase("TCL")) {
                return "TCL";
            }
            if (a2.equalsIgnoreCase("Yota Devices Limited")) {
                return "Yota";
            }
            if (a2.equalsIgnoreCase("lge")) {
                return com.baidu.sec.privacy.f.g.a("ro.build.product", "LGE");
            }
            if (a2.equalsIgnoreCase("hisense")) {
                return "VISION";
            }
            if (a2.equalsIgnoreCase("Changhong")) {
                return "CHANGHONG";
            }
            if (a2.equalsIgnoreCase("Sony")) {
                return "Sony";
            }
            if (a2.equalsIgnoreCase("smartisan")) {
                return "smartisan";
            }
            if (a2.equalsIgnoreCase("NM")) {
                return "newman";
            }
            if (a2.equalsIgnoreCase("REALME")) {
                return "realmeUI";
            }
            return "";
        }
    }

    public static String a(String str) {
        try {
            HashMap<String, String> hashMap = f959a;
            if (hashMap.size() <= 0) {
                return "";
            }
            synchronized (hashMap) {
                if (!hashMap.containsKey(str)) {
                    return "";
                }
                return hashMap.get(str);
            }
        } catch (Throwable th) {
            c.a(th);
            return "";
        }
    }

    public static void a(HashMap<String, String> hashMap) {
        if (hashMap != null) {
            HashMap<String, String> hashMap2 = f959a;
            synchronized (hashMap2) {
                hashMap2.putAll(hashMap);
            }
        }
    }

    public static void b(HashMap<String, String> hashMap) {
        if (hashMap != null) {
            try {
                if (hashMap.size() != 0) {
                    synchronized (f959a) {
                        for (String str : hashMap.keySet()) {
                            f959a.put(str, hashMap.get(str));
                        }
                    }
                }
            } catch (Throwable th) {
                c.a(th);
            }
        }
    }
}
