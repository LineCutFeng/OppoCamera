package com.oplus.aiunit.vision;

import android.content.DialogInterface;
import com.oplus.aiunit.vision.a3a;
import com.oplus.gallery.basebiz.permission.IntegratePermissionManager;
import com.oplus.gallery.pictureeditorpage.app.supertext.docconvert.DocType;
import com.oplus.gallery.sharedalbumpage.ui.SharedAlbumTimelineFragment;
import java.util.Locale;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class r3b implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9261a;
    public final /* synthetic */ Object b;

    public /* synthetic */ r3b(Object obj, int i) {
        this.f9261a = i;
        this.b = obj;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v1, resolved type: com.oplus.gallery.pictureeditorpage.app.supertext.docconvert.DocType[] */
    /* JADX DEBUG: Multi-variable search result rejected for r2v5, resolved type: com.allawn.cryptography.digitalenvelope.entity.DigitalEnvelopeCipherEnum */
    /* JADX DEBUG: Multi-variable search result rejected for r1v2, resolved type: D */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        int i2 = this.f9261a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                IntegratePermissionManager integratePermissionManager = (IntegratePermissionManager) obj;
                Intrinsics.checkNotNullParameter(integratePermissionManager, "this$0");
                dialogInterface.dismiss();
                integratePermissionManager.k(false);
                return;
            case 1:
                kq5 kq5 = (kq5) obj;
                Intrinsics.checkNotNullParameter(kq5, "this$0");
                dialogInterface.dismiss();
                vn0<D> vn0 = kq5.d;
                DocType[] docTypeArr = kq5.f;
                if (vn0 != 0) {
                    vn0.f11335a = docTypeArr[i];
                }
                a3a.a<D> aVar = kq5.f10877a;
                if (aVar != 0) {
                    aVar.a(kq5.b, vn0);
                }
                String lowerCase = docTypeArr[i].name().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                c9h.j(MapsKt.mapOf(TuplesKt.to("convert_type", lowerCase)));
                return;
            default:
                Function0 function0 = (Function0) obj;
                int i3 = SharedAlbumTimelineFragment.y1;
                Intrinsics.checkNotNullParameter(function0, "$positiveButtonClick");
                function0.invoke();
                return;
        }
    }
}
