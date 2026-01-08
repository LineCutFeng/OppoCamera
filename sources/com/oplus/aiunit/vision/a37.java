package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.aiunit.vision.y27;
import com.oplus.gallery.photoeditor.editingvvm.eliminate.passerby.PasserbyState;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.Job;

/* compiled from: EliminateSheet.kt */
/* loaded from: classes10.dex */
public final class a37 extends Lambda implements Function2<Bitmap, qre, Unit> {
    final /* synthetic */ Function2<PasserbyState, xte, Unit> $callback;
    final /* synthetic */ Job $job;
    final /* synthetic */ int $stackIndex;
    final /* synthetic */ y27.b this$0;
    final /* synthetic */ y27 this$1;

    /* compiled from: EliminateSheet.kt */
    @SourceDebugExtension({"SMAP\nEliminateSheet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EliminateSheet.kt\ncom/oplus/gallery/pictureeditorpage/app/eliminate/EliminateSheet$PasserbyDetector$detectInternal$1$3\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1027:1\n766#2:1028\n857#2,2:1029\n1549#2:1031\n1620#2,3:1032\n*S KotlinDebug\n*F\n+ 1 EliminateSheet.kt\ncom/oplus/gallery/pictureeditorpage/app/eliminate/EliminateSheet$PasserbyDetector$detectInternal$1$3\n*L\n861#1:1028\n861#1:1029,2\n862#1:1031\n862#1:1032,3\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function1<sqj, Unit> {
        final /* synthetic */ Function2<PasserbyState, xte, Unit> $callback;
        final /* synthetic */ int $stackIndex;
        final /* synthetic */ long $start;
        final /* synthetic */ y27.b this$0;

        /* compiled from: EliminateSheet.kt */
        /* renamed from: com.oplus.aiunit.vision.a37$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0080a extends Lambda implements Function0<String> {
            final /* synthetic */ long $start;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0080a(long j) {
                super(0);
                this.$start = j;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                StringBuilder sb = new StringBuilder("detectInternal cost time:");
                long j = this.$start;
                kg8 kg8 = kg8.f6299a;
                return i3c.a(j, sb, "ms");
            }
        }

        /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function2<? super com.oplus.gallery.photoeditor.editingvvm.eliminate.passerby.PasserbyState, ? super com.oplus.aiunit.vision.xte, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(y27.b bVar, Function2<? super PasserbyState, ? super xte, Unit> function2, int i, long j) {
            super(1);
            this.this$0 = bVar;
            this.$callback = function2;
            this.$stackIndex = i;
            this.$start = j;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(sqj sqj) {
            invoke(sqj);
            return Unit.INSTANCE;
        }

        public final void invoke(sqj sqj) {
            if (sqj == null) {
                kg8.K(this.this$0.c, "detectInternal result is null", null);
                this.$callback.invoke(PasserbyState.ERROR_UNKNOWN, null);
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj : sqj.c.f13104a) {
                if (StringsKt__StringsJVMKt.startsWith$default(((yqj) obj).c, "passerby", false, 2, null)) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                yqj yqj = (yqj) it.next();
                arrayList2.add(new vkb(yqj.b, null, StringsKt__StringsJVMKt.startsWith$default(yqj.c, "passerby", false, 2, null), 94));
            }
            kg8.i(this.this$0.c, new C0080a(this.$start), 2);
            this.$callback.invoke(null, new xte(sqj, arrayList2, this.$stackIndex));
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: kotlin.jvm.functions.Function2<? super com.oplus.gallery.photoeditor.editingvvm.eliminate.passerby.PasserbyState, ? super com.oplus.aiunit.vision.xte, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a37(Job job, y27.b bVar, y27 y27, Function2<? super PasserbyState, ? super xte, Unit> function2, int i) {
        super(2);
        this.$job = job;
        this.this$0 = bVar;
        this.this$1 = y27;
        this.$callback = function2;
        this.$stackIndex = i;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap, qre qre) {
        invoke(bitmap, qre);
        return Unit.INSTANCE;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:38:0x007f, code lost:
        if (r3.intValue() != r4) goto L_0x0082;
     */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x0072  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x0084  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x0087  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void invoke(android.graphics.Bitmap r9, com.oplus.aiunit.vision.qre r10) {
        /*
        // Method dump skipped, instructions count: 272
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.a37.invoke(android.graphics.Bitmap, com.oplus.aiunit.vision.qre):void");
    }
}
