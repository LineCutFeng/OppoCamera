package com.oplus.vfxsdk.common;

import android.util.Log;
import android.view.animation.PathInterpolator;
import com.oplus.aiunit.vision.dse;
import com.oplus.aiunit.vision.ese;
import com.oplus.aiunit.vision.go;
import com.oplus.aiunit.vision.h5a;
import com.oplus.aiunit.vision.ise;
import com.oplus.aiunit.vision.k68;
import com.oplus.aiunit.vision.lda;
import com.oplus.aiunit.vision.sk;
import com.oplus.aiunit.vision.tk;
import com.oplus.aiunit.vision.uca;
import com.oplus.aiunit.vision.uk;
import com.oplus.aiunit.vision.v93;
import com.oplus.aiunit.vision.vre;
import com.oplus.aiunit.vision.wia;
import com.oplus.aiunit.vision.yy0;
import com.oplus.aiunit.vision.zha;
import com.oplus.aiunit.vision.zoa;
import com.oplus.tbluniformeditor.plugins.pool.meta.profile.PluginConfig;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.SequencesKt;

/* compiled from: AbsAnimator.kt */
@SourceDebugExtension({"SMAP\nAbsAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbsAnimator.kt\ncom/oplus/vfxsdk/common/AbsAnimator\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 5 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,573:1\n13374#2,2:574\n13309#2:578\n13310#2:581\n13376#2:582\n13309#2:583\n13310#2:586\n13309#2:588\n11065#2:589\n11400#2,3:590\n13310#2:593\n13309#2,2:595\n11065#2:599\n11400#2,3:600\n13309#2,2:604\n11065#2:607\n11400#2,3:608\n11205#2:611\n11331#2,4:612\n1855#3,2:576\n1855#3:587\n1856#3:594\n1855#3:603\n1856#3:606\n1855#3,2:618\n1855#3,2:620\n215#4,2:579\n215#4,2:584\n215#4,2:597\n37#5,2:616\n*S KotlinDebug\n*F\n+ 1 AbsAnimator.kt\ncom/oplus/vfxsdk/common/AbsAnimator\n*L\n101#1:574,2\n109#1:578\n109#1:581\n101#1:582\n115#1:583\n115#1:586\n186#1:588\n208#1:589\n208#1:590,3\n186#1:593\n262#1:595,2\n367#1:599\n367#1:600,3\n428#1:604,2\n451#1:607\n451#1:608,3\n493#1:611\n493#1:612,4\n104#1:576,2\n179#1:587\n179#1:594\n427#1:603\n427#1:606\n508#1:618,2\n520#1:620,2\n110#1:579,2\n117#1:584,2\n272#1:597,2\n495#1:616,2\n*E\n"})
/* loaded from: classes4.dex */
public abstract class a implements e {

    /* renamed from: a  reason: collision with root package name */
    public final COEData f16214a;
    public final int b;
    public uca e;
    public Function0<Unit> h;
    public Function0<Unit> i;
    public final HashMap<String, Animator> c = new HashMap<>();
    public final HashMap<Integer, HashMap<String, v93>> d = new HashMap<>();
    public final ArrayList<Map<String, zha<?>>> f = new ArrayList<>();
    public final yy0 g = new yy0();

    /* compiled from: AbsAnimator.kt */
    /* renamed from: com.oplus.vfxsdk.common.a$a  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public static final class C1062a {

        /* renamed from: a  reason: collision with root package name */
        public final go<?> f16215a;
        public final UniformValue b;
        public final Object c;
        public final Object d;
        public boolean e = false;

