package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import com.google.common.net.HttpHeaders;
import com.oplus.aiunit.vision.ebi;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DirtyWidgetAlbumSet.kt */
/* loaded from: classes8.dex */
public final class kk5 extends uhc {
    public static final Uri[] u = {jt8.b, Uri.parse("content://com.oplus.gallery.database.provider.gallery/widget_set")};
    public final Object r = new Object();
    public final ArrayList s = new ArrayList();
    public boolean t = true;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kk5(Context context, fue fue) {
        super(MediaObject.k());
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fue, "path");
        this.c = context;
        fue.j(this);
        this.b = fue;
        Z(u);
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final List<wmc> O(int i, int i2) {
        List<wmc> subList;
        synchronized (this.r) {
            subList = this.s.subList(i, i2 + i);
        }
        return subList;
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final int P() {
        int size;
        synchronized (this.r) {
            size = this.s.size();
        }
        return size;
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final String Q() {
        return "DirtyWidgetAlbumSet";
    }

    @Override // com.oplus.aiunit.vision.uhc
    @SuppressLint({HttpHeaders.RANGE})
    public final void h0() {
        if (this.t) {
            this.t = false;
            return;
        }
        synchronized (this.r) {
            this.s.clear();
            ebi.a aVar = new ebi.a();
            aVar.f6623a = 0;
            aVar.b = 25;
            aVar.g = "dirty = 1";
            aVar.m = new e93();
            Cursor cursor = (Cursor) new ebi(aVar).a();
            if (cursor != null) {
                Intrinsics.checkNotNull(cursor);
                Cursor cursor2 = cursor;
                Cursor cursor3 = cursor2;
                int columnIndex = cursor3.getColumnIndex("widget_code");
                while (cursor3.moveToNext()) {
                    String string = cursor3.getString(columnIndex);
                    ArrayList arrayList = this.s;
                    Context context = this.c;
                    Intrinsics.checkNotNullExpressionValue(context, "mApplication");
                    fue e = t1l.K1.e(string);
                    Intrinsics.checkNotNullExpressionValue(e, "getChild(...)");
                    v1o v1o = new v1o(context, e);
                    Intrinsics.checkNotNullParameter(cursor3, "cursor");
                    v1o.C = cursor3.getString(cursor3.getColumnIndex("last_display_data"));
                    v1o.z = true;
                    arrayList.add(v1o);
                }
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(cursor2, null);
            }
        }
    }
}
