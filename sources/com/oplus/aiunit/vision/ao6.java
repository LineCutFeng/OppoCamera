package com.oplus.aiunit.vision;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter;
import com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.videoeditorpage.R$dimen;
import com.oplus.gallery.videoeditorpage.R$id;
import com.oplus.gallery.videoeditorpage.R$layout;
import com.oplus.gallery.videoeditorpage.R$string;
import com.oplus.gallery.videoeditorpage.memories.app.ControlBarView;
import com.oplus.gallery.videoeditorpage.memories.ui.adapter.PhotoMenuDataAdapter;
import com.oplus.gallery.videoeditorpage.resource.room.bean.PhotoItem;
import java.util.ArrayList;

/* compiled from: EditorPhotoUIController.java */
/* loaded from: classes11.dex */
public final class ao6 extends ml6 {
    public LinearLayout Z;
    public LinearLayout a0;
    public final a b0 = new a();

    /* compiled from: EditorPhotoUIController.java */
    /* loaded from: classes11.dex */
    public class a extends RecyclerView.OnScrollListener {
        public a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
            BaseRecyclerAdapter baseRecyclerAdapter;
            boolean z;
            super.onScrolled(recyclerView, i, i2);
            ao6 ao6 = ao6.this;
            if (ao6.U.p && (baseRecyclerAdapter = ao6.f) != null) {
                int F = baseRecyclerAdapter.F();
                int centerVisiblePosition = ao6.U.getCenterVisiblePosition();
                kg8.e("EditorPhotoUIController", cfi.a("onScrolled curPos = ", F, ", centerPos = ", centerVisiblePosition), null);
                EditorLinearListView.b bVar = ao6.U.f13618a;
                if (F < bVar.findFirstVisibleItemPosition() || F > bVar.findLastVisibleItemPosition()) {
                    z = false;
                } else {
                    z = true;
                }
                if (!z) {
                    ao6.f.L(centerVisiblePosition);
                    ao6.U.setKeepFocusItemPosition(centerVisiblePosition);
                    ae6 ae6 = ao6.g;
                    if (ae6 != null) {
                        ((mu8) ae6.c).e3(centerVisiblePosition);
                    }
                }
            }
        }
    }

    public ao6(Context context, ControlBarView controlBarView, ae6 ae6) {
        super(context, controlBarView, ae6);
    }

    @Override // com.oplus.aiunit.vision.te6
    public final int b() {
        return R$layout.videoeditor_memories_editor_sub_bottom_action_bar_layout;
    }

    @Override // com.oplus.aiunit.vision.te6
    public final int d() {
        return R$layout.videoeditor_memories_editor_photo_menu_layout;
    }

    @Override // com.oplus.aiunit.vision.te6
    public final int g() {
        return R$string.videoeditor_text_preview_editor_photo;
    }

    @Override // com.oplus.aiunit.vision.te6, com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
    public final void i(View view, int i, Object obj) {
        super.i(view, i, obj);
        this.U.setKeepFocusItemPosition(i);
    }

    @Override // com.oplus.aiunit.vision.te6
    public final void p() {
        ArrayList<String> arrayList;
        Integer num;
        k();
        ViewGroup viewGroup = this.e;
        ImageButton imageButton = (ImageButton) viewGroup.findViewById(R$id.editor_img_action_left);
        g5j.e(imageButton);
        ImageButton imageButton2 = (ImageButton) viewGroup.findViewById(R$id.editor_img_action_right);
        g5j.e(imageButton2);
        imageButton.setOnClickListener(this);
        imageButton2.setOnClickListener(this);
        EditorLinearListView editorLinearListView = (EditorLinearListView) this.e.findViewById(R$id.photo_horizontal_list);
        this.U = editorLinearListView;
        editorLinearListView.setItemViewCacheSize(40);
        ArrayList arrayList2 = new ArrayList();
        ae6 ae6 = this.g;
        if (ae6 != null) {
            arrayList = ((mu8) ae6.c).U0();
        } else {
            arrayList = null;
        }
        StringBuilder sb = new StringBuilder("show curVideoList.size = ");
        if (arrayList != null) {
            num = Integer.valueOf(arrayList.size());
        } else {
            num = null;
        }
        yn.c(sb, num, "EditorPhotoUIController", null);
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                String str = arrayList.get(i);
                if (!TextUtils.isEmpty(str)) {
                    arrayList2.add(new PhotoItem(-1, true, true, false, str));
                }
            }
        }
        PhotoMenuDataAdapter photoMenuDataAdapter = new PhotoMenuDataAdapter(this.d, arrayList2);
        this.f = photoMenuDataAdapter;
        photoMenuDataAdapter.setHasStableIds(true);
        BaseRecyclerAdapter baseRecyclerAdapter = this.f;
        baseRecyclerAdapter.l = false;
        baseRecyclerAdapter.L(0);
        BaseRecyclerAdapter baseRecyclerAdapter2 = this.f;
        baseRecyclerAdapter2.f = this;
        this.U.setAdapter(baseRecyclerAdapter2);
        this.U.addOnScrollListener(this.b0);
        this.U.setKeepFocusItemPosition(0);
        super.p();
    }

    @Override // com.oplus.aiunit.vision.ml6
    public final void w(@NonNull ViewGroup viewGroup, @NonNull AppUiResponder.b bVar, @NonNull BaseActivity baseActivity) {
        int i;
        boolean t = kw6.t(bVar);
        RelativeLayout relativeLayout = (RelativeLayout) this.k;
        if (t) {
            i = 21;
        } else {
            i = 81;
        }
        relativeLayout.setGravity(i);
        int dimensionPixelOffset = baseActivity.getResources().getDimensionPixelOffset(R$dimen.memories_editor_photo_toolbar_container_padding_end_landscape);
        int dimensionPixelOffset2 = baseActivity.getResources().getDimensionPixelOffset(R$dimen.memories_editor_photo_toolbar_container_padding_start_landscape);
        int dimensionPixelOffset3 = baseActivity.getResources().getDimensionPixelOffset(R$dimen.memories_editor_photo_toolbar_container_padding_bottom);
        if (!t) {
            dimensionPixelOffset2 = 0;
        }
        if (!t) {
            dimensionPixelOffset = 0;
        }
        if (t) {
            dimensionPixelOffset3 = 0;
        }
        relativeLayout.setPadding(dimensionPixelOffset2, 0, dimensionPixelOffset, dimensionPixelOffset3);
        if (t) {
            ViewGroup.LayoutParams layoutParams = this.k.getLayoutParams();
            layoutParams.width = this.d.getResources().getDimensionPixelOffset(R$dimen.video_editor_photo_toolbar_width_landscape);
            this.k.setLayoutParams(layoutParams);
        }
        if (this.Z == null) {
            this.Z = (LinearLayout) this.e.findViewById(R$id.menu_layout);
        }
        this.e.post(new zn6(this, baseActivity, bVar, 0));
    }
}
