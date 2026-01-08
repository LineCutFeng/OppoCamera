package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import com.oplus.gallery.framework.abilities.editing.sink.f;
import com.oplus.gallery.photoeditor.editingvvm.olive.h;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: OliveVM.kt */
@SourceDebugExtension({"SMAP\nOliveVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OliveVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/OliveVM$getPreviewCoverWithoutParametricEffect$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,2607:1\n1045#2:2608\n766#2:2609\n857#2,2:2610\n*S KotlinDebug\n*F\n+ 1 OliveVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/OliveVM$getPreviewCoverWithoutParametricEffect$1\n*L\n798#1:2608\n799#1:2609\n799#1:2610,2\n*E\n"})
/* loaded from: classes10.dex */
public final class z4e extends Lambda implements Function2<Bitmap, rba, Unit> {
    final /* synthetic */ Function2<Bitmap, rba, Unit> $coverResult;
    final /* synthetic */ List<yde> $parametricRecordList;
    final /* synthetic */ h this$0;

    /* compiled from: OliveVM.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ Bitmap $bitmap;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Bitmap bitmap) {
            super(0);
            this.$bitmap = bitmap;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[getPreviewCoverWithoutParametricEffect], effectBmpSink bitmap wh=");
            zgl.a(this.$bitmap, sb, FileHighlighter.PARAMS_DIVIDER);
            sb.append(this.$bitmap.getHeight());
            return sb.toString();
        }
    }

    /* compiled from: Comparisons.kt */
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 OliveVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/OliveVM$getPreviewCoverWithoutParametricEffect$1\n*L\n1#1,328:1\n798#2:329\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class b<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Integer.valueOf(bee.a((yde) t, true)), Integer.valueOf(bee.a((yde) t2, true)));
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function2<? super android.graphics.Bitmap, ? super com.oplus.aiunit.vision.rba, kotlin.Unit> */
    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: java.util.List<? extends com.oplus.aiunit.vision.yde> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public z4e(h hVar, Function2<? super Bitmap, ? super rba, Unit> function2, List<? extends yde> list) {
        super(2);
        this.this$0 = hVar;
        this.$coverResult = function2;
        this.$parametricRecordList = list;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap, rba rba) {
        invoke(bitmap, rba);
        return Unit.INSTANCE;
    }

    public final void invoke(Bitmap bitmap, rba rba) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        kg8.c("OliveVM", 3, new a(bitmap));
        h hVar = this.this$0;
        f fVar = hVar.n;
        if (fVar != null) {
            hVar.f9810a.b.K(fVar.c(), fVar);
            hVar.n = null;
        }
        this.$coverResult.invoke(bitmap, rba);
        ArrayList arrayList = new ArrayList();
        for (Object obj : CollectionsKt.reversed(CollectionsKt.sortedWith(this.$parametricRecordList, new b()))) {
            if (true ^ ((yde) obj).d) {
                arrayList.add(obj);
            }
        }
        this.this$0.f9810a.b.k(arrayList, b77.a(wh1.d), true);
    }
}
