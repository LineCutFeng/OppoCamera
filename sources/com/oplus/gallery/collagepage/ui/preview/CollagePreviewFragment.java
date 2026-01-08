package com.oplus.gallery.collagepage.ui.preview;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import com.oplus.aiunit.vision.bg4;
import com.oplus.aiunit.vision.ei4;
import com.oplus.aiunit.vision.mq1;
import com.oplus.aiunit.vision.t58;
import com.oplus.gallery.cobox.preview.CoBoxView;
import com.oplus.gallery.cobox.preview.ColorSpec;
import com.oplus.gallery.collagepage.R$id;
import com.oplus.gallery.collagepage.R$layout;
import com.oplus.gallery.collagepage.ui.preview.CollagePreviewFragment;
import com.oplus.gallery.collagepage.viewmodel.CollageViewModel;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CollagePreviewFragment.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/collagepage/ui/preview/CollagePreviewFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "collagepage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nCollagePreviewFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CollagePreviewFragment.kt\ncom/oplus/gallery/collagepage/ui/preview/CollagePreviewFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,68:1\n78#2,5:69\n68#3,4:74\n40#3:78\n56#3:79\n75#3:80\n*S KotlinDebug\n*F\n+ 1 CollagePreviewFragment.kt\ncom/oplus/gallery/collagepage/ui/preview/CollagePreviewFragment\n*L\n37#1:69,5\n60#1:74,4\n60#1:78\n60#1:79\n60#1:80\n*E\n"})
/* loaded from: classes8.dex */
public final class CollagePreviewFragment extends Fragment {
    public static final /* synthetic */ int e = 0;
    public final Lazy d = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(CollageViewModel.class), new Function0<ViewModelStore>(this) { // from class: com.oplus.gallery.collagepage.ui.preview.CollagePreviewFragment$special$$inlined$activityViewModels$default$1
        final /* synthetic */ Fragment $this_activityViewModels;

        {
            this.$this_activityViewModels = r1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ViewModelStore invoke() {
            return mq1.a(this.$this_activityViewModels, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new Function0<ViewModelProvider.Factory>(this) { // from class: com.oplus.gallery.collagepage.ui.preview.CollagePreviewFragment$special$$inlined$activityViewModels$default$2
        final /* synthetic */ Fragment $this_activityViewModels;

        {
            this.$this_activityViewModels = r1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ViewModelProvider.Factory invoke() {
            return t58.b(this.$this_activityViewModels, "requireActivity()");
        }
    });

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        View inflate = layoutInflater.inflate(R$layout.fragment_collage_preview, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        return inflate;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        CollageViewModel collageViewModel = (CollageViewModel) this.d.getValue();
        collageViewModel.getClass();
        collageViewModel.D.d(new ei4(null));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        ColorSpec colorSpec;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        CoBoxView coBoxView = (CoBoxView) view.findViewById(R$id.sv_cobox);
        coBoxView.setOnTouchListener(new View.OnTouchListener() { // from class: com.oplus.aiunit.vision.ag4
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                int i = CollagePreviewFragment.e;
                CollagePreviewFragment collagePreviewFragment = CollagePreviewFragment.this;
                Intrinsics.checkNotNullParameter(collagePreviewFragment, "this$0");
                ((CollageViewModel) collagePreviewFragment.d.getValue()).O();
                return false;
            }
        });
        if (requireActivity().getWindow().isWideColorGamut()) {
            colorSpec = ColorSpec.RGBA_F16;
        } else {
            colorSpec = ColorSpec.RGBA_8888;
        }
        coBoxView.setColorSpec(colorSpec);
        Intrinsics.checkNotNull(coBoxView);
        if (!ViewCompat.isLaidOut(coBoxView) || coBoxView.isLayoutRequested()) {
            coBoxView.addOnLayoutChangeListener(new bg4(this, coBoxView));
            return;
        }
        CollageViewModel collageViewModel = (CollageViewModel) this.d.getValue();
        collageViewModel.getClass();
        collageViewModel.D.d(new ei4(coBoxView));
    }
}
