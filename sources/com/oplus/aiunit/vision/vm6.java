package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import android.util.ArrayMap;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter;
import com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView;
import com.oplus.gallery.videoeditorpage.R$id;
import com.oplus.gallery.videoeditorpage.R$layout;
import com.oplus.gallery.videoeditorpage.R$string;
import com.oplus.gallery.videoeditorpage.memories.app.ControlBarView;
import com.oplus.gallery.videoeditorpage.memories.resource.manager.a;
import com.oplus.gallery.videoeditorpage.resource.room.bean.MusicItem;
import java.util.List;

/* compiled from: EditorMusicUIController.java */
/* loaded from: classes11.dex */
public final class vm6 extends ml6 {
    public List<MusicItem> Z;
    public final ArrayMap<Integer, Integer> a0 = new ArrayMap<>();
    public int b0 = 0;
    public int c0 = 0;

    public vm6(Context context, ControlBarView controlBarView, ae6 ae6) {
        super(context, controlBarView, ae6, 2);
    }

    public static boolean B(vm6 vm6, int i) {
        MusicItem musicItem = vm6.Z.get(i);
        if (musicItem == null || !TextUtils.equals(musicItem.getSourcePath(), "local")) {
            return false;
        }
        return true;
    }

    public final void D(List<MusicItem> list) {
        if (list != null) {
            this.Z.clear();
            this.Z.addAll(list);
            G();
            this.f.L(this.b0);
            this.f.notifyDataSetChanged();
            this.g.i = true;
        }
    }

    public final void E() {
        MusicItem musicItem;
        int i;
        List<MusicItem> list = this.Z;
        if (list == null || list.size() <= (i = this.c0)) {
            musicItem = null;
        } else {
            musicItem = this.Z.get(i);
            if (musicItem == null && this.Z.size() > 0) {
                musicItem = this.Z.get(0);
                this.c0 = 0;
            }
        }
        if (musicItem != null) {
            this.f.L(this.c0);
        }
    }

    public final void F(MusicItem musicItem) {
        int indexOf;
        if (musicItem != null && (indexOf = this.Z.indexOf(musicItem)) >= 0 && indexOf < this.Z.size()) {
            this.c0 = indexOf;
        }
    }

    public final void G() {
        if (this.Z != null) {
            for (int i = 0; i < this.Z.size(); i++) {
                this.a0.put(Integer.valueOf(this.Z.get(i).getMusicId()), Integer.valueOf(i));
            }
        }
    }

    @Override // com.oplus.aiunit.vision.te6
    public final int b() {
        return R$layout.videoeditor_memories_editor_sub_bottom_action_bar_layout;
    }

    @Override // com.oplus.aiunit.vision.te6
    public final IntentFilter c() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.oplus.gallery.videoeditorpage.musicDownloadState");
        return intentFilter;
    }

    @Override // com.oplus.aiunit.vision.te6
    public final int d() {
        return R$layout.videoeditor_video_editor_menu_list_layout;
    }

    @Override // com.oplus.aiunit.vision.te6
    public final int g() {
        return R$string.videoeditor_text_preview_editor_music;
    }

    @Override // com.oplus.aiunit.vision.te6
    public final void o(Intent intent) {
        if (TextUtils.equals(intent.getAction(), "com.oplus.gallery.videoeditorpage.musicDownloadState")) {
            int intExtra = intent.getIntExtra("download_state", -1);
            int intExtra2 = intent.getIntExtra("download_resource_id", -1);
            if (intExtra != -1 && intExtra2 != -1 && !a.t().h(intExtra2)) {
                Integer num = this.a0.get(Integer.valueOf(intExtra2));
                StringBuilder sb = new StringBuilder("position = ");
                sb.append(num);
                sb.append(", resourceId = ");
                sb.append(intExtra2);
                sb.append(", state = ");
                d3c.a(sb, intExtra, "EditorMusicUIController", null);
                if (intExtra != 1) {
                    if (intExtra != 2) {
                        if (intExtra == 4) {
                            this.g.c();
                            E();
                            a.t().l(intExtra2);
                            m();
                        }
                    } else if (num != null && num.intValue() < this.Z.size()) {
                        this.Z.set(num.intValue(), a.t().v(intExtra2));
                        if (num.intValue() == this.b0) {
                            this.f.L(num.intValue());
                            this.h.a(null, num.intValue(), this.Z.get(num.intValue()));
                        }
                        m();
                        if (!intent.getBooleanExtra("download_theme", false)) {
                            a.t().o(intExtra2, -1);
                        }
                    }
                } else if (num != null) {
                    m();
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.te6
    public final void p() {
        super.p();
        k();
        EditorLinearListView editorLinearListView = (EditorLinearListView) this.e.findViewById(R$id.horizontal_list);
        this.U = editorLinearListView;
        editorLinearListView.s = true;
        List<MusicItem> w = a.t().w();
        this.Z = w;
        if (w.size() == 0) {
            a.t().p(true);
            this.Z = a.t().w();
        }
        if (this.Z == null) {
            kg8.o("EditorMusicUIController", "getResourceLists mData is null!", null);
        } else {
            G();
            if (this.Z != null) {
                for (int i = 0; i < this.Z.size(); i++) {
                    MusicItem musicItem = this.Z.get(i);
                    if (!musicItem.isBuiltin() && !musicItem.isNeedDownloadFile()) {
                        a.t().b(musicItem.getMusicId(), 1);
                    }
                }
            }
        }
        RecyclerView.ItemAnimator itemAnimator = this.U.getItemAnimator();
        if (itemAnimator != null) {
            itemAnimator.setMoveDuration(0);
        }
        um6 um6 = new um6(this, this.d, this.Z);
        this.f = um6;
        um6.setHasStableIds(true);
        this.f.l = false;
        ae6 ae6 = this.g;
        int n0 = ((mu8) ae6.c).n0();
        StringBuilder a2 = be8.a("show currentPos = ", n0, ", curMusic = ");
        a2.append(((mu8) ae6.c).X());
        kg8.e("EditorMusicUIController", a2.toString(), null);
        this.f.L(n0);
        this.b0 = n0;
        this.c0 = n0;
        BaseRecyclerAdapter baseRecyclerAdapter = this.f;
        baseRecyclerAdapter.f = this;
        this.U.setAdapter(baseRecyclerAdapter);
        this.U.scrollToPosition(n0);
        this.U.setKeepFocusItemPosition(n0);
        a.t().y(new sm6(this), true, false);
        super.p();
    }
}
