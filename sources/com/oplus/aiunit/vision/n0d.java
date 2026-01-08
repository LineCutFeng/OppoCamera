package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.vision.o0d;
import java.util.Iterator;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* compiled from: MigrateManager.kt */
/* loaded from: classes9.dex */
public final class n0d extends Lambda implements Function0<Unit> {
    final /* synthetic */ o0d this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public n0d(o0d o0d) {
        super(0);
        this.this$0 = o0d;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        Context context;
        Iterator<Map.Entry<o0d.a, o0d.a>> it;
        o0d o0d = this.this$0;
        String str = null;
        boolean z = false;
        o0d.b = r8j.d(o0d.f7859a, null, "config_last_migrate_version", 0);
        o0d o0d2 = this.this$0;
        int i = o0d2.b;
        o0d2.getClass();
        if (6 > i) {
            o0d o0d3 = this.this$0;
            o0d3.getClass();
            int i2 = 0;
            for (Map.Entry<Integer, Map<o0d.a, o0d.a>> entry : o0d.i.entrySet()) {
                int intValue = entry.getKey().intValue();
                Map<o0d.a, o0d.a> value = entry.getValue();
                if (intValue > o0d3.b) {
                    Iterator<Map.Entry<o0d.a, o0d.a>> it2 = value.entrySet().iterator();
                    while (true) {
                        boolean hasNext = it2.hasNext();
                        context = o0d3.f7859a;
                        if (!hasNext) {
                            break;
                        }
                        Map.Entry<o0d.a, o0d.a> next = it2.next();
                        o0d.a key = next.getKey();
                        o0d.a value2 = next.getValue();
                        Intrinsics.checkNotNullParameter(key, "originSpData");
                        Intrinsics.checkNotNullParameter(value2, "targetSpData");
                        String str2 = key.f7860a;
                        String str3 = key.b;
                        if (r8j.a(context, str2, str3)) {
                            String str4 = value2.f7860a;
                            String str5 = value2.b;
                            if (!r8j.a(context, str4, str5)) {
                                KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Integer.TYPE);
                                KClass<?> kClass = key.c;
                                boolean areEqual = Intrinsics.areEqual(kClass, orCreateKotlinClass);
                                String str6 = key.f7860a;
                                KClass<?> kClass2 = value2.c;
                                String str7 = value2.f7860a;
                                if (areEqual) {
                                    int i3 = z ? 1 : 0;
                                    int i4 = z ? 1 : 0;
                                    int i5 = z ? 1 : 0;
                                    int i6 = z ? 1 : 0;
                                    int d = r8j.d(context, str6, str3, i3);
                                    if (Intrinsics.areEqual(kClass2, Reflection.getOrCreateKotlinClass(String.class))) {
                                        r8j.l(context, str7, str5, String.valueOf(d));
                                    } else {
                                        r8j.j(context, str7, str5, d);
                                    }
                                } else if (Intrinsics.areEqual(kClass, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                                    boolean b = r8j.b(context, str6, str3, z);
                                    if (Intrinsics.areEqual(kClass2, Reflection.getOrCreateKotlinClass(String.class))) {
                                        r8j.l(context, str7, str5, String.valueOf(b));
                                    } else {
                                        r8j.h(context, str7, str5, b);
                                    }
                                } else if (Intrinsics.areEqual(kClass, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                                    float c = r8j.c(context, str6, str3, 0.0f);
                                    if (Intrinsics.areEqual(kClass2, Reflection.getOrCreateKotlinClass(String.class))) {
                                        r8j.l(context, str7, str5, String.valueOf(c));
                                    } else {
                                        r8j.i(context, str7, str5, c);
                                    }
                                } else {
                                    if (Intrinsics.areEqual(kClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                                        it = it2;
                                        long e = r8j.e(context, str6, str3, 0);
                                        if (Intrinsics.areEqual(kClass2, Reflection.getOrCreateKotlinClass(String.class))) {
                                            r8j.l(context, str7, str5, String.valueOf(e));
                                        } else {
                                            r8j.k(context, str7, str5, e);
                                        }
                                    } else {
                                        it = it2;
                                        if (Intrinsics.areEqual(kClass, Reflection.getOrCreateKotlinClass(String.class))) {
                                            str = null;
                                            r8j.l(context, str7, str5, r8j.g(context, str6, str3, null));
                                            it2 = it;
                                            z = false;
                                        }
                                    }
                                    str = null;
                                    it2 = it;
                                    z = false;
                                }
                            }
                        }
                        it = it2;
                        str = null;
                        it2 = it;
                        z = false;
                    }
                    if (intValue > i2) {
                        r8j.j(context, str, "config_last_migrate_version", intValue);
                        i2 = intValue;
                    }
                }
                z = false;
            }
        }
    }
}
