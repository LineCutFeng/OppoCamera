package com.oplus.gallery.photo_page.ui.section.pagecontainer;

import android.view.Choreographer;
import android.view.View;
import com.oplus.aiunit.vision.agf;
import com.oplus.aiunit.vision.nhf;
import com.oplus.aiunit.vision.ohf;
import com.oplus.aiunit.vision.qi8;
import com.oplus.aiunit.vision.tff;
import com.oplus.aiunit.vision.uff;
import com.oplus.aiunit.vision.vff;
import com.oplus.aiunit.vision.wff;
import com.oplus.aiunit.vision.xff;
import com.oplus.aiunit.vision.zff;
import com.oplus.gallery.photo_page.ui.section.pagecontainer.PhotoContainerSection;
import com.oplus.gallery.photo_page.ui.section.pagecontainer.b;
import com.oplus.gallery.photo_page.ui.section.pagecontainer.e;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.e;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoContainerSection.kt */
@SourceDebugExtension({"SMAP\nPhotoContainerSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoContainerSection.kt\ncom/oplus/gallery/photo_page/ui/section/pagecontainer/PhotoContainerSection$observeDetailViewChange$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,3052:1\n1855#2,2:3053\n*S KotlinDebug\n*F\n+ 1 PhotoContainerSection.kt\ncom/oplus/gallery/photo_page/ui/section/pagecontainer/PhotoContainerSection$observeDetailViewChange$1\n*L\n1150#1:3053,2\n*E\n"})
/* loaded from: classes9.dex */
public final class e extends Lambda implements Function1<List<? extends b>, Unit> {
    final /* synthetic */ PhotoContainerSection this$0;

    /* compiled from: PhotoContainerSection.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ boolean $shouldShow;
        final /* synthetic */ PhotoContainerSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(PhotoContainerSection photoContainerSection, boolean z) {
            super(0);
            this.this$0 = photoContainerSection;
            this.$shouldShow = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            PhotoContainerSection photoContainerSection = this.this$0;
            boolean z = this.$shouldShow;
            Integer value = photoContainerSection.D().I().o.getValue();
            if ((value != null && value.intValue() == 0) || !((Boolean) photoContainerSection.w.getValue()).booleanValue()) {
                photoContainerSection.l0(z);
            } else {
                photoContainerSection.v = new zff(photoContainerSection, z);
            }
        }
    }

    /* compiled from: PhotoContainerSection.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<Unit> {
        final /* synthetic */ b $detailViewState;
        final /* synthetic */ boolean $shouldShow;
        final /* synthetic */ PhotoContainerSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(PhotoContainerSection photoContainerSection, b bVar, boolean z) {
            super(0);
            this.this$0 = photoContainerSection;
            this.$detailViewState = bVar;
            this.$shouldShow = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            PhotoContainerSection photoContainerSection = this.this$0;
            boolean z = this.$shouldShow;
            photoContainerSection.getClass();
            qi8.b("PhotoContainerSection-changeBottomDecorationChildViewVisibility", new d(photoContainerSection, (b.a) this.$detailViewState, z));
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public e(PhotoContainerSection photoContainerSection) {
        super(1);
        this.this$0 = photoContainerSection;
    }

    /* access modifiers changed from: private */
    public static final void invoke$lambda$2$lambda$1(PhotoContainerSection photoContainerSection, boolean z) {
        Intrinsics.checkNotNullParameter(photoContainerSection, "this$0");
        nhf nhf = new Runnable(z) { // from class: com.oplus.aiunit.vision.nhf
            public final /* synthetic */ boolean b;

            {
                this.b = r2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                e.invoke$lambda$2$lambda$1$lambda$0(PhotoContainerSection.this, this.b);
            }
        };
        photoContainerSection.getClass();
        Choreographer.getInstance().postFrameCallback(new tff(nhf));
    }

    /* access modifiers changed from: private */
    public static final void invoke$lambda$2$lambda$1$lambda$0(PhotoContainerSection photoContainerSection, boolean z) {
        Intrinsics.checkNotNullParameter(photoContainerSection, "this$0");
        qi8.b("PhotoContainerSection-detailsViewStateList.changeStatusBarVisibilityIfNeed", new a(photoContainerSection, z));
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(List<? extends b> list) {
        invoke(list);
        return Unit.INSTANCE;
    }

    public final void invoke(List<? extends b> list) {
        View view;
        if (list != null) {
            PhotoContainerSection photoContainerSection = this.this$0;
            for (b bVar : list) {
                boolean a2 = bVar.a();
                if (bVar instanceof b.d) {
                    ohf ohf = new Runnable(a2) { // from class: com.oplus.aiunit.vision.ohf
                        public final /* synthetic */ boolean b;

                        {
                            this.b = r2;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            e.invoke$lambda$2$lambda$1(PhotoContainerSection.this, this.b);
                        }
                    };
                    photoContainerSection.getClass();
                    Choreographer.getInstance().postFrameCallback(new tff(ohf));
                } else if (bVar instanceof b.e) {
                    photoContainerSection.getClass();
                    qi8.b("PhotoContainerSection-changeTopDecorationViewVisibility", new agf(photoContainerSection, a2));
                } else if (bVar instanceof b.C0845b) {
                    if (!photoContainerSection.w0()) {
                        View view2 = photoContainerSection.h;
                        if (view2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("bottomDecorationView");
                            view2 = null;
                        }
                        if (!photoContainerSection.J0(view2, a2)) {
                            e.c cVar = e.c.d;
                            e.b bVar2 = e.b.f;
                            e.d dVar = e.d.g;
                            if (a2) {
                                PhotoContainerSection.M0(photoContainerSection);
                                View view3 = photoContainerSection.h;
                                if (view3 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("bottomDecorationView");
                                    view3 = null;
                                }
                                PhotoContainerSection.L0(photoContainerSection, view3, dVar, false, new uff(cVar, photoContainerSection), cVar.b.e, new vff(photoContainerSection), 2);
                            } else {
                                photoContainerSection.n0(false);
                                View view4 = photoContainerSection.h;
                                if (view4 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("bottomDecorationView");
                                    view = null;
                                } else {
                                    view = view4;
                                }
                                PhotoContainerSection.u0(photoContainerSection, view, dVar, false, new wff(bVar2, photoContainerSection), new xff(bVar2, photoContainerSection), null, 38);
                            }
                        }
                    }
                } else if (bVar instanceof b.a) {
                    qi8.b("PhotoContainerSection-detailsViewStateList.changeBottomDecorationChildViewVisibility", new b(photoContainerSection, bVar, a2));
                } else if (bVar instanceof b.c) {
                    photoContainerSection.j0(a2);
                }
            }
        }
    }
}
