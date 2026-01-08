package com.oplus.gallery.videoeditorpage.video.business.transition;

import android.content.Context;
import android.view.View;
import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.aua;
import com.oplus.aiunit.vision.be8;
import com.oplus.aiunit.vision.igm;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kkl;
import com.oplus.aiunit.vision.kw6;
import com.oplus.aiunit.vision.mq;
import com.oplus.aiunit.vision.yw1;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.videoeditorpage.R$id;
import com.oplus.gallery.videoeditorpage.R$layout;
import com.oplus.gallery.videoeditorpage.R$string;
import com.oplus.gallery.videoeditorpage.resource.room.entity.TransitionEntity;
import com.oplus.gallery.videoeditorpage.video.business.base.EditorTrackBaseUIController;
import com.oplus.gallery.videoeditorpage.video.business.track.view.TrackLayout;
import com.oplus.gallery.videoeditorpage.video.business.transition.EditorTransitionUIController;
import com.oplus.gallery.videoeditorpage.video.business.transition.TransitionMenuDataAdapter;
import com.oplus.gallery.videoeditorpage.video.controler.EditorControlView;
import com.oplus.gallery.videoeditorpage.widget.HorizontalListView;
import com.oplus.gallery.videoeditorpage.widget.adapter.BaseRecycleAdapter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes11.dex */
public class EditorTransitionUIController extends EditorTrackBaseUIController<Object> {
    public HorizontalListView B;
    public int C;
    public b D;
    public TransitionMenuDataAdapter E;
    public final int F;
    public final ArrayList z = new ArrayList();
    public final a A = new a();

    /* loaded from: classes11.dex */
    public class a implements BaseRecycleAdapter.a<TransitionEntity> {
        public a() {
        }

        @Override // com.oplus.gallery.videoeditorpage.widget.adapter.BaseRecycleAdapter.a
        public final void c(int i, View view, Object obj) {
            TransitionEntity transitionEntity = (TransitionEntity) obj;
            EditorTransitionUIController editorTransitionUIController = EditorTransitionUIController.this;
            editorTransitionUIController.C = i;
            mq.b("[onItemSelected] onItemSelected, position: ", i, "EditorTransitionUIController", 3);
            if (i >= editorTransitionUIController.z.size() || i < 0) {
                kg8.l("EditorTransitionUIController", 3, "[onItemSelected] position is invalid", null);
                return;
            }
            b bVar = editorTransitionUIController.D;
            if (bVar != null) {
                ((b) bVar).c1(i, transitionEntity, false);
            }
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.videoeditorpage.widget.adapter.BaseRecycleAdapter.a
        public final /* bridge */ /* synthetic */ void i(View view, int i, TransitionEntity transitionEntity) {
        }
    }

    /* loaded from: classes11.dex */
    public interface b {
    }

