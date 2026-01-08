package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import com.oplus.aiunit.vision.a7l;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photo_page.ui.section.intelliRecommend.IntelliFuncGuideDialogBuilder;
import com.oplus.gallery.settingpage.SettingsAboutActivity;
import com.oplus.gallery.videoeditorpage.video.business.output.EditorSaveUIController;
import kotlin.Unit;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class s84 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9793a;
    public final /* synthetic */ Object b;

    public /* synthetic */ s84(Object obj, int i) {
        this.f9793a = i;
        this.b = obj;
    }

    /* JADX INFO: finally extract failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        int i = this.f9793a;
        pq6 pq6 = null;
        Object obj = this.b;
        switch (i) {
            case 0:
                Function1 function1 = (Function1) obj;
                Intrinsics.checkNotNullParameter(function1, "$finishShelf");
                function1.invoke(Boolean.FALSE);
                return;
            case 1:
                IntelliFuncGuideDialogBuilder intelliFuncGuideDialogBuilder = (IntelliFuncGuideDialogBuilder) obj;
                int i2 = IntelliFuncGuideDialogBuilder.j;
                Intrinsics.checkNotNullParameter(intelliFuncGuideDialogBuilder, "this$0");
                if (!e8k.g()) {
                    Context applicationContext = intelliFuncGuideDialogBuilder.f14388a.getApplicationContext();
                    if (applicationContext instanceof GalleryApplication) {
                        galleryApplication = (GalleryApplication) applicationContext;
                    } else {
                        galleryApplication = null;
                    }
                    if (galleryApplication != null) {
                        autoCloseable = galleryApplication.a(yla.class);
                    } else {
                        autoCloseable = null;
                    }
                    try {
                        yla yla = (yla) autoCloseable;
                        if (yla != null) {
                            yla.l4(true);
                        }
                        if (yla != null) {
                            yla.L(0);
                        }
                        if (yla != null) {
                            yla.b4(System.currentTimeMillis());
                        }
                        Unit unit = Unit.INSTANCE;
                        AutoCloseableKt.closeFinally(autoCloseable, null);
                        ynm.c(kom.b, "2006003001", "2006003", null, false, new u5b(true), 12);
                        intelliFuncGuideDialogBuilder.a();
                        return;
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            AutoCloseableKt.closeFinally(autoCloseable, th);
                            throw th2;
                        }
                    }
                } else {
                    return;
                }
            case 2:
                SettingsAboutActivity.SettingsAboutFragment settingsAboutFragment = (SettingsAboutActivity.SettingsAboutFragment) obj;
                int i3 = SettingsAboutActivity.SettingsAboutFragment.l;
                Intrinsics.checkNotNullParameter(settingsAboutFragment, "this$0");
                settingsAboutFragment.j++;
                Handler handler = settingsAboutFragment.k;
                handler.removeCallbacksAndMessages(null);
                if (settingsAboutFragment.j >= 4) {
                    settingsAboutFragment.j = 0;
                    new a7l.a((Object) settingsAboutFragment.getActivity(), new Bundle(), new pkh("router://app/dev_activity"), (Integer) null, (Bundle) null, true, false, true, (Function1<? super Intent, Unit>) null).a();
                    return;
                }
                handler.postDelayed(new dm2(settingsAboutFragment, 5), 500);
                return;
            default:
                EditorSaveUIController editorSaveUIController = (EditorSaveUIController) obj;
                Intrinsics.checkNotNullParameter(editorSaveUIController, "this$0");
                ee6 ee6 = editorSaveUIController.e;
                if (ee6 instanceof pq6) {
                    pq6 = (pq6) ee6;
                }
                if (pq6 != null) {
                    pq6.y0();
                }
                ee6.N();
                return;
        }
    }
}
