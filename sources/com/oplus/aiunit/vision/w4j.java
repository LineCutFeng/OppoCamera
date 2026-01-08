package com.oplus.aiunit.vision;

import com.heytap.nearx.cloudconfig.CloudConfigCtrl;
import com.heytap.okhttp.extension.retry.RetryEntity;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: RetryLogic.kt */
/* loaded from: classes6.dex */
public final class w4j {

    /* renamed from: a  reason: collision with root package name */
    public List<RetryEntity> f11554a;
    public volatile boolean b;

    /* compiled from: RetryLogic.kt */
    /* loaded from: classes6.dex */
    public static final class a extends Lambda implements Function1<List<? extends RetryEntity>, Unit> {
        final /* synthetic */ w4j this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(w4j w4j) {
            super(1);
            this.this$0 = w4j;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends RetryEntity> list) {
            invoke((List<RetryEntity>) list);
            return Unit.INSTANCE;
        }

        public final void invoke(List<RetryEntity> list) {
            Intrinsics.checkNotNullParameter(list, "it");
            this.this$0.f11554a = list;
        }
    }

    public final void a(CloudConfigCtrl cloudConfigCtrl) {
        Intrinsics.checkNotNullParameter(cloudConfigCtrl, "cloudConfigCtrl");
        if (!this.b) {
            synchronized (this) {
                if (!this.b) {
                    this.b = true;
                    Unit unit = Unit.INSTANCE;
                    ((a5j) cloudConfigCtrl.create(a5j.class)).a().subscribe(new a(this));
                }
            }
        }
    }
}
