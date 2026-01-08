package com.oplus.aiunit.vision;

import android.widget.Toast;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: PhotoMenuSaveActionRule.kt */
/* loaded from: classes8.dex */
public final class ucg implements ska {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Function0<Unit> f10754a;
    public final /* synthetic */ vcg b;

    public ucg(Function0<Unit> function0, vcg vcg) {
        this.f10754a = function0;
        this.b = vcg;
    }

    @Override // com.oplus.aiunit.vision.ska
    public final void a() {
        this.f10754a.invoke();
        Toast.makeText(this.b.l, R$string.common_saving_failure, 0).show();
    }

    @Override // com.oplus.aiunit.vision.ska
    public final void b(String str) {
        boolean z;
        this.f10754a.invoke();
        if (str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            kg8.K("PhotoMenuSaveActionRule", "[execute] onSaveSuccess saveFilePath is null!", null);
            return;
        }
        String str2 = tt7.c;
        Intrinsics.checkNotNullExpressionValue(str2, "separator");
        int i = StringsKt__StringsKt.lastIndexOf$default(str, str2, 0, false, 6, (Object) null);
        if (i >= 0 && i < str.length() - 1) {
            str = str.substring(0, i);
            Intrinsics.checkNotNullExpressionValue(str, "substring(...)");
        }
        vcg vcg = this.b;
        Toast.makeText(vcg.l, vcg.l.getString(com.oplus.gallery.photo_page.R$string.picture3d_file_save_file_to, OplusEnvironment.t(str, bq4.e("is_tablet", false, 6))), 0).show();
    }
}
