package com.oplus.aiunit.vision;

import android.view.animation.Interpolator;
import com.coloros.gallery3d.app.manager.AppModule;
import com.google.android.material.motion.MaterialBackOrchestrator;
import com.oplus.gallery.albumsetpage.personpet.view.PersonPetAlbumSetHeaderView;
import com.oplus.gallery.albumsetpage.shortcutedit.ui.EditShortcutAlbumSetFragment;
import com.oplus.gallery.basebiz.widget.AlbumRecycleView;
import com.oplus.gallery.basebiz.widget.AnimatedReplacementView;
import com.oplus.gallery.business_lib.drag.ItemDragHelper;
import com.oplus.gallery.photoeditor.editingvvm.imagequalityenhance.ImageQualityEnhanceEffectView;
import com.oplus.gallery.searchpage.SearchActivity;
import com.oplus.supertext.core.view.InvokeTextView;
import java.lang.reflect.Method;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class b31 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2200a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b31(Object obj, int i) {
        this.f2200a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        Object obj2 = null;
        int i = this.f2200a;
        Object obj3 = this.b;
        switch (i) {
            case 0:
                AppModule appModule = (AppModule) obj3;
                Intrinsics.checkNotNullParameter(appModule, "this$0");
                boolean z = ax9.f2130a;
                ax9.b(appModule.f15340a);
                return;
            case 1:
                ((MaterialBackOrchestrator) obj3).startListeningForBackCallbacksWithPriorityOverlay();
                return;
            case 2:
                vye vye = (vye) obj3;
                int i2 = vye.A;
                Intrinsics.checkNotNullParameter(vye, "this$0");
                vye.z = vye.h.invoke();
                PersonPetAlbumSetHeaderView personPetAlbumSetHeaderView = vye.u;
                if (personPetAlbumSetHeaderView != null) {
                    personPetAlbumSetHeaderView.f();
                    return;
                }
                return;
            case 3:
                AlbumRecycleView albumRecycleView = (AlbumRecycleView) obj3;
                int i3 = EditShortcutAlbumSetFragment.q0;
                Intrinsics.checkNotNullParameter(albumRecycleView, "$recyclerView");
                albumRecycleView.smoothScrollToPosition(0);
                return;
            case 4:
                Function0 function0 = (Function0) obj3;
                AnimatedReplacementView.a aVar = AnimatedReplacementView.g;
                Intrinsics.checkNotNullParameter(function0, "$action");
                function0.invoke();
                return;
            case 5:
                ItemDragHelper itemDragHelper = (ItemDragHelper) obj3;
                Interpolator interpolator = ItemDragHelper.C;
                Intrinsics.checkNotNullParameter(itemDragHelper, "this$0");
                if (itemDragHelper.p == null) {
                    itemDragHelper.e();
                    return;
                }
                return;
            case 6:
                t1o t1o = (t1o) obj3;
                t1o.getClass();
                try {
                    t1o.b(t1o.e);
                    return;
                } catch (Exception e) {
                    kg8.K("WhiteScreenLoadingHelper", "ProgressDialogShowRunnable, dialog isn't shown", e);
                    return;
                }
            case 7:
                ep1 ep1 = (ep1) obj3;
                Intrinsics.checkNotNullParameter(ep1, "this$0");
                ImageQualityEnhanceEffectView imageQualityEnhanceEffectView = ep1.d;
                if (imageQualityEnhanceEffectView != null) {
                    kg8.e("ImageQualityEnhanceEffectView", "[startRecognizeAnimation]", null);
                    imageQualityEnhanceEffectView.K();
                    imageQualityEnhanceEffectView.D();
                    return;
                }
                return;
            case 8:
                ig6 ig6 = (ig6) obj3;
                float[] fArr = ig6.c0;
                ig6.k.d(ig6.B.getUndoStatus(), ig6.B.getRedoStatus());
                return;
            case 9:
                qt6 qt6 = (qt6) obj3;
                Intrinsics.checkNotNullParameter(qt6, "this$0");
                zd6 zd6 = qt6.p;
                Intrinsics.checkNotNull(zd6, "null cannot be cast to non-null type com.oplus.gallery.pictureeditorpage.app.supertext.recognize.EditorSuperTextState");
                ((jt6) zd6).a0();
                return;
            case 10:
                ((SearchActivity) obj3).E.setVisibility(8);
                return;
            default:
                InvokeTextView invokeTextView = (InvokeTextView) obj3;
                int i4 = InvokeTextView.v;
                Intrinsics.checkNotNullParameter(invokeTextView, "this$0");
                invokeTextView.setTextIsSelectable(true);
                try {
                    Result.Companion companion = Result.Companion;
                    if (invokeTextView.d == null || invokeTextView.e == null) {
                        invokeTextView.e();
                        obj2 = Unit.INSTANCE;
                    } else {
                        c0c.a("InvokeTextView", "invokeHideSelectHandler, no need invoke field");
                        Method method = invokeTextView.e;
                        if (method != null) {
                            obj2 = method.invoke(invokeTextView.d, new Object[0]);
                        }
                    }
                    obj = Result.m99constructorimpl(obj2);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.m99constructorimpl(ResultKt.createFailure(th));
                }
                Throwable r4 = Result.m102exceptionOrNullimpl(obj);
                if (r4 != null) {
                    c0c.b("InvokeTextView", "invoke err = " + r4.getMessage());
                    return;
                }
                return;
        }
    }
}
