package com.oplus.aiunit.vision;

import android.opengl.GLES30;
import com.oplus.aiunit.vision.ch9;
import com.oplus.aiunit.vision.ran;
import com.oplus.aiunit.vision.xtl;
import com.oplus.aiunit.vision.z5i;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: TechnologyRenderer.kt */
@SourceDebugExtension({"SMAP\nTechnologyRenderer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TechnologyRenderer.kt\ncom/oplus/gallery/cobox/gfx/technology/impl/TechnologyRenderer$prepare$1$result$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,641:1\n1855#2,2:642\n*S KotlinDebug\n*F\n+ 1 TechnologyRenderer.kt\ncom/oplus/gallery/cobox/gfx/technology/impl/TechnologyRenderer$prepare$1$result$1\n*L\n105#1:642,2\n*E\n"})
/* loaded from: classes8.dex */
public final class pul extends Lambda implements Function0<Unit> {
    final /* synthetic */ xtl this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pul(xtl xtl) {
        super(0);
        this.this$0 = xtl;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        for (xtl.b bVar : (List) this.this$0.m.getValue()) {
            boolean isValid = bVar.c.isValid();
            ch9 ch9 = null;
            pri pri = bVar.f12268a;
            if (!isValid) {
                LinkedHashMap linkedHashMap = pri.k;
                Object obj = linkedHashMap.get(z5i.class);
                z5i z5i = obj instanceof z5i ? (z5i) obj : null;
                if (z5i == null || !z5i.isValid()) {
                    vj9 resources = pri.f8638a.getResources();
                    Lazy lazy = pri.o;
                    z5i = resources.m(((y4k) lazy.getValue()).f12404a, ((y4k) lazy.getValue()).b, new vk4());
                    if (!z5i.isValid()) {
                        z5i.f12851a.getClass();
                        z5i = z5i.a.b;
                    } else {
                        linkedHashMap.put(z5i.class, z5i);
                    }
                }
                Intrinsics.checkNotNullParameter(z5i, "<set-?>");
                bVar.c = z5i;
            }
            if (bVar.c.isValid()) {
                if (!bVar.b.isValid()) {
                    z5i z5i2 = bVar.c;
                    pri.getClass();
                    Intrinsics.checkNotNullParameter(z5i2, "program");
                    LinkedHashMap linkedHashMap2 = pri.k;
                    Object obj2 = linkedHashMap2.get(ran.class);
                    ran ran = obj2 instanceof ran ? (ran) obj2 : null;
                    if (ran == null || !ran.isValid()) {
                        vj9 resources2 = pri.f8638a.getResources();
                        Object obj3 = linkedHashMap2.get(ch9.a.C0134a.class);
                        ch9 ch92 = obj3 instanceof ch9 ? (ch9) obj3 : null;
                        if (ch92 != null && ch92.isValid()) {
                            resources2.w(ch92);
                        }
                        Object obj4 = linkedHashMap2.get(ch9.a.b.class);
                        if (obj4 instanceof ch9) {
                            ch9 = (ch9) obj4;
                        }
                        if (ch9 != null && ch9.isValid()) {
                            resources2.w(ch9);
                        }
                        GLES30.glBindVertexArray(0);
                        ch9.a.C0134a aVar = ch9.a.C0134a.b;
                        Lazy lazy2 = pri.m;
                        ch9 c = resources2.c(aVar, ((lyc) lazy2.getValue()).c);
                        if (!c.isValid()) {
                            ran = ran.a.c;
                        } else {
                            ch9 c2 = resources2.c(ch9.a.b.b, ((lyc) lazy2.getValue()).b);
                            if (!c2.isValid()) {
                                resources2.w(c);
                                ran = ran.a.c;
                            } else {
                                ran q = resources2.q(z5i2, c, MapsKt.mapOf(TuplesKt.to(c2, ((lyc) lazy2.getValue()).d)));
                                if (!q.isValid()) {
                                    resources2.w(c);
                                    resources2.w(c2);
                                    ran = ran.a.c;
                                } else {
                                    linkedHashMap2.put(ch9.a.C0134a.class, c);
                                    linkedHashMap2.put(ch9.a.b.class, c2);
                                    linkedHashMap2.put(ran.class, q);
                                    ran = q;
                                }
                            }
                        }
                    }
                    Intrinsics.checkNotNullParameter(ran, "<set-?>");
                    bVar.b = ran;
                }
                if (!bVar.b.isValid()) {
                    throw new VerifyError("[prepare] Invalid vao(" + bVar + ")");
                }
            } else {
                throw new VerifyError("[prepare] Invalid program(" + bVar + ")");
            }
        }
    }
}
