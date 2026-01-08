package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentKt;
import com.meicam.themehelper.NvsThemeHelper;
import com.oplus.aiunit.vision.a7l;
import com.oplus.aiunit.vision.prk;
import com.oplus.aiunit.vision.te6;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.business_lib.selectionpage.SelectInputData;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.foundation.uikit.responsiveui.b;
import com.oplus.gallery.framework.abilities.videoedit.data.MediaInfo;
import com.oplus.gallery.standard_lib.ui.panel.PanelDialog;
import com.oplus.gallery.standard_lib.ui.panel.PanelFragment;
import com.oplus.gallery.videoeditorpage.R$id;
import com.oplus.gallery.videoeditorpage.memories.app.ControlBarView;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.stream.Collectors;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EditorPreviewState.java */
/* loaded from: classes11.dex */
public final class mo6 extends ae6 implements te6.c {
    public prk n;
    public final a o = new a();

    /* compiled from: EditorPreviewState.java */
    /* loaded from: classes11.dex */
    public class a implements prk.b {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.prk.b
        public final void a() {
            mo6 mo6 = mo6.this;
            prk prk = mo6.n;
            if (prk != null) {
                prk.a();
                mo6.n = null;
            }
        }

        @Override // com.oplus.aiunit.vision.prk.b
        public final void b(String str) {
            muc.p.h = str;
            mo6 mo6 = mo6.this;
            pqc pqc = ((mu8) mo6.c).f7335a.c;
            pqc.getClass();
            if (TextUtils.isEmpty(str)) {
                kg8.K("MeicamThemeHelper", "updateCaptionTitle failed. title is null or empty.", null);
            } else {
                NvsThemeHelper nvsThemeHelper = pqc.c;
                nvsThemeHelper.changeCaptionText(str, 0);
                pqc.g();
                String captionText = nvsThemeHelper.getCaptionText(0);
                pqc.f = captionText;
                if (!TextUtils.equals(str, captionText)) {
                    StringBuilder a2 = yxh.a("updateCaptionTitle add title failed. title = ", str, ", mTitleText = ");
                    a2.append(pqc.f);
                    kg8.K("MeicamThemeHelper", a2.toString(), null);
                } else {
                    if3.b("updateCaptionTitle ok, title = ", str, "MeicamThemeHelper", null);
                }
            }
            ((mu8) mo6.c).reset();
            mo6.C(!muc.h());
            prk prk = mo6.n;
            if (prk != null) {
                prk.a();
                mo6.n = null;
            }
        }
    }

    public mo6(Context context, ControlBarView controlBarView) {
        super("Preview", context, controlBarView, 1);
    }

    @Override // com.oplus.aiunit.vision.ae6
    public final void D(boolean z, boolean z2) {
        super.D(z, z2);
        kg8.d("EditorPreviewState", "show");
        C(!muc.h());
    }