        public C1062a(go goVar, UniformValue uniformValue, Object obj, Serializable serializable) {
            Intrinsics.checkNotNullParameter(goVar, "defaultParameter");
            Intrinsics.checkNotNullParameter(uniformValue, "uniformValue");
            this.f16215a = goVar;
            this.b = uniformValue;
            this.c = obj;
            this.d = serializable;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C1062a)) {
                return false;
            }
            C1062a aVar = (C1062a) obj;
            if (Intrinsics.areEqual(this.f16215a, aVar.f16215a) && Intrinsics.areEqual(this.b, aVar.b) && Intrinsics.areEqual(this.c, aVar.c) && Intrinsics.areEqual(this.d, aVar.d) && this.e == aVar.e) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            int hashCode = (this.b.hashCode() + (this.f16215a.hashCode() * 31)) * 31;
            int i2 = 0;
            Object obj = this.c;
            if (obj == null) {
                i = 0;
            } else {
                i = obj.hashCode();
            }
            int i3 = (hashCode + i) * 31;
            Object obj2 = this.d;
            if (obj2 != null) {
                i2 = obj2.hashCode();
            }
            int i4 = (i3 + i2) * 31;
            boolean z = this.e;
            if (z) {
                z = true;
            }
            int i5 = z ? 1 : 0;
            int i6 = z ? 1 : 0;
            int i7 = z ? 1 : 0;
            return i4 + i5;
        }

        public final String toString() {
            boolean z = this.e;
            return "StateAnimParam(defaultParameter=" + this.f16215a + ", uniformValue=" + this.b + ", srcValue=" + this.c + ", deltaValue=" + this.d + ", isDone=" + z + ")";
        }
    }

    /* compiled from: AbsAnimator.kt */
    /* loaded from: classes4.dex */
    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f16216a;

        static {
            int[] iArr = new int[UniformType.values().length];
            try {
                iArr[UniformType.UseFBO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[UniformType.FBO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[UniformType.Texture.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[UniformType.Color.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[UniformType.Vec4.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[UniformType.Vec3.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[UniformType.Vec2.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[UniformType.Range.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[UniformType.Float.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[UniformType.Int.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            f16216a = iArr;
        }
    }

    /* compiled from: AbsAnimator.kt */
    /* loaded from: classes4.dex */
    public static final class c extends Lambda implements Function1<Map.Entry<Integer, HashMap<String, v93>>, v93> {
        final /* synthetic */ String $uniformName;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str) {
            super(1);
            this.$uniformName = str;
        }

        public final v93 invoke(Map.Entry<Integer, HashMap<String, v93>> entry) {
            Intrinsics.checkNotNullParameter(entry, "it");
            return entry.getValue().get(this.$uniformName);
        }
    }

    /* compiled from: AbsAnimator.kt */
    @SourceDebugExtension({"SMAP\nAbsAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbsAnimator.kt\ncom/oplus/vfxsdk/common/AbsAnimator$onTriger$3\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,573:1\n1855#2,2:574\n*S KotlinDebug\n*F\n+ 1 AbsAnimator.kt\ncom/oplus/vfxsdk/common/AbsAnimator$onTriger$3\n*L\n539#1:574,2\n*E\n"})
    /* loaded from: classes4.dex */
    public static final class d implements k68 {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ ArrayList<C1062a> f16217a;
        public final /* synthetic */ a b;
        public final /* synthetic */ Function0<Unit> c;

        public d(ArrayList<C1062a> arrayList, a aVar, Function0<Unit> function0) {
            this.f16217a = arrayList;
            this.b = aVar;
            this.c = function0;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:31:0x00ea, code lost:
            if (r5 < 1.0f) goto L_0x00ec;
         */
        @Override // com.oplus.aiunit.vision.k68
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void doFrame(long r19) {
            /*
            // Method dump skipped, instructions count: 311
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.vfxsdk.common.a.d.doFrame(long):void");
        }
    }

    public a(COEData cOEData, int i) {
        Intrinsics.checkNotNullParameter(cOEData, "coeData");
        this.f16214a = cOEData;
        this.b = i;
        AnimatorType animatorType = AnimatorType.Animator;
    }

    /* JADX WARN: Type inference failed for: r20v0, types: [float[], java.io.Serializable] */
    public static void e(a aVar, h5a h5a) {
        HashMap<String, PassParams[]> params;
        PassParams[] passParamsArr;
        Iterator it;
        char c2;
        float f;
        PathInterpolator pathInterpolator = new PathInterpolator(0.3f, 0.0f, 0.1f, 1.0f);
        long j = 400;
        aVar.getClass();
        Intrinsics.checkNotNullParameter(pathInterpolator, "interpolator");
        Layer layer = (Layer) ArraysKt.getOrNull(aVar.f16214a.getLayers(), aVar.b);
        ArrayList<Map<String, zha<?>>> arrayList = aVar.f;
        if (!(layer == null || (params = layer.getParams()) == null || (passParamsArr = params.get("default")) == null)) {
            Iterator it2 = ArraysKt.withIndex(passParamsArr).iterator();
            while (it2.hasNext()) {
                IndexedValue indexedValue = (IndexedValue) it2.next();
                uk ukVar = new uk(h5a, indexedValue.component1());
                HashMap hashMap = new HashMap();
                UniformValue[] uniformPrams = ((PassParams) indexedValue.component2()).getUniformPrams();
                int length = uniformPrams.length;
                char c3 = 0;
                long j2 = j;
                int i = 0;
                while (i < length) {
                    UniformValue uniformValue = uniformPrams[i];
                    switch (b.f16216a[uniformValue.getType().ordinal()]) {
                        case 4:
                        case 5:
                        case 6:
                        case 7:
                            it = it2;
                            float[] bezier = uniformValue.getBezier();
                            String name = uniformValue.getName();
                            Object[] values = uniformValue.getValues();
                            ArrayList arrayList2 = new ArrayList(values.length);
                            for (Object obj : values) {
                                if (obj instanceof Integer) {
                                    f = (float) ((Number) obj).intValue();
                                } else if (obj instanceof Float) {
                                    f = ((Number) obj).floatValue();
                                } else {
                                    throw new IllegalArgumentException(lda.b("Invalid value type for parameter ", uniformValue.getName()));
                                }
                                arrayList2.add(Float.valueOf(f));
                            }
                            c2 = 0;
                            j2 = 400;
                            hashMap.put(uniformValue.getName(), new ese(new vre(name, CollectionsKt.toFloatArray(arrayList2), new PathInterpolator(bezier[0], bezier[1], bezier[2], bezier[3]), 400), ukVar));
                            break;
                        case 8:
                        default:
                            it = it2;
                            c2 = c3;
                            break;
                        case 9:
                            it = it2;
                            float[] bezier2 = uniformValue.getBezier();
                            String name2 = uniformValue.getName();
                            String name3 = uniformValue.getName();
                            Object obj2 = uniformValue.getValues()[0];
                            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Float");
                            hashMap.put(name2, new dse(new vre(name3, (Float) obj2, new PathInterpolator(bezier2[0], bezier2[1], bezier2[2], bezier2[3]), uniformValue.getDuration()), ukVar));
                            j2 = 400;
                            c2 = 0;
                            break;
                        case 10:
                            String name4 = uniformValue.getName();
                            String name5 = uniformValue.getName();
                            Object obj3 = uniformValue.getValues()[c3];
                            Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.Int");
                            it = it2;
                            hashMap.put(name4, new ise(new vre(name5, (Integer) obj3, pathInterpolator, j2), ukVar));
                            j2 = 400;
                            c2 = 0;
                            break;
                    }
                    i++;
                    c3 = c2;
                    it2 = it;
                }
                hashMap.size();
                arrayList.add(hashMap);
                j = j2;
            }
        }
    }

    public static void g(Uniform uniform, HashMap hashMap) {
        v93 v93 = new v93();
        String name = uniform.getName();
        Intrinsics.checkNotNullParameter(name, "<set-?>");
        v93.f11148a = name;
        UniformType type = uniform.getType();
        Intrinsics.checkNotNullParameter(type, "<set-?>");
        v93.b = type;
        if (!Intrinsics.areEqual(uniform.getName(), "iResolution")) {
            switch (b.f16216a[uniform.getType().ordinal()]) {
                case 1:
                case 2:
                case 3:
                    break;
                case 4:
                case 5:
                    float[] fArr = {uniform.getX(), uniform.getY(), uniform.getZ(), uniform.getW()};
                    Intrinsics.checkNotNullParameter(fArr, "values");
                    v93.c = fArr;
                    break;
                case 6:
                    float[] fArr2 = {uniform.getX(), uniform.getY(), uniform.getZ()};
                    Intrinsics.checkNotNullParameter(fArr2, "values");
                    v93.c = fArr2;
                    break;
                case 7:
                    float[] fArr3 = {uniform.getX(), uniform.getY()};
                    Intrinsics.checkNotNullParameter(fArr3, "values");
                    v93.c = fArr3;
                    break;
                case 8:
                    Object value = uniform.getValue();
                    Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.Float");
                    v93.c((Float) value);
                    break;
                case 9:
                    Object value2 = uniform.getValue();
                    Intrinsics.checkNotNull(value2, "null cannot be cast to non-null type kotlin.Float");
                    v93.c((Float) value2);
                    break;
                case 10:
                    Object value3 = uniform.getValue();
                    Intrinsics.checkNotNull(value3, "null cannot be cast to non-null type kotlin.Int");
                    v93.c((Integer) value3);
                    break;
                default:
                    String name2 = uniform.getType().name();
                    Log.w("VFX:AbsAnimator", "Unsupported uniform type: " + name2);
                    break;
            }
        }
        hashMap.put(uniform.getName(), v93);
    }

    public static void h(go goVar, Object[] objArr) {
        float f;
        if (goVar instanceof dse) {
            Object obj = objArr[0];
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Float");
            ((dse) goVar).b((Float) obj);
        } else if (goVar instanceof ise) {
            Object obj2 = objArr[0];
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Int");
            ((ise) goVar).b((Integer) obj2);
        } else if (goVar instanceof ese) {
            ese ese = (ese) goVar;
            ArrayList arrayList = new ArrayList(objArr.length);
            for (Object obj3 : objArr) {
                if (obj3 instanceof Integer) {
                    f = (float) ((Number) obj3).intValue();
                } else if (obj3 instanceof Float) {
                    f = ((Number) obj3).floatValue();
                } else {
                    throw new IllegalArgumentException("cannot convert");
                }
                arrayList.add(Float.valueOf(f));
            }
            ese.b(CollectionsKt.toFloatArray(arrayList));
        }
    }

    public final void a(AnimLine animLine, zoa zoa, wia wia) {
        Intrinsics.checkNotNullParameter(animLine, "animLine");
        String name = animLine.getName();
        Iterator<Map<String, zha<?>>> it = this.f.iterator();
        boolean z = false;
        while (it.hasNext()) {
            Iterator<Map.Entry<String, zha<?>>> it2 = it.next().entrySet().iterator();
            while (true) {
                if (it2.hasNext()) {
                    Map.Entry<String, zha<?>> next = it2.next();
                    zha<?> value = next.getValue();
                    if (Intrinsics.areEqual(next.getKey(), name)) {
                        Intrinsics.checkNotNullParameter(animLine, "animLine");
                        Intrinsics.checkNotNullParameter(value, PluginConfig.XML_TAG_PARAMETER);
                        animLine.setUpdate(new tk(value));
                        Intrinsics.checkNotNullParameter(animLine, "animLine");
                        Intrinsics.checkNotNullParameter(value, PluginConfig.XML_TAG_PARAMETER);
                        animLine.setPop(new sk(value));
                        z = true;
                        continue;
                        break;
                    }
                }
            }
            if (z) {
                break;
            }
        }
        v93 c2 = c(animLine.getName());
        if (c2 != null) {
            animLine.setChannelData(c2);
        }
        animLine.setUpdate(zoa);
        animLine.setPop(wia);
    }

    public final void b(String str, Function1<? super Animator, Unit> function1) {
        AnimatorType animatorType = AnimatorType.Animator;
        HashMap<String, Animator> hashMap = this.c;
        if (hashMap != null && hashMap.containsKey(str)) {
            Animator animator = hashMap.get(str);
            Intrinsics.checkNotNull(animator);
            function1.invoke(animator);
        }
    }

    public final v93 c(String str) {
        Intrinsics.checkNotNullParameter(str, "uniformName");
        Set<Map.Entry<Integer, HashMap<String, v93>>> entrySet = this.d.entrySet();
        Intrinsics.checkNotNullExpressionValue(entrySet, "<get-entries>(...)");
        return (v93) SequencesKt.firstOrNull(SequencesKt.mapNotNull(CollectionsKt.asSequence(entrySet), new c(str)));
    }

    public HashMap<String, Animator> d(zoa zoa, wia wia) {
        HashMap<String, AnimatorValue> animParams;
        COEData cOEData = this.f16214a;
        Layer layer = (Layer) ArraysKt.getOrNull(cOEData.getLayers(), this.b);
        HashMap<String, Animator> hashMap = this.c;
        if (!(layer == null || (animParams = layer.getAnimParams()) == null)) {
            for (Map.Entry<String, AnimatorValue> entry : animParams.entrySet()) {
                String key = entry.getKey();
                AnimatorValue value = entry.getValue();
                Intrinsics.checkNotNullParameter(key, "animName");
                Intrinsics.checkNotNullParameter(value, "animatorValue");
                for (AnimLine animLine : value.getAnimLines()) {
                    a(animLine, zoa, wia);
                }
                Animator animator = new Animator(value, cOEData.getExpressions(), this.e);
                animator.init();
                hashMap.put(key, animator);
            }
        }
        return hashMap;
    }

    public final void f() {
        PostProcessorData[] postProcessor;
        RendPass[] render;
        Layer layer = (Layer) ArraysKt.getOrNull(this.f16214a.getLayers(), this.b);
        HashMap<Integer, HashMap<String, v93>> hashMap = this.d;
        if (!(layer == null || (render = layer.getRender()) == null)) {
            int length = render.length;
            int i = 0;
            int i2 = 0;
            while (i < length) {
                RendPass rendPass = render[i];
                int i3 = i2 + 1;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                hashMap.put(Integer.valueOf(i2), linkedHashMap);
                Set<String> keySet = rendPass.getUniforms().keySet();
                Intrinsics.checkNotNullExpressionValue(keySet, "<get-keys>(...)");
                for (String str : keySet) {
                    Uniform uniform = rendPass.getUniforms().get(str);
                    if (uniform != null) {
                        Intrinsics.checkNotNull(uniform);
                        g(uniform, linkedHashMap);
                    }
                }
                Effect[] effects = rendPass.getEffects();
                if (effects != null) {
                    for (Effect effect : effects) {
                        for (Map.Entry<String, Uniform> entry : effect.getUniforms().entrySet()) {
                            g(entry.getValue(), linkedHashMap);
                        }
                    }
                }
                i++;
                i2 = i3;
            }
        }
        if (!(layer == null || (postProcessor = layer.getPostProcessor()) == null)) {
            for (PostProcessorData postProcessorData : postProcessor) {
                HashMap<String, v93> hashMap2 = hashMap.get(0);
                for (Map.Entry<String, Uniform> entry2 : postProcessorData.getProperties().entrySet()) {
                    entry2.getKey();
                    Uniform value = entry2.getValue();
                    if (hashMap2 != null) {
                        g(value, hashMap2);
                    }
                }
            }
        }
    }

    @Override // com.oplus.vfxsdk.common.e
    public final HashMap<String, PassParams[]> getAllTrigers() {
        Layer layer;
        Layer[] layers = this.f16214a.getLayers();
        if (layers == null || (layer = (Layer) ArraysKt.getOrNull(layers, this.b)) == null) {
            return null;
        }
        return layer.getParams();
    }

    @Override // com.oplus.vfxsdk.common.e
    public final PassParams[] getTriger(String str) {
        Layer layer;
        HashMap<String, PassParams[]> params;
        Intrinsics.checkNotNullParameter(str, "stateKey");
        Layer[] layers = this.f16214a.getLayers();
        if (layers == null || (layer = (Layer) ArraysKt.getOrNull(layers, this.b)) == null || (params = layer.getParams()) == null) {
            return null;
        }
        return params.get(str);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r9v9, resolved type: float[] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x00e6, code lost:
        if (((java.lang.Number) ((com.oplus.aiunit.vision.dse) r13).c).floatValue() == ((java.lang.Number) r11).floatValue()) goto L_0x0110;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x010e, code lost:
        if (((java.lang.Number) ((com.oplus.aiunit.vision.ise) r13).c).intValue() == ((java.lang.Number) r11).intValue()) goto L_0x0110;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x0110, code lost:
        r16 = r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:63:0x0135, code lost:
        if ((r15.length == 0) != false) goto L_0x0185;
     */
    /* JADX WARNING: Removed duplicated region for block: B:117:0x025f  */
    /* JADX WARNING: Removed duplicated region for block: B:160:0x027e A[SYNTHETIC] */
    @Override // com.oplus.vfxsdk.common.e
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onTriger(java.lang.String r21, boolean r22, kotlin.jvm.functions.Function0<kotlin.Unit> r23) {
        /*
        // Method dump skipped, instructions count: 928
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.vfxsdk.common.a.onTriger(java.lang.String, boolean, kotlin.jvm.functions.Function0):void");
    }
}
