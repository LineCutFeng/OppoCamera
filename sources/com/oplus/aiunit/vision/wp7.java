package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.cloudsync.FaqInfo;
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: FaqManager.kt */
/* loaded from: classes9.dex */
public final class wp7 extends Lambda implements Function1<List<? extends mq4>, Unit> {
    final /* synthetic */ int $module;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wp7(int i) {
        super(1);
        this.$module = i;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v14, resolved type: java.util.ArrayList<com.oplus.gallery.business_lib.cloudsync.FaqInfo> */
    /* JADX WARN: Multi-variable type inference failed */
    public final void invoke(List<mq4> list) {
        Intrinsics.checkNotNullParameter(list, "it");
        vp7.f.clear();
        vp7 vp7 = vp7.f11366a;
        int i = this.$module;
        vp7.getClass();
        new tt7(vp7.a(i)).d();
        r8j.k(vp7.c, "pref_component", bic.a("KEY_FAQ_CACHE_DATE_", this.$module), System.currentTimeMillis());
        if (!list.isEmpty()) {
            for (mq4 mq4 : list) {
                kq4 kq4 = (kq4) mq4.f11770a;
                if (kq4 != null && Intrinsics.areEqual("config", mq4.getSysRecordType()) && Intrinsics.areEqual("config.faq", kq4.a())) {
                    vp7.f.add(ydb.c(kq4.b(), FaqInfo.class));
                }
            }
            vp7 vp72 = vp7.f11366a;
            int i2 = this.$module;
            ArrayList<FaqInfo> arrayList = vp7.f;
            synchronized (vp72) {
                if (!arrayList.isEmpty()) {
                    Result.Companion companion = Result.Companion;
                    tt7 tt7 = new tt7(vp7.a(i2));
                    if (!tt7.n().e()) {
                        tt7.n().x();
                    }
                    if (!tt7.e()) {
                        tt7.b();
                    }
                    ObjectOutputStream objectOutputStream = new ObjectOutputStream(new FileOutputStream(tt7.toString()));
                    objectOutputStream.writeObject(arrayList);
                    objectOutputStream.flush();
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(objectOutputStream, null);
                    Throwable r5 = Result.m102exceptionOrNullimpl(Result.m99constructorimpl(Unit.INSTANCE));
                    if (r5 != null) {
                        kg8.o("FaqManager", "writeToDiskCache fail, error:", r5);
                    }
                }
            }
        }
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(List<? extends mq4> list) {
        invoke((List<mq4>) list);
        return Unit.INSTANCE;
    }
}
