package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import com.oplus.aiunit.vision.b4a;
import com.oplus.gallery.framework.abilities.editing.effect.AvEffect;
import com.oplus.gallery.framework.app.GalleryApplication;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: FilterVM.kt */
@SourceDebugExtension({"SMAP\nFilterVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FilterVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/filter/FilterVM$createThumbnailsSink$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1379:1\n1#2:1380\n*E\n"})
/* loaded from: classes10.dex */
public final class i18 extends Lambda implements Function4<Bitmap, Integer, Integer, Integer, Unit> {
    final /* synthetic */ int $argSize;
    final /* synthetic */ Ref.IntRef $currentTraversalIndex;
    final /* synthetic */ b4a $editor;
    final /* synthetic */ Ref.BooleanRef $isAddEffect;
    final /* synthetic */ Ref.IntRef $left;
    final /* synthetic */ Ref.BooleanRef $moveToRight;
    final /* synthetic */ Ref.IntRef $right;
    final /* synthetic */ Ref.IntRef $traversalCount;
    final /* synthetic */ g18 this$0;

    /* compiled from: FilterVM.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ Bitmap $bitmap;
        final /* synthetic */ Ref.IntRef $currentTraversalIndex;
        final /* synthetic */ int $height;
        final /* synthetic */ int $responseCode;
        final /* synthetic */ Ref.IntRef $traversalCount;
        final /* synthetic */ int $width;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Bitmap bitmap, int i, int i2, Ref.IntRef intRef, int i3, Ref.IntRef intRef2) {
            super(0);
            this.$bitmap = bitmap;
            this.$width = i;
            this.$height = i2;
            this.$traversalCount = intRef;
            this.$responseCode = i3;
            this.$currentTraversalIndex = intRef2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getThumbnailEffectList], bitmap = " + this.$bitmap + ", width = " + this.$width + ", height = " + this.$height + ", traversalCount = " + this.$traversalCount.element + ", responseCode = " + this.$responseCode + ", currentTraversalIndex = " + this.$currentTraversalIndex.element;
        }
    }

    /* compiled from: FilterVM.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getThumbnailEffectList] traversalCount is greater or equal to argSize";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public i18(Ref.IntRef intRef, g18 g18, Ref.IntRef intRef2, Ref.BooleanRef booleanRef, Ref.IntRef intRef3, Ref.IntRef intRef4, int i, b4a b4a, Ref.BooleanRef booleanRef2) {
        super(4);
        this.$traversalCount = intRef;
        this.this$0 = g18;
        this.$currentTraversalIndex = intRef2;
        this.$moveToRight = booleanRef;
        this.$left = intRef3;
        this.$right = intRef4;
        this.$argSize = i;
        this.$editor = b4a;
        this.$isAddEffect = booleanRef2;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function4
    public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap, Integer num, Integer num2, Integer num3) {
        invoke(bitmap, num.intValue(), num2.intValue(), num3.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(Bitmap bitmap, int i, int i2, int i3) {
        Rect[] rectArr;
        rn7 D6;
        List<Rect> list;
        Ref.IntRef intRef;
        int i4;
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        kg8.c("FilterVM", 5, new a(bitmap, i, i2, this.$traversalCount, i3, this.$currentTraversalIndex));
        boolean z = true;
        if (this.$traversalCount.element < 0) {
            this.this$0.A.add(new y4m(0, bitmap));
        } else {
            this.this$0.A.add(new y4m(this.$currentTraversalIndex.element + 1, bitmap));
            Ref.BooleanRef booleanRef = this.$moveToRight;
            if ((booleanRef.element || this.$left.element == 0) && (i4 = (intRef = this.$right).element) < this.$argSize - 1) {
                Ref.IntRef intRef2 = this.$currentTraversalIndex;
                int i5 = i4 + 1;
                intRef.element = i5;
                intRef2.element = i5;
                booleanRef.element = false;
            } else {
                Ref.IntRef intRef3 = this.$left;
                int i6 = intRef3.element;
                if (i6 > 0) {
                    Ref.IntRef intRef4 = this.$currentTraversalIndex;
                    int i7 = i6 - 1;
                    intRef3.element = i7;
                    intRef4.element = i7;
                }
                booleanRef.element = this.$right.element < this.$argSize - 1;
            }
        }
        g18 g18 = this.this$0;
        k8i<List<y4m>> k8i = g18.h;
        if (k8i != null) {
            k8i.a(g18.A);
        }
        Ref.IntRef intRef5 = this.$traversalCount;
        int i8 = intRef5.element + 1;
        intRef5.element = i8;
        if (i8 >= this.$argSize) {
            kg8.c("FilterVM", 5, b.INSTANCE);
            this.this$0.v();
            return;
        }
        g18 g182 = this.this$0;
        if (i8 < 2) {
            z = false;
        }
        g182.z = z;
        String str = g182.o.j;
        d4a d4a = null;
        if (Intrinsics.areEqual("ccd_base_cold.bin", str) || Intrinsics.areEqual("ccd_base_warm.bin", str)) {
            g18 g183 = this.this$0;
            if (bitmap == null) {
                g183.getClass();
                rectArr = null;
            } else {
                Context applicationContext = g183.d.getApplicationContext();
                GalleryApplication galleryApplication = applicationContext instanceof GalleryApplication ? (GalleryApplication) applicationContext : null;
                faa faa = (faa) (galleryApplication != null ? galleryApplication.a(faa.class) : null);
                rectArr = (faa == null || (D6 = faa.D6()) == null || (list = D6.G7(bitmap).f8137a) == null) ? null : (Rect[]) list.toArray(new Rect[0]);
                kg8.c("FilterVM", 5, new j18(rectArr));
            }
            k8i<Rect[]> k8i2 = this.this$0.m;
            if (k8i2 != null) {
                k8i2.a(rectArr);
            }
        }
        g18 g184 = this.this$0;
        ArrayList arrayList = g184.q;
        AvEffect.n nVar = arrayList != null ? (AvEffect.n) arrayList.get(this.$currentTraversalIndex.element) : null;
        b4a b4a = this.$editor;
        a4a a4a = this.this$0.v;
        Ref.BooleanRef booleanRef2 = this.$isAddEffect;
        boolean z2 = booleanRef2.element;
        booleanRef2.element = false;
        Unit unit = Unit.INSTANCE;
        if (nVar != null) {
            k18 k18 = new k18(nVar, g184);
            if (z2) {
                if (a4a != null) {
                    d4a = b4a.a.c(b4a, a4a, AvEffect.t.f14121a, false, k18, 12);
                }
                g184.s = d4a;
                return;
            }
            d4a d4a2 = g184.s;
            if (d4a2 != null) {
                b4a.a.d(b4a, d4a2, false, k18, 6);
            }
        }
    }
}
