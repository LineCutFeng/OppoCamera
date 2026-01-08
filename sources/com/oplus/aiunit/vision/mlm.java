package com.oplus.aiunit.vision;

import android.os.Looper;
import android.os.Message;
import com.oplus.aiunit.vision.glm;
import com.oplus.channel.client.utils.Constants;
import com.oplus.nearx.track.internal.common.DataType;
import com.oplus.nearx.track.internal.storage.db.app.track.entity.TrackEventRealTime;
import com.oplus.nearx.track.internal.storage.db.common.entity.AppConfig;
import com.oplus.nearx.track.internal.storage.db.common.entity.AppIds;
import java.util.ArrayList;
import java.util.List;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KProperty;
import org.json.JSONObject;

/* compiled from: TrackApi.kt */
/* loaded from: classes11.dex */
public final class mlm extends Lambda implements Function0<Unit> {
    final /* synthetic */ glm.c $config;
    final /* synthetic */ glm this$0;

    /* compiled from: TrackApi.kt */
    /* loaded from: classes11.dex */
    public static final class a implements opi {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ mlm f7228a;

        /* compiled from: TrackApi.kt */
        /* renamed from: com.oplus.aiunit.vision.mlm$a$a  reason: collision with other inner class name */
        /* loaded from: classes11.dex */
        public static final class C0334a extends Lambda implements Function0<Unit> {
            final /* synthetic */ a this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0334a(a aVar) {
                super(0);
                this.this$0 = aVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                glm glm = this.this$0.f7228a.this$0;
                KProperty[] kPropertyArr = glm.r;
                pnm h = glm.h();
                h.getClass();
                boolean areEqual = Intrinsics.areEqual(Looper.getMainLooper(), Looper.myLooper());
                int i = 12;
                long j = h.d;
                if (areEqual) {
                    i0c.b(tmm.f10424a, "TrackRecord", lp6.a("appId=", j, ", updateEventCacheStatusWhenEventRuleError should not run on main thread!"), null, 12);
                    return;
                }
                long currentTimeMillis = System.currentTimeMillis();
                long j2 = 0;
                while (true) {
                    List<qoa> c = h.e.c(j2, 100, 0, TrackEventRealTime.class);
                    List<qoa> list = c;
                    if (list == null || list.isEmpty()) {
                        i0c.b(tmm.f10424a, "TrackRecord", lp6.a("appId=", j, ", updateEventCacheStatusWhenEventRuleError queryEvent return empty data"), null, i);
                        break;
                    }
                    int d = omm.d(TrackEventRealTime.class);
                    System.currentTimeMillis();
                    ArrayList arrayList = new ArrayList();
                    for (qoa qoa : c) {
                        arrayList.add(Long.valueOf(qoa.get_id()));
                    }
                    int a2 = h.e.a(arrayList, 1, DataType.BIZ.value(), TrackEventRealTime.class);
                    i0c i0c = tmm.f10424a;
                    StringBuilder a3 = gq.a("appId=", j, ", trackEventDao updateEventCacheStatusWhenEventRuleError event size=[");
                    a3.append(c.size());
                    a3.append("], really updateSize=[");
                    a3.append(a2);
                    a3.append(']');
                    i0c.b(i0c, "TrackRecord", a3.toString(), null, 12);
                    h.a(d, c);
                    j2 = ((qoa) CollectionsKt.last((List<? extends Object>) c)).get_id() + 1;
                    if (c.size() < 100) {
                        break;
                    }
                    i = 12;
                }
                glm.v.getClass();
                roa i2 = glm.b.a(j).i();
                if (i2 != null) {
                    ogi ogi = ((dom) i2).b;
                    ogi.getClass();
                    Message obtain = Message.obtain();
                    obtain.what = 500;
                    obtain.arg1 = (int) ogi.c;
                    Intrinsics.checkExpressionValueIsNotNull(obtain, "m");
                    ogi.a(obtain);
                    i0c i0c2 = tmm.f10424a;
                    StringBuilder a4 = gq.a("appId=", j, ", updateEventCacheStatusWhenEventRuleError consume times=[");
                    a4.append(System.currentTimeMillis() - currentTimeMillis);
                    a4.append(']');
                    i0c.b(i0c2, "TrackRecord", a4.toString(), null, 12);
                    return;
                }
                throw new TypeCastException("null cannot be cast to non-null type com.oplus.nearx.track.internal.upload.TrackUploadManager");
            }
        }

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public a(mlm mlm) {
            this.f7228a = mlm;
        }

        @Override // com.oplus.aiunit.vision.opi
        public final void a(long j) {
            i0c i0c = tmm.f10424a;
            String str = glm.s;
            i0c.b(i0c, str, "appId=[" + this.f7228a.this$0.q + "], eventAppId=[" + j + "] onEventRuleError", null, 12);
            tmm.a(new C0334a(this));
        }

        @Override // com.oplus.aiunit.vision.opi
        public final void b() {
            i0c i0c = tmm.f10424a;
            String str = glm.s;
            StringBuilder sb = new StringBuilder("appId=[");
            mlm mlm = this.f7228a;
            sb.append(mlm.this$0.q);
            sb.append("], eventAppId=[");
            i0c.b(i0c, str, tmc.a(sb, mlm.this$0.q, "] onEventRuleSuccess"), null, 12);
            tmm.a(new nlm(this));
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mlm(glm glm, glm.c cVar) {
        super(0);
        this.this$0 = glm;
        this.$config = cVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        String str;
        ylm.f.getClass();
        vlm a2 = ylm.a();
        glm.c cVar = this.$config;
        long j = this.this$0.q;
        String str2 = cVar.b;
        JSONObject jSONObject = cVar.f4635a;
        i0c i0c = tmm.f10424a;
        Intrinsics.checkParameterIsNotNull(jSONObject, "$this$toStringFormat");
        if (jSONObject.length() == 0) {
            str = "";
        } else {
            str = jSONObject.toString();
            Intrinsics.checkExpressionValueIsNotNull(str, "toString()");
        }
        a2.c(new AppConfig(0, j, str2, str));
        ylm.a().a(new AppIds(0, this.this$0.q, 0, 0, 13, null));
        this.this$0.j.m(h79.h);
        com.oplus.nearx.track.internal.remoteconfig.a aVar = this.this$0.j;
        a aVar2 = new a(this);
        aVar.getClass();
        Intrinsics.checkParameterIsNotNull(aVar2, Constants.METHOD_CALLBACK);
        aVar.e = aVar2;
        this.this$0.g().a().c();
    }
}
