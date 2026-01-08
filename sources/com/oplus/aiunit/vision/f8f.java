package com.oplus.aiunit.vision;

import android.os.Handler;
import com.coui.appcompat.animation.COUIOutEaseInterpolator;
import com.oplus.gallery.basebiz.permission.helper.CTAHelper;
import com.oplus.gallery.photo_page.ui.section.brighten.PhotoBrightenSectionCompatLHDR;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoBrightenSectionCompatLHDR.kt */
/* loaded from: classes9.dex */
public final class f8f implements CTAHelper.b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PhotoBrightenSectionCompatLHDR f4036a;

    /* compiled from: PhotoBrightenSectionCompatLHDR.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[adjustBrightenStateByScene] dialog dismissed. re-brighten the photo.";
        }
    }

    /* compiled from: PhotoBrightenSectionCompatLHDR.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[adjustBrightenStateByScene] dialog is showing, disable brighten.";
        }
    }

    public f8f(PhotoBrightenSectionCompatLHDR photoBrightenSectionCompatLHDR) {
        this.f4036a = photoBrightenSectionCompatLHDR;
    }

    @Override // com.oplus.gallery.basebiz.permission.helper.CTAHelper.b
    public final void onDismiss() {
        COUIOutEaseInterpolator cOUIOutEaseInterpolator = PhotoBrightenSectionCompatLHDR.H;
        PhotoBrightenSectionCompatLHDR photoBrightenSectionCompatLHDR = this.f4036a;
        photoBrightenSectionCompatLHDR.o0(true, true);
        kg8.c("PhotoBrightenSectionCompatLHDR", 3, a.INSTANCE);
        Handler handler = CTAHelper.f13463a;
        CTAHelper.p(this);
        photoBrightenSectionCompatLHDR.u = null;
    }

    @Override // com.oplus.gallery.basebiz.permission.helper.CTAHelper.b
    public final void onShow() {
        kg8.H("PhotoBrightenSectionCompatLHDR", 3, b.INSTANCE);
        COUIOutEaseInterpolator cOUIOutEaseInterpolator = PhotoBrightenSectionCompatLHDR.H;
        this.f4036a.o0(false, true);
    }
}
