package com.oplus.aiunit.vision;

import android.view.View;
import android.view.ViewGroup;
import com.oplus.gallery.photoeditor.base.PhotoEditorView;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.OperateMode;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.addphoto.GifPhotoAddEditorUIController;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.addphoto.adapter.PhotoMenuThumbAdapter;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.common.GifSynthesisDataManager;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisViewModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.TypeIntrinsics;

/* compiled from: GifPhotoAddEditorState.kt */
/* loaded from: classes10.dex */
public final class b29 extends zd6 {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b29(q8h q8h, ViewGroup viewGroup, PhotoEditorView photoEditorView) {
        super("GifPhotoAddEditor", q8h, viewGroup, photoEditorView);
        Intrinsics.checkNotNullParameter(q8h, "pictureContext");
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final void n(View view) {
        GifPhotoAddEditorUIController gifPhotoAddEditorUIController;
        GifSynthesisDataManager gifSynthesisDataManager;
        super.n(view);
        pe6 pe6 = this.h;
        GifSynthesisDataManager gifSynthesisDataManager2 = null;
        if (pe6 instanceof GifPhotoAddEditorUIController) {
            gifPhotoAddEditorUIController = (GifPhotoAddEditorUIController) pe6;
        } else {
            gifPhotoAddEditorUIController = null;
        }
        if (gifPhotoAddEditorUIController != null) {
            r86 r86 = gifPhotoAddEditorUIController.D;
            if (r86 != null) {
                gifSynthesisDataManager = r86.H;
            } else {
                gifSynthesisDataManager = null;
            }
            if (gifSynthesisDataManager == null) {
                kg8.K("GifPhotoAddEditorUIController", "getOrLog: [clickCancel], gifSynthesisManager is null.", null);
            } else {
                gifSynthesisDataManager2 = gifSynthesisDataManager;
            }
            if (gifSynthesisDataManager2 != null) {
                GifSynthesisViewModel b = gifSynthesisDataManager2.b();
                OperateMode operateMode = OperateMode.CANCEL;
                GifSynthesisViewModel.Y(b, operateMode, gifSynthesisDataManager2.f.d, null, null, 12);
                List<GifSynthesisDataManager.b> value = b.n.getValue();
                if (value != null) {
                    Intrinsics.checkNotNull(value);
                    GifSynthesisViewModel.X(b, operateMode, value, null, null, null, 28);
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [T, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v0, types: [T, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v19, types: [java.util.List, T] */
    /* JADX WARN: Type inference failed for: r1v25, types: [java.util.List, T] */
    @Override // com.oplus.aiunit.vision.zd6
    public final void o() {
        GifPhotoAddEditorUIController gifPhotoAddEditorUIController;
        r86 r86;
        GifSynthesisDataManager gifSynthesisDataManager;
        boolean z;
        GifSynthesisDataManager.b bVar;
        pe6 pe6 = this.h;
        PhotoMenuThumbAdapter photoMenuThumbAdapter = null;
        if (pe6 instanceof GifPhotoAddEditorUIController) {
            gifPhotoAddEditorUIController = (GifPhotoAddEditorUIController) pe6;
        } else {
            gifPhotoAddEditorUIController = null;
        }
        if (!(gifPhotoAddEditorUIController == null || (r86 = gifPhotoAddEditorUIController.D) == null || (gifSynthesisDataManager = r86.H) == null)) {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = new ArrayList();
            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            objectRef2.element = new ArrayList();
            GifSynthesisDataManager.a aVar = gifSynthesisDataManager.f;
            if (aVar.f15273a == 2) {
                PhotoMenuThumbAdapter photoMenuThumbAdapter2 = gifPhotoAddEditorUIController.F;
                if (photoMenuThumbAdapter2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("photoMenuThumbAdapter");
                    photoMenuThumbAdapter2 = null;
                }
                List<dxf> list = photoMenuThumbAdapter2.b;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                for (dxf dxf : list) {
                    if (dxf.f3468a.length() == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        bVar = new GifSynthesisDataManager.b(null, dxf.c, 1);
                    } else {
                        fue b = fue.b(dxf.f3468a);
                        Intrinsics.checkNotNullExpressionValue(b, "fromString(...)");
                        bVar = new GifSynthesisDataManager.b(b, 0, 2);
                    }
                    arrayList.add(bVar);
                }
                objectRef2.element = TypeIntrinsics.asMutableList(arrayList);
            } else {
                PhotoMenuThumbAdapter photoMenuThumbAdapter3 = gifPhotoAddEditorUIController.F;
                if (photoMenuThumbAdapter3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("photoMenuThumbAdapter");
                } else {
                    photoMenuThumbAdapter = photoMenuThumbAdapter3;
                }
                List<dxf> list2 = photoMenuThumbAdapter.b;
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                for (dxf dxf2 : list2) {
                    arrayList2.add(fue.b(dxf2.f3468a));
                }
                objectRef.element = TypeIntrinsics.asMutableList(arrayList2);
            }
            int i = aVar.f15273a;
            if (i == 0) {
                List<fue> mutableList = CollectionsKt.toMutableList((Collection) objectRef.element);
                Intrinsics.checkNotNullParameter(mutableList, "<set-?>");
                aVar.c = mutableList;
            } else if (i == 1) {
                List<fue> list3 = (List) objectRef.element;
                Intrinsics.checkNotNullParameter(list3, "<set-?>");
                aVar.d = list3;
            } else if (i == 2) {
                List<GifSynthesisDataManager.b> list4 = (List) objectRef2.element;
                Intrinsics.checkNotNullParameter(list4, "<set-?>");
                aVar.e = list4;
            }
            if (aVar.f15273a == 2) {
                GifSynthesisViewModel.X(gifSynthesisDataManager.b(), OperateMode.APPLY, (List) objectRef2.element, 0, null, null, 24);
            } else {
                GifSynthesisViewModel.Y(gifSynthesisDataManager.b(), OperateMode.APPLY, (List) objectRef.element, 0, null, 8);
            }
        }
        P(false);
        O(false);
        this.b.F.h(this);
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final ljk q() {
        return new a29();
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final pe6 r() {
        q8h q8h = this.d;
        Intrinsics.checkNotNullExpressionValue(q8h, "mPictureContext");
        return new GifPhotoAddEditorUIController(q8h, this.f, this);
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final boolean y() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final boolean z() {
        return false;
    }
}
