package com.oplus.aiunit.vision;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.oplus.gallery.albumsetpage.shortcutedit.bean.EditOpType;
import com.oplus.gallery.albumsetpage.shortcutedit.bean.EditShortcutAlbumViewData;
import com.oplus.gallery.albumsetpage.shortcutedit.ui.EditShortcutAlbumSetFragment;
import com.oplus.gallery.albumsetpage.shortcutedit.utils.EditGroupType;
import com.oplus.gallery.albumsetpage.shortcutedit.viewmodel.EditShortcutAlbumSetViewModel;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* compiled from: EditShortcutAlbumSetFragment.kt */
/* loaded from: classes8.dex */
public final class v36 implements t9e {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ EditShortcutAlbumSetFragment f11081a;

    public v36(EditShortcutAlbumSetFragment editShortcutAlbumSetFragment) {
        this.f11081a = editShortcutAlbumSetFragment;
    }

    @Override // com.oplus.aiunit.vision.t9e
    public final void O(ju5 ju5, ju5 ju52) {
        List<AlbumViewData> list;
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(ju5, TypedValues.TransitionType.S_FROM);
        Intrinsics.checkNotNullParameter(ju52, TypedValues.TransitionType.S_TO);
        EditShortcutAlbumSetViewModel editShortcutAlbumSetViewModel = this.f11081a.d0;
        if (editShortcutAlbumSetViewModel != null) {
            int i = ju5.f6050a;
            int i2 = ju52.f6050a;
            x2n value = editShortcutAlbumSetViewModel.getResultLiveData().getValue();
            EditShortcutAlbumViewData editShortcutAlbumViewData = null;
            if (value != null) {
                list = value.b;
            } else {
                list = null;
            }
            List<AlbumViewData> list2 = list;
            boolean z3 = true;
            if (list2 == null || list2.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                if (i < 0 || i >= list.size()) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (z2) {
                    if (i2 < 0 || i2 >= list.size()) {
                        z3 = false;
                    }
                    if (z3) {
                        if (!TypeIntrinsics.isMutableList(list)) {
                            list = null;
                        }
                        if (list != null) {
                            AlbumViewData remove = list.remove(i);
                            if (remove instanceof EditShortcutAlbumViewData) {
                                editShortcutAlbumViewData = (EditShortcutAlbumViewData) remove;
                            }
                            if (editShortcutAlbumViewData != null) {
                                list.add(i2, editShortcutAlbumViewData);
                                r56 model = editShortcutAlbumSetViewModel.getModel();
                                if (model != null) {
                                    model.e(EditGroupType.Shortcut, new h56(i, i2));
                                }
                                k66 k66 = editShortcutAlbumSetViewModel.m;
                                if (k66 != null) {
                                    k66.g(i2, editShortcutAlbumViewData, EditOpType.Move, i);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        kg8.s("EditShortcutAlbumSetViewModel", 3, null, i56.INSTANCE, 4);
                        return;
                    }
                }
                kg8.c("EditShortcutAlbumSetViewModel", 3, new g56(i, i2, list));
            }
        }
    }

    @Override // com.oplus.aiunit.vision.t9e
    public final void c0() {
    }
}
