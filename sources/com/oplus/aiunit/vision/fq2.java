package com.oplus.aiunit.vision;

import android.net.Uri;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.cshot_page.viewmodel.CShotViewModel;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CShotPageNfcDataAdapter.kt */
@SourceDebugExtension({"SMAP\nCShotPageNfcDataAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CShotPageNfcDataAdapter.kt\ncom/oplus/gallery/cshot_page/viewmodel/output/CShotPageNfcDataAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,60:1\n1#2:61\n*E\n"})
/* loaded from: classes8.dex */
public final class fq2 implements jjd {

    /* renamed from: a  reason: collision with root package name */
    public final CShotViewModel f4236a;

    public fq2(CShotViewModel cShotViewModel) {
        Intrinsics.checkNotNullParameter(cShotViewModel, "viewModel");
        this.f4236a = cShotViewModel;
    }

    @Override // com.oplus.aiunit.vision.jjd
    public final ArrayList a() {
        vbb vbb;
        qlc qlc;
        ArrayList arrayList = new ArrayList();
        CShotViewModel cShotViewModel = this.f4236a;
        Integer value = cShotViewModel.x.getValue();
        if (!(value == null || (vbb = (vbb) cShotViewModel.A.b(value.intValue())) == null)) {
            fue b = fue.b(vbb.getId());
            Intrinsics.checkNotNullExpressionValue(b, "fromString(...)");
            MediaObject g = j45.g(b);
            if (g instanceof qlc) {
                qlc = (qlc) g;
            } else {
                qlc = null;
            }
            if (qlc != null) {
                if (xlc.f(qlc)) {
                    Uri e = qlc.e();
                    if (e != null) {
                        arrayList.add(e);
                    } else {
                        kg8.K("CShotPageNfcDataAdapter", "onGetShareUris, mediaItem's contentUri is null.", null);
                    }
                } else {
                    kg8.K("CShotPageNfcDataAdapter", "onGetShareUris, mediaItem is not UriImage, LocalImage, LocalVideo, FaceItem!", null);
                }
                return arrayList;
            }
        }
        kg8.K("CShotPageNfcDataAdapter", "onGetShareUris, mediaItem is null!", null);
        return arrayList;
    }
}
