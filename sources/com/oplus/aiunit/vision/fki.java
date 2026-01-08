package com.oplus.aiunit.vision;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: RecycleBinAutoCleaner.kt */
/* loaded from: classes10.dex */
public final class fki extends Lambda implements Function1<List<? extends wli>, List<? extends wli>> {
    final /* synthetic */ Context $context;
    final /* synthetic */ ArrayList<String> $dataList;
    final /* synthetic */ naa $fileOperator;
    final /* synthetic */ ArrayList<String> $originalDataList;

    /* compiled from: RecycleBinAutoCleaner.kt */
    @SourceDebugExtension({"SMAP\nRecycleBinAutoCleaner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecycleBinAutoCleaner.kt\ncom/oplus/gallery/recyclebinpage/abnormaldataprocess/RecycleBinAutoCleaner$autoDeleteExpiredFile$4$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,342:1\n1855#2:343\n1856#2:345\n1#3:344\n*S KotlinDebug\n*F\n+ 1 RecycleBinAutoCleaner.kt\ncom/oplus/gallery/recyclebinpage/abnormaldataprocess/RecycleBinAutoCleaner$autoDeleteExpiredFile$4$1$1\n*L\n104#1:343\n104#1:345\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function1<List<? extends wli>, Unit> {
        final /* synthetic */ ArrayList<String> $dataList;
        final /* synthetic */ ArrayList<String> $originalDataList;

        /* compiled from: RecycleBinAutoCleaner.kt */
        /* renamed from: com.oplus.aiunit.vision.fki$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0189a extends Lambda implements Function0<String> {
            final /* synthetic */ wli $entry;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0189a(wli wli) {
                super(0);
                this.$entry = wli;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                StringBuilder sb = new StringBuilder("autoDeleteExpiredFile, newFilePath:");
                que que = que.b;
                xr4.c(que, this.$entry.b, sb, ", oldFilePath:");
                xr4.c(que, this.$entry.f11752a, sb, "， operation:");
                sb.append(this.$entry.h);
                return sb.toString();
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(ArrayList<String> arrayList, ArrayList<String> arrayList2) {
            super(1);
            this.$originalDataList = arrayList;
            this.$dataList = arrayList2;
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
            ArrayList<String> arrayList = this.$originalDataList;
            ArrayList<String> arrayList2 = this.$dataList;
            for (wli wli : list) {
                kg8.H("RecycleBinAutoCleaner", 3, new C0189a(wli));
                if (wli.h) {
                    String str = wli.b;
                    if (str != null) {
                        arrayList.add(str);
                    }
                    String str2 = wli.f11752a;
                    if (str2 != null) {
                        arrayList2.add(str2);
                    }
                }
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fki(naa naa, Context context, ArrayList<String> arrayList, ArrayList<String> arrayList2) {
        super(1);
        this.$fileOperator = naa;
        this.$context = context;
        this.$originalDataList = arrayList;
        this.$dataList = arrayList2;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ List<? extends wli> invoke(List<? extends wli> list) {
        return invoke((List<wli>) list);
    }

    public final List<wli> invoke(List<wli> list) {
        Intrinsics.checkNotNullParameter(list, "batchList");
        naa naa = this.$fileOperator;
        if (naa != null) {
            naa.a(this.$context, list, new a(this.$originalDataList, this.$dataList));
        }
        return CollectionsKt.emptyList();
    }
}
