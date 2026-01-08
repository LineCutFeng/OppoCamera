package com.oplus.aiunit.vision;

import android.content.Intent;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.foundation.fileaccess.GalleryFileProvider;
import com.oplus.gallery.photo_page.viewmodel.menucontrol.menuactionrules.PhotoMenuShareActionRule;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: PhotoMenuShareActionRule.kt */
/* loaded from: classes8.dex */
public final class meg implements ska {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Function0<Unit> f7153a;
    public final /* synthetic */ qlc b;
    public final /* synthetic */ PhotoMenuShareActionRule c;

    public meg(Function0<Unit> function0, qlc qlc, PhotoMenuShareActionRule photoMenuShareActionRule) {
        this.f7153a = function0;
        this.b = qlc;
        this.c = photoMenuShareActionRule;
    }

    @Override // com.oplus.aiunit.vision.ska
    public final void a() {
        kim.g(R$string.common_saving_failure);
        this.f7153a.invoke();
    }

    @Override // com.oplus.aiunit.vision.ska
    public final void b(String str) {
        boolean z;
        this.f7153a.invoke();
        if (str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            kg8.K("PhotoMenuShareActionRule", "shareUriImage, onSaveSuccess file path is empty!", null);
            kim.g(R$string.common_saving_failure);
            return;
        }
        tt7 tt7 = new tt7(str);
        if (!tt7.e()) {
            kg8.K("PhotoMenuShareActionRule", "shareUriImage, onSaveSuccess file not exist!", null);
            kim.g(R$string.common_saving_failure);
            return;
        }
        qlc qlc = this.b;
        if (qlc.G() == 1 || qlc.G() == 3) {
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setType(qlc.H());
            GalleryFileProvider.a aVar = GalleryFileProvider.Companion;
            PhotoMenuShareActionRule photoMenuShareActionRule = this.c;
            BaseActivity baseActivity = photoMenuShareActionRule.l;
            aVar.getClass();
            intent.putExtra("android.intent.extra.STREAM", GalleryFileProvider.a.b(baseActivity, tt7));
            int i = R$string.picture3d_share;
            BaseActivity baseActivity2 = photoMenuShareActionRule.l;
            baseActivity2.startActivity(Intent.createChooser(intent, baseActivity2.getString(i)));
            return;
        }
        kg8.K("PhotoMenuShareActionRule", "shareUriImage, onSaveSuccess, type = " + qlc.G() + " not support!", null);
    }
}
