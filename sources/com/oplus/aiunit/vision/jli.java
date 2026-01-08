package com.oplus.aiunit.vision;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: RecycleOperation.kt */
@SourceDebugExtension({"SMAP\nRecycleOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecycleOperation.kt\ncom/oplus/gallery/recyclebinpage/RecycleOperation$deleteRecycledFiles$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,374:1\n1855#2,2:375\n1855#2:377\n1856#2:379\n1#3:378\n*S KotlinDebug\n*F\n+ 1 RecycleOperation.kt\ncom/oplus/gallery/recyclebinpage/RecycleOperation$deleteRecycledFiles$1$1\n*L\n319#1:375,2\n324#1:377\n324#1:379\n*E\n"})
/* loaded from: classes10.dex */
public final class jli extends Lambda implements Function1<List<? extends wli>, List<? extends wli>> {
    final /* synthetic */ Ref.IntRef $actualDeleteCount;
    final /* synthetic */ Context $context;
    final /* synthetic */ Ref.IntRef $deleteFailImageCount;
    final /* synthetic */ Ref.IntRef $deleteFailVideoCount;
    final /* synthetic */ naa $fileOperator;
    final /* synthetic */ boolean $isFromCloud;
    final /* synthetic */ ArrayList<String> $successFilePath;
    final /* synthetic */ uli this$0;

    /* compiled from: RecycleOperation.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function1<List<? extends wli>, Unit> {
        final /* synthetic */ ArrayList<wli> $resultList;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(ArrayList<wli> arrayList) {
            super(1);
            this.$resultList = arrayList;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends wli> list) {
            invoke((List<wli>) list);
            return Unit.INSTANCE;
        }

        public final void invoke(List<wli> list) {
            Intrinsics.checkNotNullParameter(list, "it");
            this.$resultList.addAll(list);
        }
    }

    /* compiled from: RecycleOperation.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ wli $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(wli wli) {
            super(0);
            this.$it = wli;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("deleteRecycledFiles, oldFilePath:");
            xr4.c(que.b, this.$it.f11752a, sb, ", operation:");
            sb.append(this.$it.h);
            return sb.toString();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jli(naa naa, Context context, uli uli, ArrayList<String> arrayList, Ref.IntRef intRef, Ref.IntRef intRef2, Ref.IntRef intRef3, boolean z) {
        super(1);
        this.$fileOperator = naa;
        this.$context = context;
        this.this$0 = uli;
        this.$successFilePath = arrayList;
        this.$deleteFailImageCount = intRef;
        this.$deleteFailVideoCount = intRef2;
        this.$actualDeleteCount = intRef3;
        this.$isFromCloud = z;
    }

    public final List<wli> invoke(List<wli> list) {
        ArrayList a2 = k90.a(list, "batchList");
        ArrayList arrayList = new ArrayList();
        naa naa = this.$fileOperator;
        if (naa != null) {
            naa.a(this.$context, list, new a(a2));
        } else {
            for (wli wli : list) {
                wli.h = true;
            }
            a2.addAll(list);
        }
        ArrayList<String> arrayList2 = this.$successFilePath;
        Ref.IntRef intRef = this.$deleteFailImageCount;
        Ref.IntRef intRef2 = this.$deleteFailVideoCount;
        Iterator it = a2.iterator();
        while (it.hasNext()) {
            wli wli2 = (wli) it.next();
            kg8.H("RecycleOperation", 3, new b(wli2));
            boolean z = wli2.h;
            int i = wli2.c;
            String str = wli2.f11752a;
            if (z) {
                if (str != null) {
                    arrayList2.add(str);
                }
                arrayList.add(Integer.valueOf(i));
            } else if (str != null) {
                File file = new File(str);
                if (file.exists()) {
                    file.delete();
                } else if (wli2.e == 1) {
                    intRef.element++;
                } else {
                    intRef2.element++;
                }
                arrayList.add(Integer.valueOf(i));
            }
        }
        if (arrayList.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        String E = m65.E("_id", arrayList);
        if (E != null) {
            Ref.IntRef intRef3 = this.$actualDeleteCount;
            intRef3.element = pja.a(E, null, "deleteRecycledFiles", this.$isFromCloud) + intRef3.element;
        }
        return CollectionsKt.emptyList();
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ List<? extends wli> invoke(List<? extends wli> list) {
        return invoke((List<wli>) list);
    }
}
