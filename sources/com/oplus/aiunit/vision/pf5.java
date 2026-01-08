package com.oplus.aiunit.vision;

import android.content.Intent;
import android.graphics.RectF;
import android.net.Uri;
import android.view.View;
import com.oplus.aiunit.vision.ig6;
import com.oplus.aiunit.vision.jle;
import com.oplus.aiunit.vision.jz4;
import com.oplus.aiunit.vision.o8m;
import com.oplus.gallery.business_lib.api.ICloudSyncProxyDM;
import com.oplus.gallery.foundation.fileaccess.GalleryFileProvider;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.common.drawable.EditableDrawable;
import com.oplus.gallery.photoeditor.editingvvm.sticker.ui.StickerView;
import com.oplus.gallery.photoeditor.widget.EditorBottomActionBar;
import com.oplus.gallery.pictureeditorpage.CropImageFragment;
import com.oplus.gallery.standard_lib.ui.panel.PanelDialog;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class pf5 implements PanelDialog.e, haa, EditableDrawable.a, EditorBottomActionBar.c, ig6.a, bkl {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f8478a;

    public /* synthetic */ pf5(Object obj) {
        this.f8478a = obj;
    }

    @Override // com.oplus.gallery.photoeditor.widget.EditorBottomActionBar.c
    public final void b(View view) {
        boolean z;
        RectF rectF;
        String authority;
        CropImageFragment cropImageFragment = (CropImageFragment) this.f8478a;
        int i = CropImageFragment.r0;
        Intrinsics.checkNotNullParameter(cropImageFragment, "this$0");
        int id = view.getId();
        if (id == R$id.editor_id_text_action_cancel) {
            cropImageFragment.q2();
            return;
        }
        boolean z2 = false;
        if (id == R$id.editor_id_text_action_save || id == R$id.editor_id_text_action_done) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            cropImageFragment.getClass();
            kg8.E("CropImageFragment", "onSaveClicked");
            if (!Intrinsics.areEqual(cropImageFragment.r0().getCallingPackage(), cropImageFragment.r0().getPackageName())) {
                Uri uri = (Uri) cropImageFragment.a0.getValue();
                if (!(uri == null || (authority = uri.getAuthority()) == null || !(StringsKt__StringsJVMKt.equals(authority, GalleryFileProvider.GALLERY_AUTHORITY, true)))) {
                    z2 = true;
                }
                if (z2) {
                    kg8.b("CropImageFragment", 3, "onSaveClicked permission deny!");
                    cropImageFragment.P2().sendEmptyMessage(4);
                    return;
                }
            }
            jz4 jz4 = cropImageFragment.c0;
            jz4 jz42 = null;
            if (jz4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cropView");
                jz4 = null;
            }
            jz4.e eVar = jz4.y;
            if (eVar.r() == 1) {
                rectF = null;
            } else {
                RectF rectF2 = eVar.m;
                float f = rectF2.left;
                float f2 = (float) jz4.n;
                float f3 = rectF2.top;
                float f4 = (float) jz4.o;
                rectF = new RectF(f * f2, f3 * f4, rectF2.right * f2, rectF2.bottom * f4);
            }
            if (rectF != null) {
                cropImageFragment.f0 = 2;
                cropImageFragment.R2();
                cropImageFragment.p0 = ew4.a(y41.f12395a, tfj.b(Dispatchers.INSTANCE), CoroutineStart.DEFAULT, new CropImageFragment.c(cropImageFragment, rectF), new vd8() { // from class: com.oplus.aiunit.vision.oy4
                    @Override // com.oplus.aiunit.vision.vd8
                    public final void c(qd8 qd8) {
                        int i2 = CropImageFragment.r0;
                        CropImageFragment cropImageFragment2 = CropImageFragment.this;
                        Intrinsics.checkNotNullParameter(cropImageFragment2, "this$0");
                        cropImageFragment2.getClass();
                        if (!qd8.isCancelled()) {
                            Intent intent = (Intent) qd8.get();
                            if (intent != null) {
                                cropImageFragment2.P2().sendMessage(cropImageFragment2.P2().obtainMessage(3, intent));
                            } else {
                                cropImageFragment2.P2().sendEmptyMessage(4);
                            }
                        }
                    }
                });
                jz4 jz43 = cropImageFragment.c0;
                if (jz43 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cropView");
                } else {
                    jz42 = jz43;
                }
                o8m o8m = jz42.z;
                o8m.X = true;
                o8m.a aVar = o8m.F;
                if (aVar != null && (aVar instanceof r8m)) {
                    ((r8m) aVar).g = true;
                }
                qlc qlc = cropImageFragment.i0;
                if (qlc != null) {
                    ICloudSyncProxyDM c = e01.c();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(qlc.b);
                    c.b(arrayList);
                    return;
                }
                return;
            }
            return;
        }
        kg8.b("CropImageFragment", 3, "onActionItemClick: do nothing");
    }

    @Override // com.oplus.aiunit.vision.haa
    public final boolean check() {
        return jle.g5.invoke$lambda$0((jle) this.f8478a);
    }

    @Override // com.oplus.gallery.photoeditor.common.drawable.EditableDrawable.a
    public final RectF f() {
        StickerView stickerView = (StickerView) this.f8478a;
        int i = StickerView.G;
        Intrinsics.checkNotNullParameter(stickerView, "this$0");
        return stickerView.getCurrentDrawingOutBound();
    }

    @Override // com.oplus.aiunit.vision.bkl
    public final Object get() {
        return mt4.b((String) this.f8478a);
    }
}