    public EditorTransitionUIController(Context context, EditorControlView editorControlView, b bVar, int i, igm igm) {
        super(context, editorControlView, bVar, igm);
        this.F = i;
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController, com.oplus.aiunit.vision.h9a
    public final int C(@NonNull AppUiResponder.b bVar) {
        if (kw6.t(bVar)) {
            return R$layout.videoeditor_transition_layout_landscape;
        }
        return R$layout.videoeditor_transition_layout;
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorTrackBaseUIController, com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController
    public final void O() {
        super.O();
        this.B = (HorizontalListView) this.j.findViewById(R$id.video_transition_list);
        TransitionMenuDataAdapter transitionMenuDataAdapter = new TransitionMenuDataAdapter(this.c, this.z);
        this.E = transitionMenuDataAdapter;
        transitionMenuDataAdapter.d = this.A;
        transitionMenuDataAdapter.setHasStableIds(true);
        this.B.setAdapter(this.E);
        n0(this.C);
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorTrackBaseUIController, com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController
    public final void P() {
        aua aua;
        super.P();
        TransitionMenuDataAdapter transitionMenuDataAdapter = this.E;
        if (!(transitionMenuDataAdapter == null || (aua = transitionMenuDataAdapter.g) == null)) {
            yw1.a(aua.c);
            yw1.a(aua.d);
            if (aua.f12742a != null) {
                aua.f12742a = null;
            }
            aua aua2 = transitionMenuDataAdapter.g;
            synchronized (aua2.e) {
                aua2.b.clear();
            }
            aua2.g.removeCallbacksAndMessages(null);
            Iterator<Map.Entry<String, yw1.b>> it = yw1.h.entrySet().iterator();
            while (it.hasNext()) {
                if (it.next().getKey() != null) {
                    it.remove();
                }
            }
        }
        this.D = null;
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController
    public final int Q() {
        return R$id.menu_container;
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController
    public final int T() {
        return R$string.videoeditor_transition;
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController
    public final boolean c0() {
        if (this.F > 2) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController
    public final void d0(@NonNull AppUiResponder.b bVar) {
        super.d0(bVar);
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController
    public final void e0() {
        if (this.D != null) {
            int i = this.C;
            ArrayList arrayList = this.z;
            if (i >= arrayList.size()) {
                kg8.l("EditorTransitionUIController", 3, "onApplyAll, index error:" + this.C + ", size:" + arrayList.size(), null);
                return;
            }
            b bVar = this.D;
            if (((b) bVar).c1(this.C, (TransitionEntity) arrayList.get(this.C), true)) {
                super.e0();
            }
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorTrackBaseUIController, com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController
    public final void h0(boolean z) {
        super.h0(z);
        TrackLayout trackLayout = this.l;
        if (trackLayout != null) {
            trackLayout.setVisibility(8);
            this.l.postDelayed(new kkl(this, 8), 50);
        }
    }

    public final void n0(int i) {
        ArrayList arrayList = this.z;
        if (arrayList == null) {
            kg8.l("EditorTransitionUIController", 3, "[setCurrentTransitionIndex] mTransitionEntityList is null. index = " + i, null);
        } else if (this.B == null) {
            kg8.l("EditorTransitionUIController", 3, "[setCurrentTransitionIndex] mHorizontalListView is null. index = " + i, null);
        } else if (this.E == null) {
            kg8.l("EditorTransitionUIController", 3, "[setCurrentTransitionIndex] mAdapter is null. index = " + i, null);
        } else {
            if (arrayList.isEmpty()) {
                if (i != 0) {
                    kg8.l("EditorTransitionUIController", 3, "[setCurrentTransitionIndex] mTransitionEntityList is empty, index is not 0. index = " + i, null);
                    return;
                }
            } else if (i < 0 || i >= arrayList.size()) {
                StringBuilder a2 = be8.a("[setCurrentTransitionIndex] index is range out of size. index = ", i, ", size = ");
                a2.append(arrayList.size());
                kg8.l("EditorTransitionUIController", 3, a2.toString(), null);
                return;
            }
            TransitionMenuDataAdapter transitionMenuDataAdapter = this.E;
            transitionMenuDataAdapter.e = i;
            transitionMenuDataAdapter.notifyDataSetChanged();
            this.B.post(new Runnable(i) { // from class: com.oplus.aiunit.vision.fw6
                public final /* synthetic */ int b;

                {
                    this.b = r2;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    int i2;
                    EditorTransitionUIController editorTransitionUIController = EditorTransitionUIController.this;
                    TransitionMenuDataAdapter transitionMenuDataAdapter2 = (TransitionMenuDataAdapter) editorTransitionUIController.B.getAdapter();
                    if (transitionMenuDataAdapter2 == null) {
                        kg8.l("EditorTransitionUIController", 3, "[createView] post: adapter is null", null);
                        return;
                    }
                    int i3 = 1;
                    int max = Math.max(0, transitionMenuDataAdapter2.getItemCount() - 1);
                    int visibleItemNum = editorTransitionUIController.B.getVisibleItemNum();
                    int max2 = Math.max(0, editorTransitionUIController.B.b.findFirstVisibleItemPosition());
                    int min = Math.min(max, editorTransitionUIController.B.b.findLastVisibleItemPosition());
                    if (visibleItemNum % 2 != 0) {
                        i3 = 0;
                    }
                    int i4 = (visibleItemNum / 2) - i3;
                    int i5 = this.b;
                    int max3 = Math.max(0, i5 - i4);
                    int min2 = Math.min(i4 + i5, max);
                    if (i5 >= max2) {
                        if (i5 > min || i5 > (i2 = editorTransitionUIController.C)) {
                            max3 = min2;
                        } else if (i5 >= i2) {
                            max3 = i5;
                        }
                    }
                    editorTransitionUIController.B.smoothScrollToPosition(max3);
                    StringBuilder sb = new StringBuilder("[setCurrentTransitionIndex] mHorizontalListView.post: lastIndex = ");
                    u61.b(sb, editorTransitionUIController.C, " selectIndex = ", i5, ", visibleSize = ");
                    u61.b(sb, visibleItemNum, ", visibleIndex = ", max3, ", maxIndex = ");
                    sb.append(max);
                    kg8.w("EditorTransitionUIController", 3, sb.toString());
                    editorTransitionUIController.C = i5;
                }
            });
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController, com.oplus.aiunit.vision.h9a
    @NonNull
    public final List<Integer> r() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(Integer.valueOf(R$id.bottom_action_bar));
        arrayList.add(Integer.valueOf(R$id.video_transition_list));
        return arrayList;
    }
}
