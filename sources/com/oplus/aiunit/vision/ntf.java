package com.oplus.aiunit.vision;

import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoFunctionalContent.kt */
/* loaded from: classes9.dex */
public interface ntf {

    /* compiled from: PhotoFunctionalContent.kt */
    /* loaded from: classes9.dex */
    public static final class a implements ntf {

        /* renamed from: a  reason: collision with root package name */
        public static final a f7763a = new a();
        public static final C0358a b = C0358a.INSTANCE;
        public static final c c = c.INSTANCE;
        public static final b d = b.INSTANCE;

        /* compiled from: PhotoFunctionalContent.kt */
        /* renamed from: com.oplus.aiunit.vision.ntf$a$a  reason: collision with other inner class name */
        /* loaded from: classes9.dex */
        public static final class C0358a extends Lambda implements Function1<View, Unit> {
            public static final C0358a INSTANCE = new C0358a();

            public C0358a() {
                super(1);
            }

            public final void invoke(View view) {
                Intrinsics.checkNotNullParameter(view, "$this$null");
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(View view) {
                invoke(view);
                return Unit.INSTANCE;
            }
        }

        /* compiled from: PhotoFunctionalContent.kt */
        /* loaded from: classes9.dex */
        public static final class b extends Lambda implements Function1<View, Unit> {
            public static final b INSTANCE = new b();

            public b() {
                super(1);
            }

            public final void invoke(View view) {
                Intrinsics.checkNotNullParameter(view, "$this$null");
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(View view) {
                invoke(view);
                return Unit.INSTANCE;
            }
        }

        /* compiled from: PhotoFunctionalContent.kt */
        /* loaded from: classes9.dex */
        public static final class c extends Lambda implements Function1<View, Unit> {
            public static final c INSTANCE = new c();

            public c() {
                super(1);
            }

            public final void invoke(View view) {
                Intrinsics.checkNotNullParameter(view, "$this$null");
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(View view) {
                invoke(view);
                return Unit.INSTANCE;
            }
        }

        @Override // com.oplus.aiunit.vision.ntf
        public final boolean a() {
            return false;
        }

        @Override // com.oplus.aiunit.vision.ntf
        public final Function1<View, Unit> b() {
            return d;
        }

        @Override // com.oplus.aiunit.vision.ntf
        public final Function1<View, Unit> c() {
            return b;
        }

        @Override // com.oplus.aiunit.vision.ntf
        public final Function1<View, Unit> d() {
            return c;
        }

        @Override // com.oplus.aiunit.vision.ntf
        public final int getOrder() {
            return Integer.MAX_VALUE;
        }

        public final String toString() {
            return "Empty";
        }
    }

    /* compiled from: PhotoFunctionalContent.kt */
    /* loaded from: classes9.dex */
    public static final class b implements ntf {
        @Override // com.oplus.aiunit.vision.ntf
        public final boolean a() {
            return false;
        }

        @Override // com.oplus.aiunit.vision.ntf
        public final Function1<View, Unit> b() {
            return null;
        }

        @Override // com.oplus.aiunit.vision.ntf
        public final Function1<View, Unit> c() {
            return null;
        }

        @Override // com.oplus.aiunit.vision.ntf
        public final Function1<View, Unit> d() {
            return null;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            ((b) obj).getClass();
            if (Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual((Object) null, (Object) null)) {
                return true;
            }
            return false;
        }

        @Override // com.oplus.aiunit.vision.ntf
        public final int getOrder() {
            return 0;
        }

        public final int hashCode() {
            Integer.hashCode(0);
            Integer.hashCode(0);
            Boolean.hashCode(false);
            throw null;
        }

        public final String toString() {
            return "PhotoFunctionalIconContent(order=0, icon=0, background=null, followPhotoVerticallyTransform=false, onBind=null, onUnbind=null, onClick=null)";
        }
    }

    /* compiled from: PhotoFunctionalContent.kt */
    /* loaded from: classes9.dex */
    public static final class c implements ntf {

        /* renamed from: a  reason: collision with root package name */
        public final int f7764a;
        public final View b;
        public final boolean c;
        public final Function1<View, Unit> d;
        public final Function1<View, Unit> e;
        public final Function1<View, Unit> f;

        public c() {
            throw null;
        }

        public c(View view, fcf fcf, int i) {
            boolean z = (i & 4) == 0;
            ptf ptf = null;
            otf otf = (i & 8) != 0 ? otf.INSTANCE : null;
            ptf = (i & 16) != 0 ? ptf.INSTANCE : ptf;
            Function1 function1 = (i & 32) != 0 ? qtf.INSTANCE : fcf;
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(otf, "onBind");
            Intrinsics.checkNotNullParameter(ptf, "onUnbind");
            Intrinsics.checkNotNullParameter(function1, "onClick");
            this.f7764a = 0;
            this.b = view;
            this.c = z;
            this.d = otf;
            this.e = ptf;
            this.f = function1;
        }

        @Override // com.oplus.aiunit.vision.ntf
        public final boolean a() {
            return this.c;
        }

        @Override // com.oplus.aiunit.vision.ntf
        public final Function1<View, Unit> b() {
            return this.f;
        }

        @Override // com.oplus.aiunit.vision.ntf
        public final Function1<View, Unit> c() {
            return this.d;
        }

        @Override // com.oplus.aiunit.vision.ntf
        public final Function1<View, Unit> d() {
            return this.e;
        }

        public final boolean equals(Object obj) {
            c cVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof c) && this.f7764a == (cVar = (c) obj).f7764a && Intrinsics.areEqual(this.b, cVar.b) && this.c == cVar.c && Intrinsics.areEqual(this.d, cVar.d) && Intrinsics.areEqual(this.e, cVar.e) && Intrinsics.areEqual(this.f, cVar.f)) {
                return true;
            }
            return false;
        }

        @Override // com.oplus.aiunit.vision.ntf
        public final int getOrder() {
            return this.f7764a;
        }

        public final int hashCode() {
            int hashCode = this.b.hashCode();
            int a2 = rd5.a(this.c, (hashCode + (Integer.hashCode(this.f7764a) * 31)) * 31, 31);
            int hashCode2 = this.e.hashCode();
            return this.f.hashCode() + ((hashCode2 + ((this.d.hashCode() + a2) * 31)) * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("(order = ");
            sb.append(this.f7764a);
            sb.append(", view = ");
            sb.append(this.b.getClass());
            sb.append(", followPhotoVerticallyTransform = ");
            return lg2.c(sb, this.c, ')');
        }
    }

    boolean a();

    Function1<View, Unit> b();

    Function1<View, Unit> c();

    Function1<View, Unit> d();

    int getOrder();
}
