package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.aiunit.vision.wp4;
import com.oplus.gallery.framework.abilities.editing.sink.IAvSink;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PreProcessHelper.kt */
@SourceDebugExtension({"SMAP\nPreProcessHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PreProcessHelper.kt\ncom/oplus/gallery/photoeditor/editingvvm/aicomposition/vm/editabilityhelper/PreProcessHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,186:1\n766#2:187\n857#2,2:188\n766#2:190\n857#2,2:191\n1045#2:193\n*S KotlinDebug\n*F\n+ 1 PreProcessHelper.kt\ncom/oplus/gallery/photoeditor/editingvvm/aicomposition/vm/editabilityhelper/PreProcessHelper\n*L\n138#1:187\n138#1:188,2\n172#1:190\n172#1:191,2\n174#1:193\n*E\n"})
/* loaded from: classes10.dex */
public final class qlh {

    /* renamed from: a  reason: collision with root package name */
    public final EditingVM f9049a;
    public final xpa b;
    public com.oplus.gallery.framework.abilities.editing.sink.a c;
    public com.oplus.gallery.framework.abilities.editing.sink.a d;
    public List<? extends yde> e;

    /* compiled from: PreProcessHelper.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function1<Bitmap, Unit> {
        final /* synthetic */ Function2<Boolean, Bitmap, Unit> $result;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function2<? super java.lang.Boolean, ? super android.graphics.Bitmap, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Function2<? super Boolean, ? super Bitmap, Unit> function2) {
            super(1);
            this.$result = function2;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap) {
            invoke(bitmap);
            return Unit.INSTANCE;
        }

        public final void invoke(Bitmap bitmap) {
            Intrinsics.checkNotNullParameter(bitmap, "it");
            this.$result.invoke(Boolean.TRUE, bitmap);
        }
    }

    /* compiled from: PreProcessHelper.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function1<Bitmap, Unit> {
        final /* synthetic */ Function2<Boolean, Bitmap, Unit> $result;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function2<? super java.lang.Boolean, ? super android.graphics.Bitmap, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Function2<? super Boolean, ? super Bitmap, Unit> function2) {
            super(1);
            this.$result = function2;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap) {
            invoke(bitmap);
            return Unit.INSTANCE;
        }

        public final void invoke(Bitmap bitmap) {
            Intrinsics.checkNotNullParameter(bitmap, "nonParametricBitmap");
            this.$result.invoke(Boolean.FALSE, bitmap);
        }
    }

    public qlh(EditingVM editingVM) {
        Intrinsics.checkNotNullParameter(editingVM, "editingVM");
        this.f9049a = editingVM;
        this.b = editingVM.x;
    }

    public final void a(Function2<? super Boolean, ? super Bitmap, Unit> function2) {
        Intrinsics.checkNotNullParameter(function2, "result");
        List<? extends yde> b2 = ix.b(this.b);
        this.e = b2;
        boolean isEmpty = b2.isEmpty();
        EditingVM editingVM = this.f9049a;
        if (isEmpty) {
            a aVar = new a(function2);
            Intrinsics.checkNotNullParameter(aVar, "result");
            long currentTimeMillis = System.currentTimeMillis();
            int i = wp4.b.d;
            com.oplus.gallery.framework.abilities.editing.sink.a aVar2 = new com.oplus.gallery.framework.abilities.editing.sink.a(i, i, new rlh(aVar, this, currentTimeMillis));
            editingVM.b.c(IAvSink.AvSinkType.BITMAP, aVar2);
            this.c = aVar2;
            return;
        }
        b bVar = new b(function2);
        kg8.c("AiCompositionProxy", 3, new olh(b2));
        int i2 = wp4.b.d;
        com.oplus.gallery.framework.abilities.editing.sink.a aVar3 = new com.oplus.gallery.framework.abilities.editing.sink.a(i2, i2, new plh(bVar, this));
        this.d = aVar3;
        ArrayList arrayList = new ArrayList();
        for (Object obj : b2) {
            if (!((yde) obj).d) {
                arrayList.add(obj);
            }
        }
        a0k.l(editingVM.b, arrayList, aVar3, false, 10);
        this.d = null;
    }
}
