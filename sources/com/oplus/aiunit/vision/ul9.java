package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.framework.abilities.transform.MediaType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* compiled from: HDRVideoFileMimeTypeDetectTask.java */
/* loaded from: classes9.dex */
public final class ul9 implements ecb<HashMap<MediaType, ArrayList<fue>>> {

    /* renamed from: a  reason: collision with root package name */
    public final List<fue> f10851a;

    public ul9(List<fue> list) {
        this.f10851a = list;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.ecb
    public final HashMap<MediaType, ArrayList<fue>> e(fcb fcb) {
        ArrayList<fue> arrayList = new ArrayList<>();
        ArrayList<fue> arrayList2 = new ArrayList<>();
        List<fue> list = this.f10851a;
        if (list != null) {
            for (fue fue : list) {
                MediaObject f = fue.f();
                if (f instanceof qlc) {
                    qlc qlc = (qlc) f;
                    if (jkn.d(qlc)) {
                        arrayList2.add(fue);
                    } else if (jkn.e(qlc)) {
                        arrayList.add(fue);
                    }
                }
            }
        }
        HashMap<MediaType, ArrayList<fue>> hashMap = new HashMap<>();
        hashMap.put(MediaType.HLG, arrayList);
        hashMap.put(MediaType.DOLBY, arrayList2);
        return hashMap;
    }
}
