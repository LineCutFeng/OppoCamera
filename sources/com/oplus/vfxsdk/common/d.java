package com.oplus.vfxsdk.common;

import com.oplus.aiunit.vision.oca;
import com.oplus.aiunit.vision.v93;
import com.oplus.aiunit.vision.wia;
import com.oplus.aiunit.vision.zoa;
import java.util.HashMap;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AnimatorNative.kt */
@SourceDebugExtension({"SMAP\nAnimatorNative.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimatorNative.kt\ncom/oplus/vfxsdk/common/AnimatorNative\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,82:1\n215#2:83\n216#2:86\n13309#3,2:84\n*S KotlinDebug\n*F\n+ 1 AnimatorNative.kt\ncom/oplus/vfxsdk/common/AnimatorNative\n*L\n70#1:83\n70#1:86\n72#1:84,2\n*E\n"})
/* loaded from: classes4.dex */
public final class d extends a {
    public final d j = this;
    public final HashMap<String, v93> k = new HashMap<>();
    public final C1063d l = new C1063d();
    public final c m = new c();

    /* compiled from: AnimatorNative.kt */
    /* loaded from: classes4.dex */
    public static final class a implements zoa {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ v93 f16218a;
        public final /* synthetic */ AnimLine b;

        public a(v93 v93, AnimLine animLine) {
            this.f16218a = v93;
            this.b = animLine;
        }

        @Override // com.oplus.aiunit.vision.zoa
        public final void a(Object obj, String str) {
            Intrinsics.checkNotNullParameter(str, "key");
            Intrinsics.checkNotNullParameter(obj, "value");
            this.f16218a.a(this.b.getIndex(), obj);
        }

        @Override // com.oplus.aiunit.vision.zoa
        public final void b(v93 v93, String str, Float f, int i) {
            zoa.a.a(this, str, f);
        }
    }

    /* compiled from: AnimatorNative.kt */
    /* loaded from: classes4.dex */
    public static final class b implements wia {
        @Override // com.oplus.aiunit.vision.wia
        public final Object a(v93 v93, String str, int i) {
            Object b;
            Intrinsics.checkNotNullParameter(str, "key");
            if (v93 == null || (b = v93.b(i)) == null) {
                return new Object();
            }
            return b;
        }
    }

    /* compiled from: AnimatorNative.kt */
    /* loaded from: classes4.dex */
    public static final class c implements wia {
        @Override // com.oplus.aiunit.vision.wia
        public final Object a(v93 v93, String str, int i) {
            Object b;
            Intrinsics.checkNotNullParameter(str, "key");
            if (v93 == null || (b = v93.b(i)) == null) {
                return new Object();
            }
            return b;
        }
    }

    /* compiled from: AnimatorNative.kt */
    /* renamed from: com.oplus.vfxsdk.common.d$d  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public static final class C1063d implements zoa {
        @Override // com.oplus.aiunit.vision.zoa
        public final void a(Object obj, String str) {
            Intrinsics.checkNotNullParameter(str, "key");
            Intrinsics.checkNotNullParameter(obj, "value");
        }

        @Override // com.oplus.aiunit.vision.zoa
        public final void b(v93 v93, String str, Float f, int i) {
            Intrinsics.checkNotNullParameter(str, "key");
            Intrinsics.checkNotNullParameter(f, "value");
            if (v93 != null) {
                v93.a(i, f);
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public d(COEData cOEData, int i) {
        super(cOEData, i);
        Intrinsics.checkNotNullParameter(cOEData, "coeData");
    }

    @Override // com.oplus.vfxsdk.common.a
    public final HashMap<String, Animator> d(zoa zoa, wia wia) {
        return super.d(this.l, this.m);
    }

    @Override // com.oplus.vfxsdk.common.e
    public final a getAnimator() {
        return this.j;
    }

    public final void i(Animator animator, AnimLine animLine, zoa zoa) {
        v93 v93;
        float f;
        Intrinsics.checkNotNullParameter(animator, "animator");
        Intrinsics.checkNotNullParameter(animLine, "animeLine");
        Intrinsics.checkNotNullParameter(zoa, "builtinUpdate");
        COEParse.Companion.getClass();
        String str = (String) COEParse.access$getBuiltinAnimLineMap$cp().get(animLine.getKey());
        if (str != null) {
            HashMap<String, v93> hashMap = this.k;
            if (hashMap.containsKey(str)) {
                v93 = hashMap.get(str);
            } else {
                v93 = new v93();
            }
            Intrinsics.checkNotNull(v93);
            v93.getClass();
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            v93.f11148a = str;
            UniformType type = animLine.getType();
            Intrinsics.checkNotNullParameter(type, "<set-?>");
            v93.b = type;
            oca oca = (oca) ArraysKt.getOrNull(animLine.getAnimKeys(), 0);
            if (oca != null) {
                f = oca.getValue();
            } else {
                f = 0.0f;
            }
            v93.a(animLine.getIndex(), Float.valueOf(f));
            animLine.setChannelData(v93);
            animator.setAnimLineUpdate(animLine.hashCode(), new a(v93, animLine));
            animator.setAnimLinePop(animLine.hashCode(), new b());
            hashMap.put(v93.f11148a, v93);
            v93.e = zoa;
        }
    }
}
