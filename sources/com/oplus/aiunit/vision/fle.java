package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.m99;
import com.oplus.gallery.framework.datatmp.R$string;
import java.util.ArrayList;

/* compiled from: OtherPersonAlbumSet.java */
/* loaded from: classes8.dex */
public final class fle extends hxe {
    @Override // com.oplus.aiunit.vision.hxe, com.oplus.aiunit.vision.wmc
    public final String E() {
        return zt4.f13129a.getResources().getString(R$string.model_hide_face_album_set);
    }

    @Override // com.oplus.aiunit.vision.hxe, com.oplus.aiunit.vision.wmc
    public final String Q() {
        return "OtherPersonAlbumSet";
    }

    @Override // com.oplus.aiunit.vision.hxe
    public final ArrayList<m99.a> j0() {
        return m99.k("(num_big_faces > 0 OR has_big_face = 1) AND (num_all_faces < 8 AND num_all_faces >= 2 AND (group_visible IS NULL OR group_visible != 1) OR group_visible = 2)", "group_name IS NOT NULL AND group_name != '' DESC, num_all_faces DESC, group_id ASC", null);
    }
}
