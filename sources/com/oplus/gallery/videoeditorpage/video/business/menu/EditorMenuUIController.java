package com.oplus.gallery.videoeditorpage.video.business.menu;

import android.content.Context;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.oplus.aiunit.vision.cz0;
import com.oplus.aiunit.vision.ee6;
import com.oplus.aiunit.vision.g6a;
import com.oplus.aiunit.vision.hel;
import com.oplus.aiunit.vision.igm;
import com.oplus.aiunit.vision.k64;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kw6;
import com.oplus.aiunit.vision.nc3;
import com.oplus.aiunit.vision.qqa;
import com.oplus.aiunit.vision.rgj;
import com.oplus.aiunit.vision.wo7;
import com.oplus.aiunit.vision.zk2;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.videoeditorpage.R$array;
import com.oplus.gallery.videoeditorpage.R$id;
import com.oplus.gallery.videoeditorpage.R$layout;
import com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController;
import com.oplus.gallery.videoeditorpage.video.business.track.view.ClipViewWrapper;
import com.oplus.gallery.videoeditorpage.video.business.track.view.TrackLayout;
import com.oplus.gallery.videoeditorpage.video.controler.EditorControlView;
import com.oplus.gallery.videoeditorpage.widget.HorizontalListView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class EditorMenuUIController extends EditorBaseUIController {
    public boolean A;
    public HorizontalListView s;
    public EditorMenuAdapter t;
    public ViewGroup u;
    public final ArrayList<b> v = new ArrayList<>();
    public a w;
    public final Context x;
    public TrackLayout y;
    public igm z;

    /* loaded from: classes11.dex */
    public interface a {
    }

    /* loaded from: classes11.dex */
    public interface b {
        void c(int i, View view, Object obj);
    }

    public EditorMenuUIController(Context context, EditorControlView editorControlView, ee6 ee6) {
        super(context, editorControlView, ee6);
        this.x = context;
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController, com.oplus.aiunit.vision.h9a
    public final int C(@NonNull AppUiResponder.b bVar) {
        if (kw6.t(bVar)) {
            return R$layout.videoeditor_preview_menu_layout_landscape;
        }
        return R$layout.videoeditor_preview_menu_layout;
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController
    public final void L() {
        ViewGroup viewGroup = this.u;
        if (viewGroup == null || !this.A) {
            this.A = true;
            return;
        }
        cz0.c(viewGroup, false, true);
        k64 k64 = new k64(this, 1);
        Intrinsics.checkNotNullParameter(k64, "func");
        cz0.j.add(k64);
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController
    public final boolean M() {
        ViewGroup viewGroup = this.u;
        if (viewGroup == null) {
            return false;
        }
        cz0.d(viewGroup, true, true);
        cz0.a(new wo7(this, 2));
        return true;
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController
    public final void O() {
        super.O();
        this.u = this.j;
        int i = R$id.video_editor_menu_list;
        ViewGroup viewGroup = this.k;
        this.s = (HorizontalListView) viewGroup.findViewById(i);
        kg8.b("EditorMenuUIController", 3, "createView, nvheight = " + rgj.b(this.m));
        new ArrayList();
        int i2 = R$array.editor_preview_id_array_advance;
        int i3 = R$array.editor_preview_icon_array_advance;
        int i4 = R$array.editor_preview_text_array_advance;
        ArrayList arrayList = new ArrayList();
        Context context = this.x;
        int[] e = zk2.e(i2, context);
        int[] e2 = zk2.e(i3, context);
        int[] e3 = zk2.e(i4, context);
        int min = Math.min(Math.min(e.length, e2.length), e3.length);
        for (int i5 = 0; i5 < min; i5++) {
            arrayList.add(new qqa(e[i5], e2[i5], e3[i5]));
        }
        EditorMenuAdapter editorMenuAdapter = new EditorMenuAdapter();
        this.t = editorMenuAdapter;
        editorMenuAdapter.submitList(arrayList);
        EditorMenuAdapter editorMenuAdapter2 = this.t;
        editorMenuAdapter2.d = this;
        int i6 = editorMenuAdapter2.c;
        editorMenuAdapter2.c = 0;
        editorMenuAdapter2.notifyItemChanged(i6);
        editorMenuAdapter2.notifyItemChanged(editorMenuAdapter2.c);
        this.s.setOverScrollMode(2);
        this.s.setAdapter(this.t);
        this.s.setLayoutManager(new LinearLayoutManager(context, 0, false));
        TrackLayout trackLayout = (TrackLayout) viewGroup.findViewById(R$id.editor_track_layout);
        this.y = trackLayout;
        this.z = new igm(trackLayout);
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController
    public final void P() {
        g6a clipViewDraw;
        super.P();
        igm igm = this.z;
        if (igm != null) {
            igm.c.clear();
            HashMap<nc3, ClipViewWrapper> hashMap = igm.f5490a;
            for (Map.Entry<nc3, ClipViewWrapper> entry : hashMap.entrySet()) {
                ClipViewWrapper value = entry.getValue();
                if (!(value == null || (clipViewDraw = value.getClipViewDraw()) == null)) {
                    clipViewDraw.a();
                }
            }
            hashMap.clear();
            TrackLayout trackLayout = igm.b;
            int childCount = trackLayout.e.getChildCount();
            while (true) {
                childCount--;
                if (childCount < 0) {
                    break;
                }
                View childAt = trackLayout.e.getChildAt(childCount);
                if (childAt instanceof ClipViewWrapper) {
                    trackLayout.e.removeView(childAt);
                }
            }
            trackLayout.g.removeAllViews();
            trackLayout.w = null;
            trackLayout.setVisibility(8);
            trackLayout.setOnScrollingListener(null);
            trackLayout.setOnTouchListener(null);
            trackLayout.setOnMainTrackIconClickListener(null);
            Handler handler = trackLayout.getHandler();
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
            }
            igm.m = null;
            igm.j = null;
            igm.d = null;
            igm.e = null;
            igm.s = null;
            igm.z = null;
            igm.A = null;
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController
    public final int Q() {
        return R$id.menu_container;
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController, com.oplus.gallery.videoeditorpage.widget.adapter.BaseRecycleAdapter.a
    public final void c(int i, View view, Object obj) {
        kg8.K("EditorMenuUIController", "onItemSelected() position = " + i + ", item = " + obj + ", v = " + view, null);
        Iterator<b> it = this.v.iterator();
        while (it.hasNext()) {
            it.next().c(i, view, obj);
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController
    public final void d0(@NonNull AppUiResponder.b bVar) {
        super.d0(bVar);
        this.t.notifyDataSetChanged();
    }

    public final boolean j0() {
        EditorMenuAdapter editorMenuAdapter = this.t;
        if (editorMenuAdapter == null) {
            return true;
        }
        List<qqa> currentList = editorMenuAdapter.getCurrentList();
        int i = this.t.c;
        if (currentList == null || i >= currentList.size()) {
            kg8.j(3, "EditorMenuUIController", "needTrackLayout, not find last selected item");
            return true;
        }
        qqa qqa = currentList.get(i);
        if (qqa == null || qqa.f7718a != R$id.id_editor_preview_canvas) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController, android.view.View.OnClickListener
    public final void onClick(View view) {
        if (hel.b()) {
            kg8.I("EditorMenuUIController", "onClick() isDoubleClick v = " + view);
            return;
        }
        a aVar = this.w;
        if (aVar != null) {
            ((b) aVar).getClass();
            kg8.d("EditorPreviewState", "onButtonClick view = " + view);
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController, com.oplus.aiunit.vision.h9a
    @NonNull
    public final List<Integer> r() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(Integer.valueOf(R$id.video_editor_menu_list));
        return arrayList;
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController, com.oplus.gallery.videoeditorpage.widget.adapter.BaseRecycleAdapter.a
    public final void i(View view, int i, Object obj) {
    }
}
