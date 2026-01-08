package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import com.coloros.gallery3d.app.MainActivity;
import com.coui.appcompat.statement.COUICheckBoxItemView;
import com.coui.appcompat.statement.PrivacyItem;
import com.oplus.gallery.business_lib.model.data.config.PhotoPresentType;
import com.oplus.gallery.business_lib.ui.dialog.PhotoPresentGuideDialogBuilder;
import com.oplus.gallery.foundation.authorizing.ui.ListStatementBuilder;
import com.oplus.gallery.framework.app.GalleryApplication;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class ysg implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f12700a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ysg(int i, Object obj, Object obj2) {
        this.f12700a = i;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX DEBUG: Type inference failed for r3v1. Raw type applied. Possible types: java.util.Iterator<T>, java.util.Iterator */
    /* JADX WARN: Type inference failed for: r8v9, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r8v10, types: [java.lang.AutoCloseable] */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v13 */
    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        Object obj;
        boolean z;
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        int i2 = this.f12700a;
        Throwable th = null;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (i2) {
            case 0:
                PhotoPresentGuideDialogBuilder.a aVar = (PhotoPresentGuideDialogBuilder.a) obj3;
                PhotoPresentGuideDialogBuilder photoPresentGuideDialogBuilder = (PhotoPresentGuideDialogBuilder) obj2;
                PhotoPresentType[] photoPresentTypeArr = PhotoPresentGuideDialogBuilder.j;
                Intrinsics.checkNotNullParameter(aVar, "$onClickListener");
                Intrinsics.checkNotNullParameter(photoPresentGuideDialogBuilder, "this$0");
                PhotoPresentType photoPresentType = photoPresentGuideDialogBuilder.b;
                MainActivity mainActivity = (MainActivity) ((eok) aVar).f3785a;
                boolean z2 = MainActivity.W;
                Intrinsics.checkNotNullParameter(mainActivity, "this$0");
                Intrinsics.checkNotNullParameter(photoPresentType, "type");
                Context applicationContext = mainActivity.getApplicationContext();
                if (applicationContext instanceof GalleryApplication) {
                    galleryApplication = (GalleryApplication) applicationContext;
                } else {
                    galleryApplication = th;
                }
                if (galleryApplication != 0) {
                    autoCloseable = galleryApplication.a(m7a.class);
                } else {
                    autoCloseable = th;
                }
                try {
                    m7a m7a = (m7a) autoCloseable;
                    if (m7a != null) {
                        m7a.z1(photoPresentType.value(), "photo_view_present_type");
                    }
                    Unit unit = Unit.INSTANCE;
                    return;
                } finally {
                    try {
                        throw th;
                    } finally {
                    }
                }
            default:
                ListStatementBuilder listStatementBuilder = (ListStatementBuilder) obj3;
                ListStatementBuilder.a aVar2 = (ListStatementBuilder.a) obj2;
                int i3 = ListStatementBuilder.h;
                Intrinsics.checkNotNullParameter(listStatementBuilder, "this$0");
                Intrinsics.checkNotNullParameter(aVar2, "$listener");
                listStatementBuilder.getClass();
                ArrayList arrayList = new ArrayList();
                LinearLayout linearLayout = listStatementBuilder.c;
                if (linearLayout != null && linearLayout.getChildCount() > 1) {
                    int childCount = linearLayout.getChildCount();
                    for (int i4 = 1; i4 < childCount; i4++) {
                        View childAt = linearLayout.getChildAt(i4);
                        Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type com.coui.appcompat.statement.COUICheckBoxItemView");
                        COUICheckBoxItemView cOUICheckBoxItemView = (COUICheckBoxItemView) childAt;
                        if (cOUICheckBoxItemView.isChecked()) {
                            arrayList.add(cOUICheckBoxItemView.getPrivacyItem());
                        }
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    PrivacyItem privacyItem = (PrivacyItem) it.next();
                    Iterator it2 = listStatementBuilder.f.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            obj = it2.next();
                            wnb wnb = (wnb) obj;
                            if (!TextUtils.equals(privacyItem.getTitleText(), wnb.f11781a) || !TextUtils.equals(privacyItem.getSummaryText(), wnb.b)) {
                                z = false;
                                continue;
                            } else {
                                z = true;
                                continue;
                            }
                            if (z) {
                            }
                        } else {
                            obj = th;
                        }
                    }
                    wnb wnb2 = (wnb) obj;
                    if (wnb2 != null) {
                        wnb2.c = true;
                    }
                }
                aVar2.a(listStatementBuilder.f);
                return;
        }
    }
}
