package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.aiunit.vision.re8;
import com.oplus.gallery.pictureeditorpage.base.processor.beauty.BeautyEntry;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AiIDPhotoBeautySheet.kt */
/* loaded from: classes10.dex */
public final class t40 extends hp {
    public qd1 x;
    public a02 y;
    public tz1 z;

    /* compiled from: AiIDPhotoBeautySheet.kt */
    /* loaded from: classes10.dex */
    public static final class a implements re8.a<Object> {

        /* renamed from: a  reason: collision with root package name */
        public final t40 f10207a;

        public a(t40 t40) {
            Intrinsics.checkNotNullParameter(t40, "mSheet");
            this.f10207a = t40;
        }

        @Override // com.oplus.aiunit.vision.re8.a
        public final boolean a(re8.c cVar) {
            Intrinsics.checkNotNullParameter(cVar, "jc");
            return true;
        }

        @Override // com.oplus.aiunit.vision.re8.a
        public final Object b(re8.c cVar) {
            tz1 tz1;
            Intrinsics.checkNotNullParameter(cVar, "jc");
            if (!cVar.b && (tz1 = this.f10207a.z) != null) {
                tz1.d();
            }
            return null;
        }

        @Override // com.oplus.aiunit.vision.re8.a
        public final boolean onRelease() {
            return false;
        }
    }

    /* compiled from: AiIDPhotoBeautySheet.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isLimitSize;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(boolean z) {
            super(0);
            this.$isLimitSize = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "checkSize, isLimitSize " + this.$isLimitSize;
        }
    }

    /* compiled from: AiIDPhotoBeautySheet.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "checkSize, imagePack?.bitmap is null";
        }
    }

    /* compiled from: AiIDPhotoBeautySheet.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "checkSize, bfEngine is null!";
        }
    }

    /* compiled from: AiIDPhotoBeautySheet.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ t40 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(t40 t40) {
            super(0);
            this.this$0 = t40;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return c21.b(new StringBuilder("[onCreate] imagePack is null: "), this.this$0.c0() == null, ", bitmap: null");
        }
    }

    public t40() {
        this.h = true;
    }

    @Override // com.oplus.aiunit.vision.hp, com.oplus.aiunit.vision.ljk
    public final void F() {
        Bitmap bitmap;
        tz1 tz1 = new tz1(this.f);
        this.z = tz1;
        tz1.c();
        super.F();
        qd1 qd1 = new qd1(this);
        this.x = qd1;
        tz1 tz12 = this.z;
        if (tz12 != null) {
            tz12.d = qd1;
        }
        if (tz12 != null) {
            y40 c0 = c0();
            if (c0 != null) {
                bitmap = c0.f10082a;
            } else {
                bitmap = null;
            }
            tz12.e(bitmap);
        }
    }

    @Override // com.oplus.aiunit.vision.m40, com.oplus.aiunit.vision.ljk
    public final void G() {
        super.G();
        this.f.a(new a(this));
    }

    @Override // com.oplus.aiunit.vision.hp, com.oplus.aiunit.vision.ljk
    public final void H(re8.c cVar) {
        sz1 b2;
        Intrinsics.checkNotNullParameter(cVar, "jc");
        a02 a02 = this.y;
        if (a02 != null) {
            tz1 tz1 = this.z;
            if (!(tz1 == null || (b2 = tz1.b()) == null)) {
                b2.f();
            }
            a02.c(null, 0, 0);
        }
        super.H(cVar);
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void J() {
        this.p = null;
        a02 a02 = this.y;
        if (a02 != null) {
            a02.f();
        }
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void O() {
        V();
        a02 a02 = this.y;
        if (a02 != null) {
            a02.j();
        }
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void S() {
        super.S();
        tz1 tz1 = this.z;
        if (tz1 != null) {
            tz1.d = this.x;
        }
    }

    @Override // com.oplus.aiunit.vision.hp
    public final void e0() {
        sz1 b2;
        Unit unit;
        Bitmap bitmap;
        boolean z;
        tz1 tz1 = this.z;
        if (tz1 == null || (b2 = tz1.b()) == null) {
            kg8.H("AiIDPhotoBeautySheet", 3, d.INSTANCE);
            return;
        }
        y40 c0 = c0();
        if (c0 == null || (bitmap = c0.f10082a) == null) {
            unit = null;
        } else {
            if (bitmap.getWidth() < 50 || bitmap.getHeight() < 50) {
                z = true;
            } else {
                z = false;
            }
            kg8.H("AiIDPhotoBeautySheet", 3, new b(z));
            boolean z2 = !z;
            synchronized (b2) {
                b2.c = z2;
            }
            unit = Unit.INSTANCE;
        }
        if (unit == null) {
            kg8.s("AiIDPhotoBeautySheet", 3, null, c.INSTANCE, 4);
        }
    }

    @Override // com.oplus.aiunit.vision.hp
    public final void g0(BeautyEntry beautyEntry, HashMap hashMap, int i, boolean z) {
        Unit unit;
        sz1 sz1;
        a02 a02 = this.y;
        if (a02 != null) {
            HashMap hashMap2 = new HashMap(hashMap);
            tz1 tz1 = this.z;
            if (tz1 != null) {
                sz1 = tz1.b();
            } else {
                sz1 = null;
            }
            a02.k(sz1, this.g, beautyEntry, hashMap2, this);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            kg8.o("AiIDPhotoBeautySheet", "doJob, mProcessor is NULL!", null);
        }
    }

    @Override // com.oplus.aiunit.vision.hp
    public final void h0() {
        a02 a02 = new a02(this.f);
        a02.g(this);
        this.y = a02;
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final String x() {
        return "AiIDPhotoBeautySheet";
    }
}
