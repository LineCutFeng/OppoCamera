package com.oplus.aiunit.vision;

import android.view.View;
import androidx.core.view.OneShotPreDrawListener;
import androidx.lifecycle.Observer;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoBrightenPreviewRelay.kt */
@SourceDebugExtension({"SMAP\nPhotoBrightenPreviewRelay.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoBrightenPreviewRelay.kt\ncom/oplus/gallery/photo_page/ui/section/brighten/PhotoBrightenPreviewRelay$firstFrameObserver$2\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,288:1\n84#2:289\n*S KotlinDebug\n*F\n+ 1 PhotoBrightenPreviewRelay.kt\ncom/oplus/gallery/photo_page/ui/section/brighten/PhotoBrightenPreviewRelay$firstFrameObserver$2\n*L\n137#1:289\n*E\n"})
/* loaded from: classes9.dex */
public final class o7f extends Lambda implements Function0<Observer<PhotoPageManagementViewModel.FirstFrameRenderingStatus>> {
    final /* synthetic */ com.oplus.gallery.photo_page.ui.section.brighten.a this$0;

    /* compiled from: PhotoBrightenPreviewRelay.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ PhotoItemViewData $focusItemViewData;
        final /* synthetic */ Integer $targetImageArgumentId;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(PhotoItemViewData photoItemViewData, Integer num) {
            super(0);
            this.$focusItemViewData = photoItemViewData;
            this.$targetImageArgumentId = num;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("<firstFrameRenderingState> focus:");
            PhotoItemViewData photoItemViewData = this.$focusItemViewData;
            sb.append(photoItemViewData != null ? Integer.valueOf(photoItemViewData.d) : null);
            sb.append(", target:");
            sb.append(this.$targetImageArgumentId);
            sb.append(" not the same.");
            return sb.toString();
        }
    }

    /* compiled from: PhotoBrightenPreviewRelay.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<Unit> {
        final /* synthetic */ PhotoItemViewData $focusItemViewData;
        final /* synthetic */ com.oplus.gallery.photo_page.ui.section.brighten.a this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(com.oplus.gallery.photo_page.ui.section.brighten.a aVar, PhotoItemViewData photoItemViewData) {
            super(0);
            this.this$0 = aVar;
            this.$focusItemViewData = photoItemViewData;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            wrf value = this.this$0.b.C().p.getValue();
            if (value == null) {
                return null;
            }
            com.oplus.gallery.photo_page.ui.section.brighten.a aVar = this.this$0;
            PhotoItemViewData photoItemViewData = this.$focusItemViewData;
            int i = iia.L;
            Intrinsics.checkNotNullParameter(photoItemViewData, "viewData");
            String str = photoItemViewData.c;
            rba rba = value.b;
            aVar.e = new dvf(str, rba.f(), rba.getMetadata());
            ux6 c = aVar.c();
            Integer num = value.c;
            c.b = num != null ? num.intValue() : 0;
            com.oplus.gallery.photo_page.ui.section.brighten.a.b(aVar);
            aVar.e();
            kg8.b("PhotoBrightenPreviewRelay", 5, "<firstFrameRenderingState> set HDR content success.");
            return Unit.INSTANCE;
        }
    }

    /* compiled from: PhotoBrightenPreviewRelay.kt */
    /* loaded from: classes9.dex */
    public static final class c implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ com.oplus.gallery.photo_page.ui.section.brighten.a f7919a;

        public c(com.oplus.gallery.photo_page.ui.section.brighten.a aVar) {
            this.f7919a = aVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.oplus.gallery.photo_page.ui.section.brighten.a.a(this.f7919a);
        }
    }

    /* compiled from: View.kt */
    @SourceDebugExtension({"SMAP\nView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 View.kt\nandroidx/core/view/ViewKt$doOnPreDraw$1\n+ 2 PhotoBrightenPreviewRelay.kt\ncom/oplus/gallery/photo_page/ui/section/brighten/PhotoBrightenPreviewRelay$firstFrameObserver$2\n*L\n1#1,432:1\n138#2,2:433\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class d implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ View f7920a;
        public final /* synthetic */ com.oplus.gallery.photo_page.ui.section.brighten.a b;

        public d(View view, com.oplus.gallery.photo_page.ui.section.brighten.a aVar) {
            this.f7920a = view;
            this.b = aVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.oplus.gallery.photo_page.ui.section.brighten.a aVar = this.b;
            aVar.f14334a.post(new c(aVar));
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public o7f(com.oplus.gallery.photo_page.ui.section.brighten.a aVar) {
        super(0);
        this.this$0 = aVar;
    }

    public static final void invoke$lambda$1(com.oplus.gallery.photo_page.ui.section.brighten.a aVar, PhotoPageManagementViewModel.FirstFrameRenderingStatus firstFrameRenderingStatus) {
        Integer num;
        Intrinsics.checkNotNullParameter(aVar, "this$0");
        if (firstFrameRenderingStatus != PhotoPageManagementViewModel.FirstFrameRenderingStatus.NONE_READY) {
            aVar.i = true;
            PhotoViewModel photoViewModel = aVar.b;
            PhotoItemViewData f = e7j.f(photoViewModel.H());
            wrf value = photoViewModel.C().p.getValue();
            if (value != null) {
                num = Integer.valueOf(value.f11826a);
            } else {
                num = null;
            }
            if (f == null || num == null || f.d != num.intValue()) {
                kg8.H("PhotoBrightenPreviewRelay", 5, new a(f, num));
            } else {
                qi8.b("PhotoBrightenPreviewRelay.firstFrameRenderingStatus(" + firstFrameRenderingStatus + ')', new b(aVar, f));
            }
            View view = aVar.f14334a;
            OneShotPreDrawListener.add(view, new d(view, aVar));
            photoViewModel.S().O.removeObserver((Observer) aVar.l.getValue());
        }
    }

    @Override // kotlin.jvm.functions.Function0
    public final Observer<PhotoPageManagementViewModel.FirstFrameRenderingStatus> invoke() {
        return new ep3(this.this$0, 1);
    }
}
