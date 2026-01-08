package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.core.provider.FontsContractCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentKt;
import com.meicam.sdk.NvsStreamingContext;
import com.meicam.themehelper.NvsThemeHelper;
import com.oplus.aiunit.vision.a7l;
import com.oplus.aiunit.vision.te6;
import com.oplus.gallery.addon.osense.CpuFrequencyManager;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.business_lib.selectionpage.SelectInputData;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter;
import com.oplus.gallery.framework.abilities.videoedit.data.MediaInfo;
import com.oplus.gallery.standard_lib.ui.panel.PanelDialog;
import com.oplus.gallery.standard_lib.ui.panel.PanelFragment;
import com.oplus.gallery.videoeditorpage.R$id;
import com.oplus.gallery.videoeditorpage.memories.app.ControlBarView;
import com.oplus.gallery.videoeditorpage.resource.room.bean.PhotoItem;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: EditorPhotoState.java */
/* loaded from: classes11.dex */
public final class yn6 extends ae6 implements te6.c {
    public final long n = ((mu8) this.c).Y0();
    public MediaInfo o;
    public final xtc p;

    public yn6(Context context, ControlBarView controlBarView) {
        super("Photo", context, controlBarView, 1);
        this.p = null;
        this.p = muc.p.f();
        G(true, false);
    }

