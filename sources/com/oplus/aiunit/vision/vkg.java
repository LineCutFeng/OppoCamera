package com.oplus.aiunit.vision;

import android.net.Uri;
import com.oplus.aiunit.vision.mig;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoPageNfcManager.kt */
/* loaded from: classes8.dex */
public final class vkg {

    /* renamed from: a  reason: collision with root package name */
    public final PhotoViewModel f11307a;
    public final Function0<gea> b;
    public final a c;

    /* compiled from: PhotoPageNfcManager.kt */
    @SourceDebugExtension({"SMAP\nPhotoPageNfcManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoPageNfcManager.kt\ncom/oplus/gallery/photo_page/viewmodel/outputmanager/PhotoPageNfcManager$PhotoPageNfcDataAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,133:1\n1#2:134\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class a implements jjd {

        /* renamed from: a  reason: collision with root package name */
        public final PhotoViewModel f11308a;

        public a(PhotoViewModel photoViewModel) {
            Intrinsics.checkNotNullParameter(photoViewModel, "viewModel");
            this.f11308a = photoViewModel;
        }

        @Override // com.oplus.aiunit.vision.jjd
        public final ArrayList a() {
            qlc qlc;
            ArrayList arrayList = new ArrayList();
            PhotoItemViewData f = e7j.f(this.f11308a.H());
            if (f != null) {
                fue b = fue.b(f.c);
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
                            kg8.K("PhotoPageNfcDataAdapter", "onGetShareUris, mediaItem's contentUri is null.", null);
                        }
                    } else {
                        kg8.K("PhotoPageNfcDataAdapter", "onGetShareUris, mediaItem is not UriImage, LocalImage, LocalVideo, FaceItem!", null);
                    }
                    return arrayList;
                }
            }
            kg8.K("PhotoPageNfcDataAdapter", "onGetShareUris, mediaItem is null!", null);
            return arrayList;
        }
    }

    public vkg(PhotoViewModel photoViewModel, mig.a aVar) {
        Intrinsics.checkNotNullParameter(photoViewModel, "viewModel");
        Intrinsics.checkNotNullParameter(aVar, "onGetNfcChannel");
        this.f11307a = photoViewModel;
        this.b = aVar;
        this.c = new a(photoViewModel);
    }
}
