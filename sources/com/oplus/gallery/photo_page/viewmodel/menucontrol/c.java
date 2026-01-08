package com.oplus.gallery.photo_page.viewmodel.menucontrol;

import android.content.Context;
import com.oplus.aiunit.vision.b5g;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.yla;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photo_page.R$string;
import com.oplus.gallery.photo_page.viewmodel.menucontrol.e;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoMenuControlViewModel.kt */
/* loaded from: classes8.dex */
public final class c extends Lambda implements Function1<Integer, e.d> {
    final /* synthetic */ long $supportOperation;
    final /* synthetic */ PhotoMenuControlViewModel this$0;

    /* compiled from: PhotoMenuControlViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ PhotoMenuControlViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(PhotoMenuControlViewModel photoMenuControlViewModel) {
            super(0);
            this.this$0 = photoMenuControlViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            PhotoMenuControlViewModel photoMenuControlViewModel = this.this$0;
            if (photoMenuControlViewModel.e == null) {
                Context applicationContext = photoMenuControlViewModel.c.getContext().getApplicationContext();
                AutoCloseable autoCloseable = null;
                GalleryApplication galleryApplication = applicationContext instanceof GalleryApplication ? (GalleryApplication) applicationContext : null;
                if (galleryApplication != null) {
                    autoCloseable = galleryApplication.a(yla.class);
                }
                yla yla = (yla) autoCloseable;
                if (yla == null) {
                    kg8.x("PhotoMenuControlViewModel", 3, b5g.INSTANCE);
                }
                photoMenuControlViewModel.e = yla;
            }
            yla yla2 = photoMenuControlViewModel.e;
            if (yla2 != null) {
                yla2.S5();
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c(long j, PhotoMenuControlViewModel photoMenuControlViewModel) {
        super(1);
        this.$supportOperation = j;
        this.this$0 = photoMenuControlViewModel;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ e.d invoke(Integer num) {
        return invoke(num.intValue());
    }

    public final e.d invoke(int i) {
        if (this.$supportOperation == 140737488355328L) {
            this.this$0.getClass();
            Intrinsics.checkNotNullParameter("first_using_group_photo", "function");
            if (bq4.d("first_using_group_photo", true, false)) {
                return new e.d(i, R$string.photopage_group_photo_guide_entrance_tint, new a(this.this$0));
            }
        }
        return null;
    }
}
