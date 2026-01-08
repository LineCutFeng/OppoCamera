package com.oplus.aiunit.vision;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.oplus.aiunit.vision.ia5;
import com.oplus.aiunit.vision.ntf;
import java.util.Map;
import java.util.TreeMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoFunctionalAreaManager.kt */
@SourceDebugExtension({"SMAP\nPhotoFunctionalAreaManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoFunctionalAreaManager.kt\ncom/oplus/gallery/photo_page/ui/section/photofunctional/photofunctionalarea/DefaultFunctionalAreaManager\n+ 2 ViewGroup.kt\nandroidx/core/view/ViewGroupKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,271:1\n36#2:272\n36#2:274\n1#3:273\n262#4,2:275\n262#4,2:277\n*S KotlinDebug\n*F\n+ 1 PhotoFunctionalAreaManager.kt\ncom/oplus/gallery/photo_page/ui/section/photofunctional/photofunctionalarea/DefaultFunctionalAreaManager\n*L\n130#1:272\n144#1:274\n206#1:275,2\n214#1:277,2\n*E\n"})
/* loaded from: classes9.dex */
public final class ia5 implements mtf {

    /* renamed from: a  reason: collision with root package name */
    public final ViewGroup f5409a;
    public boolean b;
    public final String e;
    public final Lazy c = LazyKt.lazy(new d(this));
    public final TreeMap<Integer, ntf> d = new TreeMap<>();
    public ntf f = ntf.a.f7763a;
    public final Rect g = new Rect();

