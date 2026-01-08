package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.vision.n2l;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.framework.abilities.authorizing.R$string;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.pictureeditorpage.app.supertext.docconvert.DocType;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ConvertPrivacyDialogInterceptor.kt */
@SourceDebugExtension({"SMAP\nConvertPrivacyDialogInterceptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConvertPrivacyDialogInterceptor.kt\ncom/oplus/gallery/pictureeditorpage/app/supertext/docconvert/ConvertPrivacyDialogInterceptor\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,94:1\n29#2:95\n81#3:96\n*S KotlinDebug\n*F\n+ 1 ConvertPrivacyDialogInterceptor.kt\ncom/oplus/gallery/pictureeditorpage/app/supertext/docconvert/ConvertPrivacyDialogInterceptor\n*L\n43#1:95\n43#1:96\n*E\n"})
/* loaded from: classes10.dex */
public final class hu4 extends um1<DocType> {
    public final Context e;

    public hu4(BaseActivity baseActivity) {
        Intrinsics.checkNotNullParameter(baseActivity, "context");
        this.e = baseActivity;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r2v8 */
    @Override // com.oplus.aiunit.vision.a3a
    public final boolean b(vn0<DocType> vn0) {
        GalleryApplication galleryApplication;
        Object obj;
        Context applicationContext = this.e.getApplicationContext();
        Throwable th = null;
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = th;
        }
        if (galleryApplication != 0) {
            obj = galleryApplication.a(bja.class);
        } else {
            obj = th;
        }
        bja bja = (bja) obj;
        boolean z = false;
        if (bja == null) {
            return false;
        }
        try {
            Boolean A1 = bja.A1("authorize_request_server_update_and_download");
            if (A1 != null) {
                z = A1.booleanValue();
            }
            return !z;
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }

    @Override // com.oplus.aiunit.vision.a3a
    public final y2a c() {
        n2l n2l = new n2l(R$string.authorizing_enhance_text_statement, (int[]) null, (n2l.a[]) null, 14);
        n2l n2l2 = new n2l(R$string.authorizing_check_details_msg_2, new int[]{R$string.authorizing_privacy_policy, R$string.authorizing_privacy_sharing_list}, new n2l.a[]{new vi7(this, 4), new dt7(this)}, 8);
        Context context = this.e;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
        int i = com.oplus.gallery.foundation.authorizing.R$string.authorizing_agree_use_of_privacy_title;
        int i2 = com.oplus.gallery.foundation.authorizing.R$string.authorizing_option_agree_and_use;
        int i3 = com.oplus.gallery.foundation.authorizing.R$string.authorizing_option_disagree;
        Intrinsics.checkNotNullParameter(n2l, "spanParams");
        Intrinsics.checkNotNullParameter(n2l2, "spanParams");
        fu4 fu4 = new fu4(this);
        gu4 gu4 = new gu4(this);
        qld qld = new qld(context, -1);
        qld.c = i;
        qld.d = i3;
        qld.e = i2;
        qld.f = n2l;
        qld.g = n2l2;
        qld.h = gu4;
        qld.i = fu4;
        qld.j = null;
        return qld;
    }
}
