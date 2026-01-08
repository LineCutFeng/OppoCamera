package com.oplus.aiunit.vision;

import android.opengl.GLES20;
import android.opengl.GLU;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.oplus.aiunit.slowmotion.constants.RequestParamConstant;
import com.oplus.aiunit.vision.asi;
import com.oplus.aiunit.vision.pri;
import com.oplus.aiunit.vision.ran;
import com.oplus.aiunit.vision.vyl;
import com.oplus.aiunit.vision.wtl;
import com.oplus.aiunit.vision.z5i;
import com.oplus.channel.client.utils.Constants;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMutableMap;

/* compiled from: TechnologyRenderer.kt */
@SourceDebugExtension({"SMAP\nTechnologyRenderer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TechnologyRenderer.kt\ncom/oplus/gallery/cobox/gfx/technology/impl/TechnologyRenderer\n+ 2 ATrace.kt\ncom/oplus/gallery/cobox/utils/ATraceKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,641:1\n41#2,5:642\n41#2,3:647\n41#2,5:650\n45#2:655\n41#2,5:656\n41#2,5:661\n41#2,5:666\n41#2,5:671\n41#2,5:676\n41#2,3:681\n41#2,3:684\n45#2:688\n41#2,5:689\n41#2,5:694\n45#2:699\n41#2,5:700\n41#2,5:705\n41#2,5:710\n41#2,5:715\n41#2,5:720\n41#2,5:725\n41#2,5:730\n41#2,5:735\n41#2,5:740\n41#2,5:745\n41#2,3:750\n45#2:755\n41#2,5:758\n1#3:687\n1855#4,2:753\n1855#4,2:756\n*S KotlinDebug\n*F\n+ 1 TechnologyRenderer.kt\ncom/oplus/gallery/cobox/gfx/technology/impl/TechnologyRenderer\n*L\n103#1:642,5\n129#1:647,3\n135#1:650,5\n129#1:655\n140#1:656,5\n146#1:661,5\n157#1:666,5\n165#1:671,5\n207#1:676,5\n248#1:681,3\n249#1:684,3\n249#1:688\n260#1:689,5\n264#1:694,5\n248#1:699\n260#1:700,5\n264#1:705,5\n275#1:710,5\n320#1:715,5\n343#1:720,5\n357#1:725,5\n371#1:730,5\n386#1:735,5\n400#1:740,5\n426#1:745,5\n446#1:750,3\n446#1:755\n511#1:758,5\n451#1:753,2\n505#1:756,2\n*E\n"})
/* loaded from: classes8.dex */
public final class xtl implements wtl.b {
    public static final int[] n = {36064, 36065, 36066, 36067, 36068, 36069, 36070, 36071, 36072, 36073, 36074, 36075, 36076, 36077, 36078, 36079};

    /* renamed from: a  reason: collision with root package name */
    public final wtl<?> f12266a;
    public final wtl.a b;
    public boolean c;
    public final int[] d = new int[4];
    public final float[] e = new float[4];
    public final float[] f = new float[9];
    public final float[] g = new float[16];
    public final LinkedHashMap h = new LinkedHashMap();
    public final hs7 i = new hs7();
    public final enn j = new enn();
    public final sfj k = new sfj();
    public final a l = new a(null);
    public final Lazy m = LazyKt.lazy(new e(this));

    /* compiled from: TechnologyRenderer.kt */
    /* loaded from: classes8.dex */
    public static final class a implements pri.f, Map<String, Object>, KMutableMap {

        /* renamed from: a  reason: collision with root package name */
        public final Map<String, Object> f12267a;
        public asi b;

        public a() {
            this(null);
        }

        @Override // com.oplus.aiunit.vision.pri.f
        public final asi a1() {
            return this.b;
        }

        @Override // java.util.Map
        public final void clear() {
            this.f12267a.clear();
            int i = asi.b.b;
            asi.b.a aVar = asi.b.a.c;
            Intrinsics.checkNotNullParameter(aVar, "<set-?>");
            this.b = aVar;
        }

        @Override // java.util.Map
        public final boolean containsKey(Object obj) {
            if (!(obj instanceof String)) {
                return false;
            }
            String str = (String) obj;
            Intrinsics.checkNotNullParameter(str, "key");
            return this.f12267a.containsKey(str);
        }

        @Override // java.util.Map
        public final boolean containsValue(Object obj) {
            if (obj == null) {
                return false;
            }
            return this.f12267a.containsValue(obj);
        }

        @Override // java.util.Map
        public final Set<Map.Entry<String, Object>> entrySet() {
            return this.f12267a.entrySet();
        }

