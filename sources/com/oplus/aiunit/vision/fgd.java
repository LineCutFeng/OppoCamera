package com.oplus.aiunit.vision;

import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MyAlbumsViewDataBinding.kt */
/* loaded from: classes8.dex */
public final class fgd extends lk {
    public final ArrayList b;

    /* compiled from: MyAlbumsViewDataBinding.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<Boolean> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.FALSE;
        }
    }

    /* compiled from: MyAlbumsViewDataBinding.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<Boolean> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.FALSE;
        }
    }

    public fgd(xfd xfd) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new dbb(AlbumViewData.class, new lm0(xfd.f4837a, false, new igl(), a.INSTANCE, b.INSTANCE, 0, 32)));
        this.b = arrayList;
    }

    @Override // com.oplus.aiunit.vision.lk
    public final ArrayList d() {
        return this.b;
    }
}
