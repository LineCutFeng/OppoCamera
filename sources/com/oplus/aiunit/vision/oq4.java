package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.vision.k2l;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: ConfigInitializer.kt */
/* loaded from: classes9.dex */
public final class oq4 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ nq4 f8164a;

    public oq4(nq4 nq4) {
        this.f8164a = nq4;
    }

    public final void a() {
        lte lte;
        char c;
        String b;
        boolean z;
        nq4 nq4 = this.f8164a;
        y6o y6o = nq4.f7716a;
        y6o.getClass();
        Intrinsics.checkNotNullParameter("config_ability_static_config.xml", "filePath");
        String str = y6o.b;
        boolean z2 = false;
        if (str != null) {
            lte = y6o.c(str);
        } else {
            String b2 = y6o.b(y6o.f12435a, "config_ability_static_config.xml");
            y6o.b = b2;
            if (b2 != null) {
                lte = y6o.c(b2);
            } else {
                lte = new lte("xml is empty", null, false);
            }
        }
        if (!lte.f6914a) {
            kg8.o("ConfigInitializer", "default config file parse failed, reason:" + lte.c, null);
            return;
        }
        jq4 jq4 = (jq4) nq4.c.getValue();
        jq4.getClass();
        ar4 ar4 = nq4.b;
        Intrinsics.checkNotNullParameter(ar4, "configTree");
        Intrinsics.checkNotNullParameter(lte, "parseResult");
        Map<String, Object> map = lte.b;
        if (map != null) {
            Iterator<Map.Entry<String, Object>> it = map.entrySet().iterator();
            while (true) {
                boolean z3 = true;
                if (!it.hasNext()) {
                    z2 = true;
                    break;
                }
                Map.Entry<String, Object> next = it.next();
                String key = next.getKey();
                Object value = next.getValue();
                ar4.getClass();
                Intrinsics.checkNotNullParameter(key, "qualifiedKey");
                LinkedHashMap linkedHashMap = ar4.c;
                rq4 rq4 = (rq4) linkedHashMap.get(key);
                if (rq4 == null) {
                    List<rq4> list = ar4.f2040a;
                    if (list != null) {
                        for (rq4 rq42 : list) {
                            if (Intrinsics.areEqual(rq42.f, key)) {
                                linkedHashMap.put(key, rq42);
                            } else {
                                rq42 = ar4.a(rq42, key);
                                if (rq42 != null) {
                                    linkedHashMap.put(key, rq42);
                                }
                            }
                            rq4 = rq42;
                        }
                    }
                    rq4 = null;
                }
                if (rq4 != null) {
                    Intrinsics.checkNotNullParameter(rq4, "configNode");
                    mkd mkd = rq4.c;
                    if (mkd != null) {
                        int[] iArr = mkd.b;
                        if (ArraysKt.contains(iArr, 2)) {
                            c = 2;
                        } else {
                            c = 3;
                            if (!ArraysKt.contains(iArr, 3)) {
                                c = 65535;
                            }
                        }
                        if (c == 2 && (b = rq4.b()) != null) {
                            k2l.a aVar = k2l.d;
                            Context context = jq4.f5997a;
                            k2l a2 = aVar.a(context, b);
                            String str2 = rq4.f;
                            if (str2 == null || r8j.a(context, rq4.b(), str2)) {
                                Intrinsics.checkNotNullParameter(rq4, "configNode");
                                String str3 = rq4.f;
                                if (str3 == null || !(StringsKt__StringsKt.contains$default(str3, "userProfile", false, 2, (Object) null))) {
                                    z = false;
                                } else {
                                    z = true;
                                }
                                if (!z) {
                                    z3 = a2.l(value, rq4);
                                }
                            } else {
                                z3 = a2.l(value, rq4);
                            }
                        }
                        if (!z3) {
                            kg8.o("ConfigInflater", "inflate writeConfig spName:" + rq4.b() + ", key:" + rq4.f + " failed", null);
                            break;
                        }
                    } else {
                        throw new IllegalArgumentException("Not yet supported config group request");
                    }
                }
            }
        } else {
            kg8.K("ConfigInflater", "inflate parseResult.result is null: no content or parse failed", null);
        }
        if (z2) {
            ebn ebn = (ebn) nq4.d.getValue();
            d3c.a(new StringBuilder("updateLastLoadVersion localVersion:"), ebn.d, "VersionController", null);
            r8j.j(ebn.f3626a, null, "last_load_config_current_version", ebn.d);
        } else {
            kg8.o("ConfigInitializer", "parseResult is null or not all write file transaction success", null);
        }
        kg8.e("ConfigInitializer", "config init cost time:" + (System.currentTimeMillis() - nq4.f), null);
    }

    public final void b() {
        this.f8164a.getClass();
    }
}
