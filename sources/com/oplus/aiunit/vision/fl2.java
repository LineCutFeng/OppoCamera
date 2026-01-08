package com.oplus.aiunit.vision;

import android.view.View;
import androidx.lifecycle.ViewModelKt;
import com.coui.appcompat.searchview.COUISearchBar;
import com.heytap.cloudkit.libpay.upgrade.ui.CloudPayResultPanelFragment;
import com.heytap.cloudkit.libpay.upgrade.viewmodel.CloudPayResultViewModel;
import com.oplus.aiunit.vision.fp3;
import com.oplus.gallery.albumsetpage.cardcase.ui.b;
import com.oplus.gallery.basebiz.R$plurals;
import com.oplus.gallery.business_lib.gifsynthesis.GifSynthesisSpecificationChecker;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.widget.ThumbnailRecyclerView;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.addphoto.GifPhotoAddEditorUIController;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.addphoto.adapter.PhotoMenuThumbAdapter;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.common.GifSynthesisDataManager;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class fl2 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4181a;
    public final /* synthetic */ Object b;

    public /* synthetic */ fl2(Object obj, int i) {
        this.f4181a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        PhotoMenuThumbAdapter.a aVar;
        GifSynthesisDataManager gifSynthesisDataManager;
        int i = this.f4181a;
        Object obj = this.b;
        switch (i) {
            case 0:
                ((COUISearchBar) obj).lambda$ensureQuickDeleteButton$1(view);
                return;
            case 1:
                CloudPayResultPanelFragment cloudPayResultPanelFragment = (CloudPayResultPanelFragment) obj;
                CloudPayResultViewModel cloudPayResultViewModel = cloudPayResultPanelFragment.o;
                String str = cloudPayResultPanelFragment.p;
                cloudPayResultViewModel.getClass();
                el3.d("CloudPayResultViewModel", "refresh orderId=" + str);
                cloudPayResultViewModel.f1523a.setValue(new fp3.b());
                dv3.e(new gp3(0, cloudPayResultViewModel, str));
                return;
            case 2:
                b bVar = (b) obj;
                int i2 = b.m;
                Intrinsics.checkNotNullParameter(bVar, "this$0");
                bVar.g.a();
                return;
            default:
                GifPhotoAddEditorUIController gifPhotoAddEditorUIController = (GifPhotoAddEditorUIController) obj;
                Intrinsics.checkNotNullParameter(gifPhotoAddEditorUIController, "this$0");
                int id = view.getId();
                if (id == R$id.editor_img_action_add) {
                    ThumbnailRecyclerView thumbnailRecyclerView = gifPhotoAddEditorUIController.E;
                    if (thumbnailRecyclerView != null && thumbnailRecyclerView.b && bc3.b(200)) {
                        if (gifPhotoAddEditorUIController.H) {
                            kim.f(gifPhotoAddEditorUIController.c.getResources().getQuantityString(R$plurals.gif_synthesis_add_action_waring_tip, 50, 50));
                            return;
                        }
                        r86 r86 = gifPhotoAddEditorUIController.D;
                        if (r86 != null && (gifSynthesisDataManager = r86.H) != null) {
                            int i3 = gifSynthesisDataManager.f.f15273a;
                            if (i3 == 0) {
                                GifSynthesisSpecificationChecker gifSynthesisSpecificationChecker = GifSynthesisSpecificationChecker.f13557a;
                                CoroutineScope viewModelScope = ViewModelKt.getViewModelScope(gifSynthesisDataManager.b());
                                long j = gifSynthesisDataManager.d;
                                d29 d29 = d29.INSTANCE;
                                e29 e29 = new e29(gifSynthesisDataManager, gifPhotoAddEditorUIController);
                                gifSynthesisSpecificationChecker.getClass();
                                GifSynthesisSpecificationChecker.b(viewModelScope, j, d29, e29);
                                return;
                            } else if (i3 == 1) {
                                gifPhotoAddEditorUIController.z0();
                                return;
                            } else if (i3 == 2) {
                                gifPhotoAddEditorUIController.z0();
                                return;
                            } else {
                                return;
                            }
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                } else if (id != R$id.editor_img_action_delete) {
                    return;
                } else {
                    if (gifPhotoAddEditorUIController.C.isEmpty()) {
                        kg8.H("GifPhotoAddEditorUIController", 3, GifPhotoAddEditorUIController.c.INSTANCE);
                        return;
                    }
                    ThumbnailRecyclerView thumbnailRecyclerView2 = gifPhotoAddEditorUIController.E;
                    if (thumbnailRecyclerView2 != null && thumbnailRecyclerView2.b && bc3.b(200)) {
                        if (gifPhotoAddEditorUIController.G) {
                            kim.f(gifPhotoAddEditorUIController.c.getResources().getQuantityString(R$plurals.gif_synthesis_delete_action_waring_tip, 2, 2));
                            return;
                        }
                        PhotoMenuThumbAdapter photoMenuThumbAdapter = gifPhotoAddEditorUIController.F;
                        dxf dxf = null;
                        if (photoMenuThumbAdapter == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("photoMenuThumbAdapter");
                            photoMenuThumbAdapter = null;
                        }
                        List<dxf> list = photoMenuThumbAdapter.b;
                        if (list.isEmpty()) {
                            kg8.H("PhotoMenuPicAdapter", 3, veg.INSTANCE);
                            return;
                        }
                        int i4 = photoMenuThumbAdapter.f;
                        if (i4 <= 0) {
                            dxf = list.remove(0);
                            photoMenuThumbAdapter.notifyDataSetChanged();
                            photoMenuThumbAdapter.A(0);
                        } else if (i4 < list.size()) {
                            dxf = list.remove(photoMenuThumbAdapter.f);
                            photoMenuThumbAdapter.notifyDataSetChanged();
                            photoMenuThumbAdapter.A(photoMenuThumbAdapter.f - 1);
                        } else {
                            StringBuilder sb = new StringBuilder("[deleteGifSynthesisPhoto] size:");
                            nd5.a(list, sb, "}, position:");
                            sb.append(photoMenuThumbAdapter.f);
                            sb.append(" error!");
                            kg8.G(3, "PhotoMenuPicAdapter", sb.toString());
                        }
                        WeakReference<PhotoMenuThumbAdapter.a> weakReference = photoMenuThumbAdapter.g;
                        if (weakReference != null && (aVar = weakReference.get()) != null) {
                            photoMenuThumbAdapter.z();
                            dxf dxf2 = dxf;
                            if (dxf2 != null) {
                                aVar.f(dxf2);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
        }
    }
}