        @Override // java.util.Map, java.lang.Object
        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof a) && Intrinsics.areEqual(this.f12267a, ((a) obj).f12267a)) {
                return true;
            }
            return false;
        }

        @Override // java.util.Map
        public final Object get(Object obj) {
            if (!(obj instanceof String)) {
                return null;
            }
            String str = (String) obj;
            Intrinsics.checkNotNullParameter(str, "key");
            return this.f12267a.get(str);
        }

        @Override // java.util.Map, java.lang.Object
        public final int hashCode() {
            return this.f12267a.hashCode();
        }

        @Override // java.util.Map
        public final boolean isEmpty() {
            return this.f12267a.isEmpty();
        }

        @Override // java.util.Map
        public final Set<String> keySet() {
            return this.f12267a.keySet();
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // java.util.Map
        public final Object put(String str, Object obj) {
            String str2 = str;
            Intrinsics.checkNotNullParameter(str2, "key");
            Intrinsics.checkNotNullParameter(obj, "value");
            return this.f12267a.put(str2, obj);
        }

        @Override // java.util.Map
        public final void putAll(Map<? extends String, ? extends Object> map) {
            Intrinsics.checkNotNullParameter(map, TypedValues.TransitionType.S_FROM);
            this.f12267a.putAll(map);
        }

        @Override // java.util.Map
        public final Object remove(Object obj) {
            if (!(obj instanceof String)) {
                return null;
            }
            String str = (String) obj;
            Intrinsics.checkNotNullParameter(str, "key");
            return this.f12267a.remove(str);
        }

        @Override // java.util.Map
        public final int size() {
            return this.f12267a.size();
        }

        @Override // java.lang.Object
        public final String toString() {
            return "DrawContextImpl(status=" + this.f12267a + ")";
        }

        @Override // java.util.Map
        public final Collection<Object> values() {
            return this.f12267a.values();
        }

        public a(Object obj) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Intrinsics.checkNotNullParameter(linkedHashMap, "status");
            this.f12267a = linkedHashMap;
            this.b = asi.b.a.c;
        }
    }

    /* compiled from: TechnologyRenderer.kt */
    /* loaded from: classes8.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public final pri f12268a;
        public ran b;
        public z5i c;

        public b(pri pri) {
            ran.a aVar = ran.a.c;
            z5i.f12851a.getClass();
            z5i.a.C0593a aVar2 = z5i.a.b;
            Intrinsics.checkNotNullParameter(pri, "renderPass");
            Intrinsics.checkNotNullParameter(aVar, "vao");
            Intrinsics.checkNotNullParameter(aVar2, "program");
            this.f12268a = pri;
            this.b = aVar;
            this.c = aVar2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (Intrinsics.areEqual(this.f12268a, bVar.f12268a) && Intrinsics.areEqual(this.b, bVar.b) && Intrinsics.areEqual(this.c, bVar.c)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int hashCode = this.b.hashCode();
            return this.c.hashCode() + ((hashCode + (this.f12268a.hashCode() * 31)) * 31);
        }

        public final String toString() {
            ran ran = this.b;
            z5i z5i = this.c;
            return "RenderPassRecord(renderPass=" + this.f12268a + ", vao=" + ran + ", program=" + z5i + ")";
        }
    }

    /* compiled from: TechnologyRenderer.kt */
    /* loaded from: classes8.dex */
    public final class c implements wtl.a {
        /* JADX WARN: Incorrect args count in method signature: ()V */
        public c() {
        }

        @Override // com.oplus.aiunit.vision.wtl.a
        public final pri.i r(Duration duration) {
            Intrinsics.checkNotNullParameter(duration, RequestParamConstant.PARAM_KEY_TIME_OUT);
            xtl xtl = xtl.this;
            xtl.getClass();
            gj.a("waitFinish");
            try {
                if (!duration.isZero() && !duration.isNegative()) {
                    return xtl.c(new rul(duration), false);
                }
                throw new IllegalArgumentException("Timeout(" + duration + ") Must be positive");
            } finally {
                gj.c();
            }
        }

        @Override // com.oplus.aiunit.vision.wtl.a
        public final pri.i y(asi asi) {
            Intrinsics.checkNotNullParameter(asi, TypedValues.AttributesType.S_TARGET);
            xtl xtl = xtl.this;
            xtl.getClass();
            gj.a("renderTo");
            try {
                return xtl.c(new qul(xtl, asi), true);
            } finally {
                gj.c();
            }
        }
    }

    /* compiled from: TechnologyRenderer.kt */
    @SourceDebugExtension({"SMAP\nTechnologyRenderer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TechnologyRenderer.kt\ncom/oplus/gallery/cobox/gfx/technology/impl/TechnologyRenderer$close$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,641:1\n1855#2,2:642\n*S KotlinDebug\n*F\n+ 1 TechnologyRenderer.kt\ncom/oplus/gallery/cobox/gfx/technology/impl/TechnologyRenderer$close$1\n*L\n92#1:642,2\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<Unit> {
        final /* synthetic */ xtl this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(xtl xtl) {
            super(0);
            this.this$0 = xtl;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            xtl xtl = this.this$0;
            xtl.c = true;
            for (b bVar : (List) xtl.m.getValue()) {
                ran.a aVar = ran.a.c;
                bVar.getClass();
                Intrinsics.checkNotNullParameter(aVar, "<set-?>");
                bVar.b = aVar;
                z5i.f12851a.getClass();
                z5i.a.C0593a aVar2 = z5i.a.b;
                Intrinsics.checkNotNullParameter(aVar2, "<set-?>");
                bVar.c = aVar2;
                pri pri = bVar.f12268a;
                LinkedHashMap linkedHashMap = pri.k;
                linkedHashMap.forEach(new ori(new rri(pri)));
                linkedHashMap.clear();
            }
        }
    }

    /* compiled from: TechnologyRenderer.kt */
    @SourceDebugExtension({"SMAP\nTechnologyRenderer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TechnologyRenderer.kt\ncom/oplus/gallery/cobox/gfx/technology/impl/TechnologyRenderer$renderPassRecords$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,641:1\n1549#2:642\n1620#2,3:643\n*S KotlinDebug\n*F\n+ 1 TechnologyRenderer.kt\ncom/oplus/gallery/cobox/gfx/technology/impl/TechnologyRenderer$renderPassRecords$2\n*L\n84#1:642\n84#1:643,3\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<List<? extends b>> {
        final /* synthetic */ xtl this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(xtl xtl) {
            super(0);
            this.this$0 = xtl;
        }

        /* Return type fixed from 'java.util.List<com.oplus.aiunit.vision.xtl$b>' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public final List<? extends b> invoke() {
            List<pri> list = (List) this.this$0.f12266a.c.getValue();
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (pri pri : list) {
                arrayList.add(new b(pri));
            }
            return arrayList;
        }
    }

    public xtl(wtl<?> wtl) {
        Intrinsics.checkNotNullParameter(wtl, "technology");
        this.f12266a = wtl;
        c cVar = new c();
        wtl.getClass();
        Intrinsics.checkNotNullParameter(cVar, "delegateScope");
        this.b = wtl.c(cVar);
    }

    public final void a(int i, int i2, vyl vyl) {
        boolean z;
        if (vyl == null || vyl.isValid()) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            int n2 = this.f12266a.f11856a.getResources().n();
            if (i2 < n2) {
                GLES20.glActiveTexture(33984 + i2);
                if (vyl != null) {
                    GLES20.glBindTexture(vyl.getType().f11485a, vyl.u());
                } else {
                    Lazy<List<vyl.e>> lazy = vyl.e.b;
                    for (vyl.e eVar : vyl.e.b.getValue()) {
                        GLES20.glBindTexture(eVar.f11485a, 0);
                    }
                }
                GLES20.glUniform1i(i, i2);
                return;
            }
            throw new IllegalStateException(onb.a("TextureUnit exceeds maxTexUnits(", n2, "). Check TextureUniform arrangement!"));
        }
        throw new IllegalArgumentException("Invalid uniform texture(" + vyl + "). Check texture uniform validation!");
    }

    public final pri.i c(Function0 function0, boolean z) {
        boolean z2;
        pri.i iVar;
        int glGetError;
        wtl<?> wtl = this.f12266a;
        gj.a("runOnValidGxEnv");
        try {
            if (!this.c) {
                xj9 xj9 = wtl.f11856a;
                xj9 xj92 = wtl.f11856a;
                if (!xj9.isClosed()) {
                    gj.a("ensureGlThreadBinding");
                    if (xj92.J4().f()) {
                        gj.c();
                        z2 = true;
                    } else {
                        z2 = xj92.J4().b();
                        gj.c();
                    }
                    if (!z2) {
                        return pri.i.d.f8651a;
                    }
                    if (z && (glGetError = GLES20.glGetError()) != 0) {
                        cj.g("TechnologyRenderer", null, new oul(glGetError));
                    }
                    gj.a("onGlEnvValid");
                    Object invoke = function0.invoke();
                    gj.c();
                    if (invoke instanceof pri.i) {
                        return (pri.i) invoke;
                    }
                    if (!z) {
                        return pri.i.e.f8652a;
                    }
                    int glGetError2 = GLES20.glGetError();
                    if (glGetError2 == 0) {
                        iVar = pri.i.e.f8652a;
                    } else {
                        String gluErrorString = GLU.gluErrorString(glGetError2);
                        if (gluErrorString == null) {
                            gluErrorString = String.format("0x%04X", Arrays.copyOf(new Object[]{Integer.valueOf(glGetError2)}, 1));
                            Intrinsics.checkNotNullExpressionValue(gluErrorString, "format(...)");
                        }
                        iVar = new pri.i.g(glGetError2, gluErrorString);
                    }
                    return iVar;
                }
            }
            return pri.i.c.f8650a;
        } finally {
            gj.c();
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        c(new d(this), false);
    }

    @Override // com.oplus.aiunit.vision.wtl.b
    public final void g8(wtl.e eVar) {
        Intrinsics.checkNotNullParameter(eVar, Constants.METHOD_CALLBACK);
        gj.a("render");
        try {
            gj.a("prepare");
            pri.i c2 = c(new pul(this), true);
            pri.i.e eVar2 = pri.i.e.f8652a;
            Intrinsics.areEqual(c2, eVar2);
            gj.c();
            if (Intrinsics.areEqual(c2, eVar2)) {
                gj.a("renderScope");
                eVar.invoke((wtl.e) this.b);
                Unit unit = Unit.INSTANCE;
                gj.c();
                return;
            }
            throw new VerifyError("[render] failed to prepare, error=" + c2);
        } finally {
            gj.c();
        }
    }
}
