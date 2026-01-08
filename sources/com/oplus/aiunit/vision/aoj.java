package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.IdRes;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import com.oplus.gallery.photo_page.ui.PhotoFragment;
import com.oplus.gallery.photo_page.ui.section.brighten.PhotoBrightenSection;
import com.oplus.gallery.photo_page.ui.section.brighten.PhotoBrightenSectionCompatLHDR;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SectionSelector.kt */
@SourceDebugExtension({"SMAP\nSectionSelector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SectionSelector.kt\ncom/oplus/gallery/photo_page/ui/SectionSelector\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,265:1\n50#2:266\n29#2:267\n81#3:268\n*S KotlinDebug\n*F\n+ 1 SectionSelector.kt\ncom/oplus/gallery/photo_page/ui/SectionSelector\n*L\n82#1:266\n82#1:267\n82#1:268\n*E\n"})
/* loaded from: classes9.dex */
public final class aoj implements cla<PhotoFragment, PhotoViewModel> {

    /* renamed from: a  reason: collision with root package name */
    public final Activity f2014a;
    public final cla<PhotoFragment, PhotoViewModel> b;
    public final k9g c;
    public final Function1<k9g, zka> d;
    public final Lazy e = LazyKt.lazy(boj.INSTANCE);
    public final Lazy f = LazyKt.lazy(coj.INSTANCE);

    /* compiled from: SectionSelector.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "generateBrightenSection. Device only support Local HDR. Special compatibility is required.";
        }
    }

    public aoj(FragmentActivity fragmentActivity, PhotoFragment photoFragment, k9g k9g, PhotoFragment.j.a aVar) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "activity");
        Intrinsics.checkNotNullParameter(photoFragment, "sectionPage");
        Intrinsics.checkNotNullParameter(k9g, "menuExecutor");
        Intrinsics.checkNotNullParameter(aVar, "menuSectionCreator");
        this.f2014a = fragmentActivity;
        this.b = photoFragment;
        this.c = k9g;
        this.d = aVar;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.cla
    public final PhotoViewModel B0() {
        return this.b.B0();
    }

    @Override // com.oplus.aiunit.vision.cla
    public final Context P() {
        return this.b.P();
    }

    @Override // com.oplus.aiunit.vision.cla
    public final <T> T U0(@IdRes int i) {
        return (T) this.b.U0(i);
    }

    @Override // com.oplus.aiunit.vision.cla
    public final Map<Class<? extends zka>, zka> Z() {
        return this.b.Z();
    }

    public final Pair<Class<? extends zka>, zka> a() {
        if (!((Boolean) this.f.getValue()).booleanValue()) {
            return TuplesKt.to(PhotoBrightenSection.class, new PhotoBrightenSection(this));
        }
        kg8.c("SectionSelector", 3, a.INSTANCE);
        return TuplesKt.to(PhotoBrightenSectionCompatLHDR.class, new PhotoBrightenSectionCompatLHDR(this));
    }

    @Override // com.oplus.aiunit.vision.cla
    public final Lifecycle d() {
        return this.b.d();
    }

    @Override // com.oplus.aiunit.vision.cla
    public final ela getSections() {
        return this.b.getSections();
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.cla
    public final PhotoFragment w1() {
        return this.b.w1();
    }
}
