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
import com.oplus.gallery.videoeditorpage.memories.resource.manager.b;
import com.oplus.gallery.videoeditorpage.resource.room.bean.MusicItem;
import com.oplus.gallery.videoeditorpage.resource.room.bean.ThemeItem;
import java.util.ArrayList;
import java.util.List;

/* compiled from: EditorThemeUIController.java */
/* loaded from: classes11.dex */
public final class zt6 extends ml6 {
    public List<ThemeItem> Z;
    public final ArrayMap<Integer, Integer> a0 = new ArrayMap<>();
    public final ArrayMap<Integer, Integer> b0 = new ArrayMap<>();
    public int c0 = 0;
    public int d0 = 0;

    public zt6(Context context, ControlBarView controlBarView, ae6 ae6) {
        super(context, controlBarView, ae6, 2);
    }

    public final void B(List<ThemeItem> list) {
        ArrayList arrayList;
        if (list == null) {
            arrayList = null;
        } else {
            ArrayList arrayList2 = new ArrayList();
            for (ThemeItem themeItem : list) {
                if (themeItem.isMemoryTheme() && (!themeItem.isNeedDownloadIcon() || themeItem.isDefaultIcon())) {
                    arrayList2.add(themeItem);
                }
            }
            arrayList = arrayList2;
        }
        if (arrayList != null) {
            this.Z.clear();
            this.Z.addAll(arrayList);
            this.f.L(this.c0);
            E();
            this.f.notifyDataSetChanged();
            this.g.i = true;
        }
    }

    public final void D() {
        ThemeItem themeItem;
        int i;
        List<ThemeItem> list = this.Z;
        if (list == null || list.size() <= (i = this.d0)) {
            themeItem = null;
        } else {
            themeItem = this.Z.get(i);
            if (themeItem == null && this.Z.size() > 0) {
                themeItem = this.Z.get(0);
                this.d0 = 0;
            }
        }
        if (themeItem != null) {
            this.f.L(this.d0);
        }
    }

    public final void E() {
        if (this.Z != null) {
            for (int i = 0; i < this.Z.size(); i++) {
                this.a0.put(Integer.valueOf(this.Z.get(i).getThemeId()), Integer.valueOf(i));
                this.b0.put(Integer.valueOf(this.Z.get(i).getSongId()), Integer.valueOf(i));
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
        intentFilter.addAction("com.oplus.gallery.videoeditorpage.themeDownloadState");
        intentFilter.addAction("com.oplus.gallery.videoeditorpage.musicDownloadState");
        return intentFilter;
    }

    @Override // com.oplus.aiunit.vision.te6
    public final int d() {
        return R$layout.videoeditor_video_editor_menu_list_layout;
    }

    @Override // com.oplus.aiunit.vision.te6
    public final int g() {
        return R$string.videoeditor_text_preview_editor_theme;
    }

    @Override // com.oplus.aiunit.vision.te6
    public final void o(Intent intent) {
        boolean z;
        MusicItem v;
        String action = intent.getAction();
        if (TextUtils.equals(action, "com.oplus.gallery.videoeditorpage.themeDownloadState") || TextUtils.equals(action, "com.oplus.gallery.videoeditorpage.musicDownloadState")) {
            int i = -1;
            int intExtra = intent.getIntExtra("download_state", -1);
            int intExtra2 = intent.getIntExtra("download_resource_id", -1);
            if (intExtra != -1) {
                Integer num = -1;
                if (TextUtils.equals(action, "com.oplus.gallery.videoeditorpage.themeDownloadState")) {
                    num = this.a0.get(Integer.valueOf(intExtra2));
                    z = b.v().h(intExtra2);
                } else if (TextUtils.equals(action, "com.oplus.gallery.videoeditorpage.musicDownloadState")) {
                    num = this.b0.get(Integer.valueOf(intExtra2));
                    z = a.t().h(intExtra2);
                } else {
                    z = true;
                }
                kg8.e("EditorThemeUIController", "position = " + num + ", resourceId = " + intExtra2 + ", state = " + intExtra + ", isAutoDownload = " + z, null);
                if (!z) {
                    if (intExtra != 1) {
                        if (intExtra != 2) {
                            if (intExtra == 4) {
                                this.g.c();
                                D();
                                b.v().l(intExtra2);
                                ThemeItem n = ((k0m) b.v().c).n(intExtra2);
                                if (!(n == null || (v = a.t().v(n.getSongId())) == null)) {
                                    i = v.getMusicId();
                                }
                                a.t().l(i);
                                m();
                            }
                        } else if (TextUtils.equals(action, "com.oplus.gallery.videoeditorpage.themeDownloadState")) {
                            if (num != null && num.intValue() < this.Z.size()) {
                                this.Z.set(num.intValue(), ((k0m) b.v().c).n(intExtra2));
                                if (num.intValue() == this.c0) {
                                    this.f.L(num.intValue());
                                    this.h.a(null, num.intValue(), this.Z.get(num.intValue()));
                                }
                                m();
                            }
                        } else if (TextUtils.equals(action, "com.oplus.gallery.videoeditorpage.musicDownloadState") && intent.getBooleanExtra("download_theme", false)) {
                            b.v().u(intExtra2);
                        }
                    } else if (num != null) {
                        m();
                    }
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.te6
    public final void p() {
        k();
        EditorLinearListView editorLinearListView = (EditorLinearListView) this.e.findViewById(R$id.horizontal_list);
        this.U = editorLinearListView;
        editorLinearListView.s = true;
        List<ThemeItem> y = b.v().y();
        this.Z = y;
        if (y == null || y.size() == 0) {
            b.v().p(true);
            this.Z = b.v().y();
        }
        if (this.Z == null) {
            kg8.o("EditorThemeUIController", "getResourceLists mData is null!", null);
        } else {
            E();
            if (this.Z != null) {
                for (int i = 0; i < this.Z.size(); i++) {
                    ThemeItem themeItem = this.Z.get(i);
                    if (!themeItem.isBuiltin() && !themeItem.isNeedDownloadFile()) {
                        b.v().b(themeItem.getThemeId(), 1);
                    }
                }
            }
        }
        this.f = new wt6(this.d, this.Z);
        RecyclerView.ItemAnimator itemAnimator = this.U.getItemAnimator();
        if (itemAnimator != null) {
            itemAnimator.setMoveDuration(0);
        }
        this.f.setHasStableIds(true);
        BaseRecyclerAdapter baseRecyclerAdapter = this.f;
        baseRecyclerAdapter.l = false;
        baseRecyclerAdapter.f = this;
        pqc pqc = ((mu8) this.g.c).f7335a.c;
        pqc.getClass();
        List<ThemeItem> y2 = b.v().y();
        String currentThemeName = pqc.c.getCurrentThemeName();
        kg8.d("MeicamThemeHelper", "getCurrentTheme themeId = " + currentThemeName);
        int i2 = 0;
        for (int i3 = 0; i3 < y2.size(); i3++) {
            if (TextUtils.equals(currentThemeName, y2.get(i3).getSourcePath())) {
                i2 = i3;
            }
        }
        kg8.e("MeicamThemeHelper", dl2.a("getThemeCurrentThemePos index = ", i2, ", theme:", currentThemeName), null);
        this.f.L(i2);
        this.c0 = i2;
        this.d0 = i2;
        this.U.setAdapter(this.f);
        this.U.scrollToPosition(i2);
        this.U.setKeepFocusItemPosition(i2);
        a.t().y(new xt6(this), false, false);
        super.p();
    }
}
