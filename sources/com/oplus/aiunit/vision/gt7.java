package com.oplus.aiunit.vision;

import com.coui.appcompat.tablayout.COUITab;
import com.coui.appcompat.tablayout.COUITabLayoutMediator;
import com.customer.feedback.sdk.FeedbackHelper;
import com.customer.feedback.sdk.util.H5Callback;
import com.oplus.aiunit.vision.jle;
import com.oplus.aiunit.vision.n2l;
import com.oplus.gallery.albumsetpage.selection.pictures.ui.SelectionTabAdapter;
import com.oplus.gallery.albumsetpage.selection.pictures.ui.SelectionTabFragment;
import com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView;
import com.oplus.gallery.photoeditor.base.PhotoEditorView;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class gt7 implements H5Callback, COUITabLayoutMediator.OnConfigureTabCallback, haa, GestureRecognizerView.a, n2l.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f4732a;

    public /* synthetic */ gt7(Object obj) {
        this.f4732a = obj;
    }

    @Override // com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView.a
    public final void a() {
        cf6 cf6 = (cf6) this.f4732a;
        Intrinsics.checkNotNullParameter(cf6, "this$0");
        PhotoEditorView photoEditorView = cf6.p.c;
        if (photoEditorView != null) {
            photoEditorView.t();
        }
    }

    @Override // com.oplus.aiunit.vision.n2l.a
    public final void b() {
        jg1 jg1 = (jg1) this.f4732a;
        Intrinsics.checkNotNullParameter(jg1, "this$0");
        jg1.d();
    }

    @Override // com.customer.feedback.sdk.util.H5Callback
    public final void callback(int i, String str, String str2) {
        FeedbackHelper.Companion.setH5Callback$lambda$2((H5Callback) this.f4732a, i, str, str2);
    }

    @Override // com.oplus.aiunit.vision.haa
    public final boolean check() {
        return jle.n2.invoke$lambda$0((jle) this.f4732a);
    }

    @Override // com.coui.appcompat.tablayout.COUITabLayoutMediator.OnConfigureTabCallback
    public final void onConfigureTab(COUITab cOUITab, int i) {
        SelectionTabFragment selectionTabFragment = (SelectionTabFragment) this.f4732a;
        int i2 = SelectionTabFragment.Q;
        Intrinsics.checkNotNullParameter(selectionTabFragment, "this$0");
        Intrinsics.checkNotNullParameter(cOUITab, "tab");
        SelectionTabAdapter selectionTabAdapter = selectionTabFragment.C;
        if (selectionTabAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fragmentAdapter");
            selectionTabAdapter = null;
        }
        cOUITab.setText(selectionTabAdapter.c.get(i).getFirst().intValue());
    }
}
