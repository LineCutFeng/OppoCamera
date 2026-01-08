package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.coui.appcompat.checkbox.COUICheckBox;
import com.customer.feedback.sdk.activity.FeedbackActivity;
import com.oplus.aiunit.vision.er4;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$layout;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.editingvvm.airepair.AIRepairSection;
import com.oplus.gallery.photoeditor.editingvvm.imagequalityenhance.capsuleview.view.CapsuleView;
import com.oplus.gallery.pictureeditorpage.app.olive.EditorOliveUIController;
import com.oplus.gallery.pictureeditorpage.scene.Scene;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class ss7 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f10055a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ss7(Object obj, int i) {
        this.f10055a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        fia fia;
        n0e n0e;
        boolean z;
        r86 r86;
        orf orf;
        int i = this.f10055a;
        Object obj = this.b;
        switch (i) {
            case 0:
                ((FeedbackActivity) obj).lambda$onCreate$0(view);
                return;
            case 1:
                urd.invoke$lambda$0((zrd) obj, view);
                return;
            case 2:
                AIRepairSection aIRepairSection = (AIRepairSection) obj;
                doj doj = AIRepairSection.y;
                Intrinsics.checkNotNullParameter(aIRepairSection, "this$0");
                han.e(aIRepairSection.j, "AIRepairVM/Cancel", new Object[0]);
                return;
            case 3:
                CapsuleView capsuleView = (CapsuleView) obj;
                int i2 = CapsuleView.g;
                Intrinsics.checkNotNullParameter(capsuleView, "this$0");
                if (e8k.g()) {
                    kg8.i("CapsuleView", wz2.INSTANCE, 2);
                    return;
                }
                kg8.i("CapsuleView", xz2.INSTANCE, 2);
                g03 g03 = capsuleView.f;
                if (g03 != null) {
                    g03.b();
                    return;
                }
                return;
            default:
                EditorOliveUIController editorOliveUIController = (EditorOliveUIController) obj;
                Intrinsics.checkNotNullParameter(editorOliveUIController, "this$0");
                if (editorOliveUIController.X == null) {
                    kg8.K("EditorOliveUIController", "[updateCurrentCover] olivePhoto is null", null);
                    return;
                }
                boolean z2 = true;
                editorOliveUIController.L0(false, true);
                mn6 mn6 = new mn6(editorOliveUIController);
                if (editorOliveUIController.i0) {
                    kg8.e("EditorOliveUIController", "[tryShowUnSupportTips] has show UnSupportTips, no need show again", null);
                    mn6.invoke();
                    return;
                }
                zd6 zd6 = editorOliveUIController.p;
                if (zd6 == null || (r86 = zd6.b) == null || (orf = r86.n0) == null) {
                    fia = null;
                } else {
                    fia = orf.b(Scene.OLIVE_IMAGE);
                }
                if (fia instanceof n0e) {
                    n0e = (n0e) fia;
                } else {
                    n0e = null;
                }
                if (n0e == null) {
                    kg8.e("EditorOliveUIController", "[tryShowUnSupportTips] not hdr scene, no need to show", null);
                    mn6.invoke();
                    return;
                }
                long j = editorOliveUIController.f0;
                if (j != -1) {
                    npd npd = editorOliveUIController.X;
                    if (npd == null || npd.i / ((long) 1000) != j) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (z) {
                        kg8.e("EditorOliveUIController", "[tryShowUnSupportTips] is restored original cover, no need to show", null);
                        mn6.invoke();
                        return;
                    }
                }
                q8h q8h = editorOliveUIController.d;
                Intrinsics.checkNotNullExpressionValue(q8h, "mPictureContext");
                jpd jpd = new jpd(q8h, n0e);
                boolean z3 = jpd.b.b;
                q8h q8h2 = jpd.f5991a;
                if (!z3 || q8h2.r0().v() || q8h2.r0().isInMultiWindowMode() || bq4.e("no_more_remind_in_photo_edit", false, 4)) {
                    z2 = false;
                }
                if (!z2) {
                    kg8.e("EditorOliveUIController", "[tryShowUnSupportTips] hdr scene should not show tips", null);
                    mn6.invoke();
                    return;
                }
                kn6 kn6 = new kn6(editorOliveUIController, mn6);
                Intrinsics.checkNotNullParameter(kn6, "nextAction");
                View inflate = LayoutInflater.from(q8h2.r0()).inflate(R$layout.dialog_check_box_item, (ViewGroup) null, false);
                if (inflate == null) {
                    kg8.e("OLiveEditorUnSupportTips", "[showTips] error, because inflate return null", null);
                    kn6.invoke();
                    return;
                }
                er4.a aVar = new er4.a(q8h2.r0());
                aVar.j((String) jpd.c.getValue());
                aVar.q(inflate);
                aVar.m((String) jpd.d.getValue());
                aVar.f8573a.setPositiveButton((CharSequence) q8h2.r0().getString(R$string.picture_editor_local_hdr_popups_btn_ok), (DialogInterface.OnClickListener) new DialogInterface.OnClickListener(inflate, jpd, kn6) { // from class: com.oplus.aiunit.vision.hpd

                    /* renamed from: a  reason: collision with root package name */
                    public final /* synthetic */ View f5169a;
                    public final /* synthetic */ jpd b;
                    public final /* synthetic */ Function0 c;

                    {
                        this.f5169a = r1;
                        this.b = r2;
                        this.c = r3;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r2v8, types: [com.oplus.gallery.framework.app.GalleryApplication] */
                    /* JADX WARN: Type inference failed for: r2v13 */
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i3) {
                        GalleryApplication galleryApplication;
                        Object obj2;
                        View view2 = this.f5169a;
                        Intrinsics.checkNotNullParameter(view2, "$noMoreRemindLayout");
                        jpd jpd2 = this.b;
                        Intrinsics.checkNotNullParameter(jpd2, "this$0");
                        Function0 function0 = this.c;
                        Intrinsics.checkNotNullParameter(function0, "$nextAction");
                        if (((COUICheckBox) view2.findViewById(R$id.checkbox)).getState() == 2) {
                            Context applicationContext = jpd2.f5991a.r0().getApplicationContext();
                            Throwable th = null;
                            if (applicationContext instanceof GalleryApplication) {
                                galleryApplication = (GalleryApplication) applicationContext;
                            } else {
                                galleryApplication = th;
                            }
                            if (galleryApplication != 0) {
                                obj2 = galleryApplication.a(yla.class);
                            } else {
                                obj2 = th;
                            }
                            yla yla = (yla) obj2;
                            if (yla != null) {
                                try {
                                    yla.x4();
                                    Unit unit = Unit.INSTANCE;
                                } finally {
                                    try {
                                        throw th;
                                    } finally {
                                    }
                                }
                            }
                        }
                        function0.invoke();
                    }
                });
                aVar.e(false);
                aVar.a().k();
                return;
        }
    }
}
