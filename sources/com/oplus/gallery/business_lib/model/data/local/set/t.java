package com.oplus.gallery.business_lib.model.data.local.set;

import android.content.Context;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.jt8;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.u93;
import com.oplus.aiunit.vision.uhc;
import com.oplus.aiunit.vision.wmc;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: VirtualAlbumSet.java */
/* loaded from: classes8.dex */
public final class t extends uhc {
    public final HashMap<Integer, wmc> r = new HashMap<>();
    public ArrayList<Integer> s = new ArrayList<>();
    public final HashMap<Integer, a> t = new HashMap<>();

    /* compiled from: VirtualAlbumSet.java */
    /* loaded from: classes8.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public final String f13587a;
        public final ArrayList<Integer> b;
        public final int c;
        public final int d;
        public final int e;
        public final String f;
        public final int g;
        public fue h;

        public a(int i, int i2, int i3, int i4, int i5, String str, String str2) {
            ArrayList<Integer> arrayList = new ArrayList<>();
            this.b = arrayList;
            this.d = 0;
            this.f13587a = str;
            arrayList.add(Integer.valueOf(i));
            this.c = i2;
            this.d = i3;
            this.e = i4;
            this.f = str2;
            this.g = i5;
        }
    }

    public t(Context context, fue fue) {
        super(MediaObject.k());
        this.c = context;
        fue.j(this);
        this.b = fue;
        this.o = new u93(this, jt8.b);
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final String E() {
        return null;
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final wmc N(int i) {
        try {
            return this.r.get(Integer.valueOf(i));
        } catch (IndexOutOfBoundsException e) {
            kg8.M("VirtualAlbumSet", e);
            return null;
        }
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final int P() {
        return this.r.size();
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final String Q() {
        return "VirtualAlbumSet";
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final boolean S() {
        boolean z;
        if (super.S()) {
            return true;
        }
        Iterator<Integer> it = this.s.iterator();
        while (true) {
            if (!it.hasNext()) {
                z = false;
                break;
            }
            if (!this.t.containsKey(it.next())) {
                z = true;
                break;
            }
        }
        if (z) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.lang.Throwable, java.util.List, java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v19 */
    /* JADX WARN: Type inference failed for: r11v20 */
    /* JADX WARN: Type inference failed for: r11v21 */
    /* JADX WARN: Type inference failed for: r11v24 */
    /* JADX WARN: Type inference failed for: r11v26 */
    /* JADX WARN: Type inference failed for: r11v28 */
    /* JADX WARN: Type inference failed for: r11v29 */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r0v25 */
    /* JADX WARN: Type inference failed for: r0v41 */
    /* JADX WARNING: Removed duplicated region for block: B:137:0x04a7  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x0248  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x0256  */
    /* JADX WARNING: Removed duplicated region for block: B:79:0x03ac A[Catch: all -> 0x03b0, TRY_ENTER, TRY_LEAVE, TryCatch #4 {Exception -> 0x03b6, blocks: (B:70:0x038a, B:80:0x03b5, B:79:0x03ac), top: B:147:0x038a }] */
    /* JADX WARNING: Removed duplicated region for block: B:88:0x03d3  */
    /* JADX WARNING: Unknown variable types count: 1 */
    @Override // com.oplus.aiunit.vision.uhc
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void h0() {
        /*
        // Method dump skipped, instructions count: 1253
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.business_lib.model.data.local.set.t.h0():void");
    }
}
