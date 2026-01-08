package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.framework.datatmp.R$string;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* compiled from: OtherAlbumSet.kt */
@SourceDebugExtension({"SMAP\nOtherAlbumSet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OtherAlbumSet.kt\ncom/oplus/gallery/business_lib/model/data/local/set/OtherAlbumSet\n+ 2 ArrayIntrinsics.kt\nkotlin/ArrayIntrinsicsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,99:1\n26#2:100\n1855#3:101\n1856#3:103\n1#4:102\n*S KotlinDebug\n*F\n+ 1 OtherAlbumSet.kt\ncom/oplus/gallery/business_lib/model/data/local/set/OtherAlbumSet\n*L\n46#1:100\n92#1:101\n92#1:103\n*E\n"})
/* loaded from: classes8.dex */
public class wke extends uhc {
    public static final Uri[] t = {jt8.b, Uri.parse("content://com.oplus.gallery.database.provider.gallery/other_album_set"), j45.f5743a, wq4.a()};
    public final wmc[] r;
    public Locale s;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wke(Context context, fue fue) {
        super(MediaObject.k());
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fue, "path");
        boolean z = false;
        this.r = new wmc[0];
        fue.j(this);
        this.b = fue;
        this.c = context;
        String[] k = fue.k();
        if (k.length < 5) {
            String Q = Q();
            kg8.K(Q, "bad path:" + fue, null);
        } else {
            wmc[] i = j45.i(k[4]);
            this.r = i;
            if (i.length == 0 ? true : z) {
                String Q2 = Q();
                kg8.K(Q2, "mediaSets is invalid, path:" + fue, null);
            }
        }
        Z(t);
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final String E() {
        Locale locale = this.s;
        Context context = zt4.f13129a;
        Context context2 = null;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        if (!Intrinsics.areEqual(locale, xxb.a(context))) {
            this.m = this.c.getResources().getString(R$string.model_other_album);
            Context context3 = zt4.f13129a;
            if (context3 != null) {
                context2 = context3;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("context");
            }
            this.s = xxb.a(context2);
        }
        return this.m;
    }

    @Override // com.oplus.aiunit.vision.wmc
    public wmc N(int i) {
        wmc[] wmcArr = this.r;
        if (i >= wmcArr.length) {
            return null;
        }
        return wmcArr[i];
    }

    @Override // com.oplus.aiunit.vision.wmc
    public List<wmc> O(int i, int i2) {
        ArrayList arrayList = new ArrayList();
        for (wmc wmc : ArraysKt.slice((Object[]) this.r, RangesKt.until(i, i2 + i))) {
            if (wmc != null) {
                arrayList.add(wmc);
            }
        }
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.wmc
    public int P() {
        return this.r.length;
    }

    @Override // com.oplus.aiunit.vision.wmc
    public String Q() {
        return "OtherAlbumSet";
    }

    @Override // com.oplus.aiunit.vision.wmc
    public List<qlc> s() {
        List<qlc> list;
        boolean z;
        ArrayList arrayList = new ArrayList();
        wmc[] wmcArr = this.r;
        for (wmc wmc : wmcArr) {
            if (wmc != null) {
                list = wmc.s();
            } else {
                list = null;
            }
            List<qlc> list2 = list;
            if (list2 == null || list2.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                qlc qlc = list.get(0);
                Intrinsics.checkNotNullExpressionValue(qlc, "get(...)");
                arrayList.add(qlc);
                if (arrayList.size() == 4) {
                    break;
                }
            }
        }
        return arrayList;
    }
}
