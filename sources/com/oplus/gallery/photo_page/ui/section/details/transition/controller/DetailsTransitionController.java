package com.oplus.gallery.photo_page.ui.section.details.transition.controller;

import android.content.Context;
import android.util.Size;
import android.view.View;
import com.oplus.aiunit.vision.ag5;
import com.oplus.aiunit.vision.bi8;
import com.oplus.aiunit.vision.cg5;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.zt4;
import com.oplus.gallery.foundation.util.systemcore.ResourceUtils;
import com.oplus.gallery.photo_page.ui.section.details.transition.controller.a;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: DetailsTransitionController.kt */
@SourceDebugExtension({"SMAP\nDetailsTransitionController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DetailsTransitionController.kt\ncom/oplus/gallery/photo_page/ui/section/details/transition/controller/DetailsTransitionController\n+ 2 Runnable.kt\nkotlinx/coroutines/RunnableKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,391:1\n17#2:392\n17#2:393\n68#3,4:394\n40#3:398\n56#3:399\n75#3:400\n*S KotlinDebug\n*F\n+ 1 DetailsTransitionController.kt\ncom/oplus/gallery/photo_page/ui/section/details/transition/controller/DetailsTransitionController\n*L\n144#1:392\n168#1:393\n200#1:394,4\n200#1:398\n200#1:399\n200#1:400\n*E\n"})
/* loaded from: classes9.dex */
public final class DetailsTransitionController implements a.AbstractC0839a {

    /* renamed from: a  reason: collision with root package name */
    public int f14359a;
    public b b;
    public View c;
    public boolean e;
    public Runnable f;
    public Pair<Float, Float> h;
    public int i;
    public Size d = new Size(0, 0);
    public final Lazy g = LazyKt.lazy(new e(this));

    /* compiled from: DetailsTransitionController.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/photo_page/ui/section/details/transition/controller/DetailsTransitionController$DisplayState;", "", "(Ljava/lang/String;I)V", "EXPAND", "COLLAPSE", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes9.dex */
    public static final class DisplayState extends Enum<DisplayState> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ DisplayState[] $VALUES;
        public static final DisplayState EXPAND = new DisplayState("EXPAND", 0);
        public static final DisplayState COLLAPSE = new DisplayState("COLLAPSE", 1);

        private static final /* synthetic */ DisplayState[] $values() {
            return new DisplayState[]{EXPAND, COLLAPSE};
        }

        static {
            DisplayState[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private DisplayState(String str, int i) {
        }

        public static EnumEntries<DisplayState> getEntries() {
            return $ENTRIES;
        }

        public static DisplayState valueOf(String str) {
            return (DisplayState) Enum.valueOf(DisplayState.class, str);
        }

        public static DisplayState[] values() {
            return (DisplayState[]) $VALUES.clone();
        }
    }

    /* compiled from: DetailsTransitionController.kt */
    /* loaded from: classes9.dex */
    public interface a {
        void b(DisplayState displayState);
    }

    /* compiled from: DetailsTransitionController.kt */
    /* loaded from: classes9.dex */
    public interface b extends c, a {
    }

    /* compiled from: DetailsTransitionController.kt */
    /* loaded from: classes9.dex */
    public interface c {
        void a(boolean z);

        void c(float f, float f2);

        void e(int i, int i2);
    }

    /* compiled from: DetailsTransitionController.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ DetailsTransitionController this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(DetailsTransitionController detailsTransitionController) {
            super(0);
            this.this$0 = detailsTransitionController;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onPositionEnd] hashCode = " + this.this$0.hashCode() + ", onPositionEnd";
        }
    }

    /* compiled from: DetailsTransitionController.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<a> {
        final /* synthetic */ DetailsTransitionController this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(DetailsTransitionController detailsTransitionController) {
            super(0);
            this.this$0 = detailsTransitionController;
        }

        @Override // kotlin.jvm.functions.Function0
        public final a invoke() {
            return new a(this.this$0);
        }
    }

