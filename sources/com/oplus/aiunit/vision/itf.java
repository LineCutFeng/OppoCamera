package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.funcRecommend.FuncItem;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoFuncViewModel.kt */
@SourceDebugExtension({"SMAP\nPhotoFuncViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoFuncViewModel.kt\ncom/oplus/gallery/photo_page/viewmodel/funcRecommend/PhotoFuncViewModel$submitDetectTaskRunnable$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,813:1\n1855#2,2:814\n*S KotlinDebug\n*F\n+ 1 PhotoFuncViewModel.kt\ncom/oplus/gallery/photo_page/viewmodel/funcRecommend/PhotoFuncViewModel$submitDetectTaskRunnable$2\n*L\n175#1:814,2\n*E\n"})
/* loaded from: classes8.dex */
public final class itf extends Lambda implements Function0<Runnable> {
    final /* synthetic */ com.oplus.gallery.photo_page.viewmodel.funcRecommend.c this$0;

    /* compiled from: PhotoFuncViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "submitDetectTaskRunnable addTask";
        }
    }

    /* compiled from: PhotoFuncViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "submitDetectTaskRunnable, isSkipDetect";
        }
    }

    /* compiled from: PhotoFuncViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function1<List<? extends FuncItem>, Unit> {
        final /* synthetic */ rl $task;
        final /* synthetic */ com.oplus.gallery.photo_page.viewmodel.funcRecommend.c this$0;

        /* compiled from: PhotoFuncViewModel.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ rl $task;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(rl rlVar) {
                super(0);
                this.$task = rlVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "submitDetectTaskRunnable, task is cancelled:" + this.$task.e();
            }
        }

        /* compiled from: PhotoFuncViewModel.kt */
        /* loaded from: classes8.dex */
        public static final class b extends Lambda implements Function0<String> {
            public static final b INSTANCE = new b();

            public b() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "submitDetectTaskRunnable, funcItems is null";
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(rl rlVar, com.oplus.gallery.photo_page.viewmodel.funcRecommend.c cVar) {
            super(1);
            this.$task = rlVar;
            this.this$0 = cVar;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends FuncItem> list) {
            invoke(list);
            return Unit.INSTANCE;
        }

        public final void invoke(List<? extends FuncItem> list) {
            rl rlVar = this.$task;
            if (rlVar.b) {
                kg8.c("PhotoFuncViewModel", 3, new a(rlVar));
            } else if (list == null) {
                kg8.s("PhotoFuncViewModel", 3, null, b.INSTANCE, 4);
            } else {
                com.oplus.gallery.photo_page.viewmodel.funcRecommend.c cVar = this.this$0;
                cVar.getClass();
                kg8.c("PhotoFuncViewModel", 3, new ctf(cVar, list));
                fw4.d(new dtf(cVar, list));
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public itf(com.oplus.gallery.photo_page.viewmodel.funcRecommend.c cVar) {
        super(0);
        this.this$0 = cVar;
    }

    public static final void invoke$lambda$1(com.oplus.gallery.photo_page.viewmodel.funcRecommend.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "this$0");
        kg8.c("PhotoFuncViewModel", 3, a.INSTANCE);
        Iterator<rl> it = cVar.B.iterator();
        while (it.hasNext()) {
            rl next = it.next();
            if (next.f()) {
                kg8.c("PhotoFuncViewModel", 3, b.INSTANCE);
            } else {
                jwh<s6f<?>> jwh = cVar.c.g;
                Intrinsics.checkNotNull(next);
                jwh.a(-1, next);
                next.f9777a = new c(next, cVar);
            }
        }
    }

    @Override // kotlin.jvm.functions.Function0
    public final Runnable invoke() {
        return new cz2(this.this$0, 6);
    }
}