    /* JADX WARNING: Removed duplicated region for block: B:8:0x0014  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.oplus.gallery.framework.abilities.videoedit.data.MediaInfo I(com.oplus.aiunit.vision.xtc r2, java.lang.String r3) {
        /*
            if (r2 == 0) goto L_0x002b
            java.util.ArrayList r2 = r2.m
            boolean r0 = r2.isEmpty()
            if (r0 != 0) goto L_0x002b
            java.util.Iterator r2 = r2.iterator()
        L_0x000e:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L_0x002b
            java.lang.Object r0 = r2.next()
            com.oplus.gallery.framework.abilities.videoedit.data.MediaInfo r0 = (com.oplus.gallery.framework.abilities.videoedit.data.MediaInfo) r0
            java.lang.String r1 = r0.mPath
            boolean r1 = android.text.TextUtils.equals(r3, r1)
            if (r1 != 0) goto L_0x002a
            java.lang.String r1 = r0.mUri
            boolean r1 = android.text.TextUtils.equals(r3, r1)
            if (r1 == 0) goto L_0x000e
        L_0x002a:
            return r0
        L_0x002b:
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.yn6.I(com.oplus.aiunit.vision.xtc, java.lang.String):com.oplus.gallery.framework.abilities.videoedit.data.MediaInfo");
    }

    public final void G(boolean z, boolean z2) {
        mu8 mu8 = (mu8) this.c;
        NvsStreamingContext c = mu8.f7335a.c();
        if (c == null) {
            kg8.G(3, "MeicamVideoEngine", "stop: NvsStreaming context isn't initialized or has been recycled");
        } else {
            c.stop(2);
        }
        if (z) {
            pqc pqc = mu8.f7335a.c;
            this.o = pqc.i;
            boolean applyCover = pqc.c.applyCover(null);
            if (applyCover) {
                pqc.i = null;
                pqc.d.f();
            }
            kg8.e("MeicamThemeHelper", "removeThemeVideoCover mCurCover = " + pqc.i + ",  result = " + applyCover, null);
            NvsThemeHelper nvsThemeHelper = mu8.f7335a.c.c;
            nvsThemeHelper.changeCaptionText("", 0);
            nvsThemeHelper.changeCaptionText("", 1);
            mu8.m();
        } else {
            mu8.c(this.o);
            pqc pqc2 = mu8.f7335a.c;
            StringBuilder sb = new StringBuilder("reAddCaption mTitleText = ");
            sb.append(pqc2.f);
            sb.append(", mHintText = ");
            zr2.e(sb, pqc2.g, "MeicamThemeHelper", null);
            pqc2.a(pqc2.f, pqc2.g);
            if (z2) {
                mu8.k(this.n);
            }
        }
        mu8.reset();
    }

    public final ArrayList H(xtc xtc, ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        if (arrayList != null && !arrayList.isEmpty() && xtc != null && !xtc.m.isEmpty()) {
            ArrayList<MediaInfo> arrayList3 = this.p.m;
            kg8.e("EditorPhotoState", "getCurrentMediaList curList.size = " + arrayList.size() + ", allList.size = " + arrayList3.size(), null);
            for (MediaInfo mediaInfo : arrayList3) {
                if (arrayList.contains(mediaInfo.mUri)) {
                    mediaInfo.mInVideo = true;
                    arrayList2.add(mediaInfo);
                } else {
                    mediaInfo.mInVideo = false;
                    mediaInfo.mIsCover = false;
                }
            }
        }
        ra3.b(arrayList2, new StringBuilder("getCurrentMediaList size = "), "EditorPhotoState", null);
        return arrayList2;
    }

    public final ArrayList<PhotoItem> J() {
        ArrayList<PhotoItem> arrayList = new ArrayList<>();
        ArrayList<String> U0 = ((mu8) this.c).U0();
        if (U0 != null && !U0.isEmpty()) {
            int size = U0.size();
            for (int i = 0; i < size; i++) {
                String str = U0.get(i);
                if (!TextUtils.isEmpty(str)) {
                    arrayList.add(new PhotoItem(-1, true, true, false, str));
                }
            }
        }
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.te6.c
    public final void a(View view, int i, Object obj) {
        kg8.e("EditorPhotoState", "onIconClick pos = " + i + ", item = " + obj, null);
        kpa kpa = this.c;
        if (kpa != null) {
            ((mu8) kpa).e3(i);
        }
    }

    @Override // com.oplus.aiunit.vision.ae6
    public final void b() {
        super.b();
        mu8 mu8 = (mu8) this.c;
        ArrayList<String> U0 = mu8.U0();
        ArrayList d = muc.d();
        ArrayList<MediaInfo> arrayList = new ArrayList<>();
        if (U0 != null && !U0.isEmpty() && !d.isEmpty()) {
            kg8.e("EditorPhotoState", "cancel reAdd curVideoList.size = " + U0.size() + ", curMediaList.size = " + d.size(), null);
            Iterator it = d.iterator();
            while (it.hasNext()) {
                MediaInfo mediaInfo = (MediaInfo) it.next();
                if (!U0.contains(mediaInfo.mUri)) {
                    kg8.e("EditorPhotoState", "cancel insertThemeVideoClip info = " + mediaInfo, null);
                    arrayList.add(mediaInfo);
                }
            }
        }
        if (!arrayList.isEmpty()) {
            mu8.q1(arrayList);
            ra3.b(arrayList, new StringBuilder("cancel insertThemeVideoClip reAddList.size = "), "EditorPhotoState", null);
        }
        if (U0 != null && !U0.isEmpty() && !d.isEmpty()) {
            kg8.e("EditorPhotoState", "cancel remove curVideoList.size = " + U0.size() + ", curMediaList.size = " + d.size(), null);
            Iterator<String> it2 = U0.iterator();
            while (it2.hasNext()) {
                String next = it2.next();
                if (muc.f(next) == null) {
                    MediaInfo I = I(muc.p, next);
                    kg8.e("EditorPhotoState", "cancel deleteThemeVideoClip mediaInfo = " + I, null);
                    mu8.n(I);
                }
            }
        }
        MediaInfo c = muc.c();
        kg8.e("EditorPhotoState", "cancel mVideoCover = " + this.o + ", oldCover = " + c, null);
        this.o = c;
        muc.d();
        BaseRecyclerAdapter baseRecyclerAdapter = this.d.f;
        if (baseRecyclerAdapter != null) {
            baseRecyclerAdapter.notifyDataSetChanged();
        }
        G(false, true);
    }

    @Override // com.oplus.aiunit.vision.ae6
    public final void e(View view) {
        int i;
        ArrayList arrayList;
        kg8.e("EditorPhotoState", "click id = " + view.getId(), null);
        te6 te6 = this.d;
        BaseRecyclerAdapter baseRecyclerAdapter = te6.f;
        if (baseRecyclerAdapter != null) {
            i = baseRecyclerAdapter.F();
        } else {
            i = -1;
        }
        mu8 mu8 = (mu8) this.c;
        ArrayList<String> U0 = mu8.U0();
        if (U0 == null || U0.isEmpty()) {
            kg8.e("EditorPhotoState", "click: curVideoList is isEmpty", null);
        } else if (i < 0 || i >= U0.size()) {
            kg8.e("EditorPhotoState", "click: position = " + i + " is invalid", null);
        } else {
            int id = view.getId();
            int i2 = R$id.editor_img_action_left;
            Context context = this.f1891a;
            xtc xtc = this.p;
            if (id == i2) {
                sum.a("click add pos = ", i, "EditorPhotoState", null);
                if (context instanceof FragmentActivity) {
                    if (xtc == null || xtc.m.isEmpty() || U0.isEmpty()) {
                        arrayList = null;
                    } else {
                        arrayList = new ArrayList();
                        for (String str : U0) {
                            MediaInfo I = I(xtc, str);
                            if (I != null) {
                                arrayList.add(I);
                            }
                        }
                    }
                    FragmentActivity fragmentActivity = (FragmentActivity) context;
                    CpuFrequencyManager.Action action = muc.k;
                    Bundle bundle = new Bundle();
                    bundle.putInt("key_memories_set_id", muc.q);
                    bundle.putBoolean("key_memories_editor", true);
                    bundle.putString("path_str", t1l.N0.c(muc.q).toString());
                    lsj<fue> a2 = uue.c.a(-1);
                    if (arrayList == null || arrayList.isEmpty()) {
                        arrayList = muc.p.m;
                    }
                    a2.m((Set) arrayList.parallelStream().map(new gec(1)).filter(new kuc()).collect(Collectors.toSet()));
                    Bundle createBundle = new SelectInputData(1, true, true, 2, 5, 40, R$string.base_toast_memories_cannot_less_than_photo, R$string.base_toast_memories_cannot_more_than_photo, 0, 0, 1099511627776L, 1099511627776L, 1099511627776L, null, a2.f6904a, null, "/Local/AllPicture", new Bundle(), "/Memories/MemoriesAlbum", bundle, "from_gallery", null, false, 0, Long.MAX_VALUE, false).createBundle();
                    createBundle.putString("request_key", "memoriesManagerToCreate.requestKey");
                    PanelDialog panelDialog = (PanelDialog) new a7l.b(fragmentActivity.getSupportFragmentManager(), createBundle, new pkh("router://main/selection_panel_dialog"), (String) null).a();
                    if (panelDialog != null) {
                        FragmentKt.setFragmentResultListener(panelDialog, "memoriesManagerToCreate.requestKey", new Function2(this) { // from class: com.oplus.aiunit.vision.ytc
                            public final /* synthetic */ yn6 b;

