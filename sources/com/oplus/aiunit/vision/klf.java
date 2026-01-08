package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.dataloading.j;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoDataLoadingViewModel.kt */
/* loaded from: classes7.dex */
public final class klf extends Lambda implements Function0<Unit> {
    final /* synthetic */ j this$0;

    /* compiled from: PhotoDataLoadingViewModel.kt */
    /* loaded from: classes7.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ n55<qlc> $dataSession;
        final /* synthetic */ u55 $dataSessionManager;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(u55 u55, n55<qlc> n55) {
            super(0);
            this.$dataSessionManager = u55;
            this.$dataSession = n55;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[closeSession] skip close dataSession , cause dataSessionManager or dataSession is null , beware of memory leaks！！ , dataSessionManager=" + this.$dataSessionManager + " , dataSession=" + this.$dataSession;
        }
    }

    /* compiled from: PhotoDataLoadingViewModel.kt */
    /* loaded from: classes7.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ o8k $shareSession;
        final /* synthetic */ s8k $shareSessionManager;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(s8k s8k, o8k o8k) {
            super(0);
            this.$shareSessionManager = s8k;
            this.$shareSession = o8k;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[closeSession] skip close shareSession , cause shareSessionManager or shareSession is null , beware of memory leaks！！ , shareSessionManager=" + this.$shareSessionManager + " , shareSession=" + this.$shareSession;
        }
    }

    /* compiled from: PhotoDataLoadingViewModel.kt */
    /* loaded from: classes7.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[closeSession] close dataSession/shareSession fail , cause dataAbility is null , beware of memory leaks！！";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public klf(j jVar) {
        super(0);
        this.this$0 = jVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        a8a i = j.i(this.this$0);
        if (i == null) {
            kg8.s("PhotoDataLoadingViewModel", 3, null, c.INSTANCE, 4);
            return;
        }
        w55 data = i.getData();
        u8k W = i.W();
        j jVar = this.this$0;
        n55<qlc> n55 = jVar.l;
        o8k o8k = jVar.m;
        if (data == null || n55 == null) {
            kg8.s("PhotoDataLoadingViewModel", 3, null, new a(data, n55), 4);
        } else {
            data.a(n55);
        }
        if (W == null || o8k == null) {
            kg8.s("PhotoDataLoadingViewModel", 3, null, new b(W, o8k), 4);
        } else {
            W.a(o8k);
        }
    }
}
