package com.oplus.aiunit.vision;

import android.content.Intent;
import android.os.Bundle;
import com.oplus.aiunit.vision.y11;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.basebiz.viewgallery.ViewGalleryActivity;
import com.oplus.gallery.basebiz.viewgallery.viewaction.RecycleBinViewAction$startRecyclerAlbum$resultCallback$1;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: RecycleBinViewAction.kt */
@SourceDebugExtension({"SMAP\nRecycleBinViewAction.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecycleBinViewAction.kt\ncom/oplus/gallery/basebiz/viewgallery/viewaction/RecycleBinViewAction\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,110:1\n13309#2,2:111\n*S KotlinDebug\n*F\n+ 1 RecycleBinViewAction.kt\ncom/oplus/gallery/basebiz/viewgallery/viewaction/RecycleBinViewAction\n*L\n58#1:111,2\n*E\n"})
/* loaded from: classes8.dex */
public final class lki extends fln {
    public final String b = "RecycleBinViewAction";
    public final int c = hashCode();

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lki(ViewGalleryActivity viewGalleryActivity, l6b l6b) {
        super(viewGalleryActivity, l6b);
        Intrinsics.checkNotNullParameter(viewGalleryActivity, "activity");
        Intrinsics.checkNotNullParameter(l6b, "intentFilter");
    }

    public static final void i(lki lki) {
        lki.getClass();
        Bundle bundle = new Bundle();
        bundle.putString("media-path", z1l.f12809a.toString());
        int i = R$string.main_title_recycle;
        BaseActivity baseActivity = lki.f4198a;
        bundle.putString("album_title", baseActivity.getString(i));
        lki.f(bundle, "router://main/recycle_fragment");
        WeakReference weakReference = new WeakReference(baseActivity);
        rkb.f9520a.getClass();
        rkb.c("recycle_bin", weakReference);
        kg8.c("RecycleBinViewAction", 3, iki.INSTANCE);
    }

    @Override // com.oplus.aiunit.vision.fln
    public final String b() {
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.fln
    public final boolean d(ka7 ka7, Intent intent) {
        Intrinsics.checkNotNullParameter(ka7, "ensuredIntent");
        Intrinsics.checkNotNullParameter(intent, Constants.MessagerConstants.INTENT_KEY);
        RecycleBinViewAction$startRecyclerAlbum$resultCallback$1 recycleBinViewAction$startRecyclerAlbum$resultCallback$1 = new RecycleBinViewAction$startRecyclerAlbum$resultCallback$1(this);
        if (this.f4198a.n == null) {
            return true;
        }
        fw4.g(null, new jki(this, recycleBinViewAction$startRecyclerAlbum$resultCallback$1), 3);
        return true;
    }

    @Override // com.oplus.aiunit.vision.fln
    public final void e(l6b l6b) {
        Intrinsics.checkNotNullParameter(l6b, "intentFilter");
        for (String str : (String[]) y11.a.H.getValue()) {
            l6b.a(str);
        }
    }
}