    /* compiled from: PhotoFunctionalAreaManager.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[setOnClickListener] ";
        }
    }

    /* compiled from: PhotoFunctionalAreaManager.kt */
    @SourceDebugExtension({"SMAP\nPhotoFunctionalAreaManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoFunctionalAreaManager.kt\ncom/oplus/gallery/photo_page/ui/section/photofunctional/photofunctionalarea/DefaultFunctionalAreaManager$addFunctionalContent$1$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,271:1\n1#2:272\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ ntf $content;
        final /* synthetic */ ntf $removed;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(ntf ntf, ntf ntf2) {
            super(0);
            this.$content = ntf;
            this.$removed = ntf2;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:5:0x001e, code lost:
            if (r3 == null) goto L_0x0020;
         */
        @Override // kotlin.jvm.functions.Function0
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.String invoke() {
            /*
                r3 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "[addFunctionalContent] put content="
                r0.<init>(r1)
                com.oplus.aiunit.vision.ntf r1 = r3.$content
                r0.append(r1)
                com.oplus.aiunit.vision.ntf r3 = r3.$removed
                if (r3 == 0) goto L_0x0020
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r2 = ", and remove "
                r1.<init>(r2)
                r1.append(r3)
                java.lang.String r3 = r1.toString()
                if (r3 != 0) goto L_0x0022
            L_0x0020:
                java.lang.String r3 = ""
            L_0x0022:
                r0.append(r3)
                java.lang.String r3 = r0.toString()
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ia5.b.invoke():java.lang.String");
        }
    }

    /* compiled from: PhotoFunctionalAreaManager.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ ntf $value;
        final /* synthetic */ ia5 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(ia5 ia5, ntf ntf) {
            super(0);
            this.this$0 = ia5;
            this.$value = ntf;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[changeCurrentArea] old=" + this.this$0.f + ", new=" + this.$value;
        }
    }

    /* compiled from: PhotoFunctionalAreaManager.kt */
    @SourceDebugExtension({"SMAP\nPhotoFunctionalAreaManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoFunctionalAreaManager.kt\ncom/oplus/gallery/photo_page/ui/section/photofunctional/photofunctionalarea/DefaultFunctionalAreaManager$iconView$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,271:1\n1#2:272\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<ImageView> {
        final /* synthetic */ ia5 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(ia5 ia5) {
            super(0);
            this.this$0 = ia5;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ImageView invoke() {
            ImageView imageView = new ImageView(this.this$0.f5409a.getContext());
            imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            return imageView;
        }
    }

    /* compiled from: PhotoFunctionalAreaManager.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ ntf $content;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(ntf ntf) {
            super(0);
            this.$content = ntf;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[removeFunctionalContent] content=" + this.$content + ", key and value are mismatched, ignore";
        }
    }

    /* compiled from: PhotoFunctionalAreaManager.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $visible;
        final /* synthetic */ ia5 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(boolean z, ia5 ia5) {
            super(0);
            this.$visible = z;
            this.this$0 = ia5;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[updateContainerViewVisibility] visible = ");
            sb.append(this.$visible);
            sb.append(", functionalContents isEmpty =");
            sb.append(this.this$0.d.isEmpty());
            sb.append(",  shouldForceInvisible = ");
            return c21.b(sb, this.this$0.b, ". force rootView.isVisible = false. return");
        }
    }

    /* compiled from: PhotoFunctionalAreaManager.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ ntf $functionalContent;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(ntf ntf) {
            super(0);
            this.$functionalContent = ntf;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updateCurrentFunctionalContent] expected: " + this.$functionalContent;
        }
    }

    /* compiled from: PhotoFunctionalAreaManager.kt */
    /* loaded from: classes9.dex */
    public static final class h extends Lambda implements Function0<String> {
        public static final h INSTANCE = new h();

        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updateCurrentFunctionalContent] functionalDataSet is empty !";
        }
    }

    public ia5(ViewGroup viewGroup, String str) {
        Intrinsics.checkNotNullParameter(viewGroup, "containerView");
        this.f5409a = viewGroup;
        this.e = lda.b("DefaultFunctionalAreaManager:", str);
        viewGroup.setOnClickListener(new View.OnClickListener(str, this) { // from class: com.oplus.aiunit.vision.ha5

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ String f4987a;
            public final /* synthetic */ ia5 b;

            {
                this.f4987a = r1;
                this.b = r2;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ia5 ia5 = this.b;
                Intrinsics.checkNotNullParameter(ia5, "this$0");
                kg8.i(this.f4987a, ia5.a.INSTANCE, 2);
                ia5.f.b().invoke(ia5.e(ia5.f));
            }
        });
    }

    @Override // com.oplus.aiunit.vision.mtf
    public final void a(ntf ntf) {
        Intrinsics.checkNotNullParameter(ntf, "content");
        synchronized (this.d) {
            kg8.i(this.e, new b(ntf, this.d.put(Integer.valueOf(ntf.getOrder()), ntf)), 2);
            i();
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // com.oplus.aiunit.vision.mtf
    public final boolean b(ntf.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "content");
        if (Intrinsics.areEqual(this.d.get(Integer.valueOf(cVar.f7764a)), cVar)) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.mtf
    public final void c(Rect rect) {
        Intrinsics.checkNotNullParameter(rect, "offset");
        j(rect);
    }

    @Override // com.oplus.aiunit.vision.mtf
    public final void d(ntf ntf) {
        Intrinsics.checkNotNullParameter(ntf, "content");
        synchronized (this.d) {
            if (Intrinsics.areEqual(this.d.get(Integer.valueOf(ntf.getOrder())), ntf)) {
                this.d.remove(Integer.valueOf(ntf.getOrder()));
            } else {
                kg8.i(this.e, new e(ntf), 2);
            }
            i();
            Unit unit = Unit.INSTANCE;
        }
    }

    public final View e(ntf ntf) {
        if (ntf instanceof ntf.c) {
            return ((ntf.c) ntf).b;
        }
        return f();
    }

    public final ImageView f() {
        return (ImageView) this.c.getValue();
    }

    public final void g(ntf ntf) {
        Intrinsics.checkNotNullParameter(ntf, "value");
        if (!Intrinsics.areEqual(this.f, ntf)) {
            kg8.i(this.e, new c(this, ntf), 2);
            this.f.d().invoke(e(this.f));
            boolean areEqual = Intrinsics.areEqual(e(this.f), e(ntf));
            ViewGroup viewGroup = this.f5409a;
            if (!areEqual) {
                viewGroup.removeView(e(this.f));
            }
            this.f = ntf;
            ntf.c().invoke(e(ntf));
            boolean z = true;
            if (ntf instanceof ntf.c) {
                viewGroup.removeView(f());
                View view = ((ntf.c) ntf).b;
                if (viewGroup.indexOfChild(view) == -1) {
                    z = false;
                }
                if (!z) {
                    if (view.getLayoutParams() == null) {
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                        layoutParams.gravity = 17;
                        view.setLayoutParams(layoutParams);
                    }
                    viewGroup.addView(view);
                }
            } else if (ntf instanceof ntf.b) {
                ntf.b bVar = (ntf.b) ntf;
                f().setImageResource(0);
                f().setBackground(null);
                if (viewGroup.indexOfChild(f()) == -1) {
                    z = false;
                }
                if (!z) {
                    viewGroup.addView(f(), -1, -1);
                }
            } else {
                boolean z2 = ntf instanceof ntf.a;
            }
            j(this.g);
        }
    }

    public final void h(boolean z) {
        boolean isEmpty = this.d.isEmpty();
        int i = 8;
        ViewGroup viewGroup = this.f5409a;
        if (isEmpty || this.b) {
            viewGroup.setVisibility(8);
            kg8.P("DefaultFunctionalAreaManager", null, new f(z, this), 2);
            return;
        }
        if (z) {
            i = 0;
        }
        viewGroup.setVisibility(i);
    }

    public final void i() {
        Unit unit;
        ntf value;
        Map.Entry<Integer, ntf> firstEntry = this.d.firstEntry();
        String str = this.e;
        if (firstEntry == null || (value = firstEntry.getValue()) == null) {
            unit = null;
        } else {
            kg8.i(str, new g(value), 2);
            g(value);
            h(true);
            unit = Unit.INSTANCE;
        }
        if (unit == null) {
            kg8.i(str, h.INSTANCE, 2);
            g(ntf.a.f7763a);
            this.f5409a.removeAllViews();
            h(false);
        }
    }

    public final void j(Rect rect) {
        ntf ntf = this.f;
        ViewGroup viewGroup = this.f5409a;
        viewGroup.setTranslationY(0.0f);
        h(true);
        Rect rect2 = this.g;
        rect2.set(rect);
        if (ntf.a()) {
            viewGroup.setTranslationY((float) rect2.bottom);
        }
    }

    @Override // com.oplus.aiunit.vision.mtf
    public final void setVisible(boolean z) {
        this.b = !z;
        h(z);
    }
}
