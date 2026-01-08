package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Parcelable;
import com.oplus.aiunit.vision.gxc;
import com.oplus.aiunit.vision.y11;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.support.appcompat.R$anim;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* compiled from: PhotoToOcrScannerOperation.kt */
/* loaded from: classes8.dex */
public final class b1h implements y18 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ y0h f2185a;
    public final /* synthetic */ Activity b;

    public b1h(y0h y0h, Activity activity) {
        this.f2185a = y0h;
        this.b = activity;
    }

    @Override // com.oplus.aiunit.vision.y18
    public final void a(int i, String str, boolean z) {
        String str2;
        Object obj;
        qlc qlc;
        kg8.c("PhotoToOcrScannerOperation", 3, new a1h(z, i));
        if (z) {
            y0h y0h = this.f2185a;
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = y0h.l.iterator();
            while (true) {
                Uri uri = null;
                if (!it.hasNext()) {
                    break;
                }
                MediaObject g = j45.g((fue) it.next());
                if (g instanceof qlc) {
                    qlc = (qlc) g;
                } else {
                    qlc = null;
                }
                if (qlc != null) {
                    uri = vlc.f(qlc);
                }
                if (uri != null) {
                    arrayList.add(uri);
                }
            }
            ArrayList<? extends Parcelable> arrayList2 = (ArrayList) CollectionsKt___CollectionsKt.toCollection(arrayList, new ArrayList());
            kg8.c("PhotoToOcrScannerOperation", 3, new c1h(y0h, arrayList2));
            if (y0h.k) {
                str2 = "coloros.intent.action.SUPER_TEXT";
            } else {
                str2 = "coloros.intent.action.DOCUMENT_CONVERT";
            }
            Intent intent = new Intent(str2);
            intent.setPackage(y11.f.f());
            intent.setFlags(268468224);
            intent.putParcelableArrayListExtra("pic_uri_list", arrayList2);
            if (y0h.k) {
                intent.putExtra("extra_entrance_function", "super_text");
            } else {
                intent.putExtra("extra_export_pdf", y0h.j);
                intent.putExtra("extra_entrance_function", "convert_hq_doc");
            }
            Activity activity = this.b;
            intent.putExtra("extra_from_package", activity.getPackageName());
            kg8.c("PhotoToOcrScannerOperation", 3, new d1h(intent));
            try {
                Result.Companion companion = Result.Companion;
                activity.startActivity(intent);
                activity.overridePendingTransition(R$anim.coui_open_slide_enter, com.oplus.gallery.basebiz.R$anim.business_lib_open_slide_exit_no_alpha);
                gxc.m(y0h, null, null, null, false, 15);
                obj = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r0 = Result.m102exceptionOrNullimpl(obj);
            if (r0 != null) {
                kg8.s("PhotoToOcrScannerOperation", 3, null, new e1h(r0), 4);
                gxc.m(y0h, "result_failed_unknown", null, new gxc.c("failed_unknown", hb5.b(r0, new StringBuilder("startOrcScanner, "))), false, 10);
                return;
            }
            return;
        }
        gxc.m(this.f2185a, "result_failed_unknown", null, new gxc.c("failed_unknown", dl2.a("download error, errCode=", i, ", errMsg=", str)), false, 10);
    }
}
