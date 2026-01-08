package com.oplus.aiunit.vision;

import java.util.ArrayList;
import kotlin.Result;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AlbumGroupSortLoadDataTask.kt */
/* loaded from: classes8.dex */
public final class dg0 extends Lambda implements Function0<ArrayList<kg0>> {
    final /* synthetic */ cg0 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dg0(cg0 cg0) {
        super(0);
        this.this$0 = cg0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final ArrayList<kg0> invoke() {
        cg0 cg0 = this.this$0;
        try {
            Result.Companion companion = Result.Companion;
            ig0 ig0 = cg0.k;
            if (ig0 != null) {
                return ig0.a();
            }
            return null;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Throwable c = vp1.c(th);
            if (c != null) {
                kg8.l("AlbumGroupSortLoadDataTask", 3, "run fail:", c);
            }
            return new ArrayList<>();
        }
    }
}
