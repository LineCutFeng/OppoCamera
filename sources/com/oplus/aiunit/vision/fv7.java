package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.vision.hli;
import com.oplus.aiunit.vision.nli;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: FileOperationByFuse.kt */
@SourceDebugExtension({"SMAP\nFileOperationByFuse.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FileOperationByFuse.kt\ncom/oplus/gallery/recyclebinpage/fileoperation/FileOperationByFuse\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,80:1\n1855#2,2:81\n1855#2,2:83\n*S KotlinDebug\n*F\n+ 1 FileOperationByFuse.kt\ncom/oplus/gallery/recyclebinpage/fileoperation/FileOperationByFuse\n*L\n44#1:81,2\n63#1:83,2\n*E\n"})
/* loaded from: classes10.dex */
public final class fv7 implements naa {

    /* compiled from: FileOperationByFuse.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ wli $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(wli wli) {
            super(0);
            this.$it = wli;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return q62.a(que.b, this.$it.f11752a, new StringBuilder("deleteRecycledFileBatch, delete fail, path = "));
        }
    }

    @Override // com.oplus.aiunit.vision.naa
    public final void a(Context context, List<wli> list, Function1<? super List<wli>, Unit> function1) {
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(list, "recycleOperationEntryList");
        Intrinsics.checkNotNullParameter(function1, "onComplete");
        for (wli wli : list) {
            tt7 tt7 = new tt7(wli.f11752a);
            if (!tt7.e() || tt7.d()) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                kg8.c("FileOperationByFuse", 3, new a(wli));
            }
            wli.h = z;
        }
        function1.invoke(list);
    }

    @Override // com.oplus.aiunit.vision.naa
    public final void b(Context context, List list, nli.a aVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(list, "recycleOperationEntryList");
        Intrinsics.checkNotNullParameter(aVar, "onComplete");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            wli wli = (wli) it.next();
            boolean y = pv7.y(new tt7(wli.f11752a), new tt7(wli.b));
            wli.h = y;
            if (!y) {
                kg8.c("FileOperationByFuse", 3, new gv7(wli));
            }
        }
        aVar.invoke((nli.a) list);
    }

    @Override // com.oplus.aiunit.vision.naa
    public final void c(Context context, List list, hli.a aVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(list, "recycleOperationEntryList");
        Intrinsics.checkNotNullParameter(aVar, "onComplete");
        aVar.invoke((hli.a) list);
    }
}
