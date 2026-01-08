package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.albumsetpage.personpet.PersonPetGroupViewData;
import com.oplus.gallery.basebiz.R$integer;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PersonPetAlbumSetHeaderViewDataBinding.kt */
/* loaded from: classes8.dex */
public final class aze extends lk {
    public final ArrayList b;
    public final /* synthetic */ Context c;

    /* compiled from: PersonPetAlbumSetHeaderViewDataBinding.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<Boolean> {
        final /* synthetic */ vye this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(vye vye) {
            super(0);
            this.this$0 = vye;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(this.this$0.s.w);
        }
    }

    /* compiled from: PersonPetAlbumSetHeaderViewDataBinding.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<Boolean> {
        final /* synthetic */ vye this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(vye vye) {
            super(0);
            this.this$0 = vye;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(!this.this$0.s.v);
        }
    }

    /* compiled from: PersonPetAlbumSetHeaderViewDataBinding.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<Pair<? extends Integer, ? extends Integer>> {
        final /* synthetic */ vye this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(vye vye) {
            super(0);
            this.this$0 = vye;
        }

        /* Return type fixed from 'kotlin.Pair<java.lang.Integer, java.lang.Integer>' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public final Pair<? extends Integer, ? extends Integer> invoke() {
            return this.this$0.z;
        }
    }

    public aze(Context context, vye vye) {
        this.c = context;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new dbb(PersonPetGroupViewData.class, new l1f(context, false, vye.y(), new a(vye), new b(vye), new c(vye))));
        this.b = arrayList;
    }

    @Override // com.oplus.aiunit.vision.lk, com.oplus.aiunit.vision.e2a
    public final int b(int i, uln uln, int i2) {
        return this.c.getResources().getInteger(R$integer.base_person_pet_album_set_column_h);
    }

    @Override // com.oplus.aiunit.vision.lk
    public final ArrayList d() {
        return this.b;
    }
}