                            {
                                this.b = r2;
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                int i3;
                                xtc xtc2;
                                MediaInfo mediaInfo;
                                MediaInfo e;
                                MediaInfo I2;
                                MediaInfo I3;
                                String str2 = (String) obj;
                                Bundle bundle2 = (Bundle) obj2;
                                if (bundle2 == null) {
                                    kg8.K("MemoriesManager", "onSelectionFinished: resultBundle is null", null);
                                } else if (bundle2.getInt(FontsContractCompat.Columns.RESULT_CODE) != -1) {
                                    kg8.K("MemoriesManager", "onSelectionFinished: cancel select items.", null);
                                } else {
                                    String[] stringArray = bundle2.getStringArray("result_data_list");
                                    if (stringArray == null || stringArray.length <= 0) {
                                        kg8.K("MemoriesManager", "takePhotoResult resultImageList is null or empty.", null);
                                    } else {
                                        List list = (List) ((Stream) Arrays.stream(stringArray).parallel()).map(new cec(1)).filter(new ir(1)).collect(Collectors.toList());
                                        kg8.e("MemoriesManager", "takePhotoResult resultImageList.size = " + list.size(), null);
                                        if (list.size() > 40) {
                                            String string = FragmentActivity.this.getResources().getString(com.oplus.gallery.videoeditorpage.R$string.videoeditor_memories_toast_cannot_more_than_photo, 40);
                                            kim.h(string);
                                            kg8.K("MemoriesManager", "takePhotoResult toast = " + string, null);
                                        } else {
                                            yn6 yn6 = this.b;
                                            mu8 mu82 = (mu8) yn6.c;
                                            ArrayList<String> U02 = mu82.U0();
                                            if (U02 == null || U02.isEmpty()) {
                                                kg8.K("EditorPhotoState", "updateTakePhoto curVideoList is null or empty. curVideoList = " + U02, null);
                                            } else {
                                                kg8.e("EditorPhotoState", "updateTakePhoto curVideoList.size = " + U02.size(), null);
                                                Iterator<String> it = U02.iterator();
                                                while (true) {
                                                    boolean hasNext = it.hasNext();
                                                    xtc2 = yn6.p;
                                                    if (!hasNext) {
                                                        break;
                                                    }
                                                    String next = it.next();
                                                    if (!list.contains(next) && (I3 = yn6.I(xtc2, next)) != null && mu82.n(I3)) {
                                                        I3.mInVideo = false;
                                                        kg8.e("EditorPhotoState", "removeClipFromVideo deleteThemeVideoClip info = " + I3, null);
                                                        if (I3.mIsCover) {
                                                            kg8.e("EditorPhotoState", "removeClipFromVideo remove cover info, info = " + I3, null);
                                                            I3.mIsCover = false;
                                                        }
                                                    }
                                                }
                                                ArrayList<String> U03 = mu82.U0();
                                                if (U03 == null || U03.isEmpty()) {
                                                    kg8.K("EditorPhotoState", "updateTakePhoto curVideoList is null or empty. curVideoList = " + U03, null);
                                                } else {
                                                    ArrayList<MediaInfo> arrayList2 = new ArrayList<>();
                                                    for (i3 = 0; i3 < list.size(); i3++) {
                                                        String str3 = (String) list.get(i3);
                                                        if (!U03.contains(str3) && (I2 = yn6.I(xtc2, str3)) != null) {
                                                            I2.mInVideo = true;
                                                            arrayList2.add(I2);
                                                            kg8.e("EditorPhotoState", "addClipToVideo insertThemeVideoClip info = " + I2, null);
                                                        }
                                                    }
                                                    kg8.e("EditorPhotoState", "updateTakePhoto addMediaList.size = " + arrayList2.size(), null);
                                                    if (!arrayList2.isEmpty()) {
                                                        nl.f("updateTakePhoto insertThemeVideoClip result = ", mu82.q1(arrayList2), "EditorPhotoState", null);
                                                    }
                                                    mu82.m();
                                                    ArrayList<String> U04 = mu82.U0();
                                                    ArrayList H = yn6.H(xtc2, U04);
                                                    kg8.e("EditorPhotoState", "updateTakePhoto mVideoCover = " + yn6.o, null);
                                                    if (!(xtc2 == null || (mediaInfo = xtc2.l) == null || U04 == null || U04.contains(mediaInfo.mUri) || (e = xtc.e(H)) == null)) {
                                                        kg8.e("EditorPhotoState", "updateTakePhoto oldCover = " + xtc2.l + ", newCover = " + e, null);
                                                        xtc2.l = e;
                                                    }
                                                    BaseRecyclerAdapter baseRecyclerAdapter2 = yn6.d.f;
                                                    if (baseRecyclerAdapter2 != null) {
                                                        baseRecyclerAdapter2.O(yn6.J());
                                                        int min = Math.min(baseRecyclerAdapter2.getItemCount() - 1, baseRecyclerAdapter2.F());
                                                        kg8.e("EditorPhotoState", "updateTakePhoto, nextPos = " + min, null);
                                                        baseRecyclerAdapter2.L(min);
                                                        mu82.e3(min);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                return Unit.INSTANCE;
                            }
                        });
                        panelDialog.f = new PanelDialog.f() { // from class: com.oplus.aiunit.vision.duc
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
                }
            } else if (id == R$id.editor_img_action_right) {
                StringBuilder a3 = be8.a("click delete pos = ", i, ", videoClipCount = ");
                a3.append(mu8.G0());
                kg8.e("EditorPhotoState", a3.toString(), null);
                if (mu8.G0() <= 5) {
                    String string = context.getResources().getString(com.oplus.gallery.videoeditorpage.R$string.videoeditor_memories_toast_cannot_less_than_photo, 5);
                    kim.h(string);
                    kg8.e("EditorPhotoState", "click delete toast = " + string, null);
                } else if (U0.size() > i) {
                    MediaInfo I2 = I(xtc, U0.get(i));
                    if (mu8.n(I2)) {
                        mu8.m();
                        I2.mInVideo = false;
                        kg8.e("EditorPhotoState", "click delete, info = " + I2, null);
                        if (I2.mIsCover) {
                            kg8.e("EditorPhotoState", "click delete, remove cover info, info = " + I2, null);
                            I2.mIsCover = false;
                            U0.remove(I2.mUri);
                            MediaInfo e = xtc.e(H(xtc, U0));
                            if (e != null) {
                                kg8.e("EditorPhotoState", "click oldCover = " + I2 + ", newCover = " + e, null);
                                xtc.l = e;
                            }
                        }
                        BaseRecyclerAdapter baseRecyclerAdapter2 = te6.f;
                        if (baseRecyclerAdapter2 != null) {
                            baseRecyclerAdapter2.O(J());
                            int max = Math.max(0, i - 1);
                            kg8.e("EditorPhotoState", cfi.a("click delete, position = ", i, ", nextPos = ", max), null);
                            baseRecyclerAdapter2.L(max);
                            mu8.e3(max);
                        }
                    }
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.ae6
    public final te6 g() {
        ao6 ao6 = new ao6(this.f1891a, this.b, this);
        ao6.h = this;
        return ao6;
    }

    @Override // com.oplus.aiunit.vision.ae6
    public final void h() {
        ArrayList d = muc.d();
        kg8.e("EditorPhotoState", "done list = " + d, null);
        xtc xtc = this.p;
        if (xtc != null) {
            muc.p = xtc.f();
            ArrayList d2 = muc.d();
            kg8.e("EditorPhotoState", "done mCurMemInfo = " + xtc + ", curList.size = " + d2.size() + ", curList = " + d2, null);
            this.o = xtc.l;
        }
        G(false, false);
    }

    @Override // com.oplus.aiunit.vision.ae6
    public final void q() {
        b();
        super.q();
    }
}
