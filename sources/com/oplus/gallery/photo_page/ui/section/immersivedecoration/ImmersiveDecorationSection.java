package com.oplus.gallery.photo_page.ui.section.immersivedecoration;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewGroupKt;
import androidx.lifecycle.Observer;
import com.oplus.aiunit.vision.aoj;
import com.oplus.aiunit.vision.cza;
import com.oplus.aiunit.vision.eca;
import com.oplus.aiunit.vision.fza;
import com.oplus.gallery.photo_page.R$id;
import com.oplus.gallery.photo_page.ui.AbstractPhotoSection;
import com.oplus.gallery.photo_page.ui.section.immersivedecoration.ImmersiveDecorationSection;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.e;
import java.util.Iterator;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ImmersiveDecorationSection.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/photo_page/ui/section/immersivedecoration/ImmersiveDecorationSection;", "Lcom/oplus/gallery/photo_page/ui/AbstractPhotoSection;", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nImmersiveDecorationSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImmersiveDecorationSection.kt\ncom/oplus/gallery/photo_page/ui/section/immersivedecoration/ImmersiveDecorationSection\n+ 2 Section.kt\ncom/oplus/gallery/foundation/arch/sectionpage/AbsSection\n+ 3 View.kt\nandroidx/core/view/ViewKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,143:1\n206#2:144\n260#3:145\n262#3,2:150\n1855#4,2:146\n1855#4,2:148\n1855#4,2:152\n1855#4,2:154\n*S KotlinDebug\n*F\n+ 1 ImmersiveDecorationSection.kt\ncom/oplus/gallery/photo_page/ui/section/immersivedecoration/ImmersiveDecorationSection\n*L\n68#1:144\n69#1:145\n117#1:150,2\n71#1:146,2\n78#1:148,2\n119#1:152,2\n131#1:154,2\n*E\n"})
/* loaded from: classes9.dex */
public final class ImmersiveDecorationSection extends AbstractPhotoSection {
    public ConstraintLayout d;
    public final Lazy e;
    public boolean f;

    /* compiled from: ImmersiveDecorationSection.kt */
    @SourceDebugExtension({"SMAP\nImmersiveDecorationSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImmersiveDecorationSection.kt\ncom/oplus/gallery/photo_page/ui/section/immersivedecoration/ImmersiveDecorationSection$hideDecoration$1$1\n+ 2 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,143:1\n1224#2:144\n1225#2:146\n260#3:145\n262#3,2:147\n*S KotlinDebug\n*F\n+ 1 ImmersiveDecorationSection.kt\ncom/oplus/gallery/photo_page/ui/section/immersivedecoration/ImmersiveDecorationSection$hideDecoration$1$1\n*L\n133#1:144\n133#1:146\n133#1:145\n134#1:147,2\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ ConstraintLayout $decoration;
        final /* synthetic */ ImmersiveDecorationSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(ConstraintLayout constraintLayout, ImmersiveDecorationSection immersiveDecorationSection) {
            super(0);
            this.$decoration = constraintLayout;
            this.this$0 = immersiveDecorationSection;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            boolean z;
            Iterator<View> it = ViewGroupKt.getChildren(this.$decoration).iterator();
            while (true) {
                z = true;
                if (it.hasNext()) {
                    if (!(!(it.next().getVisibility() == 0))) {
                        z = false;
                        break;
                    }
                } else {
                    break;
                }
            }
            if (z && !this.this$0.f) {
                this.$decoration.setVisibility(8);
            }
        }
    }

    /* compiled from: ImmersiveDecorationSection.kt */
    /* loaded from: classes9.dex */
    public static final class b implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f14377a;

        public b(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.f14377a = function1;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f14377a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f14377a;
        }

        public final int hashCode() {
            return this.f14377a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f14377a.invoke(obj);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ImmersiveDecorationSection(aoj aoj) {
        super(aoj);
        Intrinsics.checkNotNullParameter(aoj, "sectionPage");
        this.e = LazyKt.lazy(new cza(aoj));
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void S(View view) {
        boolean z;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(view, "view");
        ConstraintLayout constraintLayout = (ConstraintLayout) this.f13946a.U0(R$id.top_immersive_decoration);
        if (constraintLayout != null) {
            if (constraintLayout.getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            this.f = z;
        } else {
            constraintLayout = null;
        }
        this.d = constraintLayout;
        for (eca eca : (List) this.e.getValue()) {
            eca.a(view);
        }
        D().S().z.observe(this, new b(new Function1<e, Unit>(this) { // from class: com.oplus.aiunit.vision.eza
            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(e eVar) {
                invoke(eVar);
                return Unit.INSTANCE;
            }

            public final void invoke(e eVar) {
                ImmersiveDecorationSection immersiveDecorationSection = (ImmersiveDecorationSection) this.receiver;
                immersiveDecorationSection.getClass();
                if (eVar instanceof e.b) {
                    if (!immersiveDecorationSection.f) {
                        PhotoPageManagementViewModel.PageTransitionState value = immersiveDecorationSection.D().S().C.getValue();
                        if (!(value != null && value.compareTo(PhotoPageManagementViewModel.PageTransitionState.EXITING) >= 0) && !Intrinsics.areEqual(immersiveDecorationSection.D().L().w.getValue(), Boolean.TRUE)) {
                            ConstraintLayout constraintLayout2 = immersiveDecorationSection.d;
                            if (constraintLayout2 != null) {
                                constraintLayout2.setVisibility(0);
                            }
                            immersiveDecorationSection.f = true;
                            for (eca eca2 : (List) immersiveDecorationSection.e.getValue()) {
                                eca2.b();
                            }
                        }
                    }
                } else if (eVar instanceof e.c) {
                    immersiveDecorationSection.a0();
                } else if (!bi8.f2380a) {
                    kg8.s("ImmersiveDecorationSection", 3, null, new dza(eVar), 4);
                } else {
                    throw new IllegalStateException("unhandled state: " + eVar);
                }
            }
        }));
        D().L().w.observe(this, new b(new fza(this)));
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void T() {
        for (eca eca : (List) this.e.getValue()) {
            eca.c();
        }
    }

    public final void a0() {
        ConstraintLayout constraintLayout;
        if (this.f && (constraintLayout = this.d) != null) {
            this.f = false;
            for (eca eca : (List) this.e.getValue()) {
                eca.d(new a(constraintLayout, this));
            }
        }
    }
}
