package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.v9j;
import com.oplus.gallery.business_lib.helper.BottomMenuHelper;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: BottomMenuHelper.kt */
/* loaded from: classes8.dex */
public final class z92 extends Lambda implements Function2<String, Map<String, ? extends Object>, Unit> {
    final /* synthetic */ Function1<Integer, Unit> $actionCallback;
    final /* synthetic */ List<fue> $list;
    final /* synthetic */ BottomMenuHelper this$0;

    /* compiled from: BottomMenuHelper.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ Function1<Integer, Unit> $actionCallback;
        final /* synthetic */ List<fue> $list;
        final /* synthetic */ String $result;
        final /* synthetic */ Map<String, Object> $resultMap;
        final /* synthetic */ BottomMenuHelper this$0;

        /* compiled from: BottomMenuHelper.kt */
        /* renamed from: com.oplus.aiunit.vision.z92$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0595a extends Lambda implements Function0<String> {
            final /* synthetic */ String $result;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0595a(String str) {
                super(0);
                this.$result = str;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[createSafeBoxCompleteAction] onDo result: " + this.$result;
            }
        }

        /* compiled from: BottomMenuHelper.kt */
        /* loaded from: classes8.dex */
        public static final class b implements v9j.a {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ BottomMenuHelper f12895a;
            public final /* synthetic */ String b;
            public final /* synthetic */ Map<String, Object> c;

            /* compiled from: BottomMenuHelper.kt */
            /* renamed from: com.oplus.aiunit.vision.z92$a$b$a  reason: collision with other inner class name */
            /* loaded from: classes8.dex */
            public static final class C0596a extends Lambda implements Function0<Unit> {
                final /* synthetic */ String $result;
                final /* synthetic */ Map<String, Object> $resultMap;
                final /* synthetic */ BottomMenuHelper this$0;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0596a(BottomMenuHelper bottomMenuHelper, String str, Map<String, ? extends Object> map) {
                    super(0);
                    this.this$0 = bottomMenuHelper;
                    this.$result = str;
                    this.$resultMap = map;
                }

                @Override // kotlin.jvm.functions.Function0
                public final void invoke() {
                    BottomMenuHelper bottomMenuHelper = this.this$0;
                    String str = this.$result;
                    Map<String, ? extends Object> map = this.$resultMap;
                    Lazy<Integer> lazy = BottomMenuHelper.o;
                    bottomMenuHelper.S(str, map, false);
                }
            }

            public b(BottomMenuHelper bottomMenuHelper, String str, Map<String, ? extends Object> map) {
                this.f12895a = bottomMenuHelper;
                this.b = str;
                this.c = map;
            }

            @Override // com.oplus.aiunit.vision.v9j.a
            public final void onDismiss() {
                String str = this.b;
                Map<String, Object> map = this.c;
                BottomMenuHelper bottomMenuHelper = this.f12895a;
                C0596a aVar = new C0596a(bottomMenuHelper, str, map);
                Lazy<Integer> lazy = BottomMenuHelper.o;
                bottomMenuHelper.X(aVar, null);
            }
        }

        /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(BottomMenuHelper bottomMenuHelper, List<fue> list, String str, Map<String, ? extends Object> map, Function1<? super Integer, Unit> function1) {
            super(0);
            this.this$0 = bottomMenuHelper;
            this.$list = list;
            this.$result = str;
            this.$resultMap = map;
            this.$actionCallback = function1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            nrj nrj;
            nrj nrj2;
            kg8.c("BottomMenuHelper", 3, new C0595a(this.$result));
            WeakReference<nrj> weakReference = this.this$0.b;
            if (weakReference == null || (nrj2 = weakReference.get()) == null) {
                this.$list.size();
            } else {
                nrj2.getSelectedItemCount();
            }
            boolean z = q9j.f8880a;
            int i = 0;
            if (bq4.e("feature_is_support_super_encryption", false, 6)) {
                BottomMenuHelper bottomMenuHelper = this.this$0;
                v9j v9j = bottomMenuHelper.k;
                if (v9j != null) {
                    String str = this.$result;
                    Map<String, Object> map = this.$resultMap;
                    if (v9j.f) {
                        b bVar = new b(bottomMenuHelper, str, map);
                        Intrinsics.checkNotNullParameter(bVar, "onDismissListener");
                        v9j.d = bVar;
                        boolean c = v9j.c();
                        v9j.b bVar2 = v9j.c;
                        if (c) {
                            z8j z8j = v9j.b;
                            if (z8j != null) {
                                z8j.j(bVar2);
                            }
                        } else {
                            h6i h6i = v9j.f11155a;
                            if (h6i != null) {
                                h6i.j(bVar2);
                            }
                        }
                    }
                }
            } else {
                this.this$0.S(this.$result, this.$resultMap, true);
            }
            Map<String, Object> map2 = this.$resultMap;
            Integer num = null;
            Object obj = map2 != null ? map2.get("failed_count") : null;
            if (obj instanceof Integer) {
                num = (Integer) obj;
            }
            if (num != null) {
                i = num.intValue();
            }
            Function1<Integer, Unit> function1 = this.$actionCallback;
            if (function1 != null) {
                function1.invoke(2);
            }
            if (Intrinsics.areEqual(this.$result, "result_failed")) {
                v9j v9j2 = this.this$0.k;
                if (v9j2 != null) {
                    v9j2.b();
                    return;
                }
                return;
            }
            WeakReference<nrj> weakReference2 = this.this$0.b;
            if (!(weakReference2 == null || (nrj = weakReference2.get()) == null)) {
                nrj.exitSelectionMode();
            }
            v9j v9j3 = this.this$0.k;
            if (v9j3 != null) {
                z9j z9j = new z9j(v9j3, i);
                if (s6o.j()) {
                    z9j.invoke();
                } else {
                    t3c.a().post(new bk3(z9j, 6));
                }
            }
        }
    }

    /* compiled from: BottomMenuHelper.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<Unit> {
        public static final b INSTANCE = new b();

        /* compiled from: BottomMenuHelper.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[createSafeBoxCompleteAction] onCancel";
            }
        }

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            kg8.c("BottomMenuHelper", 3, a.INSTANCE);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public z92(BottomMenuHelper bottomMenuHelper, List<fue> list, Function1<? super Integer, Unit> function1) {
        super(2);
        this.this$0 = bottomMenuHelper;
        this.$list = list;
        this.$actionCallback = function1;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(String str, Map<String, ? extends Object> map) {
        invoke(str, map);
        return Unit.INSTANCE;
    }

    public final void invoke(String str, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(str, "result");
        BottomMenuHelper bottomMenuHelper = this.this$0;
        a aVar = new a(bottomMenuHelper, this.$list, str, map, this.$actionCallback);
        b bVar = b.INSTANCE;
        Lazy<Integer> lazy = BottomMenuHelper.o;
        bottomMenuHelper.X(aVar, bVar);
        this.this$0.k = null;
    }
}
