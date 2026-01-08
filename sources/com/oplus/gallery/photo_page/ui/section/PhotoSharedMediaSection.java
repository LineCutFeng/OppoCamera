package com.oplus.gallery.photo_page.ui.section;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.oplus.aiunit.vision.aoj;
import com.oplus.aiunit.vision.awe;
import com.oplus.aiunit.vision.bwe;
import com.oplus.aiunit.vision.cla;
import com.oplus.aiunit.vision.er4;
import com.oplus.aiunit.vision.h6i;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.lug;
import com.oplus.aiunit.vision.mug;
import com.oplus.aiunit.vision.qug;
import com.oplus.aiunit.vision.y11;
import com.oplus.aiunit.vision.zt4;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.photo_page.R$id;
import com.oplus.gallery.photo_page.ui.AbstractPhotoSection;
import com.oplus.gallery.photo_page.ui.PhotoFragment;
import com.oplus.gallery.standard_lib.ui.bottomnavigation.BottomNavigationView;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhotoSharedMediaSection.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/photo_page/ui/section/PhotoSharedMediaSection;", "Lcom/oplus/gallery/photo_page/ui/AbstractPhotoSection;", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class PhotoSharedMediaSection extends AbstractPhotoSection {
    public er4 d;
    public h6i e;

    /* compiled from: PhotoSharedMediaSection.kt */
    /* loaded from: classes9.dex */
    public static final class a implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f14318a;

        public a(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.f14318a = function1;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f14318a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f14318a;
        }

        public final int hashCode() {
            return this.f14318a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f14318a.invoke(obj);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public PhotoSharedMediaSection(aoj aoj) {
        super(aoj);
        Intrinsics.checkNotNullParameter(aoj, "sectionPage");
    }

    public static final void b0(PhotoSharedMediaSection photoSharedMediaSection) {
        Object obj;
        photoSharedMediaSection.getClass();
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        Intent intent = new Intent();
        intent.setPackage((String) y11.f.c.getValue());
        intent.setAction("android.net.wifi.PICK_WIFI_NETWORK");
        intent.setFlags(268435456);
        intent.putExtra("navigate_parent_package", context.getPackageName());
        intent.putExtra("navigate_title_text", context.getString(R$string.base_app_name));
        try {
            Result.Companion companion = Result.Companion;
            context.startActivity(intent);
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r3 = Result.m102exceptionOrNullimpl(obj);
        if (r3 != null) {
            kg8.o("PhotoSharedMediaSection", "gotoWifiSettings, failed!", r3);
        }
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void S(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        int i = R$id.toolbar;
        cla<PageArch, PageViewModel> cla = this.f13946a;
        COUIToolbar cOUIToolbar = (COUIToolbar) cla.U0(i);
        BottomNavigationView bottomNavigationView = (BottomNavigationView) cla.U0(com.oplus.supertext.ostatic.R$id.bottom_bar);
        D().Y().f.observe(this, new a(new lug(this)));
        D().Y().g.observe(this, new a(mug.INSTANCE));
    }

    public final void c0() {
        er4 er4 = this.d;
        if (er4 != null && er4.f()) {
            er4.b();
        }
        h6i h6i = this.e;
        if (h6i != null && h6i.f()) {
            h6i.b();
        }
    }

    public final void d0(qug qug, Function0<Unit> function0, Function0<Unit> function02) {
        c0();
        FragmentActivity activity = ((PhotoFragment) this.f13946a.w1()).getActivity();
        if (activity != null) {
            er4.a aVar = new er4.a(activity);
            String str = qug.c;
            boolean z = true;
            awe awe = new awe(function0, 1);
            COUIAlertDialogBuilder cOUIAlertDialogBuilder = aVar.f8573a;
            cOUIAlertDialogBuilder.setPositiveButton((CharSequence) str, (DialogInterface.OnClickListener) awe);
            cOUIAlertDialogBuilder.setNegativeButton((CharSequence) qug.d, (DialogInterface.OnClickListener) new bwe(function02, 1));
            if (qug.b.length() <= 0) {
                z = false;
            }
            if (z) {
                aVar.m(qug.b);
            }
            aVar.j(qug.f9175a);
            aVar.f(false);
            er4 k = aVar.a();
            k.k();
            this.d = k;
        }
    }
}
