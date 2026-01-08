package com.oplus.aiunit.vision;

import android.content.DialogInterface;
import androidx.fragment.app.FragmentActivity;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.oplus.aiunit.vision.er4;
import com.oplus.aiunit.vision.h6i;
import com.oplus.aiunit.vision.qug;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.photo_page.ui.PhotoFragment;
import com.oplus.gallery.photo_page.ui.section.PhotoSharedMediaSection;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoSharedMediaSection.kt */
/* loaded from: classes9.dex */
public final class lug extends Lambda implements Function1<qug, Unit> {
    final /* synthetic */ PhotoSharedMediaSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lug(PhotoSharedMediaSection photoSharedMediaSection) {
        super(1);
        this.this$0 = photoSharedMediaSection;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(qug qug) {
        invoke(qug);
        return Unit.INSTANCE;
    }

    public final void invoke(qug qug) {
        PhotoSharedMediaSection photoSharedMediaSection = this.this$0;
        Intrinsics.checkNotNull(qug);
        photoSharedMediaSection.getClass();
        boolean z = qug instanceof qug.a;
        boolean z2 = true;
        cla<PageArch, PageViewModel> cla = photoSharedMediaSection.f13946a;
        if (z) {
            qug.a aVar = (qug.a) qug;
            photoSharedMediaSection.c0();
            aVar.getClass();
            FragmentActivity activity = ((PhotoFragment) cla.w1()).getActivity();
            if (activity != null) {
                er4.a aVar2 = new er4.a(activity);
                String str = aVar.b;
                COUIAlertDialogBuilder cOUIAlertDialogBuilder = aVar2.f8573a;
                cOUIAlertDialogBuilder.setMessage((CharSequence) str);
                cOUIAlertDialogBuilder.setNeutralButton((CharSequence) aVar.c, (DialogInterface.OnClickListener) new cwe(photoSharedMediaSection, 1));
                cOUIAlertDialogBuilder.setNegativeButton((CharSequence) aVar.d, (DialogInterface.OnClickListener) new xo3(photoSharedMediaSection, 2));
                aVar2.j(aVar.f9175a);
                aVar2.a().k();
            }
        } else if (qug instanceof qug.f) {
            photoSharedMediaSection.d0(qug, new cug(photoSharedMediaSection), kug.INSTANCE);
        } else if (qug instanceof qug.g) {
            photoSharedMediaSection.d0(qug, new dug(photoSharedMediaSection), kug.INSTANCE);
        } else if (qug instanceof qug.b) {
            qug.b bVar = (qug.b) qug;
            int i = bVar.f;
            int i2 = bVar.e;
            if (i == i2) {
                photoSharedMediaSection.c0();
                return;
            }
            if (i == 0) {
                if (bVar.f9175a.length() > 0) {
                    photoSharedMediaSection.c0();
                    FragmentActivity activity2 = ((PhotoFragment) cla.w1()).getActivity();
                    if (activity2 != null) {
                        h6i.a aVar3 = new h6i.a(activity2, true);
                        aVar3.f8573a.setPositiveButton(R$string.common_cancel, (DialogInterface.OnClickListener) new zve(photoSharedMediaSection, 1));
                        aVar3.e = i2;
                        aVar3.j(bVar.f9175a);
                        aVar3.f(false);
                        h6i k = aVar3.a();
                        k.k();
                        photoSharedMediaSection.e = k;
                        return;
                    }
                    return;
                }
            }
            h6i h6i = photoSharedMediaSection.e;
            if (h6i != null) {
                h6i.o(bVar.f);
            }
        } else if (qug instanceof qug.e) {
            photoSharedMediaSection.d0(qug, new eug(photoSharedMediaSection), new fug(photoSharedMediaSection));
        } else if (qug instanceof qug.d) {
            photoSharedMediaSection.d0(qug, new gug(photoSharedMediaSection), new hug(photoSharedMediaSection));
        } else if (qug instanceof qug.c) {
            photoSharedMediaSection.d0(qug, new iug(photoSharedMediaSection), new jug(photoSharedMediaSection));
        } else if (qug instanceof qug.h) {
            if (qug.b.length() <= 0) {
                z2 = false;
            }
            if (z2) {
                kim.h(qug.b);
                FragmentActivity activity3 = ((PhotoFragment) cla.w1()).getActivity();
                if (activity3 != null) {
                    activity3.onBackPressed();
                }
            }
        }
    }
}