    @Override // com.oplus.aiunit.vision.te6.c
    public final void a(View view, int i, Object obj) {
        if (view != null) {
            int id = view.getId();
            int i2 = R$id.videoeditor_id_memories_editor_preview_theme;
            kpa kpa = this.c;
            ControlBarView controlBarView = this.b;
            Context context = this.f1891a;
            if (id == i2) {
                ((mu8) kpa).reset();
                kg8.e("EditorPreviewState", "onIconClick videoeditor_id_memories_editor_preview_theme", null);
                controlBarView.a(new st6(context, controlBarView));
            } else if (id == R$id.videoeditor_id_memories_editor_preview_music) {
                ((mu8) kpa).reset();
                kg8.e("EditorPreviewState", "onIconClick videoeditor_id_memories_editor_preview_music", null);
                controlBarView.a(new com.oplus.gallery.videoeditorpage.memories.business.music.a(context, controlBarView));
            } else if (id == R$id.videoeditor_id_memories_editor_preview_cover) {
                ((mu8) kpa).reset();
                kg8.e("EditorPreviewState", "onIconClick videoeditor_id_memories_editor_preview_cover", null);
                if (context instanceof FragmentActivity) {
                    FragmentActivity fragmentActivity = (FragmentActivity) context;
                    muc.r = true;
                    MediaInfo c = muc.c();
                    kg8.e("MemoriesManager", "getCoverInfo cover = " + c + ", sCurMemoriesInfo.mCover = " + muc.p.l, null);
                    if (c == null) {
                        c = muc.g();
                        kg8.e("MemoriesManager", "getCoverInfo getNextCover cover = " + c + ", sCurMemoriesInfo.mCover = " + muc.p.l, null);
                    }
                    if (c == null) {
                        kg8.G(3, "MemoriesManager", "[takeCover] currentCover is null.");
                        return;
                    }
                    ArrayList<String> arrayList = (ArrayList) muc.p.m.stream().filter(new nqj(1)).map(new fgc(3)).collect(Collectors.toList());
                    if (arrayList.isEmpty()) {
                        kg8.G(3, "MemoriesManager", "[takeCover] idList is empty");
                        return;
                    }
                    lsj<fue> a2 = uue.c.a(-1);
                    fue c2 = t1l.M1.c(c.mGalleryId);
                    if (c.mType == 3) {
                        c2 = t1l.N1.c(c.mGalleryId);
                    }
                    a2.l(c2, false);
                    Bundle bundle = new Bundle();
                    bundle.putString("path_str", t1l.w0.c(arrayList.toString().hashCode()).toString());
                    bundle.putStringArrayList("KEY_ID_LIST", arrayList);
                    bundle.putInt("KEY_MEDIA_TYPE_SUPPORT", 3);
                    bundle.putInt("KEY_ORDER_TYPE", 2);
                    bundle.putBoolean("isSupportPreviewPhoto.key", true);
                    Bundle createBundle = new SelectInputData(1, false, true, 2, 1, Integer.MAX_VALUE, 0, 0, 0, 0, 1099511627776L, 1099511627776L, 1099511627776L, fragmentActivity.getResources().getString(R$string.main_select_memories_cover), a2.f6904a, null, "/Local/AllPicture", new Bundle(), "/Local/IdListAlbum", bundle, "from_gallery", null, false, 0, Long.MAX_VALUE, false).createBundle();
                    createBundle.putString("request_key", "memoriesManagerToCover.requestKey");
                    WeakReference weakReference = new WeakReference(fragmentActivity);
                    rkb.f9520a.getClass();
                    rkb.c("memory_album_page", weakReference);
                    PanelDialog panelDialog = (PanelDialog) new a7l.b(fragmentActivity.getSupportFragmentManager(), createBundle, new pkh("router://main/selection_panel_dialog"), (String) null).a();
                    if (panelDialog != null) {
                        FragmentKt.setFragmentResultListener(panelDialog, "memoriesManagerToCover.requestKey", new n6d(this, 1));
                        panelDialog.f = new PanelDialog.f() { // from class: com.oplus.aiunit.vision.guc
                            @Override // com.oplus.gallery.standard_lib.ui.panel.PanelDialog.f
                            public final void onDismiss() {
                                FragmentActivity fragmentActivity2 = FragmentActivity.this;
                                if (fragmentActivity2 instanceof bna) {
                                    ((bna) fragmentActivity2).t();
                                }
                            }
                        };
                        panelDialog.setFinalNavColorAfterDismiss(PanelFragment.getPanelFinalNavColor(panelDialog.getActivity(), false));
                    }
                    kg8.c("MemoriesManager", 3, new ds6(c, 1));
                }
            } else if (id == R$id.videoeditor_id_memories_editor_preview_title) {
                kg8.e("EditorPreviewState", "onIconClick videoeditor_id_memories_editor_preview_title", null);
                mu8 mu8 = (mu8) kpa;
                mu8.reset();
                if (this.n == null) {
                    prk.a aVar = new prk.a();
                    Intrinsics.checkNotNullParameter(context, "context");
                    aVar.b = context;
                    aVar.d(context.getResources().getString(com.oplus.gallery.videoeditorpage.R$string.videoeditor_rename_memories_title));
                    aVar.b(mu8.f7335a.c.f);
                    aVar.c(context.getResources().getString(R$string.common_edit_text_hint));
                    aVar.g = Integer.valueOf(com.oplus.gallery.videoeditorpage.R$string.videoeditor_create_title_invalid_string);
                    aVar.f8660a = this.o;
                    this.n = aVar.a();
                }
                this.n.c();
            } else if (id == R$id.videoeditor_id_memories_editor_preview_photo) {
                ((mu8) kpa).reset();
                kg8.e("EditorPreviewState", "onIconClick videoeditor_id_memories_editor_preview_photo", null);
                controlBarView.a(new yn6(context, controlBarView));
            } else if (id == R$id.videoeditor_id_memories_editor_preview_timeset) {
                kg8.e("EditorPreviewState", "onIconClick videoeditor_id_memories_editor_preview_timeset", null);
                ((mu8) kpa).reset();
                controlBarView.a(new au6(context, controlBarView));
            }
        }
    }

    @Override // com.oplus.aiunit.vision.ae6
    public final void b() {
        super.b();
        kg8.d("EditorPreviewState", TrackHelper.KEY_CANCEL);
    }

    @Override // com.oplus.aiunit.vision.ae6
    public final te6 g() {
        ro6 ro6 = new ro6(this.f1891a, this.b, this);
        ro6.h = this;
        return ro6;
    }

    @Override // com.oplus.aiunit.vision.ae6
    public final void h() {
        kg8.e("EditorPreviewState", "done", null);
    }

    @Override // com.oplus.aiunit.vision.ae6
    public final void p(AppUiResponder.b bVar) {
        this.d.n(bVar);
        b.a(bVar, new ho6(this, 0));
    }
}
