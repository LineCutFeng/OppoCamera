package com.oplus.aiunit.vision;

import android.opengl.GLES20;
import android.opengl.GLU;
import com.oplus.aiunit.vision.pri;
import com.oplus.aiunit.vision.xtl;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: TechnologyRenderer.kt */
@SourceDebugExtension({"SMAP\nTechnologyRenderer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TechnologyRenderer.kt\ncom/oplus/gallery/cobox/gfx/technology/impl/TechnologyRenderer$renderTo$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,641:1\n1179#2,2:642\n1253#2,4:644\n1#3:648\n*S KotlinDebug\n*F\n+ 1 TechnologyRenderer.kt\ncom/oplus/gallery/cobox/gfx/technology/impl/TechnologyRenderer$renderTo$1$1\n*L\n170#1:642,2\n170#1:644,4\n*E\n"})
/* loaded from: classes8.dex */
public final class qul extends Lambda implements Function0<Object> {
    final /* synthetic */ asi $target;
    final /* synthetic */ xtl this$0;

    /* compiled from: TechnologyRenderer.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ xtl.b $renderPassRecord;
        final /* synthetic */ asi $target;
        final /* synthetic */ xtl this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(xtl.b bVar, xtl xtl, asi asi) {
            super(0);
            this.$renderPassRecord = bVar;
            this.this$0 = xtl;
            this.$target = asi;
        }

        /* JADX WARNING: Removed duplicated region for block: B:106:0x0386 A[Catch: all -> 0x0573, TRY_LEAVE, TryCatch #14 {all -> 0x0573, blocks: (B:103:0x036f, B:104:0x0380, B:106:0x0386, B:109:0x0395, B:110:0x03a0, B:112:0x03aa, B:113:0x03b5, B:116:0x03bb, B:117:0x03c9, B:119:0x03cd, B:120:0x03db, B:122:0x03df, B:123:0x03ed, B:125:0x03f1, B:129:0x03fc, B:130:0x0401, B:132:0x0405, B:133:0x0413, B:135:0x0417, B:136:0x0425, B:138:0x0429, B:139:0x0436, B:141:0x043a, B:142:0x0444, B:145:0x044a, B:146:0x0457, B:148:0x045b, B:149:0x0468, B:151:0x046c, B:152:0x0479, B:154:0x047d, B:156:0x04a4, B:158:0x04a8, B:159:0x04b8, B:161:0x04c4, B:163:0x04c8, B:165:0x04cd, B:166:0x04d4, B:167:0x04ef, B:168:0x04f0), top: B:232:0x036f }] */
        /* JADX WARNING: Removed duplicated region for block: B:43:0x019c A[Catch: all -> 0x0596, TryCatch #15 {all -> 0x0596, blocks: (B:41:0x0191, B:43:0x019c, B:45:0x01a2, B:46:0x01a6, B:48:0x01aa, B:50:0x01b5, B:51:0x01be), top: B:233:0x0191 }] */
        /* JADX WARNING: Removed duplicated region for block: B:55:0x0211 A[Catch: all -> 0x0591, TryCatch #12 {all -> 0x0591, blocks: (B:53:0x0206, B:55:0x0211, B:57:0x0217, B:58:0x021b), top: B:231:0x0206 }] */
        /* JADX WARNING: Removed duplicated region for block: B:62:0x023d A[Catch: all -> 0x058c, TryCatch #8 {all -> 0x058c, blocks: (B:60:0x0232, B:62:0x023d, B:64:0x0243, B:65:0x0247), top: B:226:0x0232 }] */
        /* JADX WARNING: Removed duplicated region for block: B:69:0x0267 A[Catch: all -> 0x0587, TryCatch #5 {all -> 0x0587, blocks: (B:67:0x025c, B:69:0x0267, B:71:0x026d, B:72:0x0271), top: B:223:0x025c }] */
        /* JADX WARNING: Removed duplicated region for block: B:76:0x029e A[Catch: all -> 0x0582, TryCatch #17 {all -> 0x0582, blocks: (B:74:0x0293, B:76:0x029e, B:80:0x02b0), top: B:238:0x0293 }] */
        /* JADX WARNING: Removed duplicated region for block: B:84:0x02cf A[Catch: all -> 0x057d, TryCatch #17 {all -> 0x057d, blocks: (B:82:0x02c4, B:84:0x02cf, B:88:0x02d6, B:90:0x02ec, B:91:0x02f7, B:92:0x0315, B:93:0x0316), top: B:236:0x02c4 }] */
        @Override // kotlin.jvm.functions.Function0
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void invoke() {
            /*
            // Method dump skipped, instructions count: 1503
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.qul.a.invoke():void");
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qul(xtl xtl, asi asi) {
        super(0);
        this.this$0 = xtl;
        this.$target = asi;
    }

    /* JADX INFO: finally extract failed */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Object obj;
        this.this$0.l.clear();
        xtl.a aVar = this.this$0.l;
        asi asi = this.$target;
        aVar.getClass();
        Intrinsics.checkNotNullParameter(asi, "<set-?>");
        aVar.b = asi;
        List<xtl.b> list = (List) this.this$0.m.getValue();
        xtl xtl = this.this$0;
        asi asi2 = this.$target;
        LinkedHashMap linkedHashMap = new LinkedHashMap(z53.a(list, 16));
        for (xtl.b bVar : list) {
            String a2 = bVar.f12268a.a();
            a aVar2 = new a(bVar, xtl, asi2);
            wtl<?> wtl = xtl.f12266a;
            hs7 hs7 = xtl.i;
            enn enn = xtl.j;
            sfj sfj = xtl.k;
            wtl<?> wtl2 = xtl.f12266a;
            gj.a("renderWith");
            try {
                gj.a("save");
                xj9 xj9 = wtl.f11856a;
                LinkedHashMap linkedHashMap2 = xtl.h;
                sfj.d(xj9, linkedHashMap2);
                enn.d(xj9, linkedHashMap2);
                hs7.d(xj9, linkedHashMap2);
                bs7 a3 = asi2.a();
                if (a3 != null) {
                    GLES20.glBindFramebuffer(36160, a3.u());
                    Unit unit = Unit.INSTANCE;
                }
                gj.c();
                aVar2.invoke();
                int glGetError = GLES20.glGetError();
                if (glGetError == 0) {
                    obj = pri.i.e.f8652a;
                } else {
                    String gluErrorString = GLU.gluErrorString(glGetError);
                    if (gluErrorString == null) {
                        gluErrorString = String.format("0x%04X", Arrays.copyOf(new Object[]{Integer.valueOf(glGetError)}, 1));
                        Intrinsics.checkNotNullExpressionValue(gluErrorString, "format(...)");
                    }
                    obj = new pri.i.g(glGetError, gluErrorString);
                }
                gj.a("flush");
                GLES20.glFlush();
                Unit unit2 = Unit.INSTANCE;
                gj.c();
                gj.a("restore");
                if (asi2.a() != null) {
                    GLES20.glBindFramebuffer(36160, 0);
                }
                hs7.c(wtl2.f11856a, linkedHashMap2);
                enn.c(wtl2.f11856a, linkedHashMap2);
                sfj.c(wtl2.f11856a, linkedHashMap2);
                gj.c();
                linkedHashMap2.clear();
                gj.c();
                Pair pair = TuplesKt.to(a2, obj);
                linkedHashMap.put(pair.getFirst(), pair.getSecond());
            } catch (Throwable th) {
                gj.c();
                throw th;
            }
        }
        return new pri.i.b(linkedHashMap);
    }
}
