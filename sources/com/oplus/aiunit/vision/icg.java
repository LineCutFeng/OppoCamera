package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import androidx.annotation.IdRes;
import com.oplus.aiunit.vision.uh5;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoMenuProjectionActionRule.kt */
/* loaded from: classes8.dex */
public final class icg extends j3g {
    public final int k;
    public final BaseActivity l;
    public final Lazy m = LazyKt.lazy(new a(this));

    /* compiled from: PhotoMenuProjectionActionRule.kt */
    @SourceDebugExtension({"SMAP\nPhotoMenuProjectionActionRule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoMenuProjectionActionRule.kt\ncom/oplus/gallery/photo_page/viewmodel/menucontrol/menuactionrules/PhotoMenuProjectionActionRule$castAbility$2\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,116:1\n29#2:117\n81#3:118\n*S KotlinDebug\n*F\n+ 1 PhotoMenuProjectionActionRule.kt\ncom/oplus/gallery/photo_page/viewmodel/menucontrol/menuactionrules/PhotoMenuProjectionActionRule$castAbility$2\n*L\n53#1:117\n53#1:118\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<q5a> {
        final /* synthetic */ icg this$0;

        /* compiled from: PhotoMenuProjectionActionRule.kt */
        /* renamed from: com.oplus.aiunit.vision.icg$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0253a extends Lambda implements Function0<String> {
            public static final C0253a INSTANCE = new C0253a();

            public C0253a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[castAbility]init castAbility failed , castAbility is null";
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(icg icg) {
            super(0);
            this.this$0 = icg;
        }

        @Override // kotlin.jvm.functions.Function0
        public final q5a invoke() {
            Context applicationContext = this.this$0.l.getApplicationContext();
            AutoCloseable autoCloseable = null;
            GalleryApplication galleryApplication = applicationContext instanceof GalleryApplication ? (GalleryApplication) applicationContext : null;
            if (galleryApplication != null) {
                autoCloseable = galleryApplication.a(q5a.class);
            }
            q5a q5a = (q5a) autoCloseable;
            if (q5a == null) {
                kg8.x("PhotoMenuProjectionActionRule", 3, C0253a.INSTANCE);
            }
            return q5a;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public icg(@IdRes int i, PhotoViewModel photoViewModel, BaseActivity baseActivity, int[] iArr) {
        super("PhotoMenuProjectionActionRule", i, photoViewModel, iArr, 16);
        Intrinsics.checkNotNullParameter(photoViewModel, "viewModel");
        Intrinsics.checkNotNullParameter(baseActivity, "activity");
        Intrinsics.checkNotNullParameter(iArr, "ruleResponseCodes");
        this.k = i;
        this.l = baseActivity;
    }

    @Override // com.oplus.aiunit.vision.j3g
    public final void b(qlc qlc, PhotoItemViewData photoItemViewData, Function0 function0) {
        Intrinsics.checkNotNullParameter(photoItemViewData, "viewData");
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        Intrinsics.checkNotNullParameter(function0, "onDone");
        int i = R$id.action_dlna;
        int i2 = this.k;
        if (i2 == i) {
            q("clickDlna");
        } else if (i2 == com.oplus.gallery.photo_page.R$id.action_projection) {
            j3g.p(this, "18", null, null, 6);
        }
        d7i d7i = new d7i();
        BaseActivity baseActivity = this.l;
        Intrinsics.checkNotNullParameter(baseActivity, "activity");
        d7i.e = baseActivity;
        d7i.d = Integer.valueOf(i2);
        d7i.f8198a = h();
        jxc.f(14, d7i.a(), new jcg(this, function0), 8);
    }

    @Override // com.oplus.aiunit.vision.j3g
    public final void i(int i, int i2, Intent intent) {
        x5a j6;
        if (i2 == -1) {
            sig h = this.c.P().h();
            if (h.r && (j6 = h.j6()) != null) {
                uh5.a aVar = new uh5.a();
                aVar.f10811a.setValue(aVar, uh5.a.c[0], Integer.valueOf(i));
                aVar.b = intent;
                j6.C6(new uh5(aVar), null);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.j3g
    public final void l() {
        super.l();
        q5a q5a = (q5a) this.m.getValue();
        if (q5a != null) {
            q5a.close();
        }
    }
}
