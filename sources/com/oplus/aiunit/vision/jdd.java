package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.gallery.standard_lib.graphics.StyleData;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: MultiThumbnailTask.kt */
@SourceDebugExtension({"SMAP\nMultiThumbnailTask.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultiThumbnailTask.kt\ncom/oplus/gallery/business_lib/viewmodel/loader/MultiThumbnailTask$doSubDecodeImage$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,307:1\n1#2:308\n*E\n"})
/* loaded from: classes8.dex */
public final class jdd extends Lambda implements Function2<Integer, qlc, Unit> {
    final /* synthetic */ Function3<pxa<Bitmap>, qlc, Integer, Unit> $onSubDecodeImageResult;
    final /* synthetic */ StyleData $subThumbStyle;
    final /* synthetic */ kdd this$0;

    /* compiled from: MultiThumbnailTask.kt */
    @SourceDebugExtension({"SMAP\nMultiThumbnailTask.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultiThumbnailTask.kt\ncom/oplus/gallery/business_lib/viewmodel/loader/MultiThumbnailTask$doSubDecodeImage$1$job$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,307:1\n1#2:308\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function1<ecb<Bitmap>, Unit> {
        final /* synthetic */ kdd this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(kdd kdd) {
            super(1);
            this.this$0 = kdd;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ecb<Bitmap> ecb) {
            invoke(ecb);
            return Unit.INSTANCE;
        }

        public final void invoke(ecb<Bitmap> ecb) {
            Intrinsics.checkNotNullParameter(ecb, "job");
            kdd kdd = this.this$0;
            synchronized (kdd.t) {
                kdd.j().remove(ecb);
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: kotlin.jvm.functions.Function3<? super com.oplus.aiunit.vision.pxa<android.graphics.Bitmap>, ? super com.oplus.aiunit.vision.qlc, ? super java.lang.Integer, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jdd(kdd kdd, StyleData styleData, Function3<? super pxa<Bitmap>, ? super qlc, ? super Integer, Unit> function3) {
        super(2);
        this.this$0 = kdd;
        this.$subThumbStyle = styleData;
        this.$onSubDecodeImageResult = function3;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Integer num, qlc qlc) {
        invoke(num, qlc);
        return Unit.INSTANCE;
    }

    public final void invoke(Integer num, qlc qlc) {
        Intrinsics.checkNotNullParameter(num, "index");
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        kdd kdd = this.this$0;
        StyleData styleData = this.$subThumbStyle;
        Function3<pxa<Bitmap>, qlc, Integer, Unit> function3 = this.$onSubDecodeImageResult;
        int intValue = num.intValue();
        a aVar = new a(this.this$0);
        kdd.getClass();
        hdd hdd = new hdd(kdd, qlc, styleData, function3, intValue, aVar);
        kdd kdd2 = this.this$0;
        synchronized (kdd2.t) {
            kdd2.j().add(hdd);
        }
        this.this$0.o.h(hdd);
    }
}
