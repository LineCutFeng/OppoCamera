package com.oplus.aiunit.vision;

import android.view.View;
import com.coui.appcompat.snackbar.COUISnackBar;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecycleViewHolder;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter;
import com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView;
import com.oplus.gallery.photo_page.ui.section.olive.PhotoOliveSection;
import com.oplus.gallery.photo_page.viewmodel.olive.PhotoOliveViewModel;
import com.oplusos.vfxsdk.doodleengine.Paint;
import com.oplusos.vfxsdk.doodleengine.toolkit.internal.DeToolkitStrokeSeeker;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class au1 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2085a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ au1(int i, Object obj, Object obj2) {
        this.f2085a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Unit unit;
        int i = this.f2085a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                BaseRecyclerAdapter baseRecyclerAdapter = (BaseRecyclerAdapter) obj2;
                BaseRecycleViewHolder baseRecycleViewHolder = (BaseRecycleViewHolder) obj;
                baseRecyclerAdapter.getClass();
                int id = view.getId();
                if (!baseRecyclerAdapter.A(id)) {
                    if (EditorLinearListView.D) {
                        sum.a("onClick, viewId: ", id, "BaseRecycleAdapter", null);
                    }
                    baseRecyclerAdapter.b = id;
                    baseRecyclerAdapter.I(baseRecycleViewHolder.getLayoutPosition(), view.getId(), view);
                    return;
                }
                return;
            case 1:
                PhotoOliveSection photoOliveSection = (PhotoOliveSection) obj2;
                cla cla = (cla) obj;
                Intrinsics.checkNotNullParameter(photoOliveSection, "this$0");
                Intrinsics.checkNotNullParameter(cla, "$sectionPage");
                PhotoOliveViewModel M = photoOliveSection.D().M();
                BaseFragment baseFragment = (BaseFragment) cla.w1();
                jgg jgg = new jgg(photoOliveSection);
                M.getClass();
                Intrinsics.checkNotNullParameter(baseFragment, "fragment");
                Intrinsics.checkNotNullParameter(jgg, "done");
                qlc i2 = M.i();
                if (i2 != null) {
                    l1k l1k = new l1k();
                    Intrinsics.checkNotNullParameter(i2, "mediaItem");
                    l1k.f = i2;
                    l1k.e = true;
                    Intrinsics.checkNotNullParameter(baseFragment, "fragment");
                    l1k.d = new WeakReference<>(baseFragment);
                    jxc.f(51, l1k.a(), null, 12);
                    jgg.invoke();
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                if (unit == null) {
                    kg8.e("PhotoOliveViewModel", "currentMediaItem is null!", null);
                }
                COUISnackBar cOUISnackBar = photoOliveSection.g;
                if (cOUISnackBar != null) {
                    cOUISnackBar.dismiss();
                    return;
                }
                return;
            default:
                DeToolkitStrokeSeeker deToolkitStrokeSeeker = (DeToolkitStrokeSeeker) obj2;
                Paint.Stroke stroke = (Paint.Stroke) obj;
                int i3 = DeToolkitStrokeSeeker.q;
                Intrinsics.checkNotNullParameter(deToolkitStrokeSeeker, "this$0");
                Intrinsics.checkNotNullParameter(stroke, "$stroke");
                deToolkitStrokeSeeker.b(view);
                Function1<? super Paint.Stroke, Unit> function1 = deToolkitStrokeSeeker.o;
                if (function1 != null) {
                    function1.invoke(stroke);
                    return;
                }
                return;
        }
    }
}