    /* compiled from: Runnable.kt */
    @SourceDebugExtension({"SMAP\nRunnable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Runnable.kt\nkotlinx/coroutines/RunnableKt$Runnable$1\n+ 2 DetailsTransitionController.kt\ncom/oplus/gallery/photo_page/ui/section/details/transition/controller/DetailsTransitionController\n*L\n1#1,18:1\n169#2,9:19\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class f implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ boolean f14360a;
        public final /* synthetic */ DetailsTransitionController b;

        public f(DetailsTransitionController detailsTransitionController, boolean z) {
            this.f14360a = z;
            this.b = detailsTransitionController;
        }

        @Override // java.lang.Runnable
        public final void run() {
            boolean z = this.f14360a;
            DetailsTransitionController detailsTransitionController = this.b;
            if (z) {
                detailsTransitionController.f(2);
                detailsTransitionController.e().c(0.0f);
                return;
            }
            detailsTransitionController.f(2);
            a e = detailsTransitionController.e();
            float f = detailsTransitionController.e().b;
            ((a.b) e.e.getValue()).a();
            e.b(f, false);
            detailsTransitionController.f(0);
        }
    }

    /* compiled from: Runnable.kt */
    @SourceDebugExtension({"SMAP\nRunnable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Runnable.kt\nkotlinx/coroutines/RunnableKt$Runnable$1\n+ 2 DetailsTransitionController.kt\ncom/oplus/gallery/photo_page/ui/section/details/transition/controller/DetailsTransitionController\n*L\n1#1,18:1\n145#2,9:19\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class g implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ boolean f14361a;
        public final /* synthetic */ DetailsTransitionController b;

        public g(DetailsTransitionController detailsTransitionController, boolean z) {
            this.f14361a = z;
            this.b = detailsTransitionController;
        }

        @Override // java.lang.Runnable
        public final void run() {
            boolean z = this.f14361a;
            DetailsTransitionController detailsTransitionController = this.b;
            if (z) {
                detailsTransitionController.f(2);
                detailsTransitionController.e().d(0.0f);
                return;
            }
            detailsTransitionController.f(2);
            a e = detailsTransitionController.e();
            float f = detailsTransitionController.e().c;
            ((a.b) e.e.getValue()).a();
            e.b(f, false);
            detailsTransitionController.f(0);
        }
    }

    public DetailsTransitionController() {
        Float valueOf = Float.valueOf(0.0f);
        this.h = new Pair<>(valueOf, valueOf);
    }

    public static final void d(DetailsTransitionController detailsTransitionController, Size size) {
        detailsTransitionController.getClass();
        if (size.getWidth() != detailsTransitionController.d.getWidth() || size.getHeight() != detailsTransitionController.d.getHeight()) {
            detailsTransitionController.d = size;
            kg8.c("DetailsTransitionController", 3, new cg5(detailsTransitionController, size));
            boolean z = true;
            if (detailsTransitionController.f14359a != 1) {
                z = false;
            }
            if (z) {
                detailsTransitionController.e().b = (float) size.getHeight();
                detailsTransitionController.e().c = 0.0f;
                return;
            }
            detailsTransitionController.e().b = (float) size.getWidth();
            detailsTransitionController.e().c = 0.0f;
        }
    }

    @Override // com.oplus.gallery.photo_page.ui.section.details.transition.controller.a.AbstractC0839a
    public final void a(boolean z) {
        b bVar = this.b;
        if (bVar != null) {
            bVar.a(z);
        }
    }

    @Override // com.oplus.gallery.photo_page.ui.section.details.transition.controller.a.AbstractC0839a
    public final void b() {
        kg8.c("DetailsTransitionController", 3, new d(this));
        f(0);
    }

    @Override // com.oplus.gallery.photo_page.ui.section.details.transition.controller.a.AbstractC0839a
    public final void c(float f2) {
        boolean z;
        Pair<Float, Float> pair;
        boolean z2 = false;
        if (this.d.getWidth() > 0 && this.d.getHeight() > 0) {
            if (this.f14359a == 1) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                float height = ((float) this.d.getHeight()) - f2;
                pair = new Pair<>(Float.valueOf(height / ((float) this.d.getHeight())), Float.valueOf(height));
            } else {
                float width = ((float) this.d.getWidth()) - f2;
                pair = new Pair<>(Float.valueOf(width / ((float) this.d.getWidth())), Float.valueOf(width));
            }
            this.h = pair;
            if (bi8.Q()) {
                kg8.c("DetailsTransitionController", 3, new ag5(this));
            }
            float floatValue = pair.getFirst().floatValue();
            float floatValue2 = pair.getSecond().floatValue();
            b bVar = this.b;
            if (bVar != null) {
                bVar.c(floatValue, floatValue2);
            }
        }
        if (this.f14359a == 1) {
            z2 = true;
        }
        if (z2) {
            View view = this.c;
            if (view != null) {
                view.setTranslationX(0.0f);
            }
            View view2 = this.c;
            if (view2 != null) {
                view2.setTranslationY(f2);
                return;
            }
            return;
        }
        View view3 = this.c;
        if (view3 != null) {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            if (ResourceUtils.e(context)) {
                f2 = -f2;
            }
            view3.setTranslationX(f2);
        }
        View view4 = this.c;
        if (view4 != null) {
            view4.setTranslationY(0.0f);
        }
    }

    public final a e() {
        return (a) this.g.getValue();
    }

    public final void f(int i) {
        boolean z;
        DisplayState displayState;
        int i2 = this.i;
        if (i != i2) {
            this.i = i;
            b bVar = this.b;
            if (bVar != null) {
                bVar.e(i2, i);
            }
            if (i == 0) {
                float f2 = e().b;
                float f3 = e().c;
                float a2 = e().a();
                boolean z2 = true;
                if (f2 == a2) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    displayState = DisplayState.COLLAPSE;
                } else {
                    if (f3 != a2) {
                        z2 = false;
                    }
                    if (z2) {
                        displayState = DisplayState.EXPAND;
                    } else {
                        return;
                    }
                }
                b bVar2 = this.b;
                if (bVar2 != null) {
                    bVar2.b(displayState);
                }
            }
        }
    }

    public final void g(boolean z) {
        f fVar = new f(this, z);
        if (this.e) {
            fVar.run();
        } else {
            this.f = fVar;
        }
    }

    public final void h(boolean z) {
        g gVar = new g(this, z);
        if (this.e) {
            gVar.run();
        } else {
            this.f = gVar;
        }
    }
}
