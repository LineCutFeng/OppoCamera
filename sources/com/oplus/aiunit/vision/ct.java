package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import androidx.core.widget.ContentLoadingProgressBar;
import androidx.recyclerview.widget.COUIRecyclerView;
import com.oplus.aiunit.vision.q6d;
import com.oplus.gallery.albumsetpage.cardcase.ui.CardCaseAlbumFragment;
import com.oplus.gallery.albumsetpage.cardcase.viewmodel.CardCaseAlbumViewModel;
import com.oplus.gallery.albumsetpage.selection.pictures.ui.SelectionPreviewBtnFragment;
import com.oplus.gallery.business_lib.cardcase.data.CardCaseType;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.business_lib.model.data.local.set.c;
import com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView;
import com.oplus.gallery.business_lib.timeline.view.TimelineView;
import com.oplus.gallery.cloudsyncpage.CloudSyncModule;
import com.oplus.gallery.framework.abilities.data.model.a;
import com.oplus.gallery.framework.abilities.ocloudsync.ui.SyncStateInfoCreator;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.editingvvm.aiassistant.AiAssistantSection;
import com.oplus.gallery.pictureeditorpage.app.enhance.common.EnhanceMenuDataAdapter;
import com.oplusos.vfxsdk.doodleengine.PaintView;
import com.oplusos.vfxsdk.doodleengine.toolkit.Toolkit;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class ct implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2975a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ct(Object obj, int i) {
        this.f2975a = i;
        this.b = obj;
    }

    /* JADX DEBUG: Type inference failed for r9v25. Raw type applied. Possible types: java.util.List<? extends com.oplus.aiunit.vision.yvl>, java.util.List<T> */
    @Override // java.lang.Runnable
    public final void run() {
        yv8 yv8;
        wmc wmc;
        c cVar;
        fue fue;
        String fue2;
        dh0 dh0;
        boolean z;
        int i = this.f2975a;
        Object obj = null;
        Object obj2 = this.b;
        switch (i) {
            case 1:
                ContentLoadingProgressBar.b((ContentLoadingProgressBar) obj2);
                return;
            case 2:
                ((COUIRecyclerView) obj2).lambda$onSizeChanged$0();
                return;
            case 3:
                CardCaseAlbumFragment cardCaseAlbumFragment = (CardCaseAlbumFragment) obj2;
                int i2 = CardCaseAlbumFragment.h2;
                Intrinsics.checkNotNullParameter(cardCaseAlbumFragment, "this$0");
                CardCaseAlbumViewModel cardCaseAlbumViewModel = cardCaseAlbumFragment.b2;
                if (cardCaseAlbumViewModel != null) {
                    CardCaseType i5 = cardCaseAlbumFragment.i5();
                    Intrinsics.checkNotNullParameter(i5, "cardCaseType");
                    a<qlc> aVar = cardCaseAlbumViewModel.n;
                    if (aVar instanceof yv8) {
                        yv8 = (yv8) aVar;
                    } else {
                        yv8 = null;
                    }
                    if (yv8 != null) {
                        wmc = yv8.getPackedMediaSet();
                    } else {
                        wmc = null;
                    }
                    if (wmc instanceof c) {
                        cVar = (c) wmc;
                    } else {
                        cVar = null;
                    }
                    if (cVar != null && (fue = cVar.b) != null && (fue2 = fue.toString()) != null) {
                        Intrinsics.checkNotNull(fue2);
                        if (!(StringsKt__StringsKt.contains$default(fue2, "PersonalFilter", false, 2, (Object) null))) {
                            ConcurrentHashMap<String, fue> concurrentHashMap = b2l.f2197a;
                            fue fue3 = cVar.b;
                            Intrinsics.checkNotNullExpressionValue(fue3, "getPath(...)");
                            fue a2 = b2l.a(fue3, "PersonalFilter");
                            a<qlc> aVar2 = cardCaseAlbumViewModel.n;
                            if (aVar2 instanceof dh0) {
                                dh0 = (dh0) aVar2;
                            } else {
                                dh0 = null;
                            }
                            if (dh0 != null) {
                                dh0.f(a2);
                            }
                            MediaObject g = j45.g(a2);
                            if (g instanceof c) {
                                cVar = (c) g;
                            } else {
                                cVar = null;
                            }
                        }
                        if (cVar != null) {
                            int position = i5.getPosition();
                            oj5 oj5 = c.G;
                            cVar.F = position;
                            cVar.n();
                            cVar.W(null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 4:
                SelectionPreviewBtnFragment selectionPreviewBtnFragment = (SelectionPreviewBtnFragment) obj2;
                int i3 = SelectionPreviewBtnFragment.Q;
                Intrinsics.checkNotNullParameter(selectionPreviewBtnFragment, "this$0");
                selectionPreviewBtnFragment.L2();
                return;
            case 5:
                TimelineView timelineView = (TimelineView) obj2;
                KProperty<Object>[] kPropertyArr = TimelineView.i0;
                Intrinsics.checkNotNullParameter(timelineView, "this$0");
                kg8.e("TIMELINE.TimelineView", "layoutRunnable.run", null);
                cph cph = timelineView.n;
                int height = timelineView.getHeight();
                cph.getClass();
                cph.c(new eph((timelineView.getWidth() - timelineView.getPaddingStart()) - timelineView.getPaddingEnd(), height));
                return;
            case 6:
                CloudSyncModule cloudSyncModule = (CloudSyncModule) obj2;
                Intrinsics.checkNotNullParameter(cloudSyncModule, "this$0");
                nt ntVar = nt.f7752a;
                nt.a(new com.oplus.gallery.cloudsyncpage.a(cloudSyncModule));
                return;
            case 7:
                Context context = (Context) obj2;
                Intrinsics.checkNotNullParameter(context, "$context");
                if (yt4.a((Activity) context)) {
                    kg8.H("SyncStateInfoCreator", 3, new SyncStateInfoCreator.b.a.C0812b(context));
                    return;
                }
                String c = au3.d().c();
                if (c != null) {
                    r21.a(context, c);
                    return;
                }
                return;
            case 8:
                doj doj = AiAssistantSection.y;
                vpa vpa = ((AiAssistantSection) obj2).j;
                Integer num = (Integer) han.b(vpa, "InputArgumentsVM/MenuAutoSelect");
                if (num != null) {
                    int intValue = num.intValue();
                    qbd qbd = (qbd) han.b(vpa, "MenuVM/MenuList");
                    if (qbd == null) {
                        kg8.H("AiAssistantSection", 3, rw.INSTANCE);
                        return;
                    }
                    Iterator<T> it = qbd.f8903a.get(1).iterator();
                    while (true) {
                        if (it.hasNext()) {
                            Object next = it.next();
                            if (((sl6) next).getViewId() == intValue) {
                                z = true;
                                continue;
                            } else {
                                z = false;
                                continue;
                            }
                            if (z) {
                                obj = next;
                            }
                        }
                    }
                    if (obj == null) {
                        kg8.c("AiAssistantSection", 3, new pw(intValue));
                        return;
                    }
                    kg8.c("AiAssistantSection", 3, new qw(intValue));
                    han.e(vpa, "MenuVM/SelectMenu", Integer.valueOf(intValue));
                    return;
                }
                return;
            case 9:
                k97 k97 = (k97) obj2;
                jh6 jh6 = (jh6) k97.e.h;
                int i4 = jh6.A;
                jh6.B = i4;
                EditorLinearListView editorLinearListView = jh6.o;
                if (editorLinearListView != null) {
                    editorLinearListView.setKeepFocusItemPosition(i4);
                }
                jh6.D.F(jh6.B);
                if (k97.t() != null) {
                    kim.g(R$string.picture3d_enhance_text_apply_fail);
                    return;
                }
                return;
            case 10:
                q6d q6d = (q6d) obj2;
                q6d.h hVar = q6d.Z;
                if (hVar != null) {
                    hVar.a();
                } else {
                    kg8.e("MosaicSheet", "notifyParseFinished: mRegionCallback is null", null);
                }
                q6d.a0 = false;
                return;
            case 11:
                dt6 dt6 = (dt6) obj2;
                Intrinsics.checkNotNullParameter(dt6, "this$0");
                EnhanceMenuDataAdapter enhanceMenuDataAdapter = dt6.C;
                if (enhanceMenuDataAdapter != null) {
                    enhanceMenuDataAdapter.d = dt6.D;
                    enhanceMenuDataAdapter.notifyDataSetChanged();
                    return;
                }
                return;
            default:
                Toolkit toolkit = (Toolkit) obj2;
                Intrinsics.checkNotNullParameter(toolkit, "this$0");
                Toolkit.access$getToolkitListener$p(toolkit);
                if (Toolkit.access$getPaintView$p(toolkit) != null) {
                    View access$getUndo$p = Toolkit.access$getUndo$p(toolkit);
                    if (access$getUndo$p != null) {
                        PaintView access$getPaintView$p = Toolkit.access$getPaintView$p(toolkit);
                        Intrinsics.checkNotNull(access$getPaintView$p);
                        access$getUndo$p.setEnabled(access$getPaintView$p.getUndoStatus());
                    }
                    View access$getRedo$p = Toolkit.access$getRedo$p(toolkit);
                    if (access$getRedo$p != null) {
                        PaintView access$getPaintView$p2 = Toolkit.access$getPaintView$p(toolkit);
                        Intrinsics.checkNotNull(access$getPaintView$p2);
                        access$getRedo$p.setEnabled(access$getPaintView$p2.getRedoStatus());
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
